#version 460
#extension GL_EXT_ray_query : require

const float PI = 3.14159265359;
const float FLOOR_Z = 2.0;

struct RtLight {
    vec4 posRadius;      // xyz = position, w = radius
    vec4 colorIntensity; // rgb = color, w = intensity
};

struct RtWallTriInfo {
    vec4 colorAndSeed;    // rgb = wall texture avg color, a = variation seed
    vec4 normalAndHeight; // xyz = wall normal, w = wallHeight
};

layout(set = 0, binding = 0) uniform sampler2D texSampler;
layout(set = 1, binding = 0) uniform accelerationStructureEXT topLevelAS;
layout(set = 1, binding = 1, std140) uniform RtSceneData {
    vec4 cameraPosFlags;  // xyz = (camX, camY, playerZ), w = depthShading (1 or 0)
    vec4 sceneParams;     // x = lightCount, y = dynamicLighting (1 or 0), z = wallHeight, w = timeSec
    vec4 rtFeatureParams; // x = reflectionsEnabled, y = surfaceReliefEnabled, z = isWaterLevel, w = ceilingZ
    vec4 ceilingColor;    // rgb = EGA ceiling color, w = onlyFloor (1 or 0)
    vec4 fogParams;       // x = volumetricFogEnabled, y = baseFogDensity, z = scatterStrength, w = floorMaterial
    RtLight lights[64];
    vec4 floorColorFrame; // rgb = EGA floor color, w = frameCounter
    vec4 ptParams;        // x = pathTracingEnabled, y = maxBounces, z = spp, w = skyEmissionStrength
} scene;
layout(set = 1, binding = 2, std430) readonly buffer RtWallMetaBuffer {
    RtWallTriInfo tris[];
} wallMeta;

layout(location = 0) in vec2 fragTexCoord;
layout(location = 1) in vec3 fragWorldPos;
layout(location = 2) in vec4 fragNormalFlag;

layout(location = 0) out vec4 outLighting;
layout(location = 1) out vec4 outWorldPos;
layout(location = 2) out vec4 outNormalRough;
layout(location = 3) out vec4 outAlbedo;

// PCG32 PRNG
uint pcgNext(inout uint state) {
    state = state * 747796405u + 2891336453u;
    uint word = ((state >> ((state >> 28u) + 4u)) ^ state) * 277803737u;
    return (word >> 22u) ^ word;
}

float rand01(inout uint state) {
    return float(pcgNext(state)) * (1.0 / 4294967296.0);
}

uint seedRng(uvec2 pix, uint frame) {
    uint s = pix.x * 1973u + pix.y * 9277u + frame * 26699u + 911u;
    pcgNext(s);
    pcgNext(s);
    return s;
}

vec3 srgbToLinear(vec3 c) {
    return pow(max(c, vec3(0.0)), vec3(2.2));
}

float luminance(vec3 c) {
    return dot(c, vec3(0.2126, 0.7152, 0.0722));
}

float hash12(vec2 p) {
    vec3 p3 = fract(vec3(p.xyx) * 0.1031);
    p3 += dot(p3, p3.yzx + 33.33);
    return fract((p3.x + p3.y) * p3.z);
}

float valueNoise2D(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    vec2 u = f * f * (3.0 - 2.0 * f);
    float a = hash12(i);
    float b = hash12(i + vec2(1.0, 0.0));
    float c = hash12(i + vec2(0.0, 1.0));
    float d = hash12(i + vec2(1.0, 1.0));
    return mix(mix(a, b, u.x), mix(c, d, u.x), u.y);
}

// Frisvad orthonormal basis
void buildOrthonormalBasis(vec3 n, out vec3 t, out vec3 b) {
    if (n.z < -0.9999999) {
        t = vec3(0.0, -1.0, 0.0);
        b = vec3(-1.0, 0.0, 0.0);
        return;
    }
    float a = 1.0 / (1.0 + n.z);
    float k = -n.x * n.y * a;
    t = vec3(1.0 - n.x * n.x * a, k, -n.x);
    b = vec3(k, 1.0 - n.y * n.y * a, -n.y);
}

