package org.catajomb.engine;

import java.util.Arrays;

/**
 * Contains font character widths and its backing TextureAtlas.
 */
public class Font {
    public static final int NUM_CHAR = 256;
    private final byte[] width = new byte[NUM_CHAR];
    private final TextureAtlas textureAtlas;

    public Font(byte[] width, TextureAtlas textureAtlas) {
        if (width != null) {
            System.arraycopy(width, 0, this.width, 0, Math.min(width.length, NUM_CHAR));
        } else {
            Arrays.fill(this.width, (byte) 0);
        }
        this.textureAtlas = textureAtlas;
    }

    public TextureAtlas getTextureAtlas() {
        return textureAtlas;
    }

    public int getCharacterWidth(int charIndex) {
        return width[charIndex & 0xFF] & 0xFF;
    }
}
