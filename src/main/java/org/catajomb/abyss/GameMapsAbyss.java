package org.catajomb.abyss;

import java.util.List;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.GameMaps;
import org.catajomb.engine.Level;

/**
 * Static map repository metadata, level palettes, and wall texture definitions for Catacomb Abyss.
 */
public final class GameMapsAbyss {
    public static final int[] GAME_MAPS_OFFSETS_ABYSS = {
            1048, 2036, 3056, 4040, 5000, 6034, 7128, 8300, 9260, 10669, 11880, 12961, 13595, 14813, 15703, 16108, 16759, 17942, 18935, 19144, 19372, 19648, 20391, 20433
    };

    public static final List<Level.LevelInfo> GAME_MAPS_INFO_ABYSS = List.of(
            new Level.LevelInfo("The Towne Cemetery", EgaColor.EGA_BLACK, EgaColor.EGA_GREEN, true, true),
            new Level.LevelInfo("The Garden of Tears", EgaColor.EGA_BLACK, EgaColor.EGA_GREEN, true, false),
            new Level.LevelInfo("The Den of Zombies", EgaColor.EGA_BLACK, EgaColor.EGA_GREEN, false, false),
            new Level.LevelInfo("The Mausoleum Grounds", EgaColor.EGA_BLACK, EgaColor.EGA_GREEN, true, false),
            new Level.LevelInfo("The Main Floor of the Mausoleum", EgaColor.EGA_DARK_GRAY, EgaColor.EGA_LIGHT_GRAY, false, false),
            new Level.LevelInfo("Mike's Blastable Passage", EgaColor.EGA_RED, EgaColor.EGA_MAGENTA, false, false),
            new Level.LevelInfo("The Crypt of Nemesis the Undead", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("The Subterranean Vault", EgaColor.EGA_BLACK, EgaColor.EGA_BROWN, false, false),
            new Level.LevelInfo("The Ancient Aqueduct", EgaColor.EGA_BLACK, EgaColor.EGA_BLUE, false, false),
            new Level.LevelInfo("The Orc Mines", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("The Lair of the Troll", EgaColor.EGA_BLACK, EgaColor.EGA_BROWN, false, false),
            new Level.LevelInfo("The Demon's Inferno", EgaColor.EGA_BLACK, EgaColor.EGA_RED, false, false),
            new Level.LevelInfo("The Battleground of the Titans", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("The Coven of Mages", EgaColor.EGA_BLACK, EgaColor.EGA_BRIGHT_RED, false, false),
            new Level.LevelInfo("The Inner Sanctum", EgaColor.EGA_BROWN, EgaColor.EGA_BRIGHT_YELLOW, false, false),
            new Level.LevelInfo("The Haunt of Nemesis", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("The Passage to the Surface", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Big Jim's Domain", EgaColor.EGA_BLACK, EgaColor.EGA_BRIGHT_RED, false, false),
            new Level.LevelInfo("Nolan's Nasty", EgaColor.EGA_BLACK, EgaColor.EGA_BLACK, false, false),
            new Level.LevelInfo("Tile Tester 3", EgaColor.EGA_BLACK, EgaColor.EGA_LIGHT_GRAY, false, false),
            new Level.LevelInfo("Tile Tester 1", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Tile Tester 2", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Good Map To Use", EgaColor.EGA_BLACK, EgaColor.EGA_BROWN, false, false)
    );

    public static final List<Level.WallInfo> WALLS_INFO_ABYSS = createWallsInfo();

    public static final GameMaps.GameMapsStaticData GAME_MAPS_ABYSS =
            new GameMaps.GameMapsStaticData("GAMEMAPS.ABS", GAME_MAPS_OFFSETS_ABYSS, GAME_MAPS_INFO_ABYSS, WALLS_INFO_ABYSS, 15, 29);

    private static List<Level.WallInfo> createWallsInfo() {
        return List.of(
                new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_OPEN),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_WARP1EWPIC, EgaGraphAbyss.W_WARP2EWPIC), List.of(EgaGraphAbyss.W_WARP1NSPIC, EgaGraphAbyss.W_WARP2NSPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_NEMPICEWPIC), List.of(EgaGraphAbyss.W_NEMPICEWPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_PENTAEWPIC), List.of(EgaGraphAbyss.W_PENTANSPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_ALTER_LFPIC), List.of(EgaGraphAbyss.W_ALTER_LFPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_ALTER_RTPIC), List.of(EgaGraphAbyss.W_ALTER_RTPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_SUB1EWPIC), List.of(EgaGraphAbyss.W_SUB1NSPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_SUB2EWPIC), List.of(EgaGraphAbyss.W_SUB2NSPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_SUB3EWPIC), List.of(EgaGraphAbyss.W_SUB3NSPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_TORCH1PIC, EgaGraphAbyss.W_TORCH2PIC), List.of(EgaGraphAbyss.W_TORCH1PIC, EgaGraphAbyss.W_TORCH2PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_TORCH2PIC, EgaGraphAbyss.W_TORCH1PIC), List.of(EgaGraphAbyss.W_TORCH2PIC, EgaGraphAbyss.W_TORCH1PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_LSUB_STONEPIC), List.of(EgaGraphAbyss.W_DSUB_STONEPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_BLOODY_LSUB_STONEPIC), List.of(EgaGraphAbyss.W_BLOODY_DSUB_STONEPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_BREATH_LWALL1PIC, EgaGraphAbyss.W_BREATH_LWALL2PIC), List.of(EgaGraphAbyss.W_BREATH_DWALL1PIC, EgaGraphAbyss.W_BREATH_DWALL2PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_BREATH_LWALL2PIC, EgaGraphAbyss.W_BREATH_LWALL1PIC), List.of(EgaGraphAbyss.W_BREATH_DWALL2PIC, EgaGraphAbyss.W_BREATH_DWALL1PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.EXPWALL1PIC, EgaGraphAbyss.EXPWALL2PIC), List.of(EgaGraphAbyss.EXPWALL1PIC, EgaGraphAbyss.EXPWALL2PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.EXPWALL2PIC, EgaGraphAbyss.EXPWALL1PIC), List.of(EgaGraphAbyss.EXPWALL2PIC, EgaGraphAbyss.EXPWALL1PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.EXPWALL3PIC, EgaGraphAbyss.EXPWALL3PIC), List.of(EgaGraphAbyss.EXPWALL3PIC, EgaGraphAbyss.EXPWALL3PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_WOOD_DOORWAYPIC), List.of(EgaGraphAbyss.W_WOOD_DOORWAYPIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_WOOD_DOORWAY_GLOWPIC), List.of(EgaGraphAbyss.W_WOOD_DOORWAY_GLOWPIC), Level.WallType.WT_DOOR_RED_KEY_REQUIRED),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_WATER1EWPIC, EgaGraphAbyss.W_WATER2EWPIC), List.of(EgaGraphAbyss.W_WATER1NSPIC, EgaGraphAbyss.W_WATER2NSPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_DRAIN1EWPIC, EgaGraphAbyss.W_DRAIN2EWPIC), List.of(EgaGraphAbyss.W_DRAIN1NSPIC, EgaGraphAbyss.W_DRAIN2NSPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_WATER2EWPIC, EgaGraphAbyss.W_WATER1EWPIC), List.of(EgaGraphAbyss.W_WATER2NSPIC, EgaGraphAbyss.W_WATER1NSPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_DRAIN2EWPIC, EgaGraphAbyss.W_DRAIN1EWPIC), List.of(EgaGraphAbyss.W_DRAIN2NSPIC, EgaGraphAbyss.W_DRAIN1NSPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_WOODEN_DOORPIC), List.of(EgaGraphAbyss.W_WOODEN_DOORPIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_WOOD_DOOREWPIC), List.of(EgaGraphAbyss.W_WOOD_DOOREWPIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_METAL_DOORPIC), List.of(EgaGraphAbyss.W_METAL_DOORPIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_GLOW_DOORPIC), List.of(EgaGraphAbyss.W_GLOW_DOORPIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_FINALEXITPIC), List.of(EgaGraphAbyss.W_FINALEXITPIC), Level.WallType.WT_VICTORY),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_WATER_EXP1PIC, EgaGraphAbyss.W_WATER_EXP2PIC), List.of(EgaGraphAbyss.W_WATER_EXP1PIC, EgaGraphAbyss.W_WATER_EXP2PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_WATER_EXP2PIC, EgaGraphAbyss.W_WATER_EXP1PIC), List.of(EgaGraphAbyss.W_WATER_EXP2PIC, EgaGraphAbyss.W_WATER_EXP1PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_WATER_EXP3PIC, EgaGraphAbyss.W_WATER_EXP1PIC), List.of(EgaGraphAbyss.W_WATER_EXP3PIC, EgaGraphAbyss.W_WATER_EXP1PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_PRE_CHEATSPIC), List.of(EgaGraphAbyss.W_CHEAT_GODPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_CHEAT_WARPPIC), List.of(EgaGraphAbyss.W_CHEAT_ITEMSPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_CHEAT_FREEZEPIC), List.of(EgaGraphAbyss.W_POST_CHEATPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_SURFACE_PLAQPIC), List.of(EgaGraphAbyss.W_SURFACE_PLAQPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_WATER_GATEEW1PIC, EgaGraphAbyss.W_WATER_GATEEW2PIC), List.of(EgaGraphAbyss.W_WATER_GATENS1PIC, EgaGraphAbyss.W_WATER_GATENS2PIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphAbyss.WALL8LPIC), List.of(EgaGraphAbyss.WALL8DPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.WALL9LPIC), List.of(EgaGraphAbyss.WALL9DPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.WALL10DPIC), List.of(EgaGraphAbyss.WALL10LPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.WALL11LPIC), List.of(EgaGraphAbyss.WALL11DPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.WALL12LPIC), List.of(EgaGraphAbyss.WALL12DPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.WALL13LPIC), List.of(EgaGraphAbyss.WALL13DPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.WALL14LPIC), List.of(EgaGraphAbyss.WALL14DPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.WALL15LPIC), List.of(EgaGraphAbyss.WALL15DPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.WALL16LPIC), List.of(EgaGraphAbyss.WALL16DPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.WALL17LPIC), List.of(EgaGraphAbyss.WALL17DPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_WINDOWEWPIC), List.of(EgaGraphAbyss.W_WINDOWNSPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.WALL19LPIC), List.of(EgaGraphAbyss.WALL19DPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.WALL20LPIC), List.of(EgaGraphAbyss.WALL20DPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.WALL21LPIC), List.of(EgaGraphAbyss.WALL21DPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.WALL22LPIC), List.of(EgaGraphAbyss.WALL22DPIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphAbyss.WALL23LPIC), List.of(EgaGraphAbyss.WALL23DPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.WALL24LPIC), List.of(EgaGraphAbyss.WALL24DPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.WALL25LPIC), List.of(EgaGraphAbyss.WALL25DPIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphAbyss.WALL26LPIC), List.of(EgaGraphAbyss.WALL26DPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.WALL27LPIC), List.of(EgaGraphAbyss.WALL27DPIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphAbyss.WALL28LPIC), List.of(EgaGraphAbyss.WALL28DPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.WALL29LPIC), List.of(EgaGraphAbyss.WALL29DPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.WALL30LPIC), List.of(EgaGraphAbyss.WALL30DPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.WALL31LPIC), List.of(EgaGraphAbyss.WALL31DPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_BREATH_LWALL4PIC, EgaGraphAbyss.W_BREATH_LWALL3PIC), List.of(EgaGraphAbyss.W_BREATH_DWALL4PIC, EgaGraphAbyss.W_BREATH_DWALL3PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.W_BREATH_LWALL3PIC, EgaGraphAbyss.W_BREATH_LWALL4PIC), List.of(EgaGraphAbyss.W_BREATH_DWALL3PIC, EgaGraphAbyss.W_BREATH_DWALL4PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.MAGE_STATUEPIC), List.of(EgaGraphAbyss.MAGE_STATUEPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.ZOMBIE_STATUEPIC), List.of(EgaGraphAbyss.ZOMBIE_STATUEPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.EYE_STATUEPIC), List.of(EgaGraphAbyss.EYE_STATUEPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.NEM_STATUEPIC), List.of(EgaGraphAbyss.NEM_STATUEPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.SKELETON_STATUEPIC), List.of(EgaGraphAbyss.SKELETON_STATUEPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.SPOOK_STATUEPIC), List.of(EgaGraphAbyss.SPOOK_STATUEPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphAbyss.ORCH_STATUEPIC), List.of(EgaGraphAbyss.ORCH_STATUEPIC), Level.WallType.WT_SOLID)
        );
    }

    private GameMapsAbyss() {}
}
