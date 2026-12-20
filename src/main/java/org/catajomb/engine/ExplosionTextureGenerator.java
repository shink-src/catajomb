package org.catajomb.engine;

/**
 * Pure-Java procedural RGBA texture generators for additive explosion glow,
 * shockwave rings, sparks, and optical lens-flare bokeh ghosts.
 */
public final class ExplosionTextureGenerator {
    public static final int DEFAULT_TEXTURE_SIZE = 64;

    private ExplosionTextureGenerator() {
    }

    public static byte[] createGlowStarburstTexture(int size) {
        byte[] rgba = new byte[size * size * 4];
        for (int y = 0; y < size; y++) {
            float ny = ((y + 0.5f) / size) * 2.0f - 1.0f;
            for (int x = 0; x < size; x++) {
                float nx = ((x + 0.5f) / size) * 2.0f - 1.0f;
                float r = (float) Math.sqrt(nx * nx + ny * ny);
                float alpha = 0.0f;
                float brightness = 1.0f;
                if (r < 1.0f) {
                    float core = (float) Math.exp(-r * r * 14.0f);
                    float halo = (float) Math.pow(1.0f - r, 2.2) * 0.72f;
                    float theta = (float) Math.atan2(ny, nx);
                    float rays = (float) Math.pow(Math.abs(Math.cos(theta * 4.0f)), 10.0);
                    float spike = rays * (float) Math.pow(1.0f - r, 1.8) * 0.65f;
                    float edgeFade = smoothstep(1.0f, 0.78f, r);
                    alpha = Math.min(1.0f, (core + halo + spike) * edgeFade);
                    brightness = Math.min(1.0f, 0.75f + 0.25f * core);
                }
                writePixel(rgba, (y * size + x) * 4, brightness, brightness, brightness, alpha);
            }
        }
        return rgba;
    }

    public static byte[] createShockwaveRingTexture(int size) {
        byte[] rgba = new byte[size * size * 4];
        for (int y = 0; y < size; y++) {
            float ny = ((y + 0.5f) / size) * 2.0f - 1.0f;
            for (int x = 0; x < size; x++) {
                float nx = ((x + 0.5f) / size) * 2.0f - 1.0f;
                float r = (float) Math.sqrt(nx * nx + ny * ny);
                float alpha = 0.0f;
                if (r < 1.0f) {
                    float dist = r - 0.72f;
                    float ring = (float) Math.exp(-(dist * dist) / (2.0f * 0.085f * 0.085f));
                    float innerGlow = (r < 0.72f) ? (float) Math.pow(r / 0.72f, 3.0) * 0.25f : 0.0f;
                    float edgeFade = smoothstep(1.0f, 0.88f, r);
                    alpha = Math.min(1.0f, (ring + innerGlow) * edgeFade);
                }
                writePixel(rgba, (y * size + x) * 4, 1.0f, 1.0f, 1.0f, alpha);
            }
        }
        return rgba;
    }

    public static byte[] createLensFlareGhostTexture(int size) {
        byte[] rgba = new byte[size * size * 4];
        for (int y = 0; y < size; y++) {
            float ny = ((y + 0.5f) / size) * 2.0f - 1.0f;
            for (int x = 0; x < size; x++) {
                float nx = ((x + 0.5f) / size) * 2.0f - 1.0f;
                float r = (float) Math.sqrt(nx * nx + ny * ny);
                float alpha = 0.0f;
                if (r < 1.0f) {
                    float disc = smoothstep(0.96f, 0.70f, r) * 0.34f;
                    float rimDist = r - 0.80f;
                    float rim = (float) Math.exp(-(rimDist * rimDist) / (2.0f * 0.075f * 0.075f)) * 0.75f;
                    float edgeFade = smoothstep(1.0f, 0.90f, r);
                    alpha = Math.min(1.0f, (disc + rim) * edgeFade);
                }
                writePixel(rgba, (y * size + x) * 4, 1.0f, 1.0f, 1.0f, alpha);
            }
        }
        return rgba;
    }

    private static float smoothstep(float edge0, float edge1, float x) {
        float t = Math.max(0.0f, Math.min(1.0f, (x - edge0) / (edge1 - edge0)));
        return t * t * (3.0f - 2.0f * t);
    }

    private static void writePixel(byte[] rgba, int offset, float r, float g, float b, float a) {
        rgba[offset] = (byte) Math.round(Math.max(0.0f, Math.min(1.0f, r)) * 255.0f);
        rgba[offset + 1] = (byte) Math.round(Math.max(0.0f, Math.min(1.0f, g)) * 255.0f);
        rgba[offset + 2] = (byte) Math.round(Math.max(0.0f, Math.min(1.0f, b)) * 255.0f);
        rgba[offset + 3] = (byte) Math.round(Math.max(0.0f, Math.min(1.0f, a)) * 255.0f);
    }
}
