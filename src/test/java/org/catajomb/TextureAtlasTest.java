package org.catajomb;

import org.catajomb.engine.TextureAtlas;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class TextureAtlasTest {
    @Test
    void getImageRelativeOffsets() {
        TextureAtlas atlas = new TextureAtlas(0, 16, 10, 5, 3, 3, 1);

        assertEquals(128, atlas.getTextureWidth());
        assertEquals(32, atlas.getTextureHeight());
        assertNotNull(atlas.getTexturePixelData());

        assertEquals(0.125f, atlas.getImageRelativeWidth(), 1e-6f);
        assertEquals(0.3125f, atlas.getImageRelativeHeight(), 1e-6f);

        assertEquals(0.0f, atlas.getImageRelativeOffsetX(0), 1e-6f);
        assertEquals(0.0f, atlas.getImageRelativeOffsetY(0), 1e-6f);

        assertEquals(0.59375f, atlas.getImageRelativeOffsetX(14), 1e-6f);
        assertEquals(0.6875f, atlas.getImageRelativeOffsetY(14), 1e-6f);
    }

    @Test
    void storeImage() {
        byte[] imagePixelData = {
                0, 1, 2, 3, 4, 5, 6, 7,
                8, 9, 0, 1, 2, 3, 4, 5
        };
        int[] expectedTexturePixelData = {
                0, 1, 2, 3, 4, 5, 6, 7, 4, 5, 6, 7, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                8, 9, 0, 1, 2, 3, 4, 5, 2, 3, 4, 5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 2, 3, 0, 1, 2, 3, 4, 5, 6, 7, 4, 5, 6, 7,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8, 9, 0, 1, 8, 9, 0, 1, 2, 3, 4, 5, 2, 3, 4, 5,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        };

        TextureAtlas atlas = new TextureAtlas(0, 2, 2, 2, 2, 3, 1);
        assertEquals(256, atlas.getTextureWidth() * atlas.getTextureHeight() * 4);

        atlas.storeImage(0, imagePixelData);
        atlas.storeImage(3, imagePixelData);

        byte[] actual = atlas.getTexturePixelData();
        for (int p = 0; p < 256; p++) {
            assertEquals(expectedTexturePixelData[p], actual[p] & 0xFF);
        }
    }
}
