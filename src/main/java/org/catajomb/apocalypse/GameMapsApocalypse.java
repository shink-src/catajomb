package org.catajomb.apocalypse;

import java.util.List;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.GameMaps;
import org.catajomb.engine.Level;

/**
 * Static map repository metadata, level palettes, and wall texture definitions for GameMapsApocalypse.
 */
public final class GameMapsApocalypse {
    public static final int[] GAME_MAPS_OFFSETS = {
            1036, 2086, 2605, 3437, 4393, 5504, 6188, 6979, 9571, 10520, 11497, 12498,
            15059, 15536, 16488, 17179, 18002, 18813, 18855
    };

    public static final List<Level.LevelInfo> GAME_MAPS_INFO_APOCALYPSE = List.of(
            new Level.LevelInfo("", EgaColor.EGA_BLUE, EgaColor.EGA_GREEN, false, false),
            new Level.LevelInfo("", EgaColor.EGA_BLACK, EgaColor.EGA_GREEN, false, false),
            new Level.LevelInfo("", EgaColor.EGA_GREEN, EgaColor.EGA_BRIGHT_RED, false, false),
            new Level.LevelInfo("", EgaColor.EGA_BRIGHT_RED, EgaColor.EGA_BLUE, false, false),
            new Level.LevelInfo("", EgaColor.EGA_BLUE, EgaColor.EGA_CYAN, false, false),
            new Level.LevelInfo("", EgaColor.EGA_BLACK, EgaColor.EGA_BRIGHT_WHITE, false, false),
            new Level.LevelInfo("", EgaColor.EGA_BRIGHT_CYAN, EgaColor.EGA_GREEN, false, false),
            new Level.LevelInfo("", EgaColor.EGA_BRIGHT_CYAN, EgaColor.EGA_BLUE, false, false),
            new Level.LevelInfo("", EgaColor.EGA_BLACK, EgaColor.EGA_GREEN, true, false),
            new Level.LevelInfo("", EgaColor.EGA_BLACK, EgaColor.EGA_BLUE, false, false),
            new Level.LevelInfo("", EgaColor.EGA_BLACK, EgaColor.EGA_BLUE, true, false),
            new Level.LevelInfo("", EgaColor.EGA_BRIGHT_RED, EgaColor.EGA_CYAN, false, false),
            new Level.LevelInfo("", EgaColor.EGA_RED, EgaColor.EGA_BLACK, false, false),
            new Level.LevelInfo("", EgaColor.EGA_BLACK, EgaColor.EGA_BLACK, false, false),
            new Level.LevelInfo("", EgaColor.EGA_BLACK, EgaColor.EGA_BLACK, false, false),
            new Level.LevelInfo("", EgaColor.EGA_BLACK, EgaColor.EGA_BLACK, false, false),
            new Level.LevelInfo("", EgaColor.EGA_BLACK, EgaColor.EGA_RED, false, false),
            new Level.LevelInfo("", EgaColor.EGA_BLACK, EgaColor.EGA_GREEN, true, false)
    );

    public static final List<Level.WallInfo> WALLS_INFO = createWallsInfo();

    public static final GameMaps.GameMapsStaticData GAME_MAPS_APOCALYPSE =
            new GameMaps.GameMapsStaticData("GAMEMAPS.APC", GAME_MAPS_OFFSETS, GAME_MAPS_INFO_APOCALYPSE, WALLS_INFO, 59, 62);

