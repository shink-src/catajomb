package org.catajomb;

import java.nio.file.Path;
import java.util.List;
import org.catajomb.engine.ConfigurationSettings;
import org.catajomb.engine.ConsoleVariableEnum;
import org.catajomb.engine.DynamicLight;
import org.catajomb.engine.Renderable3DScene;
import org.catajomb.engine.ViewPorts;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WallHeightTest {
    @Test
    void configurationDefaultsRoundTripAndClassicReset(@TempDir Path tempDir) {
        ConfigurationSettings settings = new ConfigurationSettings();
        ConsoleVariableEnum wallHeight = settings.getCVarEnum(ConfigurationSettings.CVAR_ID_WALL_HEIGHT);

        assertEquals("Wall Height", wallHeight.getNameInMenu());
        assertEquals("wallheight", wallHeight.getNameInConfigFile());
        assertEquals(ConfigurationSettings.CVAR_ITEM_ID_WALL_HEIGHT_NORMAL, wallHeight.getItemIndex());
        assertEquals("Normal", wallHeight.serialize());

        wallHeight.next();
        assertEquals(ConfigurationSettings.CVAR_ITEM_ID_WALL_HEIGHT_DOUBLE, wallHeight.getItemIndex());
        assertEquals("Double", wallHeight.serialize());

        Path configFile = tempDir.resolve("Catajomb.ini");
        settings.storeToFile(configFile);

        ConfigurationSettings reloaded = new ConfigurationSettings();
        reloaded.loadFromFile(configFile);
        assertEquals(
                ConfigurationSettings.CVAR_ITEM_ID_WALL_HEIGHT_DOUBLE,
                reloaded.getCVarEnum(ConfigurationSettings.CVAR_ID_WALL_HEIGHT).getItemIndex());

        reloaded.resetToDefaults();
        assertEquals(
                ConfigurationSettings.CVAR_ITEM_ID_WALL_HEIGHT_NORMAL,
                reloaded.getCVarEnum(ConfigurationSettings.CVAR_ID_WALL_HEIGHT).getItemIndex());

        reloaded.getCVarEnum(ConfigurationSettings.CVAR_ID_WALL_HEIGHT)
                .setItemIndex(ConfigurationSettings.CVAR_ITEM_ID_WALL_HEIGHT_DOUBLE);
        reloaded.resetToClassic();
        assertEquals(
                ConfigurationSettings.CVAR_ITEM_ID_WALL_HEIGHT_NORMAL,
                reloaded.getCVarEnum(ConfigurationSettings.CVAR_ID_WALL_HEIGHT).getItemIndex());
    }

    @Test
    void sceneWallHeightAndCeilingZ() {
        Renderable3DScene scene = new Renderable3DScene(new ViewPorts.ViewPortRect3D(0, 120, 320, 120));

        // 8-arg overload defaults to normal height
        scene.prepareFrame(4.0f / 3.0f, 2.0f, 2.0f, 0.0f, true, 25, false, false);
        assertEquals(Renderable3DScene.WALL_HEIGHT_NORMAL, scene.getWallHeight(), 1e-6f);
        assertEquals(1.0f, scene.getCeilingZ(), 1e-6f);

        // 9-arg overload defaults to normal height
        scene.prepareFrame(4.0f / 3.0f, 2.0f, 2.0f, 0.0f, true, 25, false, false, true);
        assertEquals(Renderable3DScene.WALL_HEIGHT_NORMAL, scene.getWallHeight(), 1e-6f);
        assertEquals(1.0f, scene.getCeilingZ(), 1e-6f);

        // 10-arg overload with double height elevates ceiling from z=1.0 to z=0.0
        scene.prepareFrame(4.0f / 3.0f, 2.0f, 2.0f, 0.0f, true, 25, false, false, true,
                Renderable3DScene.WALL_HEIGHT_DOUBLE);
        assertEquals(Renderable3DScene.WALL_HEIGHT_DOUBLE, scene.getWallHeight(), 1e-6f);
        assertEquals(0.0f, scene.getCeilingZ(), 1e-6f);
    }

    @Test
    void dynamicLightIlluminatesDoubleHeightCeilingAndUpperWall() {
        List<DynamicLight> lights = List.of(
                new DynamicLight(2.0f, 2.0f, DynamicLight.PLAYER_Z, 1.0f, 0.72f, 0.35f, 5.5f, 1.15f));
        float[] ceilingLit = new float[3];
        float[] ceilingBase = new float[3];
        float[] upperWallLit = new float[3];
        float[] upperWallBase = new float[3];

        // Double-height ceiling sits at z=0.0 with downward-facing normal (0, 0, +1)
        DynamicLight.computeVertexLighting(2.0f, 2.0f, 0.0f, 0.0f, 0.0f, 1.0f, true,
                2.0f, 2.0f, true, lights, ceilingLit);
        DynamicLight.computeVertexLighting(2.0f, 2.0f, 0.0f, 0.0f, 0.0f, 1.0f, true,
                2.0f, 2.0f, true, List.of(), ceilingBase);
        assertTrue(ceilingLit[0] > ceilingBase[0]);

        // Upper section of double-height wall at z=0.5 faces light at (2, 2, 1.5)
        DynamicLight.computeVertexLighting(2.0f, 3.0f, 0.5f, 0.0f, -1.0f, 0.0f, true,
                2.0f, 2.0f, true, lights, upperWallLit);
        DynamicLight.computeVertexLighting(2.0f, 3.0f, 0.5f, 0.0f, -1.0f, 0.0f, true,
                2.0f, 2.0f, true, List.of(), upperWallBase);
        assertTrue(upperWallLit[0] > upperWallBase[0]);
    }

    @Test
    void wallVerticalTiersRepeatTextureWithoutStretching() {
        List<Renderable3DScene.WallVerticalTier> normal =
                Renderable3DScene.computeWallVerticalTiers(DynamicLight.FLOOR_Z, Renderable3DScene.WALL_HEIGHT_NORMAL);
        assertEquals(1, normal.size());
        assertEquals(2.0f, normal.get(0).bottomZ(), 1e-6f);
        assertEquals(1.0f, normal.get(0).topZ(), 1e-6f);
        assertEquals(1.0f, normal.get(0).bottomV(), 1e-6f);
        assertEquals(0.0f, normal.get(0).topV(), 1e-6f);

        List<Renderable3DScene.WallVerticalTier> doubled =
                Renderable3DScene.computeWallVerticalTiers(DynamicLight.FLOOR_Z, Renderable3DScene.WALL_HEIGHT_DOUBLE);
        assertEquals(2, doubled.size());
        assertEquals(2.0f, doubled.get(0).bottomZ(), 1e-6f);
        assertEquals(1.0f, doubled.get(0).topZ(), 1e-6f);
        assertEquals(1.0f, doubled.get(0).bottomV(), 1e-6f);
        assertEquals(0.0f, doubled.get(0).topV(), 1e-6f);
        assertEquals(1.0f, doubled.get(1).bottomZ(), 1e-6f);
        assertEquals(0.0f, doubled.get(1).topZ(), 1e-6f);
        assertEquals(1.0f, doubled.get(1).bottomV(), 1e-6f);
        assertEquals(0.0f, doubled.get(1).topV(), 1e-6f);

        List<Renderable3DScene.WallVerticalTier> fractional =
                Renderable3DScene.computeWallVerticalTiers(DynamicLight.FLOOR_Z, 1.5f);
        assertEquals(2, fractional.size());
        assertEquals(2.0f, fractional.get(0).bottomZ(), 1e-6f);
        assertEquals(1.0f, fractional.get(0).topZ(), 1e-6f);
        assertEquals(1.0f, fractional.get(0).bottomV(), 1e-6f);
        assertEquals(0.0f, fractional.get(0).topV(), 1e-6f);
        assertEquals(1.0f, fractional.get(1).bottomZ(), 1e-6f);
        assertEquals(0.5f, fractional.get(1).topZ(), 1e-6f);
        assertEquals(1.0f, fractional.get(1).bottomV(), 1e-6f);
        assertEquals(0.5f, fractional.get(1).topV(), 1e-6f);
    }
}
