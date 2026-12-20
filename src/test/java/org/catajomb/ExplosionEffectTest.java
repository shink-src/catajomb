package org.catajomb;

import java.util.List;
import org.catajomb.engine.DynamicLight;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.ExplosionEffect;
import org.catajomb.engine.ExplosionTextureGenerator;
import org.catajomb.engine.Level;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ExplosionEffectTest {
    private static int alphaAt(byte[] rgba, int size, int x, int y) {
        return rgba[(y * size + x) * 4 + 3] & 0xFF;
    }

    @Test
    void proceduralTexturesHaveTransparentCornersAndVisibleContent() {
        int size = ExplosionTextureGenerator.DEFAULT_TEXTURE_SIZE;
        byte[] glow = ExplosionTextureGenerator.createGlowStarburstTexture(size);
        byte[] ring = ExplosionTextureGenerator.createShockwaveRingTexture(size);
        byte[] ghost = ExplosionTextureGenerator.createLensFlareGhostTexture(size);

        assertEquals(size * size * 4, glow.length);
        assertEquals(size * size * 4, ring.length);
        assertEquals(size * size * 4, ghost.length);

        assertEquals(0, alphaAt(glow, size, 0, 0));
        assertEquals(0, alphaAt(ring, size, 0, 0));
        assertEquals(0, alphaAt(ghost, size, 0, 0));

        assertTrue(alphaAt(glow, size, size / 2, size / 2) > 200);
        // Shockwave ring peaks around r=0.72 -> pixel ~(size * 0.86)
        int ringSampleX = Math.round(size * 0.86f);
        assertTrue(alphaAt(ring, size, ringSampleX, size / 2) > 150);
        assertTrue(alphaAt(ghost, size, size / 2, size / 2) > 40);
    }

    @Test
    void lensFlaresSpanOpticalAxisWhenVisibleAndFadeOverTime() {
        // Camera at (5.0, 5.0) looking north (angle = 0 -> -Y); explosion slightly off-center at (5.3, 2.0)
        ExplosionEffect early = new ExplosionEffect(5.3f, 2.0f, DynamicLight.PLAYER_Z, 0.05f, 1.0f, 7, true);
        List<ExplosionEffect.LensFlareElement> earlyFlares =
                ExplosionEffect.computeLensFlareElements(early, 5.0f, 5.0f, 0.0f, 25.0, 16.0 / 9.0);
        assertEquals(5, earlyFlares.size());
        assertTrue(earlyFlares.get(0).streak());
        assertTrue(earlyFlares.get(0).ndcX() > 0.0f);
        assertTrue(earlyFlares.get(4).ndcX() < 0.0f);
        assertTrue(earlyFlares.get(0).alpha() > 0.0f);

        ExplosionEffect late = new ExplosionEffect(5.3f, 2.0f, DynamicLight.PLAYER_Z, 0.80f, 1.0f, 7, true);
        List<ExplosionEffect.LensFlareElement> lateFlares =
                ExplosionEffect.computeLensFlareElements(late, 5.0f, 5.0f, 0.0f, 25.0, 16.0 / 9.0);
        assertEquals(5, lateFlares.size());
        assertTrue(lateFlares.get(0).alpha() < earlyFlares.get(0).alpha());

        // No line of sight -> no lens flares
        ExplosionEffect occluded = new ExplosionEffect(5.3f, 2.0f, DynamicLight.PLAYER_Z, 0.05f, 1.0f, 7, false);
        assertTrue(ExplosionEffect.computeLensFlareElements(occluded, 5.0f, 5.0f, 0.0f, 25.0, 16.0 / 9.0).isEmpty());

        // Behind camera -> no lens flares
        ExplosionEffect behind = new ExplosionEffect(5.0f, 8.0f, DynamicLight.PLAYER_Z, 0.05f, 1.0f, 7, true);
        assertTrue(ExplosionEffect.computeLensFlareElements(behind, 5.0f, 5.0f, 0.0f, 25.0, 16.0 / 9.0).isEmpty());
    }

    @Test
    void lineOfSightDetectsSolidWallsBetweenCameraAndExplosion() {
        int width = 10;
        int height = 10;
        int[] plane0 = new int[width * height];
        int[] plane2 = new int[width * height];
        // Solid wall at (5, 5)
        plane0[5 * width + 5] = 1;
        Level.LevelInfo info = new Level.LevelInfo("Test", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY);
        List<Level.WallInfo> walls = List.of(
                new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_OPEN),
                new Level.WallInfo(List.of(1), List.of(1), Level.WallType.WT_SOLID));
        Level level = new Level(0, width, height, plane0, plane2, info, walls);

        // Open corridor
        assertTrue(level.hasLineOfSight(2.5f, 2.5f, 7.5f, 2.5f));
        // Explosion resting against near face of solid wall (5, 5) is visible
        assertTrue(level.hasLineOfSight(5.5f, 2.5f, 5.5f, 5.0f));
        // Blocked by solid wall at (5, 5)
        assertFalse(level.hasLineOfSight(5.5f, 2.5f, 5.5f, 8.5f));
    }
}
