#version 460
#extension GL_EXT_ray_query : require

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
    vec4 fogParams;       // x = volumetricFogEnabled, y = baseFogDensity, z = scatterStrength, w = floorMaterial (0=stone,1=water,2=grass,3=dirt)
    RtLight lights[64];
} scene;
layout(set = 1, binding = 2, std430) readonly buffer RtWallMetaBuffer {
    RtWallTriInfo tris[];
} wallMeta;

layout(location = 0) in vec2 fragTexCoord;
layout(location = 1) in vec3 fragWorldPos;
layout(location = 2) in vec4 fragNormalFlag;

layout(location = 0) out vec4 outColor;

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

float luminance(vec3 c) {
    return dot(c, vec3(0.299, 0.587, 0.114));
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

float computeAmbientOcclusion(vec3 pos, vec3 N) {
    vec3 up = (abs(N.z) < 0.9) ? vec3(0.0, 0.0, 1.0) : vec3(1.0, 0.0, 0.0);
    vec3 tangent = normalize(cross(up, N));
    vec3 bitangent = cross(N, tangent);

    float angleOffset = hash12(gl_FragCoord.xy) * 6.2831853;
    float occluded = 0.0;
    const int AO_SAMPLES = 6;
    const float AO_MAX_DIST = 0.95;
    vec3 origin = pos + N * 0.025;

    for (int i = 0; i < AO_SAMPLES; i++) {
        float phi = angleOffset + (float(i) * 6.2831853 / float(AO_SAMPLES));
        float r = 0.55 + 0.30 * fract(float(i) * 0.6180339);
        float z = sqrt(max(0.0, 1.0 - r * r));
        vec3 dir = normalize(tangent * (cos(phi) * r) + bitangent * (sin(phi) * r) + N * z);
        if (traceOccluded(origin, dir, 0.02, AO_MAX_DIST)) {
            occluded += 1.0;
        }
    }
    return 1.0 - (occluded / float(AO_SAMPLES));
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
    return normalize(geomN - T * (dhdu * 0.85) - B * (dhdv * 0.85));
}

vec3 computeFloorReliefNormal(vec2 wp, float timeSec, int floorMaterial, bool surfaceRelief) {
    if (floorMaterial == 1) {
        // Water: animated multi-wave ripples.
        float w1 = cos(wp.x * 7.2 + timeSec * 2.3 + wp.y * 2.1);
        float w2 = cos(wp.y * 8.4 - timeSec * 1.9 + wp.x * 1.7);
        float w3 = cos((wp.x - wp.y) * 11.5 + timeSec * 3.1);
        float dx = (w1 * 0.045 + w3 * 0.025);
        float dy = (w2 * 0.045 - w3 * 0.025);
        return normalize(vec3(dx, dy, -1.0));
    }
    if (floorMaterial == 2) {
        // Grass: organic multi-scale tuft & blade bump normals (no tile grid).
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
        // Dirt: organic uneven soil bump normals (no tile grid).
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
        // Stone: subtle flagstone grout + micro-stone relief.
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

vec3 applyFloorAlbedoDetail(vec3 baseRgb, vec2 wp, float timeSec, int floorMaterial) {
    if (floorMaterial == 2) {
        // Organic grass: mossy/earthy patches, tuft clumps, and fine grass blades.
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
        // Subtle darker root/tuft contrast and bright grass blade tips.
        col *= mix(0.68, 1.28, smoothstep(0.15, 0.88, blades * 0.65 + fineTips * 0.35));
        // Occasional small dark earth patches showing through sparse grass.
        float dirtMask = smoothstep(0.18, 0.04, macro) * smoothstep(0.55, 0.25, medium) * 0.55;
        col = mix(col, soil, dirtMask);
        return clamp(col, 0.0, 1.0);
    }
    if (floorMaterial == 3) {
        // Earthy soil & pebbles without tile seams.
        float n1 = valueNoise2D(wp * 2.2);
        float n2 = valueNoise2D(wp * 14.0 + vec2(5.2, -3.4));
        return clamp(baseRgb * mix(0.72, 1.22, n1 * 0.6 + n2 * 0.4), 0.0, 1.0);
    }
    return baseRgb;
}

vec3 shadeReflectedPoint(vec3 hitPos, vec3 hitN, vec3 baseColor, vec3 camPos, bool depthShading, bool dynamicLighting, int lightCount) {
    float base = 0.72;
    if (depthShading) {
        vec3 delta = vec3(camPos.x - hitPos.x, camPos.y - hitPos.y, -camPos.z - hitPos.z);
        float dist = max(length(delta), 0.001);
        base = 0.14 + 0.52 * ((-delta.z) / dist);
    }
    vec3 lightSum = vec3(base);
    if (dynamicLighting) {
        int count = min(lightCount, 64);
        for (int i = 0; i < count; i++) {
            vec3 lPos = scene.lights[i].posRadius.xyz;
            float radius = scene.lights[i].posRadius.w;
            vec3 toLight = lPos - hitPos;
            float distSq = dot(toLight, toLight);
            if (distSq >= radius * radius) {
                continue;
            }
            float dist = sqrt(distSq);
            vec3 L = (dist > 1e-4) ? (toLight / dist) : vec3(0.0, 0.0, -1.0);
            float ndotl = dot(L, hitN);
            if (ndotl <= 0.0) {
                continue;
            }
            float t = 1.0 - (dist / radius);
            float atten = t * t * scene.lights[i].colorIntensity.w * (0.35 + 0.65 * ndotl);
            lightSum += scene.lights[i].colorIntensity.rgb * atten;
        }
    }
    return baseColor * clamp(lightSum, 0.0, 1.0);
}

vec3 traceFloorReflection(vec3 pos, vec3 V, vec3 shadedN, vec3 camPos, bool depthShading, bool dynamicLighting, int lightCount, bool isWater) {
    vec3 R = reflect(-V, shadedN);
    R.z = min(R.z, -0.02);
    R = normalize(R);

    vec3 origin = pos + vec3(0.0, 0.0, -0.02);
    float maxReflT = 24.0;
    vec3 reflColor = vec3(0.0);
    bool hitAny = false;

    rayQueryEXT rq;
    rayQueryInitializeEXT(
            rq,
            topLevelAS,
            gl_RayFlagsOpaqueEXT,
            0xFF,
            origin,
            0.02,
            R,
            maxReflT);
    while (rayQueryProceedEXT(rq)) {
    }
    if (rayQueryGetIntersectionTypeEXT(rq, true) != gl_RayQueryCommittedIntersectionNoneEXT) {
        float tHit = rayQueryGetIntersectionTEXT(rq, true);
        int primId = rayQueryGetIntersectionPrimitiveIndexEXT(rq, true);
        maxReflT = tHit;
        vec3 hitPos = origin + R * tHit;
        RtWallTriInfo info = wallMeta.tris[primId];
        vec3 wallN = info.normalAndHeight.xyz;
        if (dot(wallN, -R) < 0.0) {
            wallN = -wallN;
        }
        // Subtle repeated 1-unit brick/stone modulation matching wall texture repetition.
        float horiz = (abs(wallN.x) > abs(wallN.y)) ? hitPos.y : hitPos.x;
        float courseY = fract(hitPos.z);
        float stagger = (floor(courseY * 4.0) * 0.5);
        float mortarH = smoothstep(0.0, 0.07, fract(courseY * 4.0)) * smoothstep(1.0, 0.93, fract(courseY * 4.0));
        float mortarV = smoothstep(0.0, 0.06, fract(horiz * 2.0 + stagger)) * smoothstep(1.0, 0.94, fract(horiz * 2.0 + stagger));
        float pattern = mix(0.68, 1.08, mortarH * mortarV);
        vec3 wallRgb = info.colorAndSeed.rgb * pattern;
        reflColor = shadeReflectedPoint(hitPos, wallN, wallRgb, camPos, depthShading, dynamicLighting, lightCount);
        hitAny = true;
    }

    // Analytic ceiling reflection if closer than wall hit.
    bool onlyFloor = scene.ceilingColor.w > 0.5;
    float ceilingZ = scene.rtFeatureParams.w;
    if (!onlyFloor && R.z < -1e-4) {
        float tCeil = (ceilingZ - origin.z) / R.z;
        if (tCeil > 0.02 && tCeil < maxReflT) {
            vec3 ceilPos = origin + R * tCeil;
            reflColor = shadeReflectedPoint(ceilPos, vec3(0.0, 0.0, 1.0), scene.ceilingColor.rgb, camPos, depthShading, dynamicLighting, lightCount);
            maxReflT = tCeil;
            hitAny = true;
        }
    }

    // Reflected dynamic light orbs (fireballs, X-weapon, exploding walls) occluded by walls.
    if (dynamicLighting) {
        int count = min(lightCount, 64);
        for (int i = 0; i < count; i++) {
            vec3 lPos = scene.lights[i].posRadius.xyz;
            vec3 toL = lPos - origin;
            float proj = dot(toL, R);
            if (proj > 0.05 && proj < maxReflT) {
                vec3 closest = origin + R * proj;
                float perpDist = length(lPos - closest);
                float orbRadius = 0.28 + 0.06 * scene.lights[i].posRadius.w;
                if (perpDist < orbRadius) {
                    float glow = pow(1.0 - (perpDist / orbRadius), 2.2) * scene.lights[i].colorIntensity.w * 0.95;
                    reflColor += scene.lights[i].colorIntensity.rgb * glow;
                    hitAny = true;
                }
            }
        }
    }

    if (!hitAny) {
        return vec3(0.0);
    }
    float distFade = clamp(1.0 - (maxReflT / 24.0), 0.12, 1.0);
    return reflColor * (isWater ? distFade : distFade * 0.85);
}

vec3 computeVolumetricFog(
        vec3 camPos,
        vec3 worldPos,
        float timeSec,
        bool isWater,
        bool dynamicLighting,
        int lightCount,
        float ceilingZ,
        float baseFogDensity,
        float scatterStrength,
        out float outTransmittance) {
    vec3 rayVec = worldPos - camPos;
    float viewDist = length(rayVec);
    if (viewDist < 0.05) {
        outTransmittance = 1.0;
        return vec3(0.0);
    }
    vec3 viewDir = rayVec / viewDist;
    float marchDist = min(viewDist, 14.0);
    const int STEPS = 10;
    float dt = marchDist / float(STEPS);
    float jitter = hash12(gl_FragCoord.xy);

    vec3 ambientMistColor = isWater ? vec3(0.04, 0.065, 0.09) : vec3(0.05, 0.042, 0.036);
    float opticalDepth = 0.0;
    vec3 inScatter = vec3(0.0);
    int count = dynamicLighting ? min(lightCount, 64) : 0;
    float heightSpan = max(0.5, 2.0 - ceilingZ);
    const float g = 0.48;
    const float g2 = g * g;

    for (int s = 0; s < STEPS; s++) {
        float tSample = (float(s) + jitter) * dt;
        vec3 samplePos = camPos + viewDir * tSample;

        // Height-stratified mist denser near floor (z=2.0) with a clear near-camera zone.
        float heightFrac = clamp((samplePos.z - ceilingZ) / heightSpan, 0.0, 1.0);
        float nearFade = smoothstep(0.6, 2.8, tSample);
        float swirl = 0.80 + 0.20 * sin(samplePos.x * 1.4 + timeSec * 0.45) * cos(samplePos.y * 1.3 - timeSec * 0.35);
        float localDensity = baseFogDensity * nearFade * mix(0.70, 1.25, heightFrac) * swirl;

        float prevTransmittance = exp(-opticalDepth);
        opticalDepth += localDensity * dt;
        float transmittance = exp(-opticalDepth);
        float stepScatter = prevTransmittance - transmittance;

        vec3 sampleLight = ambientMistColor;

        // Soft near-camera lantern glow in corridor haze.
        float lanternFade = clamp(1.0 - (tSample / 5.5), 0.0, 1.0);
        sampleLight += vec3(0.045, 0.036, 0.024) * (lanternFade * lanternFade);

        // Hardware-raytraced dynamic light halos & wall-occluded godrays.
        for (int i = 0; i < count; i++) {
            vec3 lPos = scene.lights[i].posRadius.xyz;
            float radius = scene.lights[i].posRadius.w;
            float maxR = radius * 1.15;
            vec3 toLight = lPos - samplePos;
            float dSq = dot(toLight, toLight);
            if (dSq >= maxR * maxR) {
                continue;
            }
            float d = sqrt(dSq);
            vec3 L = (d > 1e-4) ? (toLight / d) : vec3(0.0, 0.0, -1.0);
            if (traceOccluded(samplePos, L, 0.02, max(0.02, d - 0.08))) {
                continue;
            }
            // Henyey-Greenstein forward-scattering phase (brighter looking toward the light).
            float cosTheta = dot(viewDir, L);
            float denom = max(0.05, 1.0 + g2 - 2.0 * g * cosTheta);
            float phase = (1.0 - g2) / (4.0 * 3.14159265 * pow(denom, 1.5));
            float phaseBoost = clamp(0.35 + phase * 0.90, 0.35, 1.65);

            float attenT = clamp(1.0 - (d / maxR), 0.0, 1.0);
            float atten = attenT * attenT * scene.lights[i].colorIntensity.w * 1.15 * scatterStrength;
            sampleLight += scene.lights[i].colorIntensity.rgb * (atten * phaseBoost);
        }

        inScatter += sampleLight * stepScatter;
    }

    inScatter = inScatter / (1.0 + inScatter * 1.1);
    outTransmittance = exp(-opticalDepth);
    return inScatter;
}

void main() {
    vec4 texColor = texture(texSampler, fragTexCoord);
    if (texColor.a < 0.01) {
        discard;
    }

    vec3 camPos = scene.cameraPosFlags.xyz;
    bool depthShading = scene.cameraPosFlags.w > 0.5;
    int lightCount = int(scene.sceneParams.x + 0.5);
    bool dynamicLighting = scene.sceneParams.y > 0.5;
    float timeSec = scene.sceneParams.w;
    bool reflectionsEnabled = scene.rtFeatureParams.x > 0.5;
    bool surfaceReliefEnabled = scene.rtFeatureParams.y > 0.5;
    bool isWaterLevel = scene.rtFeatureParams.z > 0.5;
    int floorMaterial = int(scene.fogParams.w + 0.5);
    bool isGrassOrDirt = (floorMaterial == 2 || floorMaterial == 3);
    bool isReflectiveFloor = (floorMaterial == 0 || floorMaterial == 1);

    vec3 N = fragNormalFlag.xyz;
    float nLen = length(N);
    bool useNormal = (fragNormalFlag.w > 0.5) && (nLen > 1e-4);
    if (useNormal) {
        N /= nLen;
    }

    bool isWall = useNormal && (abs(N.z) < 0.5);
    bool isFloor = useNormal && (N.z < -0.5);
    vec3 shadedN = N;
    vec3 surfaceAlbedo = texColor.rgb;
    if (isWall && surfaceReliefEnabled) {
        shadedN = computeWallSobelNormal(fragTexCoord, N);
    } else if (isFloor) {
        shadedN = computeFloorReliefNormal(fragWorldPos.xy, timeSec, floorMaterial, surfaceReliefEnabled);
        surfaceAlbedo = applyFloorAlbedoDetail(texColor.rgb, fragWorldPos.xy, timeSec, floorMaterial);
    }

    vec3 V = normalize(camPos - fragWorldPos);

    float base;
    if (depthShading) {
        vec3 delta = vec3(camPos.x - fragWorldPos.x, camPos.y - fragWorldPos.y, -camPos.z - fragWorldPos.z);
        float dist = max(length(delta), 0.001);
        base = 0.14 + 0.52 * ((-delta.z) / dist);
    } else {
        base = 0.72;
    }

    vec3 totalLight = vec3(base);
    vec3 totalSpec = vec3(0.0);

    // Hardware-raytraced hemisphere Ambient Occlusion for grounded corners and floors.
    if (useNormal) {
        float ao = computeAmbientOcclusion(fragWorldPos, N);
        totalLight *= mix(0.42, 1.0, ao);
    }

    // Subtle warm player lantern with hardware raytraced shadows in corridors.
    if (depthShading) {
        vec3 toLantern = camPos - fragWorldPos;
        float dist = length(toLantern);
        const float lanternRadius = 4.8;
        if (dist < lanternRadius) {
            vec3 L = (dist > 1e-4) ? (toLantern / dist) : vec3(0.0, 0.0, -1.0);
            float facing = 1.0;
            bool skip = false;
            if (useNormal && dist > 1e-4) {
                float geomDot = dot(L, N);
                if (geomDot <= 0.0) {
                    skip = true;
                } else {
                    float ndotl = max(0.0, dot(L, shadedN));
                    facing = 0.35 + 0.65 * ndotl;
                }
            }
            if (!skip) {
                vec3 origin = fragWorldPos + (useNormal ? N : L) * 0.025;
                float visibility = traceOccluded(origin, L, 0.01, max(0.02, dist - 0.06)) ? 0.06 : 1.0;
                float t = 1.0 - (dist / lanternRadius);
                float atten = t * t * 0.28 * facing * visibility;
                totalLight += vec3(1.0, 0.90, 0.72) * atten;
                if (surfaceReliefEnabled && (isWall || (isFloor && !isGrassOrDirt)) && visibility > 0.5) {
                    vec3 H = normalize(L + V);
                    float specPow = isFloor && isWaterLevel ? 48.0 : 28.0;
                    float specScale = isFloor && isWaterLevel ? 0.42 : 0.22;
                    totalSpec += vec3(1.0, 0.90, 0.72) * pow(max(dot(shadedN, H), 0.0), specPow) * (t * t * specScale);
                }
            }
        }
    }

    // Dynamic lights (player shots, X-weapon, exploding walls) with hardware shadow rays and relief specular.
    if (dynamicLighting) {
        int count = min(lightCount, 64);
        for (int i = 0; i < count; i++) {
            vec3 lPos = scene.lights[i].posRadius.xyz;
            float radius = scene.lights[i].posRadius.w;
            vec3 lColor = scene.lights[i].colorIntensity.rgb;
            float intensity = scene.lights[i].colorIntensity.w;

            vec3 toLight = lPos - fragWorldPos;
            float distSq = dot(toLight, toLight);
            if (distSq >= radius * radius) {
                continue;
            }
            float dist = sqrt(distSq);
            vec3 L = (dist > 1e-4) ? (toLight / dist) : vec3(0.0, 0.0, -1.0);
            float facing = 1.0;
            if (useNormal && dist > 1e-4) {
                float geomDot = dot(L, N);
                if (geomDot <= 0.0) {
                    continue;
                }
                float ndotl = max(0.0, dot(L, shadedN));
                facing = 0.35 + 0.65 * ndotl;
            }
            vec3 origin = fragWorldPos + (useNormal ? N : L) * 0.025;
            float visibility = traceOccluded(origin, L, 0.01, max(0.02, dist - 0.06)) ? 0.06 : 1.0;
            float t = 1.0 - (dist / radius);
            float atten = t * t * intensity * facing * visibility;
            totalLight += lColor * atten;

            if (surfaceReliefEnabled && (isWall || (isFloor && !isGrassOrDirt)) && visibility > 0.5) {
                vec3 H = normalize(L + V);
                float specPow = isFloor && isWaterLevel ? 48.0 : 28.0;
                float specScale = isFloor && isWaterLevel ? 0.62 : 0.38;
                totalSpec += lColor * pow(max(dot(shadedN, H), 0.0), specPow) * (t * t * intensity * specScale);
            }
        }
    }

    vec3 litColor = surfaceAlbedo * clamp(totalLight, 0.0, 1.0) + totalSpec;

    // Hardware-raytraced floor reflections (only water & damp stone — grass/dirt stay matte).
    if (isFloor && reflectionsEnabled && isReflectiveFloor) {
        vec3 refl = traceFloorReflection(fragWorldPos, V, shadedN, camPos, depthShading, dynamicLighting, lightCount, isWaterLevel);
        float ndotv = max(0.0, dot(shadedN, V));
        float fresnel = pow(1.0 - ndotv, 3.0);
        float reflWeight = (floorMaterial == 1) ? mix(0.42, 0.85, fresnel) : mix(0.10, 0.30, fresnel);
        litColor = mix(litColor, refl, reflWeight);
    }

    // Hardware-raytraced volumetric fog & dynamic light scattering halos.
    if (scene.fogParams.x > 0.5) {
        float fogTransmittance = 1.0;
        vec3 fogInScatter = computeVolumetricFog(
                camPos, fragWorldPos, timeSec, isWaterLevel, dynamicLighting, lightCount,
                scene.rtFeatureParams.w, scene.fogParams.y, scene.fogParams.z, fogTransmittance);
        litColor = litColor * fogTransmittance + fogInScatter;
    }

    outColor = vec4(clamp(litColor, 0.0, 1.0), texColor.a);
}
