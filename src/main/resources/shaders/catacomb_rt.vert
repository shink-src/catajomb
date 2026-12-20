#version 460

layout(push_constant) uniform PushConstants {
    mat4 mvp;
} pc;

layout(location = 0) in vec3 inPos;
layout(location = 1) in vec2 inTexCoord;
layout(location = 2) in vec4 inNormalFlag;

layout(location = 0) out vec2 fragTexCoord;
layout(location = 1) out vec3 fragWorldPos;
layout(location = 2) out vec4 fragNormalFlag;

void main() {
    gl_Position = pc.mvp * vec4(inPos, 1.0);
    fragTexCoord = inTexCoord;
    fragWorldPos = inPos;
    fragNormalFlag = inNormalFlag;
}