vec3 sampleCosineHemisphere(vec3 n, float u1, float u2) {
    float r = sqrt(max(0.0, u1));
    float phi = 2.0 * PI * u2;
    vec3 t, b;
    buildOrthonormalBasis(n, t, b);
    return normalize(t * (r * cos(phi)) + b * (r * sin(phi)) + n * sqrt(max(0.0, 1.0 - u1)));
}

vec3 sampleUniformSphere(float u1, float u2) {
    float z = 1.0 - 2.0 * u1;
    float r = sqrt(max(0.0, 1.0 - z * z));
    float phi = 2.0 * PI * u2;
    return vec3(r * cos(phi), r * sin(phi), z);
}

vec3 fresnelSchlick(float cosTheta, vec3 f0) {
    return f0 + (1.0 - f0) * pow(clamp(1.0 - cosTheta, 0.0, 1.0), 5.0);
}

vec3 sampleGGXHalfVector(vec3 n, float roughness, float u1, float u2) {
    float a = max(0.002, roughness * roughness);
    float a2 = a * a;
    float phi = 2.0 * PI * u1;
    float cosTheta = sqrt(max(0.0, (1.0 - u2) / max(1e-5, 1.0 + (a2 - 1.0) * u2)));
    float sinTheta = sqrt(max(0.0, 1.0 - cosTheta * cosTheta));
    vec3 hLocal = vec3(cos(phi) * sinTheta, sin(phi) * sinTheta, cosTheta);
    vec3 t, b;
    buildOrthonormalBasis(n, t, b);
    return normalize(t * hLocal.x + b * hLocal.y + n * hLocal.z);
}

vec3 computeWallSobelNormal(vec2 uv, vec3 geomN) {
    vec2 texel = 1.0 / max(vec2(textureSize(texSampler, 0)), vec2(1.0));
    float tl = luminance(texture(texSampler, clamp(uv + vec2(-texel.x, -texel.y), vec2(0.002), vec2(0.998))).rgb);
    float tc = luminance(texture(texSampler, clamp(uv + vec2(0.0,      -texel.y), vec2(0.002), vec2(0.998))).rgb);
    float tr = luminance(texture(texSampler, clamp(uv + vec2( texel.x, -texel.y), vec2(0.002), vec2(0.998))).rgb);
    float ml = luminance(texture(texSampler, clamp(uv + vec2(-texel.x,  0.0),     vec2(0.002), vec2(0.998))).rgb);
    float mr = luminance(texture(texSampler, clamp(uv + vec2( texel.x,  0.0),     vec2(0.002), vec2(0.998))).rgb);
    float bl = luminance(texture(texSampler, clamp(uv + vec2(-texel.x,  texel.y), vec2(0.002), vec2(0.998))).rgb);
    float bc = luminance(texture(texSampler, clamp(uv + vec2(0.0,       texel.y), vec2(0.002), vec2(0.998))).rgb);
    float br = luminance(texture(texSampler, clamp(uv + vec2( texel.x,  texel.y), vec2(0.002), vec2(0.998))).rgb);

    float dhdu = (tr + 2.0 * mr + br) - (tl + 2.0 * ml + bl);
    float dhdv = (bl + 2.0 * bc + br) - (tl + 2.0 * tc + tr);

    vec3 T = vec3(geomN.y, -geomN.x, 0.0);
    float tLen = length(T);
    if (tLen > 1e-4) {
        T /= tLen;
    } else {
        T = vec3(1.0, 0.0, 0.0);
    }
    vec3 B = vec3(0.0, 0.0, 1.0);
    return normalize(geomN - T * (dhdu * 0.75) - B * (dhdv * 0.75));
}

