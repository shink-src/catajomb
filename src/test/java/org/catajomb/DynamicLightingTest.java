package org.catajomb;

import java.util.List;
import org.catajomb.abyss.DecorateAbyss;
import org.catajomb.engine.Actor;
import org.catajomb.engine.ConfigurationSettings;
import org.catajomb.engine.Decorate;
import org.catajomb.engine.DynamicLight;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.Level;
import org.catajomb.engine.Renderable3DScene;
import org.catajomb.engine.ViewPorts;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DynamicLightingTest {
    private static Level createEmptyLevel(int width, int height) {
        int[] plane0 = new int[width * height];
        int[] plane2 = new int[width * height];
        Level.LevelInfo info = new Level.LevelInfo("Test", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY);
        List<Level.WallInfo> walls = List.of(new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_OPEN));
        return new Level(0, width, height, plane0, plane2, info, walls);
    }

    @Test
    void lightNearChecksRadiusAndMargin() {
        List<DynamicLight> lights = List.of(
                new DynamicLight(5.0f, 5.0f, DynamicLight.PLAYER_Z, 1.0f, 0.72f, 0.35f, 4.0f, 1.0f));
        assertTrue(DynamicLight.isAnyLightNear(8.0f, 5.0f, DynamicLight.PLAYER_Z, 1.0f, lights));
        assertFalse(DynamicLight.isAnyLightNear(11.0f, 5.0f, DynamicLight.PLAYER_Z, 0.5f, lights));
        assertFalse(DynamicLight.isAnyLightNear(5.0f, 5.0f, DynamicLight.PLAYER_Z, 1.0f, List.of()));
    }

    @Test
    void computeVertexLightingFalloffWarmBiasAndClamp() {
        float[] nearRgb = new float[3];
        float[] farRgb = new float[3];
        float[] unlitRgb = new float[3];
        List<DynamicLight> lights = List.of(
                new DynamicLight(2.0f, 2.0f, DynamicLight.PLAYER_Z, 1.0f, 0.72f, 0.35f, 5.5f, 1.15f));

        DynamicLight.computeVertexLighting(2.0f, 3.0f, DynamicLight.PLAYER_Z, 0.0f, -1.0f, 0.0f, true,
                2.0f, 2.0f, false, lights, nearRgb);
        DynamicLight.computeVertexLighting(2.0f, 6.0f, DynamicLight.PLAYER_Z, 0.0f, -1.0f, 0.0f, true,
                2.0f, 2.0f, false, lights, farRgb);
        DynamicLight.computeVertexLighting(2.0f, 3.0f, DynamicLight.PLAYER_Z, 0.0f, -1.0f, 0.0f, true,
                2.0f, 2.0f, false, List.of(), unlitRgb);

        assertTrue(nearRgb[0] > farRgb[0]);
        assertTrue(farRgb[0] > unlitRgb[0]);
        assertTrue(nearRgb[0] >= nearRgb[1] && nearRgb[1] >= nearRgb[2]);
        assertEquals(1.0f, nearRgb[0], 1e-6f);
        assertTrue(nearRgb[2] <= 1.0f && nearRgb[2] >= 0.0f);
    }

    @Test
    void backFacingWallRejectsLightAndFloorCeilingReceiveLight() {
        List<DynamicLight> lights = List.of(
                new DynamicLight(2.0f, 2.0f, DynamicLight.PLAYER_Z, 1.0f, 0.7f, 0.3f, 5.5f, 1.0f));
        float[] front = new float[3];
        float[] back = new float[3];
        float[] base = new float[3];
        float[] floorLit = new float[3];
        float[] ceilLit = new float[3];

        // Light is at y=2; wall vertex at y=3. Normal (0,-1,0) faces light; (0,+1,0) faces away.
        DynamicLight.computeVertexLighting(2.0f, 3.0f, DynamicLight.PLAYER_Z, 0.0f, -1.0f, 0.0f, true,
                2.0f, 2.0f, true, lights, front);
        DynamicLight.computeVertexLighting(2.0f, 3.0f, DynamicLight.PLAYER_Z, 0.0f, 1.0f, 0.0f, true,
                2.0f, 2.0f, true, lights, back);
        DynamicLight.computeVertexLighting(2.0f, 3.0f, DynamicLight.PLAYER_Z, 0.0f, 1.0f, 0.0f, true,
                2.0f, 2.0f, true, List.of(), base);

        assertTrue(front[0] > back[0]);
        assertEquals(base[0], back[0], 1e-6f);
        assertEquals(base[1], back[1], 1e-6f);
        assertEquals(base[2], back[2], 1e-6f);

        DynamicLight.computeVertexLighting(2.0f, 2.0f, DynamicLight.FLOOR_Z, 0.0f, 0.0f, -1.0f, true,
                2.0f, 2.0f, true, lights, floorLit);
        DynamicLight.computeVertexLighting(2.0f, 2.0f, DynamicLight.CEILING_Z, 0.0f, 0.0f, 1.0f, true,
                2.0f, 2.0f, true, lights, ceilLit);
        assertTrue(floorLit[0] > base[0]);
        assertTrue(ceilLit[0] > base[0]);
    }

    @Test
    void levelEmitsLightsForPlayerAndXWeaponProjectilesWhenEnabled() {
        Level level = createEmptyLevel(10, 10);
        Actor player = new Actor(2.5f, 2.5f, 0L, DecorateAbyss.DECORATE_PLAYER);
        level.setPlayerActor(player);

        Actor flyShot = new Actor(3.5f, 2.5f, 0L, DecorateAbyss.DECORATE_PLAYER_SHOT);
        flyShot.setState(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, 0L);
        level.addNonBlockingActor(flyShot);

        Actor dyingFrame0 = new Actor(4.5f, 2.5f, 0L, DecorateAbyss.DECORATE_PLAYER_SHOT);
        dyingFrame0.setState(Decorate.DecorateStateId.STATE_ID_DYING, 0L);
        dyingFrame0.setAnimationFrame(0);
        level.addNonBlockingActor(dyingFrame0);

        Actor dyingFrame1 = new Actor(5.5f, 2.5f, 0L, DecorateAbyss.DECORATE_PLAYER_SHOT);
        dyingFrame1.setState(Decorate.DecorateStateId.STATE_ID_DYING, 0L);
        dyingFrame1.setAnimationFrame(1);
        level.addNonBlockingActor(dyingFrame1);

        Actor dyingFrame2 = new Actor(6.5f, 2.5f, 0L, DecorateAbyss.DECORATE_PLAYER_SHOT);
        dyingFrame2.setState(Decorate.DecorateStateId.STATE_ID_DYING, 0L);
        dyingFrame2.setAnimationFrame(2);
        level.addNonBlockingActor(dyingFrame2);

        Actor dyingInvisibleFrame = new Actor(7.5f, 2.5f, 0L, DecorateAbyss.DECORATE_PLAYER_SHOT);
        dyingInvisibleFrame.setState(Decorate.DecorateStateId.STATE_ID_DYING, 0L);
        dyingInvisibleFrame.setAnimationFrame(3); // pictureIndex == 0
        level.addNonBlockingActor(dyingInvisibleFrame);

        Actor mageShot = new Actor(3.0f, 4.0f, 0L, DecorateAbyss.DECORATE_MAGE_SHOT);
        mageShot.setState(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, 0L);
        level.addNonBlockingActor(mageShot);

        Actor bigShotFly = new Actor(4.0f, 4.0f, 0L, DecorateAbyss.DECORATE_PLAYER_BIG_SHOT);
        bigShotFly.setState(Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY, 0L);
        level.addNonBlockingActor(bigShotFly);

        Actor bigShotDying0 = new Actor(5.0f, 4.0f, 0L, DecorateAbyss.DECORATE_PLAYER_BIG_SHOT);
        bigShotDying0.setState(Decorate.DecorateStateId.STATE_ID_DYING, 0L);
        bigShotDying0.setAnimationFrame(0);
        level.addNonBlockingActor(bigShotDying0);

        Actor bigShotDying1 = new Actor(6.0f, 4.0f, 0L, DecorateAbyss.DECORATE_PLAYER_BIG_SHOT);
        bigShotDying1.setState(Decorate.DecorateStateId.STATE_ID_DYING, 0L);
        bigShotDying1.setAnimationFrame(1);
        level.addNonBlockingActor(bigShotDying1);

        Actor bigShotDying2 = new Actor(7.0f, 4.0f, 0L, DecorateAbyss.DECORATE_PLAYER_BIG_SHOT);
        bigShotDying2.setState(Decorate.DecorateStateId.STATE_ID_DYING, 0L);
        bigShotDying2.setAnimationFrame(2);
        level.addNonBlockingActor(bigShotDying2);

        Actor bigShotDyingInvisible = new Actor(8.0f, 4.0f, 0L, DecorateAbyss.DECORATE_PLAYER_BIG_SHOT);
        bigShotDyingInvisible.setState(Decorate.DecorateStateId.STATE_ID_DYING, 0L);
        bigShotDyingInvisible.setAnimationFrame(3); // pictureIndex == 0
        level.addNonBlockingActor(bigShotDyingInvisible);

        Renderable3DScene scene = new Renderable3DScene(new ViewPorts.ViewPortRect3D(0, 120, 320, 120));
        scene.prepareFrame(4.0f / 3.0f, 2.5f, 2.5f, 0.0f, true, 25, false, false, true);
        level.setup3DScene(null, scene, 100L, 7L);

        List<DynamicLight> lights = scene.getDynamicLights();
        assertEquals(8, lights.size());
        assertEquals(3.5f, lights.get(0).x(), 1e-4f);
        assertEquals(4.5f, lights.get(1).x(), 1e-4f);
        assertEquals(2.1f, lights.get(1).intensity(), 1e-4f);
        assertEquals(5.5f, lights.get(2).x(), 1e-4f);
        assertEquals(1.35f, lights.get(2).intensity(), 1e-4f);
        assertEquals(6.5f, lights.get(3).x(), 1e-4f);
        assertEquals(0.65f, lights.get(3).intensity(), 1e-4f);
        assertEquals(4.0f, lights.get(4).x(), 1e-4f);
        assertEquals(6.5f, lights.get(4).radius(), 1e-4f);
        assertEquals(5.0f, lights.get(5).x(), 1e-4f);
        assertEquals(2.2f, lights.get(5).intensity(), 1e-4f);
        assertEquals(6.0f, lights.get(6).x(), 1e-4f);
        assertEquals(1.4f, lights.get(6).intensity(), 1e-4f);
        assertEquals(7.0f, lights.get(7).x(), 1e-4f);
        assertEquals(0.70f, lights.get(7).intensity(), 1e-4f);
        // 3 dying standard shots + 3 dying X-weapon shots emit ExplosionEffect entries
        assertEquals(6, scene.getExplosionEffects().size());

        // Disabled -> no lights or explosion effects emitted
        scene.prepareFrame(4.0f / 3.0f, 2.5f, 2.5f, 0.0f, true, 25, false, false, false);
        level.setup3DScene(null, scene, 100L, 7L);
        assertTrue(scene.getDynamicLights().isEmpty());
        assertTrue(scene.getExplosionEffects().isEmpty());
    }

    @Test
    void levelEmitsLightsForExplodingWallsWhenEnabled() {
        int width = 10;
        int height = 10;
        int[] plane0 = new int[width * height];
        int[] plane2 = new int[width * height];
        // Solid walls at (5,5), (4,5), and (6,5); open neighbors at (5,4) and (5,6)
        plane0[5 * width + 5] = 1;
        plane0[5 * width + 4] = 1;
        plane0[5 * width + 6] = 1;
        Level.LevelInfo info = new Level.LevelInfo("Test", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY);
        List<Level.WallInfo> walls = List.of(
                new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_OPEN),
                new Level.WallInfo(List.of(1), List.of(1), Level.WallType.WT_SOLID));
        Level level = new Level(0, width, height, plane0, plane2, info, walls);
        Actor player = new Actor(2.5f, 2.5f, 0L, DecorateAbyss.DECORATE_PLAYER);
        level.setPlayerActor(player);

        level.explodeWall(5, 5, 0L, DecorateAbyss.DECORATE_EXPLODING_WALL);
        Actor explodingWall = level.getBlockingActor(5, 5);
        Renderable3DScene scene = new Renderable3DScene(new ViewPorts.ViewPortRect3D(0, 120, 320, 120));

        // Stage 1 (ACTION_EXPLODE_WALL_1): lights outside open north/south faces
        scene.prepareFrame(4.0f / 3.0f, 2.5f, 2.5f, 0.0f, true, 25, false, false, true);
        level.setup3DScene(null, scene, 100L, 7L);
        List<DynamicLight> stage1 = scene.getDynamicLights();
        assertEquals(2, stage1.size());
        assertEquals(5.5f, stage1.get(0).x(), 1e-4f);
        assertEquals(4.85f, stage1.get(0).y(), 1e-4f);
        assertEquals(7.5f, stage1.get(0).radius(), 1e-4f);
        assertEquals(5.5f, stage1.get(1).x(), 1e-4f);
        assertEquals(6.15f, stage1.get(1).y(), 1e-4f);
        float stage1Intensity = stage1.get(0).intensity();

        // Stage 2 (ACTION_EXPLODE_WALL_2)
        explodingWall.setAnimationFrame(1);
        scene.prepareFrame(4.0f / 3.0f, 2.5f, 2.5f, 0.0f, true, 25, false, false, true);
        level.setup3DScene(null, scene, 100L, 7L);
        assertEquals(2, scene.getDynamicLights().size());
        assertEquals(7.0f, scene.getDynamicLights().get(0).radius(), 1e-4f);
        assertTrue(scene.getDynamicLights().get(0).intensity() < stage1Intensity);

        // Stage 3 (ACTION_EXPLODE_WALL_3)
        explodingWall.setAnimationFrame(2);
        scene.prepareFrame(4.0f / 3.0f, 2.5f, 2.5f, 0.0f, true, 25, false, false, true);
        level.setup3DScene(null, scene, 100L, 7L);
        assertEquals(2, scene.getDynamicLights().size());
        assertEquals(5.8f, scene.getDynamicLights().get(0).radius(), 1e-4f);

        // Stage 4 (ACTION_EXPLODE_WALL_4): single center ember light
        explodingWall.setAnimationFrame(3);
        scene.prepareFrame(4.0f / 3.0f, 2.5f, 2.5f, 0.0f, true, 25, false, false, true);
        level.setup3DScene(null, scene, 100L, 7L);
        assertEquals(1, scene.getDynamicLights().size());
        assertEquals(5.5f, scene.getDynamicLights().get(0).x(), 1e-4f);
        assertEquals(5.5f, scene.getDynamicLights().get(0).y(), 1e-4f);
        assertEquals(4.5f, scene.getDynamicLights().get(0).radius(), 1e-4f);
        assertEquals(0.45f, scene.getDynamicLights().get(0).intensity(), 1e-4f);

        // Stage 5 (ACTION_REMOVE): no lights
        explodingWall.setAnimationFrame(4);
        scene.prepareFrame(4.0f / 3.0f, 2.5f, 2.5f, 0.0f, true, 25, false, false, true);
        level.setup3DScene(null, scene, 100L, 7L);
        assertTrue(scene.getDynamicLights().isEmpty());

        // Disabled -> no lights emitted even in stage 1
        explodingWall.setAnimationFrame(0);
        scene.prepareFrame(4.0f / 3.0f, 2.5f, 2.5f, 0.0f, true, 25, false, false, false);
        level.setup3DScene(null, scene, 100L, 7L);
        assertTrue(scene.getDynamicLights().isEmpty());
    }

    @Test
    void dynamicLightingConfigurationSettingDefaultsSerializationAndClassicReset() {
        ConfigurationSettings settings = new ConfigurationSettings();
        assertTrue(settings.getCVarBool(ConfigurationSettings.CVAR_ID_DYNAMIC_LIGHTING).isEnabled());
        assertEquals("dynamiclighting",
                settings.getCVarBool(ConfigurationSettings.CVAR_ID_DYNAMIC_LIGHTING).getNameInConfigFile());
        assertEquals("Enabled", settings.getCVarBool(ConfigurationSettings.CVAR_ID_DYNAMIC_LIGHTING).serialize());

        settings.getCVarBool(ConfigurationSettings.CVAR_ID_DYNAMIC_LIGHTING).deserialize("Disabled");
        assertFalse(settings.getCVarBool(ConfigurationSettings.CVAR_ID_DYNAMIC_LIGHTING).isEnabled());

        settings.resetToDefaults();
        assertTrue(settings.getCVarBool(ConfigurationSettings.CVAR_ID_DYNAMIC_LIGHTING).isEnabled());

        settings.resetToClassic();
        assertFalse(settings.getCVarBool(ConfigurationSettings.CVAR_ID_DYNAMIC_LIGHTING).isEnabled());
    }
}
