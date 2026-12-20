package org.catajomb.engine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Converts 8x8 or 16x16 tiles into a batch list for the renderer.
 */
public class RenderableTiles {
    public record RenderableTile(int offsetX, int offsetY, int imageIndex) {
    }

    public static final int TILE_ID_WINDOW_TOP_LEFT = 0;
    public static final int TILE_ID_WINDOW_TOP = 1;
    public static final int TILE_ID_WINDOW_TOP_RIGHT = 2;
    public static final int TILE_ID_WINDOW_LEFT = 3;
    public static final int TILE_ID_WINDOW_CENTER = 4;
    public static final int TILE_ID_WINDOW_RIGHT = 5;
    public static final int TILE_ID_WINDOW_BOTTOM_LEFT = 6;
    public static final int TILE_ID_WINDOW_BOTTOM = 7;
    public static final int TILE_ID_WINDOW_BOTTOM_RIGHT = 8;
    public static final int TILE_ID_BOLT = 10;
    public static final int TILE_ID_NUKE = 11;
    public static final int TILE_ID_POTION = 12;
    public static final int TILE_ID_FIRST_KEY = 13;
    public static final int TILE_ID_FIRST_SCROLL = 17;
    public static final int TILE_ID_FIRST_NUMBER = 25;
    public static final int TILE_ID_LIST_BULLET_ENABLED = 92;
    public static final int TILE_ID_LIST_BULLET_ENABLED_FLASHING = 93;
    public static final int TILE_ID_LIST_RADIO_BUTTON_NOT_SELECTED = 94;
    public static final int TILE_ID_LIST_RADIO_BUTTON_NOT_SELECTED_FLASHING = 95;
    public static final int TILE_ID_LIST_BULLET_DISABLED = 96;
    public static final int TILE_ID_LIST_BULLET_DISABLED_FLASHING = 97;

    private final List<RenderableTile> tiles = new ArrayList<>();
    private final TextureAtlas textureAtlas;

    public RenderableTiles(TextureAtlas textureAtlas) {
        this.textureAtlas = textureAtlas;
    }

    public List<RenderableTile> getTiles() {
        return Collections.unmodifiableList(tiles);
    }

    public TextureAtlas getTextureAtlas() {
        return textureAtlas;
    }

    public void reset() {
        tiles.clear();
    }

    public void add(int x, int y, int tileId) {
        tiles.add(new RenderableTile(x, y, tileId));
    }

    public void drawWindow(int x, int y, int width, int height) {
        int sx = (x - 1) * 8;
        int sy = (y - 1) * 8;
        int sw = (width + 1) * 8;
        int sh = (height + 1) * 8;

        tiles.add(new RenderableTile(sx, sy, TILE_ID_WINDOW_TOP_LEFT));
        tiles.add(new RenderableTile(sx, sy + sh, TILE_ID_WINDOW_BOTTOM_LEFT));

        for (int i = sx + 8; i <= sx + sw - 8; i += 8) {
            tiles.add(new RenderableTile(i, sy, TILE_ID_WINDOW_TOP));
            tiles.add(new RenderableTile(i, sy + sh, TILE_ID_WINDOW_BOTTOM));
        }
        tiles.add(new RenderableTile(sx + sw, sy, TILE_ID_WINDOW_TOP_RIGHT));
        tiles.add(new RenderableTile(sx + sw, sy + sh, TILE_ID_WINDOW_BOTTOM_RIGHT));

        for (int i = sy + 8; i <= sy + sh - 8; i += 8) {
            tiles.add(new RenderableTile(sx, i, TILE_ID_WINDOW_LEFT));
            tiles.add(new RenderableTile(sx + sw, i, TILE_ID_WINDOW_RIGHT));
        }
    }

    public void drawDialog(int x, int y, int length) {
        tiles.add(new RenderableTile(x, y, TILE_ID_WINDOW_TOP_LEFT));
        tiles.add(new RenderableTile(x, y + 8, TILE_ID_WINDOW_LEFT));
        tiles.add(new RenderableTile(x, y + 16, TILE_ID_WINDOW_BOTTOM_LEFT));
        tiles.add(new RenderableTile(x + (length - 1) * 8, y, TILE_ID_WINDOW_TOP_RIGHT));
        tiles.add(new RenderableTile(x + (length - 1) * 8, y + 8, TILE_ID_WINDOW_RIGHT));
        tiles.add(new RenderableTile(x + (length - 1) * 8, y + 16, TILE_ID_WINDOW_BOTTOM_RIGHT));

        for (int x2 = x + 8; x2 < x + (length - 1) * 8; x2 += 8) {
            tiles.add(new RenderableTile(x2, y, TILE_ID_WINDOW_TOP));
            tiles.add(new RenderableTile(x2, y + 8, TILE_ID_WINDOW_CENTER));
            tiles.add(new RenderableTile(x2, y + 16, TILE_ID_WINDOW_BOTTOM));
        }
    }

    public void drawListBullet(int x, int y, boolean enable, boolean flash) {
        int imageId = enable
                ? (flash ? TILE_ID_LIST_BULLET_ENABLED_FLASHING : TILE_ID_LIST_BULLET_ENABLED)
                : (flash ? TILE_ID_LIST_BULLET_DISABLED_FLASHING : TILE_ID_LIST_BULLET_DISABLED);
        tiles.add(new RenderableTile(x, y, imageId));
    }

    public void drawRadioButton(int x, int y, boolean selected, boolean flash) {
        int imageId = selected
                ? (flash ? TILE_ID_LIST_BULLET_ENABLED_FLASHING : TILE_ID_LIST_BULLET_ENABLED)
                : (flash ? TILE_ID_LIST_RADIO_BUTTON_NOT_SELECTED_FLASHING : TILE_ID_LIST_RADIO_BUTTON_NOT_SELECTED);
        tiles.add(new RenderableTile(x, y, imageId));
    }

    public void drawNumberRightAligned(int x, int y, int number) {
        String str = Integer.toString(number);
        int length = str.length();
        int tileX = x - (8 * length);
        for (int i = 0; i < length; i++) {
            tiles.add(new RenderableTile(tileX, y, TILE_ID_FIRST_NUMBER + (str.charAt(i) - '0')));
            tileX += 8;
        }
    }
}
