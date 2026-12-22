#version 460
#extension GL_EXT_ray_query : require

struct RtLight {
    vec4 posRadius;
    vec4 colorIntensity;
};

struct RtWallTriInfo {
    vec4 colorAndSeed;
    vec4 normalAndHeight;
};

layout(set = 0, binding = 0) uniform sampler2D accumLightingTex;
layout(set = 0, binding = 1) uniform sampler2D currWorldPosTex;
layout(set = 0, binding = 2) uniform sampler2D currNormalTex;
layout(set = 0, binding = 3) uniform sampler2D currAlbedoTex;

layout(set = 1, binding = 0) uniform accelerationStructureEXT topLevelAS;
layout(set = 1, binding = 1, std140) uniform RtSceneData {
    vec4 cameraPosFlags;
    vec4 sceneParams;
    vec4 rtFeatureParams;
    vec4 ceilingColor;
    vec4 fogParams;
    RtLight lights[64];
    vec4 floorColorFrame;
    vec4 ptParams;
} scene;
layout(set = 1, binding = 2, std430) readonly buffer RtWallMetaBuffer {
    RtWallTriInfo tris[];
} wallMeta;

layout(push_constant) uniform DisplayPush {
    mat4 currViewProj;
    vec4 params; // x = invW, y = fogSteps (10/16/24), z = exposure, w = isLinearHdr (1.0 PT, 0.0 RT)
} pc;

layout(location = 0) in vec2 fragUv;
layout(location = 0) out vec4 outColor;

float interleavedGradientNoise(vec2 screenPos) {
    return fract(52.9829189 * fract(dot(screenPos, vec2(0.06711056, 0.00583715))));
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

vec3 srgbToLinear(vec3 c) {
    return pow(max(c, vec3(0.0)), vec3(2.2));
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
        int fogSteps,
        bool isLinearHdr,
        out float outTransmittance) {
    vec3 rayVec = worldPos - camPos;
    float viewDist = length(rayVec);
    if (viewDist < 0.05) {
        outTransmittance = 1.0;
        return vec3(0.0);
    }
    vec3 viewDir = rayVec / viewDist;
    float marchDist = min(viewDist, 14.0);
    int steps = clamp(fogSteps, 8, 24);
    float dt = marchDist / float(steps);
    float jitter = interleavedGradientNoise(gl_FragCoord.xy);

    vec3 ambientMistColor;
    vec3 lanternColor;
    float lightScale;
    if (isLinearHdr) {
        ambientMistColor = isWater ? vec3(0.005, 0.010, 0.018) : vec3(0.007, 0.0055, 0.0045);
        lanternColor = vec3(0.018, 0.012, 0.007);
        lightScale = 0.90;
    } else {
        ambientMistColor = isWater ? vec3(0.04, 0.065, 0.09) : vec3(0.05, 0.042, 0.036);
        lanternColor = vec3(0.045, 0.036, 0.024);
        lightScale = 1.15;
    }

    float opticalDepth = 0.0;
    vec3 inScatter = vec3(0.0);
    int count = dynamicLighting ? min(lightCount, 64) : 0;
    float heightSpan = max(0.5, 2.0 - ceilingZ);
    const float g = 0.48;
    const float g2 = g * g;

    for (int s = 0; s < steps; s++) {
        float tSample = (float(s) + jitter) * dt;
        vec3 samplePos = camPos + viewDir * tSample;

        float heightFrac = clamp((samplePos.z - ceilingZ) / heightSpan, 0.0, 1.0);
        float nearFade = smoothstep(0.6, 2.8, tSample);
        float swirl = 0.80 + 0.20 * sin(samplePos.x * 1.4 + timeSec * 0.45) * cos(samplePos.y * 1.3 - timeSec * 0.35);
        float localDensity = baseFogDensity * nearFade * mix(0.70, 1.25, heightFrac) * swirl;

        float prevTransmittance = exp(-opticalDepth);
        opticalDepth += localDensity * dt;
        float transmittance = exp(-opticalDepth);
        float stepScatter = prevTransmittance - transmittance;

        vec3 sampleLight = ambientMistColor;
        float lanternFade = clamp(1.0 - (tSample / 5.5), 0.0, 1.0);
        sampleLight += lanternColor * (lanternFade * lanternFade);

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
            float cosTheta = dot(viewDir, L);
            float denom = max(0.05, 1.0 + g2 - 2.0 * g * cosTheta);
            float phase = (1.0 - g2) / (4.0 * 3.14159265 * pow(denom, 1.5));
            float phaseBoost = clamp(0.35 + phase * 0.90, 0.35, 1.65);

            float attenT = clamp(1.0 - (d / maxR), 0.0, 1.0);
            float atten = attenT * attenT * scene.lights[i].colorIntensity.w * lightScale * scatterStrength;
            vec3 lRgb = scene.lights[i].colorIntensity.rgb;
            if (isLinearHdr) {
                lRgb = srgbToLinear(lRgb);
            }
            sampleLight += lRgb * (atten * phaseBoost);
        }

        inScatter += sampleLight * stepScatter;
    }

    inScatter = inScatter / (1.0 + inScatter * (isLinearHdr ? 0.65 : 1.1));
    outTransmittance = exp(-opticalDepth);
    return inScatter;
}

