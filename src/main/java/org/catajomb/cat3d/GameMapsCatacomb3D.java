package org.catajomb.cat3d;

import java.util.List;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.GameMaps;
import org.catajomb.engine.Level;

/**
 * Static map repository metadata, level palettes, and wall texture definitions for GameMapsCatacomb3D.
 */
public final class GameMapsCatacomb3D {
    public static final int[] GAME_MAPS_OFFSETS = {
            389, 851, 1568, 2159, 2829, 3490, 4271, 5023, 5316, 6018, 6753, 7416,
            8331, 9151, 9848, 10558, 11353, 11948, 12682, 14246, 14288
    };

    public static final List<Level.LevelInfo> GAME_MAPS_INFO_CATACOMB3D_V100 = List.of(
            new Level.LevelInfo("The Approach", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Grelminar's Keep", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Ground Floor", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Second Floor", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Third Floor", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Tower One", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Tower Two", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Secret Halls", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Access Floor", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("The Dungeon", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Lower Dungeon", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Catacomb", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Lower Reaches", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("The Warrens", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Hidden Caverns", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("The Fens of Insanity", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Chaos Corridors", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("The Labyrinth", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Halls of Blood", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Grelminar's Lair", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false)
    );

    public static final List<Level.LevelInfo> GAME_MAPS_INFO_CATACOMB3D_V122 = List.of(
            new Level.LevelInfo("The Approach", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Nemesis's Keep", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Ground Floor", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Second Floor", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Third Floor", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Tower One", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Tower Two", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Secret Halls", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Access Floor", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("The Dungeon", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Lower Dungeon", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Catacomb", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Lower Reaches", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("The Warrens", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Hidden Caverns", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("The Fens of Insanity", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Chaos Corridors", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("The Labyrinth", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Halls of Blood", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false),
            new Level.LevelInfo("Nemesis's Lair", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY, false, false)
    );

    public static final List<Level.WallInfo> WALLS_INFO = createWallsInfo();

    public static final GameMaps.GameMapsStaticData GAME_MAPS_CATACOMB3D_V100 =
            new GameMaps.GameMapsStaticData("GAMEMAPS.C3D", GAME_MAPS_OFFSETS, GAME_MAPS_INFO_CATACOMB3D_V100, WALLS_INFO, 15, 15);
    public static final GameMaps.GameMapsStaticData GAME_MAPS_CATACOMB3D_V122 =
            new GameMaps.GameMapsStaticData("GAMEMAPS.C3D", GAME_MAPS_OFFSETS, GAME_MAPS_INFO_CATACOMB3D_V122, WALLS_INFO, 15, 15);

    private static List<Level.WallInfo> createWallsInfo() {
        return List.of(
                new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_OPEN),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.WALL1LPIC), List.of(EgaGraphCatacomb3D.WALL1DPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.WALL2LPIC), List.of(EgaGraphCatacomb3D.WALL2DPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.WALL3LPIC), List.of(EgaGraphCatacomb3D.WALL3DPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.WALL4LPIC), List.of(EgaGraphCatacomb3D.WALL4DPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.WALL5LPIC), List.of(EgaGraphCatacomb3D.WALL5DPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.WALL6LPIC), List.of(EgaGraphCatacomb3D.WALL6DPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.WALL7LPIC), List.of(EgaGraphCatacomb3D.WALL7DPIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.WALL1LPIC), List.of(EgaGraphCatacomb3D.WALL1DPIC), Level.WallType.WT_DESTRUCTABLE),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.WALL2LPIC), List.of(EgaGraphCatacomb3D.WALL2DPIC), Level.WallType.WT_DESTRUCTABLE),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.WALL3LPIC), List.of(EgaGraphCatacomb3D.WALL3DPIC), Level.WallType.WT_DESTRUCTABLE),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.WALL4LPIC), List.of(EgaGraphCatacomb3D.WALL4DPIC), Level.WallType.WT_DESTRUCTABLE),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.WALL5LPIC), List.of(EgaGraphCatacomb3D.WALL5DPIC), Level.WallType.WT_DESTRUCTABLE),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.WALL6LPIC), List.of(EgaGraphCatacomb3D.WALL6DPIC), Level.WallType.WT_DESTRUCTABLE),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.WALL7LPIC), List.of(EgaGraphCatacomb3D.WALL7DPIC), Level.WallType.WT_DESTRUCTABLE),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.EXPWALL1PIC), List.of(EgaGraphCatacomb3D.EXPWALL1PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.EXPWALL2PIC), List.of(EgaGraphCatacomb3D.EXPWALL2PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.EXPWALL3PIC), List.of(EgaGraphCatacomb3D.EXPWALL3PIC), Level.WallType.WT_SOLID),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.RDOOR1PIC, EgaGraphCatacomb3D.RDOOR2PIC), List.of(EgaGraphCatacomb3D.RDOOR1PIC, EgaGraphCatacomb3D.RDOOR2PIC), Level.WallType.WT_DOOR_RED_KEY_REQUIRED),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.RDOOR2PIC, EgaGraphCatacomb3D.RDOOR1PIC), List.of(EgaGraphCatacomb3D.RDOOR2PIC, EgaGraphCatacomb3D.RDOOR1PIC), Level.WallType.WT_DOOR_RED_KEY_REQUIRED),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.RDOOR1PIC, EgaGraphCatacomb3D.RDOOR2PIC), List.of(EgaGraphCatacomb3D.RDOOR1PIC, EgaGraphCatacomb3D.RDOOR2PIC), Level.WallType.WT_DOOR_RED_KEY_REQUIRED),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.RDOOR2PIC, EgaGraphCatacomb3D.RDOOR1PIC), List.of(EgaGraphCatacomb3D.RDOOR2PIC, EgaGraphCatacomb3D.RDOOR1PIC), Level.WallType.WT_DOOR_RED_KEY_REQUIRED),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.YDOOR1PIC, EgaGraphCatacomb3D.YDOOR2PIC), List.of(EgaGraphCatacomb3D.YDOOR1PIC, EgaGraphCatacomb3D.YDOOR2PIC), Level.WallType.WT_DOOR_YELLOW_KEY_REQUIRED),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.YDOOR2PIC, EgaGraphCatacomb3D.YDOOR1PIC), List.of(EgaGraphCatacomb3D.YDOOR2PIC, EgaGraphCatacomb3D.YDOOR1PIC), Level.WallType.WT_DOOR_YELLOW_KEY_REQUIRED),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.YDOOR1PIC, EgaGraphCatacomb3D.YDOOR2PIC), List.of(EgaGraphCatacomb3D.YDOOR1PIC, EgaGraphCatacomb3D.YDOOR2PIC), Level.WallType.WT_DOOR_YELLOW_KEY_REQUIRED),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.YDOOR2PIC, EgaGraphCatacomb3D.YDOOR1PIC), List.of(EgaGraphCatacomb3D.YDOOR2PIC, EgaGraphCatacomb3D.YDOOR1PIC), Level.WallType.WT_DOOR_YELLOW_KEY_REQUIRED),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.GDOOR1PIC, EgaGraphCatacomb3D.GDOOR2PIC), List.of(EgaGraphCatacomb3D.GDOOR1PIC, EgaGraphCatacomb3D.GDOOR2PIC), Level.WallType.WT_DOOR_GREEN_KEY_REQUIRED),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.GDOOR2PIC, EgaGraphCatacomb3D.GDOOR1PIC), List.of(EgaGraphCatacomb3D.GDOOR2PIC, EgaGraphCatacomb3D.GDOOR1PIC), Level.WallType.WT_DOOR_GREEN_KEY_REQUIRED),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.GDOOR1PIC, EgaGraphCatacomb3D.GDOOR2PIC), List.of(EgaGraphCatacomb3D.GDOOR1PIC, EgaGraphCatacomb3D.GDOOR2PIC), Level.WallType.WT_DOOR_GREEN_KEY_REQUIRED),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.GDOOR2PIC, EgaGraphCatacomb3D.GDOOR1PIC), List.of(EgaGraphCatacomb3D.GDOOR2PIC, EgaGraphCatacomb3D.GDOOR1PIC), Level.WallType.WT_DOOR_GREEN_KEY_REQUIRED),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.BDOOR1PIC, EgaGraphCatacomb3D.BDOOR2PIC), List.of(EgaGraphCatacomb3D.BDOOR1PIC, EgaGraphCatacomb3D.BDOOR2PIC), Level.WallType.WT_DOOR_BLUE_KEY_REQUIRED),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.BDOOR2PIC, EgaGraphCatacomb3D.BDOOR1PIC), List.of(EgaGraphCatacomb3D.BDOOR2PIC, EgaGraphCatacomb3D.BDOOR1PIC), Level.WallType.WT_DOOR_BLUE_KEY_REQUIRED),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.BDOOR1PIC, EgaGraphCatacomb3D.BDOOR2PIC), List.of(EgaGraphCatacomb3D.BDOOR1PIC, EgaGraphCatacomb3D.BDOOR2PIC), Level.WallType.WT_DOOR_BLUE_KEY_REQUIRED),
                new Level.WallInfo(List.of(EgaGraphCatacomb3D.BDOOR2PIC, EgaGraphCatacomb3D.BDOOR1PIC), List.of(EgaGraphCatacomb3D.BDOOR2PIC, EgaGraphCatacomb3D.BDOOR1PIC), Level.WallType.WT_DOOR_BLUE_KEY_REQUIRED)
        );
    }

    private GameMapsCatacomb3D() {}
}
