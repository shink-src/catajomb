package org.catajomb;

import java.nio.file.Path;
import org.catajomb.engine.ConfigurationSettings;
import org.catajomb.engine.ConsoleVariableEnum;
import org.catajomb.engine.Renderable3DScene;
import org.catajomb.engine.ViewPorts;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StatusBarSizeTest {
    @Test
    void configurationDefaultsCycleRoundTripAndClassicReset(@TempDir Path tempDir) {
        ConfigurationSettings settings = new ConfigurationSettings();
        ConsoleVariableEnum statusBarSize = settings.getCVarEnum(ConfigurationSettings.CVAR_ID_STATUS_BAR_SIZE);

        assertEquals("Status Bar Size", statusBarSize.getNameInMenu());
        assertEquals("statusbarsize", statusBarSize.getNameInConfigFile());
        assertEquals(ConfigurationSettings.CVAR_ITEM_ID_STATUS_BAR_SIZE_NORMAL, statusBarSize.getItemIndex());
        assertEquals("Normal", statusBarSize.serialize());
        assertEquals(1.0f, ConfigurationSettings.getStatusBarScale(statusBarSize.getItemIndex()), 1e-6f);

        statusBarSize.next();
        assertEquals(ConfigurationSettings.CVAR_ITEM_ID_STATUS_BAR_SIZE_MEDIUM, statusBarSize.getItemIndex());
        assertEquals("Medium", statusBarSize.serialize());
        assertEquals(0.75f, ConfigurationSettings.getStatusBarScale(statusBarSize.getItemIndex()), 1e-6f);

        statusBarSize.next();
        assertEquals(ConfigurationSettings.CVAR_ITEM_ID_STATUS_BAR_SIZE_SMALL, statusBarSize.getItemIndex());
        assertEquals("Small", statusBarSize.serialize());
        assertEquals(0.50f, ConfigurationSettings.getStatusBarScale(statusBarSize.getItemIndex()), 1e-6f);

        Path configFile = tempDir.resolve("Catajomb.ini");
        settings.storeToFile(configFile);

        ConfigurationSettings reloaded = new ConfigurationSettings();
        reloaded.loadFromFile(configFile);
        assertEquals(
                ConfigurationSettings.CVAR_ITEM_ID_STATUS_BAR_SIZE_SMALL,
                reloaded.getCVarEnum(ConfigurationSettings.CVAR_ID_STATUS_BAR_SIZE).getItemIndex());

        reloaded.resetToClassic();
        assertEquals(
                ConfigurationSettings.CVAR_ITEM_ID_STATUS_BAR_SIZE_NORMAL,
                reloaded.getCVarEnum(ConfigurationSettings.CVAR_ID_STATUS_BAR_SIZE).getItemIndex());

        statusBarSize.next();
        assertEquals(ConfigurationSettings.CVAR_ITEM_ID_STATUS_BAR_SIZE_NORMAL, statusBarSize.getItemIndex());
    }

    @Test
    void fullHeightViewExpandsViewportAndPreservesHorizontalFov() {
        ViewPorts.ViewPortRect3D original = new ViewPorts.ViewPortRect3D(0, 120, 320, 120);
        Renderable3DScene scene = new Renderable3DScene(original);
        scene.prepareFrame(16.0f / 9.0f, 2.0f, 2.0f, 0.0f, true, 25, false, false);

        ViewPorts.ViewPortRect3D normalActive = scene.getActive3DViewArea();
        assertEquals(0, normalActive.left);
        assertEquals(120, normalActive.bottom);
        assertEquals(320, normalActive.width);
        assertEquals(120, normalActive.height);
        assertEquals(25.0, scene.getEffectiveFieldOfView(), 1e-6);

        scene.setFullHeightView(true);
        ViewPorts.ViewPortRect3D fullActive = scene.getActive3DViewArea();
        assertEquals(0, fullActive.left);
        assertEquals(200, fullActive.bottom);
        assertEquals(320, fullActive.width);
        assertEquals(200, fullActive.height);

        ViewPorts.ViewPortRect3D normalGl = ViewPorts.get3D(1920, 1080, 16.0f / 9.0f, normalActive);
        ViewPorts.ViewPortRect3D fullGl = ViewPorts.get3D(1920, 1080, 16.0f / 9.0f, fullActive);
        assertEquals(normalGl.left, fullGl.left);
        assertEquals(normalGl.width, fullGl.width);
        assertTrue(fullGl.bottom < normalGl.bottom);
        assertTrue(fullGl.height > normalGl.height);

        double origAspect = (double) normalGl.width / (double) normalGl.height;
        double fullAspect = (double) fullGl.width / (double) fullGl.height;
        double origHalfTanX = Math.tan(Math.toRadians(25.0 * 0.5)) * origAspect;
        double fullHalfTanX = Math.tan(Math.toRadians(scene.getEffectiveFieldOfView() * 0.5)) * fullAspect;
        assertEquals(origHalfTanX, fullHalfTanX, 1e-3);
    }

    @Test
    void statusBarTopYMatchesBottomCenteredScale() {
        assertEquals(120, Renderable3DScene.computeStatusBarTopY(120, 1.0f));
        assertEquals(140, Renderable3DScene.computeStatusBarTopY(120, 0.75f));
        assertEquals(160, Renderable3DScene.computeStatusBarTopY(120, 0.50f));
    }
}
