package org.catajomb.abyss;

import java.util.ArrayList;
import java.util.List;
import org.catajomb.engine.GameMaps;
import org.catajomb.engine.Level;

/**
 * Maps repository metadata adjusted for Catacomb Abyss v1.12 (missing FINALEPIC shifts wall indices by -1).
 */
public final class GameMapsAbyssV112 {
    private final GameMaps.GameMapsStaticData gameMapsStaticData;

    public GameMapsAbyssV112() {
        List<Level.WallInfo> wallsV112 = new ArrayList<>(GameMapsAbyss.WALLS_INFO_ABYSS.size());
        for (Level.WallInfo wallInfo : GameMapsAbyss.WALLS_INFO_ABYSS) {
            List<Integer> lightV112 = new ArrayList<>(wallInfo.textureLight.size());
            for (int tex : wallInfo.textureLight) {
                lightV112.add((tex - 1) & 0xFFFF);
            }
            List<Integer> darkV112 = new ArrayList<>(wallInfo.textureDark.size());
            for (int tex : wallInfo.textureDark) {
                darkV112.add((tex - 1) & 0xFFFF);
            }
            wallsV112.add(new Level.WallInfo(lightV112, darkV112, wallInfo.wallType));
        }
        this.gameMapsStaticData = new GameMaps.GameMapsStaticData(
                "GAMEMAPS.ABS",
                GameMapsAbyss.GAME_MAPS_OFFSETS_ABYSS,
                GameMapsAbyss.GAME_MAPS_INFO_ABYSS,
                wallsV112,
                15,
                29);
    }

    public GameMaps.GameMapsStaticData get() {
        return gameMapsStaticData;
    }
}