vec3 computeFloorReliefNormal(vec2 wp, float timeSec, int floorMaterial, bool surfaceRelief) {
    if (floorMaterial == 1) {
        float w1 = cos(wp.x * 7.2 + timeSec * 2.3 + wp.y * 2.1);
        float w2 = cos(wp.y * 8.4 - timeSec * 1.9 + wp.x * 1.7);
        float w3 = cos((wp.x - wp.y) * 11.5 + timeSec * 3.1);
        float dx = (w1 * 0.045 + w3 * 0.025);
        float dy = (w2 * 0.045 - w3 * 0.025);
        return normalize(vec3(dx, dy, -1.0));
    }
    if (floorMaterial == 2) {
        if (!surfaceRelief) {
            return vec3(0.0, 0.0, -1.0);
        }
        float eps = 0.035;
        float h0 = valueNoise2D(wp * 9.0) * 0.55 + valueNoise2D(wp * 28.0) * 0.45;
        float hx = valueNoise2D((wp + vec2(eps, 0.0)) * 9.0) * 0.55 + valueNoise2D((wp + vec2(eps, 0.0)) * 28.0) * 0.45;
        float hy = valueNoise2D((wp + vec2(0.0, eps)) * 9.0) * 0.55 + valueNoise2D((wp + vec2(0.0, eps)) * 28.0) * 0.45;
        return normalize(vec3((h0 - hx) * 1.35, (h0 - hy) * 1.35, -1.0));
    }
    if (floorMaterial == 3) {
        if (!surfaceRelief) {
            return vec3(0.0, 0.0, -1.0);
        }
        float eps = 0.05;
        float h0 = valueNoise2D(wp * 4.5) * 0.65 + valueNoise2D(wp * 16.0) * 0.35;
        float hx = valueNoise2D((wp + vec2(eps, 0.0)) * 4.5) * 0.65 + valueNoise2D((wp + vec2(eps, 0.0)) * 16.0) * 0.35;
        float hy = valueNoise2D((wp + vec2(0.0, eps)) * 4.5) * 0.65 + valueNoise2D((wp + vec2(0.0, eps)) * 16.0) * 0.35;
        return normalize(vec3((h0 - hx) * 0.9, (h0 - hy) * 0.9, -1.0));
    }
    if (surfaceRelief) {
        vec2 f = fract(wp * 2.0);
        float edgeX = smoothstep(0.0, 0.06, f.x) - smoothstep(0.94, 1.0, f.x);
        float edgeY = smoothstep(0.0, 0.06, f.y) - smoothstep(0.94, 1.0, f.y);
        float gx = (smoothstep(0.04, 0.0, f.x) - smoothstep(0.96, 1.0, f.x)) * 0.14;
        float gy = (smoothstep(0.04, 0.0, f.y) - smoothstep(0.96, 1.0, f.y)) * 0.14;
        float micro = sin(wp.x * 19.0) * cos(wp.y * 17.0) * 0.03 * edgeX * edgeY;
        return normalize(vec3(gx + micro, gy - micro, -1.0));
    }
    return vec3(0.0, 0.0, -1.0);
}

vec3 applyFloorAlbedoDetail(vec3 baseRgb, vec2 wp, int floorMaterial) {
    if (floorMaterial == 2) {
        float macro = valueNoise2D(wp * 1.5);
        float medium = valueNoise2D(wp * 8.5 + vec2(3.7, -1.9));
        float blades = valueNoise2D(vec2(wp.x * 34.0, wp.y * 26.0));
        float fineTips = valueNoise2D(wp * 62.0 + vec2(11.3, 5.1));

        vec3 darkMoss = baseRgb * vec3(0.42, 0.56, 0.34);
        vec3 lushGrass = baseRgb * vec3(0.78, 1.08, 0.52);
        vec3 warmMeadow = baseRgb * vec3(1.06, 1.18, 0.44);
        vec3 soil = vec3(0.14, 0.11, 0.07);

        vec3 col = mix(darkMoss, lushGrass, smoothstep(0.22, 0.78, macro));
        col = mix(col, warmMeadow, smoothstep(0.55, 0.92, medium) * 0.48);
        col *= mix(0.68, 1.28, smoothstep(0.15, 0.88, blades * 0.65 + fineTips * 0.35));
        float dirtMask = smoothstep(0.18, 0.04, macro) * smoothstep(0.55, 0.25, medium) * 0.55;
        col = mix(col, soil, dirtMask);
        return clamp(col, 0.0, 1.0);
    }
    if (floorMaterial == 3) {
        float n1 = valueNoise2D(wp * 2.2);
        float n2 = valueNoise2D(wp * 14.0 + vec2(5.2, -3.4));
        return clamp(baseRgb * mix(0.72, 1.22, n1 * 0.6 + n2 * 0.4), 0.0, 1.0);
    }
    return baseRgb;
}

