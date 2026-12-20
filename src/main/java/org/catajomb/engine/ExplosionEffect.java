package org.catajomb.engine;

import java.util.ArrayList;
import java.util.List;

/**
 * Dramatic additive explosion visual effect and optical lens-flare generator
 * emitted when player weapon projectiles strike a wall or actor under dynamic lighting.
 */
public record ExplosionEffect(
        float x,
        float y,
        float z,
        float progress,
        float intensity,
        int seed,
        boolean lineOfSight) {

    public record LensFlareElement(
            float ndcX,
            float ndcYGl,
            float halfWidthNdc,
            float halfHeightNdc,
            float r,
            float g,
            float b,
            float alpha,
            boolean streak) {
    }

    public static List<LensFlareElement> computeLensFlareElements(
            ExplosionEffect effect,
            float camX,
            float camY,
            float camAngleDeg,
            double fovYDeg,
            double aspect) {
        if (effect == null || !effect.lineOfSight() || effect.progress() >= 1.0f || aspect <= 1e-4) {
            return List.of();
        }

        // Exact CatacombGL camera transform:
        // view = R_x(90) * R_z(-angle) * T(-camX, -camY, -PLAYER_Z)
        float tx = effect.x() - camX;
        float ty = effect.y() - camY;
        float tz = effect.z() - DynamicLight.PLAYER_Z;

        double rad = Math.toRadians(-camAngleDeg);
        float c = (float) Math.cos(rad);
        float s = (float) Math.sin(rad);
        float rx = c * tx - s * ty;
        float ry = s * tx + c * ty;
        float rz = tz;

        // R_x(90): (x, y, z) -> (x, -z, y)
        float eyeX = rx;
        float eyeY = -rz;
        float eyeZ = ry;

        if (eyeZ >= -0.2f) {
            return List.of();
        }

        double f = 1.0 / Math.tan(Math.toRadians(fovYDeg) * 0.5);
        float invDist = 1.0f / (-eyeZ);
        float ndcX = (float) ((eyeX * (f / aspect)) * invDist);
        float ndcYGl = (float) ((eyeY * f) * invDist);

        float maxCoord = Math.max(Math.abs(ndcX), Math.abs(ndcYGl));
        if (maxCoord > 1.35f) {
            return List.of();
        }

        float p = Math.min(1.0f, Math.max(0.0f, effect.progress()));
        float flash = (float) Math.pow(1.0 - p, 1.35) * effect.intensity();
        float dist = (float) Math.sqrt(tx * tx + ty * ty + tz * tz);
        float distFactor = clamp(1.25f / (0.55f + dist * 0.22f), 0.30f, 1.0f);
        float edgeFade = clamp(1.35f - maxCoord, 0.0f, 1.0f);
        float strength = flash * distFactor * edgeFade;
        if (strength <= 0.005f) {
            return List.of();
        }

        float invAspect = (float) (1.0 / aspect);
        List<LensFlareElement> elements = new ArrayList<>(5);

        // 1. Wide horizontal anamorphic streak at impact position
        float streakHalfW = 0.48f + 0.22f * (1.0f - p);
        elements.add(new LensFlareElement(
                ndcX, ndcYGl, streakHalfW, 0.045f,
                1.0f, 0.88f, 0.60f, Math.min(1.0f, 0.65f * strength), true));

        // 2. Warm amber bokeh ring
        elements.add(new LensFlareElement(
                ndcX * 0.55f, ndcYGl * 0.55f, 0.13f * invAspect, 0.13f,
                1.0f, 0.68f, 0.26f, Math.min(1.0f, 0.34f * strength), false));

        // 3. Cyan chromatic ghost near center
        elements.add(new LensFlareElement(
                ndcX * 0.18f, ndcYGl * 0.18f, 0.08f * invAspect, 0.08f,
                0.35f, 0.88f, 1.0f, Math.min(1.0f, 0.28f * strength), false));

        // 4. Golden-orange counter-ghost
        elements.add(new LensFlareElement(
                ndcX * -0.36f, ndcYGl * -0.36f, 0.17f * invAspect, 0.17f,
                1.0f, 0.72f, 0.28f, Math.min(1.0f, 0.32f * strength), false));

        // 5. Violet outer chromatic bokeh
        elements.add(new LensFlareElement(
                ndcX * -0.78f, ndcYGl * -0.78f, 0.10f * invAspect, 0.10f,
                0.76f, 0.40f, 1.0f, Math.min(1.0f, 0.26f * strength), false));

        return elements;
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }
}