vec3 acesToneMap(vec3 x) {
    const float a = 2.51;
    const float b = 0.03;
    const float c = 2.43;
    const float d = 0.59;
    const float e = 0.14;
    return clamp((x * (a * x + b)) / (x * (c * x + d) + e), 0.0, 1.0);
}

void main() {
    vec4 cPos = texture(currWorldPosTex, fragUv);
    if (cPos.w < 0.5) {
        gl_FragDepth = 1.0;
        outColor = vec4(0.0, 0.0, 0.0, 1.0);
        return;
    }

    // Write exact primary surface depth so additive 3D explosions depth-test accurately
    vec4 clip = pc.currViewProj * vec4(cPos.xyz, 1.0);
    gl_FragDepth = clamp(clip.z / max(clip.w, 1e-5), 0.0, 1.0);

    vec3 filteredL = texture(accumLightingTex, fragUv).rgb;
    vec4 cNorm = texture(currNormalTex, fragUv);
    vec4 cAlbedo = texture(currAlbedoTex, fragUv);

    // Remodulate: preserve crisp black outlines on matte walls/sprites, keep reflections bright on water/stone
    vec3 remodAlbedo = mix(cAlbedo.rgb, max(cAlbedo.rgb, vec3(0.05)), step(0.5, 1.0 - cNorm.w));
    vec3 color = filteredL * remodAlbedo;

    bool isLinearHdr = pc.params.w > 0.5;

    // Hardware-raytraced volumetric fog with Interleaved Gradient Noise
    if (scene.fogParams.x > 0.5) {
        bool isWater = scene.rtFeatureParams.z > 0.5;
        bool dynamicLighting = scene.sceneParams.y > 0.5;
        int lightCount = int(scene.sceneParams.x + 0.5);
        int fogSteps = int(pc.params.y + 0.5);
        float fogTransmittance = 1.0;
        vec3 fogInScatter = computeVolumetricFog(
                scene.cameraPosFlags.xyz,
                cPos.xyz,
                scene.sceneParams.w,
                isWater,
                dynamicLighting,
                lightCount,
                scene.rtFeatureParams.w,
                scene.fogParams.y,
                scene.fogParams.z,
                fogSteps,
                isLinearHdr,
                fogTransmittance);
        color = color * fogTransmittance + fogInScatter;
    }

    if (isLinearHdr) {
        vec3 mapped = acesToneMap(color * pc.params.z);
        vec3 srgb = pow(max(mapped, vec3(0.0)), vec3(1.0 / 2.2));
        outColor = vec4(srgb, 1.0);
    } else {
        outColor = vec4(clamp(color, 0.0, 1.0), 1.0);
    }
}