bool traceOccluded(vec3 origin, vec3 dir, float tMin, float tMax) {
    rayQueryEXT rq;
    rayQueryInitializeEXT(
            rq,
            topLevelAS,
            gl_RayFlagsTerminateOnFirstHitEXT | gl_RayFlagsOpaqueEXT,
            0xFF,
            origin,
            tMin,
            dir,
            tMax);
    while (rayQueryProceedEXT(rq)) {
    }
    return rayQueryGetIntersectionTypeEXT(rq, true) != gl_RayQueryCommittedIntersectionNoneEXT;
}

struct HitInfo {
    bool hit;
    float t;
    vec3 pos;
    vec3 normal;
    vec3 albedo;
    vec3 emission;
    float roughness;
    float f0;
};

HitInfo traceWorldRay(vec3 origin, vec3 dir, float maxT, bool dynamicLighting, int lightCount, int floorMaterial) {
    HitInfo res;
    res.hit = false;
    res.t = maxT;
    res.pos = vec3(0.0);
    res.normal = vec3(0.0, 0.0, -1.0);
    res.albedo = vec3(0.0);
    res.emission = vec3(0.0);
    res.roughness = 0.85;
    res.f0 = 0.03;

    // 1. Hardware ray query against wall TLAS
    rayQueryEXT rq;
    rayQueryInitializeEXT(rq, topLevelAS, gl_RayFlagsOpaqueEXT, 0xFF, origin, 0.015, dir, res.t);
    while (rayQueryProceedEXT(rq)) {
    }
    if (rayQueryGetIntersectionTypeEXT(rq, true) != gl_RayQueryCommittedIntersectionNoneEXT) {
        float tHit = rayQueryGetIntersectionTEXT(rq, true);
        int primId = rayQueryGetIntersectionPrimitiveIndexEXT(rq, true);
        res.hit = true;
        res.t = tHit;
        res.pos = origin + dir * tHit;
        RtWallTriInfo info = wallMeta.tris[primId];
        vec3 n = info.normalAndHeight.xyz;
        if (dot(n, -dir) < 0.0) {
            n = -n;
        }
        float horiz = (abs(n.x) > abs(n.y)) ? res.pos.y : res.pos.x;
        float courseY = fract(res.pos.z);
        float stagger = floor(courseY * 4.0) * 0.5;
        float mortarH = smoothstep(0.0, 0.07, fract(courseY * 4.0)) * smoothstep(1.0, 0.93, fract(courseY * 4.0));
        float mortarV = smoothstep(0.0, 0.06, fract(horiz * 2.0 + stagger)) * smoothstep(1.0, 0.94, fract(horiz * 2.0 + stagger));
        float pattern = mix(0.70, 1.06, mortarH * mortarV);
        res.normal = normalize(n);
        res.albedo = srgbToLinear(clamp(info.colorAndSeed.rgb * pattern, 0.0, 1.0));
        res.roughness = 0.68;
        res.f0 = 0.04;
    }

    // 2. Analytic floor plane (z = FLOOR_Z, normal pointing up toward -Z)
    if (dir.z > 1e-4) {
        float tFloor = (FLOOR_Z - origin.z) / dir.z;
        if (tFloor > 0.015 && tFloor < res.t) {
            res.hit = true;
            res.t = tFloor;
            res.pos = origin + dir * tFloor;
            res.normal = vec3(0.0, 0.0, -1.0);
            vec3 floorRgb = applyFloorAlbedoDetail(scene.floorColorFrame.rgb, res.pos.xy, floorMaterial);
            res.albedo = srgbToLinear(floorRgb);
            res.emission = vec3(0.0);
            res.roughness = (floorMaterial == 1) ? 0.08 : (floorMaterial == 2 ? 0.92 : (floorMaterial == 3 ? 0.88 : 0.32));
            res.f0 = (floorMaterial == 2 || floorMaterial == 3) ? 0.02 : 0.04;
        }
    }

    // 3. Analytic ceiling plane (z = ceilingZ, normal pointing down toward +Z)
    float ceilingZ = scene.rtFeatureParams.w;
    bool onlyFloor = scene.ceilingColor.w > 0.5;
    if (dir.z < -1e-4) {
        float tCeil = (ceilingZ - origin.z) / dir.z;
        if (tCeil > 0.015 && tCeil < res.t) {
            res.hit = true;
            res.t = tCeil;
            res.pos = origin + dir * tCeil;
            res.normal = vec3(0.0, 0.0, 1.0);
            vec3 ceilLin = srgbToLinear(scene.ceilingColor.rgb);
            float skyEmit = scene.ptParams.w;
            if (onlyFloor) {
                res.albedo = vec3(0.0);
                res.emission = ceilLin * max(skyEmit, 1.2);
            } else {
                res.albedo = ceilLin;
                res.emission = ceilLin * skyEmit;
            }
            res.roughness = 0.85;
            res.f0 = 0.02;
        }
    }

    // 4. Analytic emissive dynamic light spheres
    if (dynamicLighting) {
        int count = min(lightCount, 64);
        for (int i = 0; i < count; i++) {
            vec3 center = scene.lights[i].posRadius.xyz;
            float sphereR = 0.14 + 0.015 * min(scene.lights[i].posRadius.w, 6.0);
            vec3 oc = origin - center;
            float b = dot(oc, dir);
            float c = dot(oc, oc) - sphereR * sphereR;
            float disc = b * b - c;
            if (disc > 0.0) {
                float tSphere = -b - sqrt(disc);
                if (tSphere > 0.015 && tSphere < res.t) {
                    res.hit = true;
                    res.t = tSphere;
                    res.pos = origin + dir * tSphere;
                    res.normal = normalize(res.pos - center);
                    res.albedo = vec3(0.0);
                    res.emission = srgbToLinear(scene.lights[i].colorIntensity.rgb) * (scene.lights[i].colorIntensity.w * 6.5);
                    res.roughness = 1.0;
                    res.f0 = 0.0;
                }
            }
        }
    }

    return res;
}