    private static List<Level.WallInfo> createWallsInfo() {
        return List.of(
                new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_OPEN),
                new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_OPEN),
                new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_OPEN),
                new Level.WallInfo(List.of(EgaGraphApocalypse.EGYPT2LIGHTPIC), List.of(EgaGraphApocalypse.EGYPT2DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.EGYPT3LIGHTPIC), List.of(EgaGraphApocalypse.EGYPT3DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.FIREWALL1PIC, EgaGraphApocalypse.FIREWALL2PIC, EgaGraphApocalypse.FIREWALL3PIC, EgaGraphApocalypse.FIREWALL4PIC), List.of(EgaGraphApocalypse.FIREWALL1PIC, EgaGraphApocalypse.FIREWALL2PIC, EgaGraphApocalypse.FIREWALL3PIC, EgaGraphApocalypse.FIREWALL4PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.FIREWALL2PIC, EgaGraphApocalypse.FIREWALL3PIC, EgaGraphApocalypse.FIREWALL4PIC, EgaGraphApocalypse.FIREWALL1PIC), List.of(EgaGraphApocalypse.FIREWALL2PIC, EgaGraphApocalypse.FIREWALL3PIC, EgaGraphApocalypse.FIREWALL4PIC, EgaGraphApocalypse.FIREWALL1PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.FIREWALL3PIC, EgaGraphApocalypse.FIREWALL4PIC, EgaGraphApocalypse.FIREWALL1PIC, EgaGraphApocalypse.FIREWALL2PIC), List.of(EgaGraphApocalypse.FIREWALL3PIC, EgaGraphApocalypse.FIREWALL4PIC, EgaGraphApocalypse.FIREWALL1PIC, EgaGraphApocalypse.FIREWALL2PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.FIREWALL4PIC, EgaGraphApocalypse.FIREWALL1PIC, EgaGraphApocalypse.FIREWALL2PIC, EgaGraphApocalypse.FIREWALL3PIC), List.of(EgaGraphApocalypse.FIREWALL4PIC, EgaGraphApocalypse.FIREWALL1PIC, EgaGraphApocalypse.FIREWALL2PIC, EgaGraphApocalypse.FIREWALL3PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.NEMESISPIC), List.of(EgaGraphApocalypse.NEMESISPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.ALTARLEFTPIC), List.of(EgaGraphApocalypse.ALTARLEFTPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.ALTARRIGHTPIC), List.of(EgaGraphApocalypse.ALTARRIGHTPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.TEMPLEWALLLIGHTPIC), List.of(EgaGraphApocalypse.TEMPLEWALLDARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.TORCHWALL1PIC, EgaGraphApocalypse.TORCHWALL2PIC), List.of(EgaGraphApocalypse.TORCHWALL1PIC, EgaGraphApocalypse.TORCHWALL2PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.TORCHWALL2PIC, EgaGraphApocalypse.TORCHWALL1PIC), List.of(EgaGraphApocalypse.TORCHWALL2PIC, EgaGraphApocalypse.TORCHWALL1PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.BRNBRKLIGHTPIC), List.of(EgaGraphApocalypse.BRNBRKDARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.BRNBRKEMLIGHTPIC), List.of(EgaGraphApocalypse.BRNBRKEMDARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.IRONGATEPIC), List.of(EgaGraphApocalypse.IRONGATEPIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphApocalypse.BRNFLGLIGHTPIC), List.of(EgaGraphApocalypse.BRNFLGDARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.BRNFLGWINDOWLIGHTPIC), List.of(EgaGraphApocalypse.BRNFLGWINDOWDARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.BRNFLGVINELIGHTPIC), List.of(EgaGraphApocalypse.BRNFLGVINEDARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.BRNFLGDMGLIGHTPIC), List.of(EgaGraphApocalypse.BRNFLGDMGDARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.SPACEDMG1LIGHTPIC), List.of(EgaGraphApocalypse.SPACEDMG1DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.SPACEDMG2LIGHTPIC), List.of(EgaGraphApocalypse.SPACEDMG2DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.SPACE1LIGHTPIC), List.of(EgaGraphApocalypse.SPACE1DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.SPACE2LIGHTPIC), List.of(EgaGraphApocalypse.SPACE2DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.SPACE3LIGHTPIC), List.of(EgaGraphApocalypse.SPACE3DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.SPACE4LIGHTPIC), List.of(EgaGraphApocalypse.SPACE4DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.SPACE5LIGHTPIC), List.of(EgaGraphApocalypse.SPACE5DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.SPACE6LIGHTPIC), List.of(EgaGraphApocalypse.SPACE6DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.SPACE7LIGHTPIC), List.of(EgaGraphApocalypse.SPACE7DARKPIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphApocalypse.SPACE8LIGHTPIC), List.of(EgaGraphApocalypse.SPACE8DARKPIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_OPEN),
                new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_OPEN),
                new Level.WallInfo(List.of(EgaGraphApocalypse.SPACE10LIGHTPIC), List.of(EgaGraphApocalypse.SPACE10DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.RUSTDOORLIGHTPIC), List.of(EgaGraphApocalypse.RUSTDOORDARKPIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphApocalypse.SPACE11LIGHTPIC), List.of(EgaGraphApocalypse.SPACE11DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.SPACE12LIGHTPIC), List.of(EgaGraphApocalypse.SPACE12DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.SPACE13LIGHTPIC), List.of(EgaGraphApocalypse.SPACE13DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.SPACE14LIGHTPIC), List.of(EgaGraphApocalypse.SPACE14DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.SPACEDMG5LIGHTPIC), List.of(EgaGraphApocalypse.SPACEDMG5DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.SPACEDMG6LIGHTPIC), List.of(EgaGraphApocalypse.SPACEDMG6DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.TAP1PIC), List.of(EgaGraphApocalypse.TAP1PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.TAP2PIC), List.of(EgaGraphApocalypse.TAP2PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.ENDPIC), List.of(EgaGraphApocalypse.ENDPIC), Level.WallType.WT_VICTORY),
                new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_OPEN),
                new Level.WallInfo(List.of(EgaGraphApocalypse.SPCDOOR1LIGHTPIC), List.of(EgaGraphApocalypse.SPCDOOR1DARKPIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphApocalypse.SPCDOOR2LIGHTPIC), List.of(EgaGraphApocalypse.SPCDOOR2DARKPIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphApocalypse.SPCDOOR3LIGHTPIC), List.of(EgaGraphApocalypse.SPCDOOR3DARKPIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphApocalypse.SPCDOOR4LIGHTPIC), List.of(EgaGraphApocalypse.SPCDOOR4DARKPIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphApocalypse.COLUMNSLIGHTPIC), List.of(EgaGraphApocalypse.COLUMNSDARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.DEMONSTATUELIGHTPIC), List.of(EgaGraphApocalypse.DEMONSTATUEDARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_OPEN),
                new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_OPEN),
                new Level.WallInfo(List.of(EgaGraphApocalypse.TROLLSTATUELIGHTPIC), List.of(EgaGraphApocalypse.TROLLSTATUEDARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.BRNDMGVINELIGHTPIC), List.of(EgaGraphApocalypse.BRNDMGVINEDARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.TAP3PIC), List.of(EgaGraphApocalypse.TAP3PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.HORNDOORPIC), List.of(EgaGraphApocalypse.HORNDOORPIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphApocalypse.RUNEDOORPIC), List.of(EgaGraphApocalypse.RUNEDOORPIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphApocalypse.EXP_WALL_1PIC, EgaGraphApocalypse.EXP_WALL_2PIC, EgaGraphApocalypse.EXP_WALL_3PIC), List.of(EgaGraphApocalypse.EXP_WALL_1PIC, EgaGraphApocalypse.EXP_WALL_2PIC, EgaGraphApocalypse.EXP_WALL_3PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.EXP_WALL_2PIC, EgaGraphApocalypse.EXP_WALL_3PIC, EgaGraphApocalypse.EXP_WALL_1PIC), List.of(EgaGraphApocalypse.EXP_WALL_2PIC, EgaGraphApocalypse.EXP_WALL_3PIC, EgaGraphApocalypse.EXP_WALL_1PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.EXP_WALL_3PIC, EgaGraphApocalypse.EXP_WALL_1PIC, EgaGraphApocalypse.EXP_WALL_2PIC), List.of(EgaGraphApocalypse.EXP_WALL_3PIC, EgaGraphApocalypse.EXP_WALL_1PIC, EgaGraphApocalypse.EXP_WALL_2PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.WATER_EXP_WALL_1PIC, EgaGraphApocalypse.WATER_EXP_WALL_2PIC, EgaGraphApocalypse.WATER_EXP_WALL_3PIC), List.of(EgaGraphApocalypse.WATER_EXP_WALL_1PIC, EgaGraphApocalypse.WATER_EXP_WALL_2PIC, EgaGraphApocalypse.WATER_EXP_WALL_3PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.WATER_EXP_WALL_2PIC, EgaGraphApocalypse.WATER_EXP_WALL_3PIC, EgaGraphApocalypse.WATER_EXP_WALL_1PIC), List.of(EgaGraphApocalypse.WATER_EXP_WALL_2PIC, EgaGraphApocalypse.WATER_EXP_WALL_3PIC, EgaGraphApocalypse.WATER_EXP_WALL_1PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.WATER_EXP_WALL_3PIC, EgaGraphApocalypse.WATER_EXP_WALL_1PIC, EgaGraphApocalypse.WATER_EXP_WALL_2PIC), List.of(EgaGraphApocalypse.WATER_EXP_WALL_3PIC, EgaGraphApocalypse.WATER_EXP_WALL_1PIC, EgaGraphApocalypse.WATER_EXP_WALL_2PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.IRONDMGLIGHTPIC), List.of(EgaGraphApocalypse.IRONDMGDARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.IRONLIGHTPIC), List.of(EgaGraphApocalypse.IRONDARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_OPEN),
                new Level.WallInfo(List.of(EgaGraphApocalypse.TROLLBLOODYLIGHTPIC), List.of(EgaGraphApocalypse.TROLLBLOODYDARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.TROLLLIGHTPIC), List.of(EgaGraphApocalypse.TROLLDARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_INVISIBLE_WALL),
                new Level.WallInfo(List.of(EgaGraphApocalypse.STONEDOORLIGHTPIC), List.of(EgaGraphApocalypse.STONEDOORDARKPIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_OPEN),
                new Level.WallInfo(List.of(EgaGraphApocalypse.IRONWTR1LIGHTPIC, EgaGraphApocalypse.IRONWTR2LIGHTPIC, EgaGraphApocalypse.IRONWTR3LIGHTPIC), List.of(EgaGraphApocalypse.IRONWTR1DARKPIC, EgaGraphApocalypse.IRONWTR2DARKPIC, EgaGraphApocalypse.IRONWTR3DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.IRONWTR2LIGHTPIC, EgaGraphApocalypse.IRONWTR3LIGHTPIC, EgaGraphApocalypse.IRONWTR1LIGHTPIC), List.of(EgaGraphApocalypse.IRONWTR2DARKPIC, EgaGraphApocalypse.IRONWTR3DARKPIC, EgaGraphApocalypse.IRONWTR1DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.IRONWTR3LIGHTPIC, EgaGraphApocalypse.IRONWTR1LIGHTPIC, EgaGraphApocalypse.IRONWTR2LIGHTPIC), List.of(EgaGraphApocalypse.IRONWTR3DARKPIC, EgaGraphApocalypse.IRONWTR1DARKPIC, EgaGraphApocalypse.IRONWTR2DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.RUSTWTR1LIGHTPIC, EgaGraphApocalypse.RUSTWTR2LIGHTPIC, EgaGraphApocalypse.RUSTWTR3LIGHTPIC), List.of(EgaGraphApocalypse.RUSTWTR1DARKPIC, EgaGraphApocalypse.RUSTWTR2DARKPIC, EgaGraphApocalypse.RUSTWTR3DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.RUSTWTR2LIGHTPIC, EgaGraphApocalypse.RUSTWTR3LIGHTPIC, EgaGraphApocalypse.RUSTWTR1LIGHTPIC), List.of(EgaGraphApocalypse.RUSTWTR2DARKPIC, EgaGraphApocalypse.RUSTWTR3DARKPIC, EgaGraphApocalypse.RUSTWTR1DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.RUSTWTR3LIGHTPIC, EgaGraphApocalypse.RUSTWTR1LIGHTPIC, EgaGraphApocalypse.RUSTWTR2LIGHTPIC), List.of(EgaGraphApocalypse.RUSTWTR3DARKPIC, EgaGraphApocalypse.RUSTWTR1DARKPIC, EgaGraphApocalypse.RUSTWTR2DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.CEMETARYLIGHTPIC), List.of(EgaGraphApocalypse.CEMETARYDARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_OPEN),
                new Level.WallInfo(List.of(EgaGraphApocalypse.WGRATE1LIGHTPIC, EgaGraphApocalypse.WGRATE2LIGHTPIC, EgaGraphApocalypse.WGRATE3LIGHTPIC), List.of(EgaGraphApocalypse.WGRATE1DARKPIC, EgaGraphApocalypse.WGRATE2DARKPIC, EgaGraphApocalypse.WGRATE3DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.WGRATE2LIGHTPIC, EgaGraphApocalypse.WGRATE3LIGHTPIC, EgaGraphApocalypse.WGRATE1LIGHTPIC), List.of(EgaGraphApocalypse.WGRATE2DARKPIC, EgaGraphApocalypse.WGRATE3DARKPIC, EgaGraphApocalypse.WGRATE1DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.WGRATE3LIGHTPIC, EgaGraphApocalypse.WGRATE1LIGHTPIC, EgaGraphApocalypse.WGRATE2LIGHTPIC), List.of(EgaGraphApocalypse.WGRATE3DARKPIC, EgaGraphApocalypse.WGRATE1DARKPIC, EgaGraphApocalypse.WGRATE2DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.MAS_WIN_LIGHTPIC), List.of(EgaGraphApocalypse.MAS_WIN_DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.MAS_DOOR_LIGHTPIC), List.of(EgaGraphApocalypse.MAS_DOOR_DARKPIC), Level.WallType.WT_DOOR),
                new Level.WallInfo(List.of(EgaGraphApocalypse.MAS_VINE1_LIGHTPIC), List.of(EgaGraphApocalypse.MAS_VINE1_DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphApocalypse.MAS_VINE2_LIGHTPIC), List.of(EgaGraphApocalypse.MAS_VINE2_DARKPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_OPEN),
                new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_OPEN),
                new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_OPEN),
                new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_OPEN),
                new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_OPEN),
                new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_OPEN),
                new Level.WallInfo(List.of(EgaGraphApocalypse.SGRATEPIC), List.of(EgaGraphApocalypse.SGRATEPIC), Level.WallType.WT_DOOR)
        );
    }

    private GameMapsApocalypse() {}
}
