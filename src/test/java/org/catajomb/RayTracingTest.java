package org.catajomb;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.file.Path;
import java.util.Map;
import org.catajomb.engine.ConfigurationSettings;
import org.catajomb.engine.ConsoleVariableBool;
import org.catajomb.engine.DynamicLight;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.Renderable3DScene;
import org.catajomb.engine.ViewPorts;
import org.catajomb.system.vulkan.VulkanRayTracing;
import org.catajomb.system.vulkan.VulkanShaderLoader;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RayTracingTest {
    @Test
    void configurationDefaultsRoundTripAndClassicReset(@TempDir Path tempDir) {
        ConfigurationSettings settings = new ConfigurationSettings();
        ConsoleVariableBool rt = settings.getCVarBool(ConfigurationSettings.CVAR_ID_RAY_TRACING);

        assertEquals("Ray Tracing", rt.getNameInMenu());
        assertEquals("raytracing", rt.getNameInConfigFile());
        assertFalse(rt.isEnabled());

        rt.setEnabled(true);
        Path configFile = tempDir.resolve("Catajomb.ini");
        settings.storeToFile(configFile);

        ConfigurationSettings reloaded = new ConfigurationSettings();
        reloaded.loadFromFile(configFile);
        assertTrue(reloaded.getCVarBool(ConfigurationSettings.CVAR_ID_RAY_TRACING).isEnabled());

        reloaded.resetToClassic();
        assertFalse(reloaded.getCVarBool(ConfigurationSettings.CVAR_ID_RAY_TRACING).isEnabled());
        assertFalse(reloaded.getCVarBool(ConfigurationSettings.CVAR_ID_RT_REFLECTIONS).isEnabled());
        assertFalse(reloaded.getCVarBool(ConfigurationSettings.CVAR_ID_SURFACE_RELIEF).isEnabled());
        assertFalse(reloaded.getCVarBool(ConfigurationSettings.CVAR_ID_VOLUMETRIC_FOG).isEnabled());

        assertTrue(settings.getCVarBool(ConfigurationSettings.CVAR_ID_RT_REFLECTIONS).isEnabled());
        assertTrue(settings.getCVarBool(ConfigurationSettings.CVAR_ID_SURFACE_RELIEF).isEnabled());
        assertTrue(settings.getCVarBool(ConfigurationSettings.CVAR_ID_VOLUMETRIC_FOG).isEnabled());
        assertEquals("RT Reflections", settings.getCVarBool(ConfigurationSettings.CVAR_ID_RT_REFLECTIONS).getNameInMenu());
        assertEquals("Surface Relief", settings.getCVarBool(ConfigurationSettings.CVAR_ID_SURFACE_RELIEF).getNameInMenu());
        assertEquals("Volumetric Fog", settings.getCVarBool(ConfigurationSettings.CVAR_ID_VOLUMETRIC_FOG).getNameInMenu());
        assertEquals("volumetricfog", settings.getCVarBool(ConfigurationSettings.CVAR_ID_VOLUMETRIC_FOG).getNameInConfigFile());
    }

    @Test
    void sceneRayTracingFlagDefaultsOffAndToggles() {
        Renderable3DScene scene = new Renderable3DScene(new ViewPorts.ViewPortRect3D(0, 120, 320, 120));
        assertFalse(scene.getRayTracing());
        scene.setRayTracing(true);
        assertTrue(scene.getRayTracing());
        scene.setRayTracing(false);
        assertFalse(scene.getRayTracing());
    }

    @Test
    void rayQueryShadersLoadWithValidSpirvHeader() {
        byte[] vert = VulkanShaderLoader.loadSpirvResource("shaders/catacomb_rt.vert.spv");
        byte[] frag = VulkanShaderLoader.loadSpirvResource("shaders/catacomb_rt.frag.spv");
        assertTrue(vert.length > 100 && (vert.length % 4) == 0);
        assertTrue(frag.length > 100 && (frag.length % 4) == 0);
    }

    @Test
    void extractWallTrianglesHandlesWallsDoubleHeightAndEmptyScene() {
        Renderable3DScene scene = new Renderable3DScene(new ViewPorts.ViewPortRect3D(0, 120, 320, 120));
        scene.prepareFrame(4.0f / 3.0f, 2.5f, 2.5f, 0.0f, true, 25, false, false, true,
                Renderable3DScene.WALL_HEIGHT_DOUBLE);

        FloatBuffer buf = FloatBuffer.allocate(64);
        int emptyCount = VulkanRayTracing.extractWallTriangles(
                scene.getWalls(), DynamicLight.FLOOR_Z, scene.getCeilingZ(), buf);
        assertEquals(1, emptyCount);

        scene.addNorthWall(2, 2, 10);
        scene.addEastWall(3, 2, 11);
        buf.clear();
        int count = VulkanRayTracing.extractWallTriangles(
                scene.getWalls(), DynamicLight.FLOOR_Z, scene.getCeilingZ(), buf);
        assertEquals(4, count); // 2 quads * 2 triangles

        // Verify north wall spans FLOOR_Z (2.0) to double-height ceilingZ (0.0)
        assertEquals(3.0f, buf.get(0), 1e-5f);
        assertEquals(2.0f, buf.get(1), 1e-5f);
        assertEquals(2.0f, buf.get(2), 1e-5f);
        assertEquals(0.0f, buf.get(8), 1e-5f);
    }

    @Test
    void packSceneUniformDataMatchesStd140Layout() {
        Renderable3DScene scene = new Renderable3DScene(new ViewPorts.ViewPortRect3D(0, 120, 320, 120));
        scene.prepareFrame(4.0f / 3.0f, 3.5f, 4.5f, 90.0f, true, 25, false, false, true,
                Renderable3DScene.WALL_HEIGHT_DOUBLE);
        scene.setRtReflections(true);
        scene.setSurfaceRelief(true);
        scene.setVolumetricFog(true);
        scene.setWaterLevel(true);
        scene.setTimeSeconds(12.5f);
        scene.get3DTilesMutable().setCeilingColor(EgaColor.EGA_BLUE);
        scene.addDynamicLight(new DynamicLight(5.0f, 6.0f, 1.5f, 1.0f, 0.7f, 0.3f, 6.5f, 1.25f));

        ByteBuffer ubo = ByteBuffer.allocate(VulkanRayTracing.RT_UBO_BYTES).order(ByteOrder.nativeOrder());
        VulkanRayTracing.packSceneUniformData(scene, ubo);

        // cameraPosFlags
        assertEquals(3.5f, ubo.getFloat(0), 1e-5f);
        assertEquals(4.5f, ubo.getFloat(4), 1e-5f);
        assertEquals(DynamicLight.PLAYER_Z, ubo.getFloat(8), 1e-5f);
        assertEquals(1.0f, ubo.getFloat(12), 1e-5f);

        // sceneParams
        assertEquals(1.0f, ubo.getFloat(16), 1e-5f);
        assertEquals(1.0f, ubo.getFloat(20), 1e-5f);
        assertEquals(2.0f, ubo.getFloat(24), 1e-5f);
        assertEquals(12.5f, ubo.getFloat(28), 1e-5f);

        // rtFeatureParams
        assertEquals(1.0f, ubo.getFloat(32), 1e-5f);
        assertEquals(1.0f, ubo.getFloat(36), 1e-5f);
        assertEquals(1.0f, ubo.getFloat(40), 1e-5f);
        assertEquals(0.0f, ubo.getFloat(44), 1e-5f); // double-height ceilingZ

        // ceilingColor
        assertEquals(0.0f, ubo.getFloat(48), 1e-5f);
        assertEquals(0.0f, ubo.getFloat(52), 1e-5f);
        assertTrue(ubo.getFloat(56) > 0.5f);
        assertEquals(0.0f, ubo.getFloat(60), 1e-5f);

        // fogParams at offset 64
        assertEquals(1.0f, ubo.getFloat(64), 1e-5f);
        assertEquals(0.085f, ubo.getFloat(68), 1e-5f);
        assertEquals(1.0f, ubo.getFloat(72), 1e-5f);
        assertEquals((float) VulkanRayTracing.FLOOR_MATERIAL_WATER, ubo.getFloat(76), 1e-5f);

        // lights[0] at offset 80
        assertEquals(5.0f, ubo.getFloat(80), 1e-5f);
        assertEquals(6.0f, ubo.getFloat(84), 1e-5f);
        assertEquals(1.5f, ubo.getFloat(88), 1e-5f);
        assertEquals(6.5f, ubo.getFloat(92), 1e-5f);
        assertEquals(1.0f, ubo.getFloat(96), 1e-5f);
        assertEquals(0.7f, ubo.getFloat(100), 1e-5f);
        assertEquals(0.3f, ubo.getFloat(104), 1e-5f);
        assertEquals(1.25f, ubo.getFloat(108), 1e-5f);
    }

    @Test
    void averageOpaqueRgbAndWallMetadataMatchTextureAndGeometry() {
        // 2x1 texture: pixel 0 opaque red, pixel 1 fully transparent green (ignored)
        byte[] rgba = {
                (byte) 255, 0, 0, (byte) 255,
                0, (byte) 255, 0, 0
        };
        float[] avg = VulkanRayTracing.computeAverageOpaqueRgb(rgba, 2, 1);
        assertEquals(1.0f, avg[0], 1e-5f);
        assertEquals(0.0f, avg[1], 1e-5f);
        assertEquals(0.0f, avg[2], 1e-5f);

        Renderable3DScene scene = new Renderable3DScene(new ViewPorts.ViewPortRect3D(0, 120, 320, 120));
        scene.prepareFrame(4.0f / 3.0f, 2.5f, 2.5f, 0.0f, true, 25, false, false, true,
                Renderable3DScene.WALL_HEIGHT_DOUBLE);
        scene.addNorthWall(2, 2, 10);

        FloatBuffer vtx = FloatBuffer.allocate(32);
        ByteBuffer meta = ByteBuffer.allocate(4 * VulkanRayTracing.RT_WALL_META_STRIDE).order(ByteOrder.nativeOrder());
        int count = VulkanRayTracing.extractWallTrianglesAndMetadata(
                scene.getWalls(), DynamicLight.FLOOR_Z, scene.getCeilingZ(),
                Map.of(10, avg), vtx, meta);
        assertEquals(2, count);
        for (int tri = 0; tri < 2; tri++) {
            int base = tri * VulkanRayTracing.RT_WALL_META_STRIDE;
            assertEquals(1.0f, meta.getFloat(base), 1e-5f);
            assertEquals(0.0f, meta.getFloat(base + 4), 1e-5f);
            assertEquals(0.0f, meta.getFloat(base + 8), 1e-5f);
            assertEquals(2.0f, meta.getFloat(base + 28), 1e-5f); // double wall height
        }
    }

    @Test
    void floorMaterialClassificationDistinguishesGrassWaterDirtAndStone() {
        assertEquals(VulkanRayTracing.FLOOR_MATERIAL_GRASS,
                VulkanRayTracing.classifyFloorMaterial(EgaColor.EGA_GREEN, false));
        assertEquals(VulkanRayTracing.FLOOR_MATERIAL_GRASS,
                VulkanRayTracing.classifyFloorMaterial(EgaColor.EGA_BRIGHT_GREEN, false));
        assertEquals(VulkanRayTracing.FLOOR_MATERIAL_WATER,
                VulkanRayTracing.classifyFloorMaterial(EgaColor.EGA_BLUE, false));
        assertEquals(VulkanRayTracing.FLOOR_MATERIAL_WATER,
                VulkanRayTracing.classifyFloorMaterial(EgaColor.EGA_GREEN, true));
        assertEquals(VulkanRayTracing.FLOOR_MATERIAL_DIRT,
                VulkanRayTracing.classifyFloorMaterial(EgaColor.EGA_BROWN, false));
        assertEquals(VulkanRayTracing.FLOOR_MATERIAL_STONE,
                VulkanRayTracing.classifyFloorMaterial(EgaColor.EGA_DARK_GRAY, false));
    }
}