vec3 evaluateDirectLighting(
        vec3 pos,
        vec3 geomN,
        vec3 shadedN,
        vec3 V,
        vec3 albedo,
        float roughness,
        float f0,
        bool depthShading,
        bool dynamicLighting,
        int lightCount,
        bool isWallOrReflectiveFloor,
        inout uint rng) {
    vec3 direct = vec3(0.0);
    vec3 origin = pos + geomN * 0.02;
    vec3 camPos = scene.cameraPosFlags.xyz;

    // Subtle baseline ambient floor matching classic readability
    float baseAmb = depthShading ? 0.08 : 0.42;
    direct += albedo * baseAmb;

    // Soft area-light player lantern (jittered sphere radius 0.22)
    if (depthShading) {
        vec3 jitter = sampleUniformSphere(rand01(rng), rand01(rng)) * 0.22;
        vec3 lPos = camPos + jitter;
        vec3 toL = lPos - pos;
        float dist = length(toL);
        const float lanternR = 6.2;
        if (dist < lanternR && dist > 1e-4) {
            vec3 L = toL / dist;
            float geomDot = dot(L, geomN);
            float ndotl = dot(L, shadedN);
            if (geomDot > 0.0 && ndotl > 0.0) {
                if (!traceOccluded(origin, L, 0.015, max(0.02, dist - 0.06))) {
                    float t = 1.0 - (dist / lanternR);
                    vec3 radiance = vec3(1.0, 0.86, 0.64) * (t * t * 1.15);
                    vec3 diffuse = (albedo / PI) * PI;
                    direct += diffuse * radiance * ndotl;
                    if (isWallOrReflectiveFloor) {
                        vec3 H = normalize(L + V);
                        float ndoth = max(dot(shadedN, H), 0.0);
                        float shininess = mix(96.0, 12.0, roughness);
                        float specNorm = (shininess + 8.0) / 28.0;
                        vec3 F = fresnelSchlick(max(dot(H, V), 0.0), vec3(f0));
                        direct += F * radiance * pow(ndoth, shininess) * specNorm * 0.45 * ndotl;
                    }
                }
            }
        }
    }

    // Soft area-light dynamic lights (fireballs, X-weapon, exploding walls)
    if (dynamicLighting) {
        int count = min(lightCount, 64);
        for (int i = 0; i < count; i++) {
            vec3 basePos = scene.lights[i].posRadius.xyz;
            float radius = scene.lights[i].posRadius.w;
            float areaR = clamp(0.16 + 0.02 * radius, 0.16, 0.34);
            vec3 lPos = basePos + sampleUniformSphere(rand01(rng), rand01(rng)) * areaR;
            vec3 toL = lPos - pos;
            float distSq = dot(toL, toL);
            if (distSq >= radius * radius) {
                continue;
            }
            float dist = sqrt(distSq);
            vec3 L = (dist > 1e-4) ? (toL / dist) : vec3(0.0, 0.0, -1.0);
            float geomDot = dot(L, geomN);
            float ndotl = dot(L, shadedN);
            if (geomDot <= 0.0 || ndotl <= 0.0) {
                continue;
            }
            if (traceOccluded(origin, L, 0.015, max(0.02, dist - 0.06))) {
                continue;
            }
            float t = 1.0 - (dist / radius);
            vec3 lColor = srgbToLinear(scene.lights[i].colorIntensity.rgb);
            float intensity = scene.lights[i].colorIntensity.w;
            vec3 radiance = lColor * (t * t * intensity * 2.85);
            direct += albedo * radiance * ndotl;
            if (isWallOrReflectiveFloor) {
                vec3 H = normalize(L + V);
                float ndoth = max(dot(shadedN, H), 0.0);
                float shininess = mix(110.0, 14.0, roughness);
                float specNorm = (shininess + 8.0) / 28.0;
                vec3 F = fresnelSchlick(max(dot(H, V), 0.0), vec3(f0));
                direct += F * radiance * pow(ndoth, shininess) * specNorm * 0.55 * ndotl;
            }
        }
    }

    // Sky / lightning ceiling emissive NEE
    float skyEmit = scene.ptParams.w;
    if (skyEmit > 0.01) {
        vec3 skyDir = normalize(vec3((rand01(rng) - 0.5) * 0.85, (rand01(rng) - 0.5) * 0.85, -1.0));
        float geomDot = dot(skyDir, geomN);
        float ndotl = dot(skyDir, shadedN);
        if (geomDot > 0.0 && ndotl > 0.0) {
            float ceilingZ = scene.rtFeatureParams.w;
            float maxSkyT = (skyDir.z < -1e-4) ? ((ceilingZ - origin.z) / skyDir.z) : 12.0;
            if (!traceOccluded(origin, skyDir, 0.015, max(0.02, min(maxSkyT, 18.0)))) {
                vec3 skyLin = srgbToLinear(scene.ceilingColor.rgb);
                direct += albedo * skyLin * (skyEmit * 1.35 * ndotl);
            }
        }
    }

    return direct;
}

