package org.catajomb;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.file.Path;
import org.catajomb.engine.ConfigurationSettings;
import org.catajomb.engine.ConsoleVariableBool;
import org.catajomb.engine.ConsoleVariableEnum;
import org.catajomb.engine.DynamicLight;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.Renderable3DScene;
import org.catajomb.engine.ViewPorts;
import org.catajomb.system.vulkan.VulkanPathTracing;
import org.catajomb.system.vulkan.VulkanRayTracing;
import org.catajomb.system.vulkan.VulkanShaderLoader;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PathTracingTest {
    @Test
    void configurationDefaultsRoundTripAndClassicReset(@TempDir Path tempDir) {
        ConfigurationSettings settings = new ConfigurationSettings();
        ConsoleVariableBool pt = settings.getCVarBool(ConfigurationSettings.CVAR_ID_PATH_TRACING);

        assertEquals("Path Tracing", pt.getNameInMenu());
        assertEquals("pathtracing", pt.getNameInConfigFile());
        assertFalse(pt.isEnabled());

        pt.setEnabled(true);
        Path configFile = tempDir.resolve("Catajomb.ini");
        settings.storeToFile(configFile);

        ConfigurationSettings reloaded = new ConfigurationSettings();
        reloaded.loadFromFile(configFile);
        assertTrue(reloaded.getCVarBool(ConfigurationSettings.CVAR_ID_PATH_TRACING).isEnabled());

        reloaded.resetToClassic();
        assertFalse(reloaded.getCVarBool(ConfigurationSettings.CVAR_ID_PATH_TRACING).isEnabled());
    }

    @Test
    void scenePathTracingFlagDefaultsOffAndToggles() {
        Renderable3DScene scene = new Renderable3DScene(new ViewPorts.ViewPortRect3D(0, 120, 320, 120));
        assertFalse(scene.getPathTracing());
        scene.setPathTracing(true);
        assertTrue(scene.getPathTracing());
        scene.setPathTracing(false);
        assertFalse(scene.getPathTracing());
    }

    @Test
    void pathTracingShadersLoadWithValidSpirvHeader() {
        String[] shaders = {
                "shaders/catacomb_pt.frag.spv",
                "shaders/catacomb_rt_mrt.frag.spv",
                "shaders/catacomb_pt_post.vert.spv",
                "shaders/catacomb_pt_temporal.frag.spv",
                "shaders/catacomb_pt_atrous.frag.spv",
                "shaders/catacomb_pt_display.frag.spv"
        };
        for (String path : shaders) {
            byte[] spv = VulkanShaderLoader.loadSpirvResource(path);
            assertTrue(spv.length > 100 && (spv.length % 4) == 0, "Unexpected SPIR-V size for " + path);
        }
    }

    @Test
    void packSceneUniformDataPopulatesPathTracingTailWithoutShiftingExistingOffsets() {
        Renderable3DScene scene = new Renderable3DScene(new ViewPorts.ViewPortRect3D(0, 120, 320, 120));
        scene.prepareFrame(4.0f / 3.0f, 3.5f, 4.5f, 90.0f, true, 25, false, false, true,
                Renderable3DScene.WALL_HEIGHT_DOUBLE);
        scene.setPathTracing(true);
        scene.setRtReflections(true);
        scene.setSurfaceRelief(true);
        scene.setVolumetricFog(true);
        scene.get3DTilesMutable().setFloorColor(EgaColor.EGA_GREEN);
        scene.get3DTilesMutable().setCeilingColor(EgaColor.EGA_BRIGHT_CYAN);
        scene.addDynamicLight(new DynamicLight(5.0f, 6.0f, 1.5f, 1.0f, 0.7f, 0.3f, 6.5f, 1.25f));

        ByteBuffer ubo = ByteBuffer.allocate(VulkanRayTracing.RT_UBO_BYTES).order(ByteOrder.nativeOrder());
        VulkanRayTracing.packSceneUniformData(scene, ubo, 42);

        // Existing offsets preserved
        assertEquals(3.5f, ubo.getFloat(0), 1e-5f);
        assertEquals(4.5f, ubo.getFloat(4), 1e-5f);
        assertEquals(5.0f, ubo.getFloat(80), 1e-5f);
        assertEquals(1.25f, ubo.getFloat(108), 1e-5f);

        // floorColorFrame at offset 2128
        EgaColor.RgbColor green = EgaColor.egaToRgb(EgaColor.EGA_GREEN);
        assertEquals(green.red() / 255.0f, ubo.getFloat(2128), 1e-5f);
        assertEquals(green.green() / 255.0f, ubo.getFloat(2132), 1e-5f);
        assertEquals(green.blue() / 255.0f, ubo.getFloat(2136), 1e-5f);
        assertEquals(42.0f, ubo.getFloat(2140), 1e-5f);

        // ptParams at offset 2144
        assertEquals(1.0f, ubo.getFloat(2144), 1e-5f);
        assertEquals(3.0f, ubo.getFloat(2148), 1e-5f);
        assertEquals(2.0f, ubo.getFloat(2152), 1e-5f);
        assertEquals(VulkanPathTracing.computeSkyEmissionStrength(EgaColor.EGA_BRIGHT_CYAN, EgaColor.EGA_GREEN),
                ubo.getFloat(2156), 1e-5f);
    }

    @Test
    void historyResetTriggersOnFirstFrameTeleportWallHeightAndDepthShadingChanges() {
        assertTrue(VulkanPathTracing.shouldResetHistory(false, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, true, true));
        assertFalse(VulkanPathTracing.shouldResetHistory(true, 1.0f, 1.0f, 1.5f, 1.2f, 1.0f, 1.0f, true, true));
        assertTrue(VulkanPathTracing.shouldResetHistory(true, 1.0f, 1.0f, 4.0f, 1.0f, 1.0f, 1.0f, true, true));
        assertTrue(VulkanPathTracing.shouldResetHistory(true, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 2.0f, true, true));
        assertTrue(VulkanPathTracing.shouldResetHistory(true, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, true, false));
        assertTrue(VulkanPathTracing.shouldResetHistory(
                true, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, true, true, true, false));
        assertFalse(VulkanPathTracing.shouldResetHistory(
                true, 1.0f, 1.0f, 1.2f, 1.1f, 1.0f, 1.0f, true, true, false, false));
    }

    @Test
    void denoisingConfigurationRoundTripAndClassicReset(@TempDir Path tempDir) {
        ConfigurationSettings settings = new ConfigurationSettings();
        ConsoleVariableEnum denoise = settings.getCVarEnum(ConfigurationSettings.CVAR_ID_RT_DENOISING);

        assertEquals("RT Denoising", denoise.getNameInMenu());
        assertEquals("rtdenoising", denoise.getNameInConfigFile());
        assertEquals(ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_STANDARD, denoise.getItemIndex());

        denoise.setItemIndex(ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_HIGH);
        Path configFile = tempDir.resolve("Catajomb.ini");
        settings.storeToFile(configFile);

        ConfigurationSettings reloaded = new ConfigurationSettings();
        reloaded.loadFromFile(configFile);
        assertEquals(ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_HIGH,
                reloaded.getCVarEnum(ConfigurationSettings.CVAR_ID_RT_DENOISING).getItemIndex());

        reloaded.getCVarEnum(ConfigurationSettings.CVAR_ID_RT_DENOISING)
                .setItemIndex(ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_OFF);
        reloaded.storeToFile(configFile);
        ConfigurationSettings reloadedOff = new ConfigurationSettings();
        reloadedOff.loadFromFile(configFile);
        assertEquals(ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_OFF,
                reloadedOff.getCVarEnum(ConfigurationSettings.CVAR_ID_RT_DENOISING).getItemIndex());

        settings.resetToClassic();
        assertEquals(ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_OFF,
                settings.getCVarEnum(ConfigurationSettings.CVAR_ID_RT_DENOISING).getItemIndex());
    }

    @Test
    void sceneDenoisingSettingAndPipelineHelpers() {
        Renderable3DScene scene = new Renderable3DScene(new ViewPorts.ViewPortRect3D(0, 120, 320, 120));
        assertEquals(ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_STANDARD, scene.getRtDenoising());
        scene.setRtDenoising(ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_HIGH);
        assertEquals(ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_HIGH, scene.getRtDenoising());

        assertEquals(0, VulkanPathTracing.getAtrousIterations(ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_OFF));
        assertEquals(2, VulkanPathTracing.getAtrousIterations(ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_STANDARD));
        assertEquals(3, VulkanPathTracing.getAtrousIterations(ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_HIGH));

        assertEquals(1.0f, VulkanPathTracing.getMaxAccumFrames(true, ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_OFF));
        assertEquals(16.0f, VulkanPathTracing.getMaxAccumFrames(true, ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_STANDARD));
        assertEquals(24.0f, VulkanPathTracing.getMaxAccumFrames(true, ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_HIGH));
        assertEquals(12.0f, VulkanPathTracing.getMaxAccumFrames(false, ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_STANDARD));
        assertEquals(20.0f, VulkanPathTracing.getMaxAccumFrames(false, ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_HIGH));

        assertEquals(10, VulkanPathTracing.getFogSteps(ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_OFF));
        assertEquals(16, VulkanPathTracing.getFogSteps(ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_STANDARD));
        assertEquals(24, VulkanPathTracing.getFogSteps(ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_HIGH));
    }

    @Test
    void skyEmissionDistinguishesSkyCeilingsFromDarkIndoorCeilings() {
        assertTrue(VulkanPathTracing.computeSkyEmissionStrength(EgaColor.EGA_BRIGHT_WHITE, EgaColor.EGA_GREEN) > 0.0f);
        assertTrue(VulkanPathTracing.computeSkyEmissionStrength(EgaColor.EGA_BRIGHT_YELLOW, EgaColor.EGA_BROWN) > 0.0f);
        assertTrue(VulkanPathTracing.computeSkyEmissionStrength(EgaColor.EGA_CYAN, EgaColor.EGA_BROWN) > 0.0f);
        assertTrue(VulkanPathTracing.computeSkyEmissionStrength(EgaColor.EGA_BRIGHT_CYAN, EgaColor.EGA_GREEN) > 0.0f);
        assertTrue(VulkanPathTracing.computeSkyEmissionStrength(EgaColor.EGA_BLUE, EgaColor.EGA_GREEN) > 0.0f);
        assertTrue(VulkanPathTracing.computeSkyEmissionStrength(EgaColor.EGA_BRIGHT_BLUE, EgaColor.EGA_GREEN) > 0.0f);
        assertTrue(VulkanPathTracing.computeSkyEmissionStrength(EgaColor.EGA_LIGHT_GRAY, EgaColor.EGA_DARK_GRAY) > 0.0f);

        assertEquals(0.0f, VulkanPathTracing.computeSkyEmissionStrength(EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY), 1e-6f);
        assertEquals(0.0f, VulkanPathTracing.computeSkyEmissionStrength(EgaColor.EGA_DARK_GRAY, EgaColor.EGA_BROWN), 1e-6f);
        assertEquals(0.0f, VulkanPathTracing.computeSkyEmissionStrength(EgaColor.EGA_BROWN, EgaColor.EGA_BROWN), 1e-6f);
        assertEquals(0.0f, VulkanPathTracing.computeSkyEmissionStrength(EgaColor.EGA_RED, EgaColor.EGA_DARK_GRAY), 1e-6f);
        assertEquals(0.0f, VulkanPathTracing.computeSkyEmissionStrength(EgaColor.EGA_GREEN, EgaColor.EGA_GREEN), 1e-6f);
        assertEquals(0.0f, VulkanPathTracing.computeSkyEmissionStrength(EgaColor.EGA_MAGENTA, EgaColor.EGA_DARK_GRAY), 1e-6f);
    }
}
