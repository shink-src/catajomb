package org.catajomb.apocalypse;

import java.util.List;
import org.catajomb.engine.SavedGameInDosFormatConfig;

/**
 * DOS saved game binary layout configuration for SavedGameInDosFormatConfigApocalypse.
 */
public final class SavedGameInDosFormatConfigApocalypse {
    public static final SavedGameInDosFormatConfig CONFIG = new SavedGameInDosFormatConfig(
            "CATACOMB  APOCALYPSE 3-D",
            "0.01",
            List.of(
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_SKY_COLOR, SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_GROUND_COLOR, SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_FREEZE_TIME, SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_DIFFICULTY,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_MAP_ON, SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_BOLTS, SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_NUKES, SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_POTIONS,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_KEYS, SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_SCROLLS, SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_GEMS, SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_SCORE,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_BODY, SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_SHOTPOWER, SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_MAP_WIDTH, SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_MAP_HEIGHT,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_EASY_MODE_ON
            ),
            List.of(
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_TICCOUNT, SavedGameInDosFormatConfig.ObjectItem.OBJECT_STATE32, SavedGameInDosFormatConfig.ObjectItem.OBJECT_X, SavedGameInDosFormatConfig.ObjectItem.OBJECT_Y,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_VIEW_X, SavedGameInDosFormatConfig.ObjectItem.OBJECT_TILE_X, SavedGameInDosFormatConfig.ObjectItem.OBJECT_TILE_Y, SavedGameInDosFormatConfig.ObjectItem.OBJECT_VIEW_HEIGHT,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_SIZE, SavedGameInDosFormatConfig.ObjectItem.OBJECT_NEXT, SavedGameInDosFormatConfig.ObjectItem.OBJECT_PREV, SavedGameInDosFormatConfig.ObjectItem.OBJECT_ACTIVE,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_OBCLASS, SavedGameInDosFormatConfig.ObjectItem.OBJECT_FLAGS, SavedGameInDosFormatConfig.ObjectItem.OBJECT_DISTANCE, SavedGameInDosFormatConfig.ObjectItem.OBJECT_DIR,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_ANGLE, SavedGameInDosFormatConfig.ObjectItem.OBJECT_HITPOINTS, SavedGameInDosFormatConfig.ObjectItem.OBJECT_SPEED, SavedGameInDosFormatConfig.ObjectItem.OBJECT_XL,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_XH, SavedGameInDosFormatConfig.ObjectItem.OBJECT_YL, SavedGameInDosFormatConfig.ObjectItem.OBJECT_YH, SavedGameInDosFormatConfig.ObjectItem.OBJECT_TEMP1,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_TEMP2
            )
    );

    private SavedGameInDosFormatConfigApocalypse() {}
}
