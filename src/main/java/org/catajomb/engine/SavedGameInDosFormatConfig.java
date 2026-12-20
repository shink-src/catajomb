package org.catajomb.engine;

import java.util.List;

/**
 * Describes game-specific layout of a DOS-format saved game file.
 */
public record SavedGameInDosFormatConfig(
        String gameName,
        String saveVersion,
        List<HeaderItem> headerItems,
        List<ObjectItem> objectItems) {

    public enum HeaderItem {
        HEADER_ITEM_SIGNATURE,
        HEADER_ITEM_OLD_TEST,
        HEADER_ITEM_PRESENT,
        HEADER_ITEM_NAME,
        HEADER_ITEM_FREEZE_TIME,
        HEADER_ITEM_DIFFICULTY,
        HEADER_ITEM_MAP_ON,
        HEADER_ITEM_BOLTS,
        HEADER_ITEM_NUKES,
        HEADER_ITEM_POTIONS,
        HEADER_ITEM_KEYS,
        HEADER_ITEM_SCROLLS,
        HEADER_ITEM_GEMS,
        HEADER_ITEM_SCORE,
        HEADER_ITEM_BODY,
        HEADER_ITEM_SHOTPOWER,
        HEADER_ITEM_EASY_MODE_ON,
        HEADER_ITEM_SKY_COLOR,
        HEADER_ITEM_GROUND_COLOR,
        HEADER_ITEM_MAP_WIDTH,
        HEADER_ITEM_MAP_HEIGHT
    }

    public enum ObjectItem {
        OBJECT_ACTIVE,
        OBJECT_TICCOUNT,
        OBJECT_OBCLASS,
        OBJECT_STATE16,
        OBJECT_STATE32,
        OBJECT_SHOOTABLE,
        OBJECT_FLAGS,
        OBJECT_TILE_OBJECT,
        OBJECT_DISTANCE,
        OBJECT_DIR,
        OBJECT_X,
        OBJECT_Y,
        OBJECT_TILE_X,
        OBJECT_TILE_Y,
        OBJECT_VIEW_X,
        OBJECT_VIEW_HEIGHT,
        OBJECT_ANGLE,
        OBJECT_HITPOINTS,
        OBJECT_SPEED,
        OBJECT_SIZE,
        OBJECT_XL,
        OBJECT_XH,
        OBJECT_YL,
        OBJECT_YH,
        OBJECT_TEMP1,
        OBJECT_TEMP2,
        OBJECT_NEXT,
        OBJECT_PREV
    }
}
