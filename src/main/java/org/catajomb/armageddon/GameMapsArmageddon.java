package org.catajomb.armageddon;

import java.util.List;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.GameMaps;
import org.catajomb.engine.Level;

/**
 * Static map repository metadata, level palettes, and wall texture definitions for GameMapsArmageddon.
 */
public final class GameMapsArmageddon {
    public static final int[] GAME_MAPS_OFFSETS = {
            1120, 2353, 3366, 4537, 5662, 6754, 7734, 8865, 9788, 10860, 11812, 12725,
            14221, 15502, 16521, 17060, 17611, 17653
    };

    public static final List<Level.LevelInfo> GAME_MAPS_INFO_ARMAGEDDON = List.of(
            new Level.LevelInfo("", EgaColor.EGA_BLACK, EgaColor.EGA_BRIGHT_RED, true, true),
            new Level.LevelInfo("", EgaColor.EGA_BLACK, EgaColor.EGA_BLACK, true, false),
            new Level.LevelInfo("", EgaColor.EGA_BLUE, EgaColor.EGA_GREEN, false, false),
            new Level.LevelInfo("", EgaColor.EGA_BRIGHT_BLUE, EgaColor.EGA_GREEN, false, false),
            new Level.LevelInfo("", EgaColor.EGA_BLACK, EgaColor.EGA_RED, false, false),
            new Level.LevelInfo("", EgaColor.EGA_BLUE, EgaColor.EGA_BRIGHT_RED, false, false),
            new Level.LevelInfo("", EgaColor.EGA_BRIGHT_RED, EgaColor.EGA_RED, false, false),
            new Level.LevelInfo("", EgaColor.EGA_BLACK, EgaColor.EGA_BROWN, false, false),
            new Level.LevelInfo("", EgaColor.EGA_BLUE, EgaColor.EGA_BROWN, false, false),
            new Level.LevelInfo("", EgaColor.EGA_BRIGHT_CYAN, EgaColor.EGA_RED, false, false),
            new Level.LevelInfo("", EgaColor.EGA_BLACK, EgaColor.EGA_RED, false, false),
            new Level.LevelInfo("", EgaColor.EGA_BLACK, EgaColor.EGA_BRIGHT_WHITE, false, false),
            new Level.LevelInfo("", EgaColor.EGA_BLACK, EgaColor.EGA_BLUE, false, false),
            new Level.LevelInfo("", EgaColor.EGA_BLUE, EgaColor.EGA_BRIGHT_BLUE, false, false),
            new Level.LevelInfo("", EgaColor.EGA_BLACK, EgaColor.EGA_RED, false, false),
            new Level.LevelInfo("", EgaColor.EGA_BLACK, EgaColor.EGA_RED, false, false),
            new Level.LevelInfo("", EgaColor.EGA_BLUE, EgaColor.EGA_GREEN, false, false)
    );

    public static final List<Level.WallInfo> WALLS_INFO = createWallsInfo();

    public static final GameMaps.GameMapsStaticData GAME_MAPS_ARMAGEDDON =
            new GameMaps.GameMapsStaticData("GAMEMAPS.ARM", GAME_MAPS_OFFSETS, GAME_MAPS_INFO_ARMAGEDDON, WALLS_INFO, 59, 62);