void main() {
    vec4 texColor = texture(texSampler, fragTexCoord);
    if (texColor.a < 0.5) {
        discard;
    }

    vec3 camPos = scene.cameraPosFlags.xyz;
    bool depthShading = scene.cameraPosFlags.w > 0.5;
    int lightCount = int(scene.sceneParams.x + 0.5);
    bool dynamicLighting = scene.sceneParams.y > 0.5;
    float timeSec = scene.sceneParams.w;
    bool reflectionsEnabled = scene.rtFeatureParams.x > 0.5;
    bool surfaceReliefEnabled = scene.rtFeatureParams.y > 0.5;
    int floorMaterial = int(scene.fogParams.w + 0.5);
    bool isGrassOrDirt = (floorMaterial == 2 || floorMaterial == 3);

    vec3 N = fragNormalFlag.xyz;
    float nLen = length(N);
    bool useNormal = (fragNormalFlag.w > 0.5) && (nLen > 1e-4);
    if (useNormal) {
        N /= nLen;
    } else {
        vec2 toCamXY = camPos.xy - fragWorldPos.xy;
        float lenXY = length(toCamXY);
        N = (lenXY > 1e-4) ? vec3(toCamXY / lenXY, 0.0) : vec3(0.0, -1.0, 0.0);
    }

    bool isWall = useNormal && (abs(N.z) < 0.5);
    bool isFloor = useNormal && (N.z < -0.5);
    bool isCeiling = useNormal && (N.z > 0.5);

    float surfaceKind = !useNormal ? 0.0 : (isWall ? 1.0 : (isFloor ? 2.0 : 3.0));
    vec3 shadedN = N;
    vec3 albedoSrgb = texColor.rgb;
    float roughness = 0.90;
    float f0 = 0.02;

    if (isWall) {
        if (surfaceReliefEnabled) {
            shadedN = computeWallSobelNormal(fragTexCoord, N);
        }
        roughness = 0.68;
        f0 = 0.04;
    } else if (isFloor) {
        shadedN = computeFloorReliefNormal(fragWorldPos.xy, timeSec, floorMaterial, surfaceReliefEnabled);
        albedoSrgb = applyFloorAlbedoDetail(texColor.rgb, fragWorldPos.xy, floorMaterial);
        if (floorMaterial == 1) {
            roughness = 0.08;
            f0 = 0.04;
        } else if (floorMaterial == 2) {
            roughness = 0.92;
            f0 = 0.02;
        } else if (floorMaterial == 3) {
            roughness = 0.88;
            f0 = 0.02;
        } else {
            roughness = 0.32;
            f0 = 0.04;
        }
    } else if (isCeiling) {
        roughness = 0.85;
        f0 = 0.02;
    } else {
        roughness = 0.90;
        f0 = 0.02;
    }

    vec3 linearAlbedo = srgbToLinear(albedoSrgb);
    vec3 V = normalize(camPos - fragWorldPos);
    bool allowSpec = reflectionsEnabled && (isWall || (isFloor && !isGrassOrDirt));

    uint rng = seedRng(uvec2(gl_FragCoord.xy), uint(scene.floorColorFrame.w));
    int spp = max(1, int(scene.ptParams.z + 0.5));
    int maxBounces = max(1, int(scene.ptParams.y + 0.5));

    // Self-emission on emissive ceilings and fireball sprites inside dynamic lights
    vec3 primaryEmission = vec3(0.0);
    if (isCeiling) {
        primaryEmission += linearAlbedo * scene.ptParams.w;
    } else if (!useNormal && dynamicLighting) {
        int count = min(lightCount, 64);
        for (int i = 0; i < count; i++) {
            float d = length(scene.lights[i].posRadius.xyz - fragWorldPos);
            if (d < 0.35) {
                float boost = (1.0 - d / 0.35) * scene.lights[i].colorIntensity.w * 2.4;
                primaryEmission += srgbToLinear(scene.lights[i].colorIntensity.rgb) * boost;
            }
        }
    }

    vec3 accumRad = vec3(0.0);
    for (int s = 0; s < spp; s++) {
        vec3 sampleRad = primaryEmission;
        vec3 throughput = vec3(1.0);

        vec3 curPos = fragWorldPos;
        vec3 curGeomN = N;
        vec3 curShadedN = shadedN;
        vec3 curV = V;
        vec3 curAlbedo = linearAlbedo;
        float curRough = roughness;
        float curF0 = f0;
        bool curAllowSpec = allowSpec;

        for (int b = 0; b < maxBounces; b++) {
            // Direct NEE lighting at current vertex
            sampleRad += throughput * evaluateDirectLighting(
                    curPos, curGeomN, curShadedN, curV,
                    curAlbedo, curRough, curF0,
                    depthShading, dynamicLighting, lightCount,
                    curAllowSpec, rng);

            if (b == maxBounces - 1) {
                break;
            }

            // Decide glossy vs diffuse bounce using Schlick Fresnel probability
            float ndotv = max(dot(curShadedN, curV), 0.0);
            float specProb = 0.0;
            if (curAllowSpec) {
                vec3 F = fresnelSchlick(ndotv, vec3(curF0));
                float fMean = (F.r + F.g + F.b) * (1.0 / 3.0);
                specProb = clamp(fMean * mix(2.8, 0.35, curRough), 0.04, (curRough < 0.15) ? 0.85 : 0.45);
            }

            bool doSpec = (specProb > 0.0) && (rand01(rng) < specProb);
            vec3 nextDir;
            if (doSpec) {
                vec3 H = sampleGGXHalfVector(curShadedN, curRough, rand01(rng), rand01(rng));
                nextDir = reflect(-curV, H);
                if (dot(nextDir, curGeomN) <= 0.01) {
                    nextDir = sampleCosineHemisphere(curGeomN, rand01(rng), rand01(rng));
                    throughput *= curAlbedo;
                } else {
                    vec3 F = fresnelSchlick(max(dot(H, curV), 0.0), vec3(curF0));
                    throughput *= F * (1.0 / max(specProb, 0.05));
                }
            } else {
                nextDir = sampleCosineHemisphere(curShadedN, rand01(rng), rand01(rng));
                if (dot(nextDir, curGeomN) <= 0.0) {
                    nextDir = sampleCosineHemisphere(curGeomN, rand01(rng), rand01(rng));
                }
                float diffProb = max(1.0 - specProb, 0.05);
                throughput *= curAlbedo * (1.0 / diffProb);
            }

            // Russian roulette after bounce 0
            if (b >= 1) {
                float pSurvive = clamp(max(throughput.r, max(throughput.g, throughput.b)), 0.15, 0.92);
                if (rand01(rng) > pSurvive) {
                    break;
                }
                throughput *= (1.0 / pSurvive);
            }

            vec3 rayOrigin = curPos + curGeomN * 0.02;
            HitInfo hit = traceWorldRay(rayOrigin, nextDir, 24.0, dynamicLighting, lightCount, floorMaterial);
            if (!hit.hit) {
                // Subtle sky miss if outdoor
                if (scene.ceilingColor.w > 0.5) {
                    sampleRad += throughput * srgbToLinear(scene.ceilingColor.rgb) * max(scene.ptParams.w, 0.8);
                }
                break;
            }

            sampleRad += throughput * hit.emission;
            if (dot(hit.albedo, vec3(1.0)) <= 1e-4) {
                break;
            }

            curPos = hit.pos;
            curGeomN = hit.normal;
            curShadedN = hit.normal;
            curV = -nextDir;
            curAlbedo = hit.albedo;
            curRough = hit.roughness;
            curF0 = hit.f0;
            curAllowSpec = reflectionsEnabled && (hit.roughness < 0.75);
        }

        // Firefly clamping per sample
        float lum = luminance(sampleRad);
        const float MAX_SAMPLE_LUM = 12.0;
        if (lum > MAX_SAMPLE_LUM) {
            sampleRad *= (MAX_SAMPLE_LUM / lum);
        }
        accumRad += sampleRad;
    }

    vec3 avgRad = accumRad / float(spp);
    vec3 demodAlbedo = max(linearAlbedo, vec3(0.05));
    vec3 demodLighting = clamp(avgRad / demodAlbedo, vec3(0.0), vec3(24.0));

    outLighting = vec4(demodLighting, surfaceKind);
    outWorldPos = vec4(fragWorldPos, 1.0);
    outNormalRough = vec4(N, roughness);
    outAlbedo = vec4(linearAlbedo, 1.0);
}
