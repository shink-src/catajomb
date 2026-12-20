package org.catajomb;

import java.nio.file.Path;
import org.catajomb.engine.ConfigurationSettings;
import org.catajomb.engine.ConsoleVariableEnum;
import org.catajomb.engine.PixelScaler;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PixelScalerTest {
    private static final int BLACK = 0x000000FF;
    private static final int WHITE = 0xFFFFFFFF;
    private static final int TRANSPARENT = 0x00000000;
    private static final int RED = 0xFF0000FF;

    private static byte[] toRgba(int[] pixels) {
        byte[] out = new byte[pixels.length * 4];
        for (int i = 0, o = 0; i < pixels.length; i++, o += 4) {
            out[o] = (byte) ((pixels[i] >>> 24) & 0xFF);
            out[o + 1] = (byte) ((pixels[i] >>> 16) & 0xFF);
            out[o + 2] = (byte) ((pixels[i] >>> 8) & 0xFF);
            out[o + 3] = (byte) (pixels[i] & 0xFF);
        }
        return out;
    }

    private static int pixelAt(byte[] rgba, int width, int x, int y) {
        int o = (y * width + x) * 4;
        return ((rgba[o] & 0xFF) << 24)
                | ((rgba[o + 1] & 0xFF) << 16)
                | ((rgba[o + 2] & 0xFF) << 8)
                | (rgba[o + 3] & 0xFF);
    }

    @Test
    void scale2xSmoothsDiagonalCornerAndPreservesCenter() {
        // 3x3 cross/diagonal step: B=WHITE, D=WHITE, E=BLACK, F=BLACK, H=BLACK
        int[] src = {
                WHITE, WHITE, BLACK,
                WHITE, BLACK, BLACK,
                BLACK, BLACK, BLACK
        };
        byte[] out = PixelScaler.scale2x(toRgba(src), 3, 3);
        assertEquals(6 * 6 * 4, out.length);

        // Center pixel (1,1) maps to (2..3, 2..3): E0 becomes WHITE, others remain BLACK
        assertEquals(WHITE, pixelAt(out, 6, 2, 2));
        assertEquals(BLACK, pixelAt(out, 6, 3, 2));
        assertEquals(BLACK, pixelAt(out, 6, 2, 3));
        assertEquals(BLACK, pixelAt(out, 6, 3, 3));
    }

    @Test
    void scale2xPreservesSolidBlockAndStraightLines() {
        int[] solid = {
                RED, RED,
                RED, RED
        };
        byte[] solidOut = PixelScaler.scale2x(toRgba(solid), 2, 2);
        assertEquals(4 * 4 * 4, solidOut.length);
        for (int y = 0; y < 4; y++) {
            for (int x = 0; x < 4; x++) {
                assertEquals(RED, pixelAt(solidOut, 4, x, y));
            }
        }

        // 1px horizontal white line on black background stays crisp (B == H -> no smoothing)
        int[] hLine = {
                BLACK, BLACK, BLACK,
                WHITE, WHITE, WHITE,
                BLACK, BLACK, BLACK
        };
        byte[] lineOut = PixelScaler.scale2x(toRgba(hLine), 3, 3);
        for (int x = 0; x < 6; x++) {
            assertEquals(BLACK, pixelAt(lineOut, 6, x, 1));
            assertEquals(WHITE, pixelAt(lineOut, 6, x, 2));
            assertEquals(WHITE, pixelAt(lineOut, 6, x, 3));
            assertEquals(BLACK, pixelAt(lineOut, 6, x, 4));
        }
    }

    @Test
    void scale2xDistinguishesTransparentFromOpaqueBlack() {
        // B and D are transparent (alpha=0), E is opaque black (alpha=255)
        int[] src = {
                TRANSPARENT, TRANSPARENT, RED,
                TRANSPARENT, BLACK,       RED,
                RED,         RED,         RED
        };
        byte[] out = PixelScaler.scale2x(toRgba(src), 3, 3);

        // Center (1,1): B=TRANSPARENT, D=TRANSPARENT, F=RED, H=RED -> E0=TRANSPARENT, E3=RED
        assertEquals(TRANSPARENT, pixelAt(out, 6, 2, 2));
        assertEquals(BLACK, pixelAt(out, 6, 3, 2));
        assertEquals(BLACK, pixelAt(out, 6, 2, 3));
        assertEquals(RED, pixelAt(out, 6, 3, 3));
    }

    @Test
    void scale4xMatchesTwoScale2xPassesAndUpscaleValidatesInputs() {
        int[] src = {
                WHITE, BLACK, BLACK,
                BLACK, WHITE, BLACK,
                BLACK, BLACK, RED
        };
        byte[] rgba = toRgba(src);
        byte[] pass1 = PixelScaler.scale2x(rgba, 3, 3);
        byte[] pass2 = PixelScaler.scale2x(pass1, 6, 6);
        byte[] scale4 = PixelScaler.scale4x(rgba, 3, 3);

        assertEquals(12 * 12 * 4, scale4.length);
        assertArrayEquals(pass2, scale4);
        assertSame(rgba, PixelScaler.upscale(rgba, 3, 3, 1));
        assertArrayEquals(pass1, PixelScaler.upscale(rgba, 3, 3, 2));
        assertArrayEquals(scale4, PixelScaler.upscale(rgba, 3, 3, 4));

        assertThrows(IllegalArgumentException.class, () -> PixelScaler.upscale(rgba, 3, 3, 3));
        assertThrows(IllegalArgumentException.class, () -> PixelScaler.scale2x(new byte[4], 2, 2));
        assertThrows(IllegalArgumentException.class, () -> PixelScaler.scale2x(rgba, 0, 3));
    }

    @Test
    void configurationDefaultsCycleRoundTripAndClassicReset(@TempDir Path tempDir) {
        ConfigurationSettings settings = new ConfigurationSettings();
        ConsoleVariableEnum upscale = settings.getCVarEnum(ConfigurationSettings.CVAR_ID_TEXTURE_UPSCALE);

        assertEquals("Texture Upscaling", upscale.getNameInMenu());
        assertEquals("textureupscale", upscale.getNameInConfigFile());
        assertEquals(ConfigurationSettings.CVAR_ITEM_ID_TEXTURE_UPSCALE_OFF, upscale.getItemIndex());
        assertEquals("Off", upscale.serialize());

        upscale.next();
        assertEquals(ConfigurationSettings.CVAR_ITEM_ID_TEXTURE_UPSCALE_SCALE2X, upscale.getItemIndex());
        assertEquals("Scale2x", upscale.serialize());

        upscale.next();
        assertEquals(ConfigurationSettings.CVAR_ITEM_ID_TEXTURE_UPSCALE_SCALE4X, upscale.getItemIndex());
        assertEquals("Scale4x", upscale.serialize());

        Path configFile = tempDir.resolve("Catajomb.ini");
        settings.storeToFile(configFile);

        ConfigurationSettings reloaded = new ConfigurationSettings();
        reloaded.loadFromFile(configFile);
        assertEquals(
                ConfigurationSettings.CVAR_ITEM_ID_TEXTURE_UPSCALE_SCALE4X,
                reloaded.getCVarEnum(ConfigurationSettings.CVAR_ID_TEXTURE_UPSCALE).getItemIndex());

        reloaded.resetToClassic();
        assertEquals(
                ConfigurationSettings.CVAR_ITEM_ID_TEXTURE_UPSCALE_OFF,
                reloaded.getCVarEnum(ConfigurationSettings.CVAR_ID_TEXTURE_UPSCALE).getItemIndex());

        upscale.next();
        assertEquals(ConfigurationSettings.CVAR_ITEM_ID_TEXTURE_UPSCALE_OFF, upscale.getItemIndex());
    }
}
