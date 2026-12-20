package org.catajomb.engine;

import java.util.List;

/**
 * Dynamic point light source and vertex lighting helpers for 3D rendering.
 */
public record DynamicLight(
        float x,
        float y,
        float z,
        float red,
        float green,
        float blue,
        float radius,
        float intensity) {

    public static final float FLOOR_Z = 2.0f;
    public static final float PLAYER_Z = 1.5f;
    public static final float CEILING_Z = 1.0f;

    public static boolean isAnyLightNear(
            float cx, float cy, float cz, float margin, List<DynamicLight> lights) {
        if (lights == null || lights.isEmpty()) {
            return false;
        }
        for (DynamicLight light : lights) {
            float dx = cx - light.x;
            float dy = cy - light.y;
            float dz = cz - light.z;
            float range = light.radius + margin;
            if ((dx * dx + dy * dy + dz * dz) < (range * range)) {
                return true;
            }
        }
        return false;
    }

    public static void computeVertexLighting(
            float vx,
            float vy,
            float vz,
            float nx,
            float ny,
            float nz,
            boolean useNormal,
            float cameraX,
            float cameraY,
            boolean depthShading,
            List<DynamicLight> lights,
            float[] outRgb) {
        float base;
        if (depthShading) {
            float dx = cameraX - vx;
            float dy = cameraY - vy;
            float dz = -PLAYER_Z - vz;
            float dist = Math.max((float) Math.sqrt(dx * dx + dy * dy + dz * dz), 0.001f);
            base = 0.14f + 0.52f * ((-dz) / dist);
        } else {
            base = 0.72f;
        }

        float r = base;
        float g = base;
        float b = base;

        if (lights != null) {
            for (DynamicLight light : lights) {
                float ldx = light.x - vx;
                float ldy = light.y - vy;
                float ldz = light.z - vz;
                float distSq = ldx * ldx + ldy * ldy + ldz * ldz;
                float radius = light.radius;
                if (distSq >= radius * radius) {
                    continue;
                }
                float dist = (float) Math.sqrt(distSq);
                float facing = 1.0f;
                if (useNormal && dist > 1e-4f) {
                    float ndotl = (ldx * nx + ldy * ny + ldz * nz) / dist;
                    if (ndotl <= 0.0f) {
                        continue;
                    }
                    facing = 0.35f + 0.65f * ndotl;
                }
                float t = 1.0f - (dist / radius);
                float atten = t * t * light.intensity * facing;
                r += light.red * atten;
                g += light.green * atten;
                b += light.blue * atten;
            }
        }

        outRgb[0] = Math.min(1.0f, Math.max(0.0f, r));
        outRgb[1] = Math.min(1.0f, Math.max(0.0f, g));
        outRgb[2] = Math.min(1.0f, Math.max(0.0f, b));
    }
}
