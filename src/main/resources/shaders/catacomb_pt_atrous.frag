#version 460

layout(set = 0, binding = 0) uniform sampler2D inputLightingTex;
layout(set = 0, binding = 1) uniform sampler2D currWorldPosTex;
layout(set = 0, binding = 2) uniform sampler2D currNormalTex;

layout(push_constant) uniform AtrousPush {
    vec4 params; // x = invW, y = invH, z = stepSize (1, 2, or 4), w = strength (1.0 Standard, 1.4 High)
} pc;

layout(location = 0) in vec2 fragUv;
layout(location = 0) out vec4 outFilteredLighting;

float luminance(vec3 c) {
    return dot(c, vec3(0.2126, 0.7152, 0.0722));
}

void main() {
    vec4 cPos = texture(currWorldPosTex, fragUv);
    if (cPos.w < 0.5) {
        outFilteredLighting = vec4(0.0);
        return;
    }

    vec4 cSample = texture(inputLightingTex, fragUv);
    vec3 cL = cSample.rgb;
    float cCount = max(1.0, cSample.a);
    float cLum = luminance(cL);
    vec3 cN = texture(currNormalTex, fragUv).xyz;

    float stepSize = max(1.0, pc.params.z);
    float strength = max(0.1, pc.params.w);
    vec2 stepTexel = vec2(pc.params.x, pc.params.y) * stepSize;

    // Position edge-stopping loosens slightly with wider stepSize while keeping silhouettes tight.
    float posScale = 48.0 / max(1.0, stepSize * 0.65);
    // Sample-count-adaptive luminance sigma shrinks as temporal history converges.
    float lumSigma = max(0.08, mix(0.85, 0.26, clamp((cCount - 1.0) / 15.0, 0.0, 1.0)) * strength * (1.0 / sqrt(stepSize)));
    float invTwoLumVar = 1.0 / (2.0 * lumSigma * lumSigma);

    const float kernel[5] = float[5](0.0625, 0.25, 0.375, 0.25, 0.0625);
    vec3 sumL = vec3(0.0);
    float sumW = 0.0;

    for (int dy = -2; dy <= 2; dy++) {
        for (int dx = -2; dx <= 2; dx++) {
            vec2 suv = clamp(fragUv + vec2(float(dx), float(dy)) * stepTexel, vec2(0.0), vec2(1.0));
            vec4 sPos = texture(currWorldPosTex, suv);
            if (sPos.w < 0.5) {
                continue;
            }
            vec3 sN = texture(currNormalTex, suv).xyz;
            vec3 sL = texture(inputLightingTex, suv).rgb;

            vec3 dPos = sPos.xyz - cPos.xyz;
            float wPos = exp(-dot(dPos, dPos) * posScale);
            float wNorm = pow(max(0.0, dot(cN, sN)), 32.0);
            float dLum = luminance(sL) - cLum;
            float wLum = exp(-(dLum * dLum) * invTwoLumVar);
            float wSpatial = kernel[dx + 2] * kernel[dy + 2];

            float w = wSpatial * wPos * wNorm * wLum;
            sumL += sL * w;
            sumW += w;
        }
    }

    vec3 filtered = (sumW > 1e-5) ? (sumL / sumW) : cL;
    outFilteredLighting = vec4(filtered, cSample.a);
}
