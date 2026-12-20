package org.catajomb.engine;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Hard-coded default fonts loaded from default_font.bin (height 7 and height 10).
 */
public final class DefaultFont {
    private static final int CHAR_COUNT = 256;
    private static final int WIDTH_PX = 16;
    private static final int BYTES_PER_PIXEL = 4;

    private static final byte[] width10 = new byte[CHAR_COUNT];
    private static final byte[] data10 = new byte[(CHAR_COUNT * 10 * WIDTH_PX) / 8];
    private static final byte[] width7 = new byte[CHAR_COUNT];
    private static final byte[] data7 = new byte[(CHAR_COUNT * 7 * WIDTH_PX) / 8];
    private static boolean loaded = false;

    // Keyed by renderer identity so unit tests with different RendererStub instances stay isolated,
    // matching static initialization per renderer lifecycle cleanly.
    private static final Map<IRenderer, Font> fontsHeight10 = new ConcurrentHashMap<>();
    private static final Map<IRenderer, Font> fontsHeight7 = new ConcurrentHashMap<>();

    private DefaultFont() {
    }

    private static synchronized void ensureLoaded() {
        if (loaded) {
            return;
        }
        try (InputStream is = DefaultFont.class.getResourceAsStream("/default_font.bin")) {
            if (is == null) {
                throw new IllegalStateException("Missing resource /default_font.bin");
            }
            byte[] all = is.readAllBytes();
            int expectedSize = width10.length + data10.length + width7.length + data7.length;
            if (all.length != expectedSize) {
                throw new IllegalStateException("Unexpected /default_font.bin size: " + all.length);
            }
            int pos = 0;
            System.arraycopy(all, pos, width10, 0, width10.length);
            pos += width10.length;
            System.arraycopy(all, pos, data10, 0, data10.length);
            pos += data10.length;
            System.arraycopy(all, pos, width7, 0, width7.length);
            pos += width7.length;
            System.arraycopy(all, pos, data7, 0, data7.length);
            loaded = true;
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load /default_font.bin", e);
        }
    }

    public static Font get(IRenderer renderer, int lineHeight) {
        ensureLoaded();
        if (lineHeight == 7) {
            return fontsHeight7.computeIfAbsent(renderer,
                    r -> new Font(width7, createTextureAtlasForFont(r, data7, 7)));
        }
        return fontsHeight10.computeIfAbsent(renderer,
                r -> new Font(width10, createTextureAtlasForFont(r, data10, 10)));
    }

    private static TextureAtlas createTextureAtlasForFont(IRenderer renderer, byte[] packedData, int lineHeight) {
        int textureId = renderer.generateTextureId();
        TextureAtlas textureAtlas = new TextureAtlas(textureId, WIDTH_PX, lineHeight, 16, 16, 0, 16 - lineHeight);
        byte[] textureImage = new byte[WIDTH_PX * lineHeight * BYTES_PER_PIXEL];

        for (int i = 0; i < CHAR_COUNT; i++) {
            for (int h = 0; h < lineHeight; h++) {
                int outputPixelOffset = (h * WIDTH_PX) * BYTES_PER_PIXEL;
                for (int w = 0; w < WIDTH_PX; w++) {
                    int bitIndex = (WIDTH_PX * lineHeight * i) + (WIDTH_PX * h) + w;
                    boolean fontBit = (((packedData[bitIndex >>> 3] & 0xFF) >> (7 - (bitIndex & 7))) & 1) != 0;
                    textureImage[outputPixelOffset] = (byte) 255;
                    textureImage[outputPixelOffset + 1] = (byte) 255;
                    textureImage[outputPixelOffset + 2] = (byte) 255;
                    textureImage[outputPixelOffset + 3] = fontBit ? (byte) 255 : (byte) 0;
                    outputPixelOffset += BYTES_PER_PIXEL;
                }
            }
            textureAtlas.storeImage(i, textureImage);
        }

        renderer.loadPixelDataIntoTexture(
                textureAtlas.getTextureWidth(),
                textureAtlas.getTextureHeight(),
                textureAtlas.getTexturePixelData(),
                textureAtlas.getTextureId());

        return textureAtlas;
    }
}