    private static List<Level.WallInfo> createWallsInfo() {
        return List.of(
                new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_OPEN),
                new Level.WallInfo(List.of(EgaGraphArmageddon.CRYSTAL_LIGHT_1PIC, EgaGraphArmageddon.CRYSTAL_LIGHT_2PIC, EgaGraphArmageddon.CRYSTAL_LIGHT_3PIC, EgaGraphArmageddon.CRYSTAL_LIGHT_4PIC), List.of(EgaGraphArmageddon.CRYSTAL_DARK_1PIC, EgaGraphArmageddon.CRYSTAL_DARK_2PIC, EgaGraphArmageddon.CRYSTAL_DARK_3PIC, EgaGraphArmageddon.CRYSTAL_DARK_4PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.CRYSTAL_LIGHT_2PIC, EgaGraphArmageddon.CRYSTAL_LIGHT_3PIC, EgaGraphArmageddon.CRYSTAL_LIGHT_4PIC, EgaGraphArmageddon.CRYSTAL_LIGHT_1PIC), List.of(EgaGraphArmageddon.CRYSTAL_DARK_2PIC, EgaGraphArmageddon.CRYSTAL_DARK_3PIC, EgaGraphArmageddon.CRYSTAL_DARK_4PIC, EgaGraphArmageddon.CRYSTAL_DARK_1PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.CRYSTAL_LIGHT_3PIC, EgaGraphArmageddon.CRYSTAL_LIGHT_4PIC, EgaGraphArmageddon.CRYSTAL_LIGHT_1PIC, EgaGraphArmageddon.CRYSTAL_LIGHT_2PIC), List.of(EgaGraphArmageddon.CRYSTAL_DARK_3PIC, EgaGraphArmageddon.CRYSTAL_DARK_4PIC, EgaGraphArmageddon.CRYSTAL_DARK_1PIC, EgaGraphArmageddon.CRYSTAL_DARK_2PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.CRYSTAL_LIGHT_4PIC, EgaGraphArmageddon.CRYSTAL_LIGHT_1PIC, EgaGraphArmageddon.CRYSTAL_LIGHT_2PIC, EgaGraphArmageddon.CRYSTAL_LIGHT_3PIC), List.of(EgaGraphArmageddon.CRYSTAL_DARK_4PIC, EgaGraphArmageddon.CRYSTAL_DARK_1PIC, EgaGraphArmageddon.CRYSTAL_DARK_2PIC, EgaGraphArmageddon.CRYSTAL_DARK_3PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.FIRE_WALL_1PIC, EgaGraphArmageddon.FIRE_WALL_2PIC, EgaGraphArmageddon.FIRE_WALL_3PIC, EgaGraphArmageddon.FIRE_WALL_4PIC), List.of(EgaGraphArmageddon.FIRE_WALL_1PIC, EgaGraphArmageddon.FIRE_WALL_2PIC, EgaGraphArmageddon.FIRE_WALL_3PIC, EgaGraphArmageddon.FIRE_WALL_4PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.FIRE_WALL_2PIC, EgaGraphArmageddon.FIRE_WALL_3PIC, EgaGraphArmageddon.FIRE_WALL_4PIC, EgaGraphArmageddon.FIRE_WALL_1PIC), List.of(EgaGraphArmageddon.FIRE_WALL_2PIC, EgaGraphArmageddon.FIRE_WALL_3PIC, EgaGraphArmageddon.FIRE_WALL_4PIC, EgaGraphArmageddon.FIRE_WALL_1PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.FIRE_WALL_3PIC, EgaGraphArmageddon.FIRE_WALL_4PIC, EgaGraphArmageddon.FIRE_WALL_1PIC, EgaGraphArmageddon.FIRE_WALL_2PIC), List.of(EgaGraphArmageddon.FIRE_WALL_3PIC, EgaGraphArmageddon.FIRE_WALL_4PIC, EgaGraphArmageddon.FIRE_WALL_1PIC, EgaGraphArmageddon.FIRE_WALL_2PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.FIRE_WALL_4PIC, EgaGraphArmageddon.FIRE_WALL_1PIC, EgaGraphArmageddon.FIRE_WALL_2PIC, EgaGraphArmageddon.FIRE_WALL_3PIC), List.of(EgaGraphArmageddon.FIRE_WALL_4PIC, EgaGraphArmageddon.FIRE_WALL_1PIC, EgaGraphArmageddon.FIRE_WALL_2PIC, EgaGraphArmageddon.FIRE_WALL_3PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.BRN_STONE_GATEPIC), List.of(EgaGraphArmageddon.BRN_STONE_GATEPIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphArmageddon.BRN_STONE_WALL_1PIC), List.of(EgaGraphArmageddon.BRN_STONE_WALL_2PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.KUDZU_WEAK_LIGHTPIC), List.of(EgaGraphArmageddon.KUDZU_WEAK_DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.KUDZU_LIGHT_WALLPIC), List.of(EgaGraphArmageddon.KUDZU_DARK_WALLPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.HEDGE_WALLPIC), List.of(EgaGraphArmageddon.HEDGE_WALLPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.HEDGE_EYESPIC), List.of(EgaGraphArmageddon.HEDGE_EYESPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.W_GEN_DOOR1PIC), List.of(EgaGraphArmageddon.W_GEN_DOOR1PIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphArmageddon.BRN_WINDOW_LIGHTPIC), List.of(EgaGraphArmageddon.BRN_WINDOW_DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.ALTAR_LEFTPIC), List.of(EgaGraphArmageddon.ALTAR_LEFTPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.ALTAR_RIGHTPIC), List.of(EgaGraphArmageddon.ALTAR_RIGHTPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.GRAY_LIGHT_WALLPIC), List.of(EgaGraphArmageddon.GRAY_DARK_WALLPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.GRAY_LIGHT_SIGNPIC), List.of(EgaGraphArmageddon.GRAY_DARK_SIGNPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.MANICLE_LIGHT_WALLPIC), List.of(EgaGraphArmageddon.MANICLE_DARK_WALLPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.MANICLE_LIGHT_BLOODYPIC), List.of(EgaGraphArmageddon.MANICLE_DARK_BLOODYPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.LIGHT_CURTAIN_WINDOWPIC), List.of(EgaGraphArmageddon.DARK_CURTAIN_WINDOWPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.LIGHT_CURTAIN_WALLPIC), List.of(EgaGraphArmageddon.DARK_CURTAIN_WALLPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.BRN_LIGHT_SIGNPIC), List.of(EgaGraphArmageddon.BRN_DARK_SIGNPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.LIGHT_STONE_WALLPIC), List.of(EgaGraphArmageddon.DARK_STONE_WALLPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.W_GEN_DOOR2PIC), List.of(EgaGraphArmageddon.W_GEN_DOOR2PIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphArmageddon.TROLL_LIGHT_STONEPIC), List.of(EgaGraphArmageddon.TROLL_DARK_STONEPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.BRN_FLAGSTONE_LIGHT_2PIC), List.of(EgaGraphArmageddon.BRN_FLAGSTONE_DARK_2PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.W_CRYSTAL_DOORPIC), List.of(EgaGraphArmageddon.W_CRYSTAL_DOORPIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphArmageddon.DMG_BRN_FSTN_LTPIC), List.of(EgaGraphArmageddon.DMG_BRN_FSTN_DKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.RUST_METAL_LIGHTPIC), List.of(EgaGraphArmageddon.RUST_METAL_DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.GRAY_METAL_LIGHTPIC), List.of(EgaGraphArmageddon.GRAY_METAL_DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.WEAK_STONE_LIGHTPIC), List.of(EgaGraphArmageddon.WEAK_STONE_DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.DMG_FIN_FSTN_LTPIC), List.of(EgaGraphArmageddon.DMG_FIN_FSTN_DKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.WEAK_GRAY_RFGSTN_LIGHTPIC), List.of(EgaGraphArmageddon.WEAK_GRAY_RFGSTN_DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_OPEN),
                new Level.WallInfo(List.of(EgaGraphArmageddon.WEAK_CRYSTAL_LIGHTPIC), List.of(EgaGraphArmageddon.WEAK_CRYSTAL_DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.RED_MUD_LIGHTPIC), List.of(EgaGraphArmageddon.BRN_MUD_DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.STEEL_DOOR1PIC), List.of(EgaGraphArmageddon.STEEL_DOOR1PIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphArmageddon.RED_MUD_WEAK_LIGHTPIC), List.of(EgaGraphArmageddon.BRN_MUD_WEAK_DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.STEEL_DOOR2PIC), List.of(EgaGraphArmageddon.STEEL_DOOR2PIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphArmageddon.HORN_DOORPIC), List.of(EgaGraphArmageddon.HORN_DOORPIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphArmageddon.TROLL_BLOODY_LT_STONEPIC), List.of(EgaGraphArmageddon.TROLL_BLOODY_DK_STONEPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.CLOSED_DOOR_1PIC), List.of(EgaGraphArmageddon.CLOSED_DOOR_1PIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphArmageddon.GRY_DOOR_LTPIC), List.of(EgaGraphArmageddon.GRY_DOOR_DKPIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphArmageddon.BRN_DOOR_LTPIC), List.of(EgaGraphArmageddon.BRN_DOOR_DKPIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphArmageddon.GRY_FGSTN_LTPIC), List.of(EgaGraphArmageddon.GRY_FGSTN_DKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.DOOR_2PIC), List.of(EgaGraphArmageddon.DOOR_2PIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphArmageddon.WATER_LIGHT_WEAK_1PIC, EgaGraphArmageddon.WATER_LIGHT_WEAK_2PIC, EgaGraphArmageddon.WATER_LIGHT_WEAK_3PIC), List.of(EgaGraphArmageddon.WATER_DARK_WEAK_1PIC, EgaGraphArmageddon.WATER_DARK_WEAK_2PIC, EgaGraphArmageddon.WATER_DARK_WEAK_3PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.WATER_LIGHT_WEAK_2PIC, EgaGraphArmageddon.WATER_LIGHT_WEAK_3PIC, EgaGraphArmageddon.WATER_LIGHT_WEAK_1PIC), List.of(EgaGraphArmageddon.WATER_DARK_WEAK_2PIC, EgaGraphArmageddon.WATER_DARK_WEAK_3PIC, EgaGraphArmageddon.WATER_DARK_WEAK_1PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.WATER_LIGHT_WEAK_3PIC, EgaGraphArmageddon.WATER_LIGHT_WEAK_1PIC, EgaGraphArmageddon.WATER_LIGHT_WEAK_2PIC), List.of(EgaGraphArmageddon.WATER_DARK_WEAK_3PIC, EgaGraphArmageddon.WATER_DARK_WEAK_1PIC, EgaGraphArmageddon.WATER_DARK_WEAK_2PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.WATER_LIGHT_1PIC, EgaGraphArmageddon.WATER_LIGHT_2PIC, EgaGraphArmageddon.WATER_LIGHT_3PIC), List.of(EgaGraphArmageddon.WATER_DARK_1PIC, EgaGraphArmageddon.WATER_DARK_2PIC, EgaGraphArmageddon.WATER_DARK_3PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.WATER_LIGHT_2PIC, EgaGraphArmageddon.WATER_LIGHT_3PIC, EgaGraphArmageddon.WATER_LIGHT_1PIC), List.of(EgaGraphArmageddon.WATER_DARK_2PIC, EgaGraphArmageddon.WATER_DARK_3PIC, EgaGraphArmageddon.WATER_DARK_1PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.WATER_LIGHT_3PIC, EgaGraphArmageddon.WATER_LIGHT_1PIC, EgaGraphArmageddon.WATER_LIGHT_2PIC), List.of(EgaGraphArmageddon.WATER_DARK_3PIC, EgaGraphArmageddon.WATER_DARK_1PIC, EgaGraphArmageddon.WATER_DARK_2PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.LIGHT_BREATH_1PIC, EgaGraphArmageddon.LIGHT_BREATH_2PIC, EgaGraphArmageddon.LIGHT_BREATH_3PIC), List.of(EgaGraphArmageddon.DARK_BREATH_1PIC, EgaGraphArmageddon.DARK_BREATH_2PIC, EgaGraphArmageddon.DARK_BREATH_3PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.LIGHT_BREATH_2PIC, EgaGraphArmageddon.LIGHT_BREATH_3PIC, EgaGraphArmageddon.LIGHT_BREATH_1PIC), List.of(EgaGraphArmageddon.DARK_BREATH_2PIC, EgaGraphArmageddon.DARK_BREATH_3PIC, EgaGraphArmageddon.DARK_BREATH_1PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.LIGHT_BREATH_3PIC, EgaGraphArmageddon.LIGHT_BREATH_1PIC, EgaGraphArmageddon.LIGHT_BREATH_2PIC), List.of(EgaGraphArmageddon.DARK_BREATH_3PIC, EgaGraphArmageddon.DARK_BREATH_1PIC, EgaGraphArmageddon.DARK_BREATH_2PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.EXP_WALL_1PIC, EgaGraphArmageddon.EXP_WALL_2PIC, EgaGraphArmageddon.EXP_WALL_3PIC), List.of(EgaGraphArmageddon.EXP_WALL_1PIC, EgaGraphArmageddon.EXP_WALL_2PIC, EgaGraphArmageddon.EXP_WALL_3PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.EXP_WALL_2PIC, EgaGraphArmageddon.EXP_WALL_3PIC, EgaGraphArmageddon.EXP_WALL_1PIC), List.of(EgaGraphArmageddon.EXP_WALL_2PIC, EgaGraphArmageddon.EXP_WALL_3PIC, EgaGraphArmageddon.EXP_WALL_1PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.EXP_WALL_3PIC, EgaGraphArmageddon.EXP_WALL_1PIC, EgaGraphArmageddon.EXP_WALL_2PIC), List.of(EgaGraphArmageddon.EXP_WALL_3PIC, EgaGraphArmageddon.EXP_WALL_1PIC, EgaGraphArmageddon.EXP_WALL_2PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.WATER_EXP_WALL_1PIC, EgaGraphArmageddon.WATER_EXP_WALL_2PIC, EgaGraphArmageddon.WATER_EXP_WALL_3PIC), List.of(EgaGraphArmageddon.WATER_EXP_WALL_1PIC, EgaGraphArmageddon.WATER_EXP_WALL_2PIC, EgaGraphArmageddon.WATER_EXP_WALL_3PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.WATER_EXP_WALL_2PIC, EgaGraphArmageddon.WATER_EXP_WALL_3PIC, EgaGraphArmageddon.WATER_EXP_WALL_1PIC), List.of(EgaGraphArmageddon.WATER_EXP_WALL_2PIC, EgaGraphArmageddon.WATER_EXP_WALL_3PIC, EgaGraphArmageddon.WATER_EXP_WALL_1PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.WATER_EXP_WALL_3PIC, EgaGraphArmageddon.WATER_EXP_WALL_1PIC, EgaGraphArmageddon.WATER_EXP_WALL_2PIC), List.of(EgaGraphArmageddon.WATER_EXP_WALL_3PIC, EgaGraphArmageddon.WATER_EXP_WALL_1PIC, EgaGraphArmageddon.WATER_EXP_WALL_2PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.FINALWALLPIC), List.of(EgaGraphArmageddon.FINALWALLPIC), Level.WallType.WT_VICTORY),
                new Level.WallInfo(List.of(EgaGraphArmageddon.LT_SKEL1PIC), List.of(EgaGraphArmageddon.LT_SKEL1PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.DK_SKEL1PIC), List.of(EgaGraphArmageddon.DK_SKEL1PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.LT_SKEL2PIC), List.of(EgaGraphArmageddon.LT_SKEL2PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.DK_SKEL2PIC), List.of(EgaGraphArmageddon.DK_SKEL2PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_INVISIBLE_WALL),
                new Level.WallInfo(List.of(EgaGraphArmageddon.TAP_1PIC), List.of(EgaGraphArmageddon.TAP_1PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.TAP_2PIC), List.of(EgaGraphArmageddon.TAP_2PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.TAP_3PIC), List.of(EgaGraphArmageddon.TAP_3PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.TAP_4PIC), List.of(EgaGraphArmageddon.TAP_4PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.TAP_5PIC), List.of(EgaGraphArmageddon.TAP_5PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphArmageddon.WATER_DOOR1_PIC, EgaGraphArmageddon.WATER_DOOR2_PIC), List.of(EgaGraphArmageddon.WATER_DOOR1_PIC, EgaGraphArmageddon.WATER_DOOR2_PIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphArmageddon.WATER_DOOR2_PIC, EgaGraphArmageddon.WATER_DOOR1_PIC), List.of(EgaGraphArmageddon.WATER_DOOR2_PIC, EgaGraphArmageddon.WATER_DOOR1_PIC), Level.WallType.WT_DOOR)
        );
    }

    private GameMapsArmageddon() {}
}
