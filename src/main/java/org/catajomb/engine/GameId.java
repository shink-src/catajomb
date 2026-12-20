package org.catajomb.engine;

import java.util.List;
import java.util.Map;

public enum GameId {
    CATACOMB_ABYSS_V112(7),
    CATACOMB_ABYSS_V113(1),
    CATACOMB_ABYSS_V124(2),
    CATACOMB_ARMAGEDDON_V102(3),
    CATACOMB_APOCALYPSE_V101(4),
    CATACOMB_3D_V100(6),
    CATACOMB_3D_V122(5),
    NOT_DETECTED(0);

    private static final List<GameId> ALL_GAME_IDS = List.of(
            CATACOMB_ABYSS_V112,
            CATACOMB_ABYSS_V113,
            CATACOMB_ABYSS_V124,
            CATACOMB_ARMAGEDDON_V102,
            CATACOMB_APOCALYPSE_V101,
            CATACOMB_3D_V100,
            CATACOMB_3D_V122
    );

    private static final Map<Integer, GameId> PERSISTENT_TO_GAME = Map.of(
            1, CATACOMB_ABYSS_V113,
            2, CATACOMB_ABYSS_V124,
            3, CATACOMB_ARMAGEDDON_V102,
            4, CATACOMB_APOCALYPSE_V101,
            5, CATACOMB_3D_V122,
            6, CATACOMB_3D_V100,
            7, CATACOMB_ABYSS_V112
    );

    private final int persistentId;

    GameId(int persistentId) {
        this.persistentId = persistentId;
    }

    public int getPersistentId() {
        return persistentId;
    }

    public static GameId fromPersistentId(int id) {
        return PERSISTENT_TO_GAME.getOrDefault(id, NOT_DETECTED);
    }

    public static List<GameId> getAllGameIds() {
        return ALL_GAME_IDS;
    }
}
