package org.catajomb.cat3d;

import java.util.List;
import org.catajomb.engine.SavedGameInDosFormatConfig;

/**
 * DOS saved game binary layout configuration for SavedGameInDosFormatConfigCatacomb3D.
 */
public final class SavedGameInDosFormatConfigCatacomb3D {
    public static final SavedGameInDosFormatConfig CONFIG = new SavedGameInDosFormatConfig(
            "",
            "",
            List.of(
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_SIGNATURE, SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_OLD_TEST, SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_PRESENT, SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_NAME,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_DIFFICULTY, SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_MAP_ON, SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_BOLTS, SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_NUKES,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_POTIONS, SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_KEYS, SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_SCROLLS, SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_SCORE,
                    SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_BODY, SavedGameInDosFormatConfig.HeaderItem.HEADER_ITEM_SHOTPOWER
            ),
            List.of(
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_ACTIVE, SavedGameInDosFormatConfig.ObjectItem.OBJECT_TICCOUNT, SavedGameInDosFormatConfig.ObjectItem.OBJECT_OBCLASS, SavedGameInDosFormatConfig.ObjectItem.OBJECT_STATE16,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_SHOOTABLE, SavedGameInDosFormatConfig.ObjectItem.OBJECT_TILE_OBJECT, SavedGameInDosFormatConfig.ObjectItem.OBJECT_DISTANCE, SavedGameInDosFormatConfig.ObjectItem.OBJECT_DIR,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_X, SavedGameInDosFormatConfig.ObjectItem.OBJECT_Y, SavedGameInDosFormatConfig.ObjectItem.OBJECT_TILE_X, SavedGameInDosFormatConfig.ObjectItem.OBJECT_TILE_Y,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_VIEW_X, SavedGameInDosFormatConfig.ObjectItem.OBJECT_VIEW_HEIGHT, SavedGameInDosFormatConfig.ObjectItem.OBJECT_ANGLE, SavedGameInDosFormatConfig.ObjectItem.OBJECT_HITPOINTS,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_SPEED, SavedGameInDosFormatConfig.ObjectItem.OBJECT_SIZE, SavedGameInDosFormatConfig.ObjectItem.OBJECT_XL, SavedGameInDosFormatConfig.ObjectItem.OBJECT_XH,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_YL, SavedGameInDosFormatConfig.ObjectItem.OBJECT_YH, SavedGameInDosFormatConfig.ObjectItem.OBJECT_TEMP1, SavedGameInDosFormatConfig.ObjectItem.OBJECT_TEMP2,
                    SavedGameInDosFormatConfig.ObjectItem.OBJECT_NEXT, SavedGameInDosFormatConfig.ObjectItem.OBJECT_PREV
            )
    );

    private SavedGameInDosFormatConfigCatacomb3D() {}
}
