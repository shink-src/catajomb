#version 460

layout(set = 0, binding = 0) uniform sampler2D currLightingTex;
layout(set = 0, binding = 1) uniform sampler2D currWorldPosTex;
layout(set = 0, binding = 2) uniform sampler2D currNormalTex;
layout(set = 0, binding = 3) uniform sampler2D prevAccumTex;
layout(set = 0, binding = 4) uniform sampler2D prevWorldPosTex;
layout(set = 0, binding = 5) uniform sampler2D prevNormalTex;

layout(push_constant) uniform TemporalPush {
    mat4 prevViewProj;
    vec4 params; // x = historyValid, y = invW, z = invH, w = maxAccumFrames
} pc;

layout(location = 0) in vec2 fragUv;

layout(location = 0) out vec4 outAccumLighting;
layout(location = 1) out vec4 outHistWorldPos;
layout(location = 2) out vec4 outHistNormal;

void main() {
    vec4 currL = texture(currLightingTex, fragUv);
    vec4 currP = texture(currWorldPosTex, fragUv);
    vec4 currN = texture(currNormalTex, fragUv);

    outHistWorldPos = currP;
    outHistNormal = currN;

    if (currP.w < 0.5) {
        outAccumLighting = vec4(0.0, 0.0, 0.0, 0.0);
        return;
    }

    float surfaceKind = currL.a;
    bool isSprite = (surfaceKind < 0.5);
    vec3 currRgb = currL.rgb;
    float maxFrames = max(1.0, pc.params.w);

    // 3x3 geometry-aware neighborhood mean & std-dev for firefly/ghosting clamp
    vec2 texel = vec2(pc.params.y, pc.params.z);
    vec3 m1 = vec3(0.0);
    vec3 m2 = vec3(0.0);
    float wSum = 0.0;
    for (int dy = -1; dy <= 1; dy++) {
        for (int dx = -1; dx <= 1; dx++) {
            vec2 suv = clamp(fragUv + vec2(float(dx), float(dy)) * texel, vec2(0.0), vec2(1.0));
            vec4 sP = texture(currWorldPosTex, suv);
            if (sP.w < 0.5) {
                continue;
            }
            vec3 sN = texture(currNormalTex, suv).xyz;
            float distSq = dot(sP.xyz - currP.xyz, sP.xyz - currP.xyz);
            if (distSq > 0.25 || dot(sN, currN.xyz) < 0.70) {
                continue;
            }
            vec3 sL = texture(currLightingTex, suv).rgb;
            m1 += sL;
            m2 += sL * sL;
            wSum += 1.0;
        }
    }
    vec3 mean = (wSum > 0.0) ? (m1 / wSum) : currRgb;
    vec3 variance = (wSum > 0.0) ? max(m2 / wSum - mean * mean, vec3(0.0)) : vec3(0.0);
    vec3 sigma = sqrt(variance);
    vec3 clampMin = max(vec3(0.0), mean - 1.75 * sigma);
    vec3 clampMax = mean + 1.75 * sigma;

    if (pc.params.x < 0.5) {
        outAccumLighting = vec4(currRgb, 1.0);
        return;
    }

    vec4 clip = pc.prevViewProj * vec4(currP.xyz, 1.0);
    if (clip.w <= 1e-4) {
        outAccumLighting = vec4(currRgb, 1.0);
        return;
    }
    vec2 prevUv = (clip.xy / clip.w) * 0.5 + 0.5;
    if (prevUv.x < 0.0 || prevUv.x > 1.0 || prevUv.y < 0.0 || prevUv.y > 1.0) {
        outAccumLighting = vec4(currRgb, 1.0);
        return;
    }

    // Nearest sampling on R32G32B32A32_SFLOAT prevWorldPos for Vulkan spec compliance
    vec4 prevP = texture(prevWorldPosTex, prevUv);
    vec4 prevN = texture(prevNormalTex, prevUv);
    float posThresh = isSprite ? 0.25 : 0.14;
    if (prevP.w < 0.5
            || distance(prevP.xyz, currP.xyz) > posThresh
            || dot(prevN.xyz, currN.xyz) < 0.85) {
        outAccumLighting = vec4(currRgb, 1.0);
        return;
    }

    vec4 prevAccum = texture(prevAccumTex, prevUv);
    float prevCount = max(1.0, prevAccum.a);
    vec3 histRgb = clamp(prevAccum.rgb, clampMin, clampMax);

    float newCount = min(prevCount + 1.0, maxFrames);
    float minAlpha = isSprite ? 0.35 : (1.0 / maxFrames);
    float alpha = max(1.0 / newCount, minAlpha);
    vec3 blended = mix(histRgb, currRgb, alpha);
    outAccumLighting = vec4(blended, newCount);
}
