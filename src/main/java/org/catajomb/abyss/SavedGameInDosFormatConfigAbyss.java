package org.catajomb.abyss;

import java.util.List;
import org.catajomb.engine.SavedGameInDosFormatConfig;

/**
 * DOS saved game binary layout configurations for Catacomb Abyss v1.12, v1.13, and v1.24.
 */
public final class SavedGameInDosFormatConfigAbyss {
    public static final SavedGameInDosFormatConfig CONFIG_ABYSS_V112 = new SavedGameInDosFormatConfig(
            "CATACOMB ABYSS",
            "0.93",
            List.of(
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_FREEZE_TIME,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_DIFFICULTY,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_MAP_ON,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_BOLTS,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_NUKES,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_POTIONS,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_KEYS,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_SCROLLS,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_GEMS,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_SCORE,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_BODY,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_SHOTPOWER
            ),
            List.of(
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_ACTIVE,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_TICCOUNT,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_OBCLASS,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_STATE16,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_FLAGS,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_DISTANCE,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_DIR,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_X,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_Y,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_TILE_X,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_TILE_Y,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_VIEW_X,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_VIEW_HEIGHT,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_ANGLE,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_HITPOINTS,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_SPEED,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_SIZE,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_XL,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_XH,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_YL,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_YH,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_TEMP1,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_TEMP2,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_NEXT,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_PREV
            ));

    public static final SavedGameInDosFormatConfig CONFIG_ABYSS_V113 = new SavedGameInDosFormatConfig(
            "CATACOMB ABYSS  ",
            "0.93",
            List.of(
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_FREEZE_TIME,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_DIFFICULTY,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_MAP_ON,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_BOLTS,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_NUKES,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_POTIONS,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_KEYS,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_SCROLLS,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_GEMS,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_SCORE,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_BODY,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_SHOTPOWER,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_EASY_MODE_ON
            ),
            List.of(
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_ACTIVE,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_TICCOUNT,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_OBCLASS,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_STATE16,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_FLAGS,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_DISTANCE,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_DIR,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_X,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_Y,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_TILE_X,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_TILE_Y,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_VIEW_X,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_VIEW_HEIGHT,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_ANGLE,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_HITPOINTS,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_SPEED,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_SIZE,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_XL,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_XH,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_YL,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_YH,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_TEMP1,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_TEMP2,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_NEXT,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_PREV
            ));

    public static final SavedGameInDosFormatConfig CONFIG_ABYSS = new SavedGameInDosFormatConfig(
            "CATACOMB ABYSS 3-D",
            "0.93",
            List.of(
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_FREEZE_TIME,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_DIFFICULTY,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_MAP_ON,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_BOLTS,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_NUKES,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_POTIONS,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_KEYS,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_SCROLLS,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_GEMS,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_SCORE,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_BODY,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_SHOTPOWER,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_EASY_MODE_ON
            ),
            List.of(
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_ACTIVE,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_TICCOUNT,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_OBCLASS,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_STATE16,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_FLAGS,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_DISTANCE,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_DIR,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_X,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_Y,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_TILE_X,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_TILE_Y,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_VIEW_X,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_VIEW_HEIGHT,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_ANGLE,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_HITPOINTS,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_SPEED,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_SIZE,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_XL,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_XH,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_YL,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_YH,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_TEMP1,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_TEMP2,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_NEXT,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_PREV
            ));

    private SavedGameInDosFormatConfigAbyss() {}
}
