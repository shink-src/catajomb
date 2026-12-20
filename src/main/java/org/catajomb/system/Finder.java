package org.catajomb.system;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.Map;
import org.catajomb.abyss.GameDetectionAbyss;
import org.catajomb.apocalypse.GameDetectionApocalypse;
import org.catajomb.armageddon.GameDetectionArmageddon;
import org.catajomb.cat3d.GameDetectionCatacomb3D;
import org.catajomb.engine.ConfigurationSettings;
import org.catajomb.engine.GameDetection;
import org.catajomb.engine.GameId;
import org.catajomb.engine.Logging;

/**
 * Scans working directory, configured paths, and default GOG locations for Catacomb game data.
 */
public class Finder {
    private static final Map<GameId, Map<String, Long>> GAME_FILES = Map.of(
            GameId.CATACOMB_ABYSS_V112, GameDetectionAbyss.ABYSS_FILES_V112,
            GameId.CATACOMB_ABYSS_V113, GameDetectionAbyss.ABYSS_FILES_V113,
            GameId.CATACOMB_ABYSS_V124, GameDetectionAbyss.ABYSS_FILES_V124,
            GameId.CATACOMB_ARMAGEDDON_V102, GameDetectionArmageddon.ARMAGEDDON_FILES,
            GameId.CATACOMB_APOCALYPSE_V101, GameDetectionApocalypse.APOCALYPSE_FILES,
            GameId.CATACOMB_3D_V100, GameDetectionCatacomb3D.CATACOMB3D_FILES_V100,
            GameId.CATACOMB_3D_V122, GameDetectionCatacomb3D.CATACOMB3D_FILES_V122);

    private static final Map<GameId, String> GOG_FOLDERS = Map.of(
            GameId.CATACOMB_ABYSS_V124, "Abyss",
            GameId.CATACOMB_ARMAGEDDON_V102, "Armageddon",
            GameId.CATACOMB_APOCALYPSE_V101, "Apocalypse",
            GameId.CATACOMB_3D_V122, "Cat3D");

    private static final Map<GameId, Integer> CONFIG_IDS = Map.of(
            GameId.CATACOMB_ABYSS_V112, ConfigurationSettings.CVAR_ID_PATH_ABYSS_V112,
            GameId.CATACOMB_ABYSS_V113, ConfigurationSettings.CVAR_ID_PATH_ABYSS_V113,
            GameId.CATACOMB_ABYSS_V124, ConfigurationSettings.CVAR_ID_PATH_ABYSS_V124,
            GameId.CATACOMB_ARMAGEDDON_V102, ConfigurationSettings.CVAR_ID_PATH_ARMAGEDDON_V102,
            GameId.CATACOMB_APOCALYPSE_V101, ConfigurationSettings.CVAR_ID_PATH_APOCALYPSE_V101,
            GameId.CATACOMB_3D_V100, ConfigurationSettings.CVAR_ID_PATH_CATACOMB3D_V100,
            GameId.CATACOMB_3D_V122, ConfigurationSettings.CVAR_ID_PATH_CATACOMB3D_V122);

    private static final Map<GameId, String> GAME_NAMES = Map.of(
            GameId.CATACOMB_ABYSS_V112, "Catacomb Abyss v1.12",
            GameId.CATACOMB_ABYSS_V113, "Catacomb Abyss v1.13",
            GameId.CATACOMB_ABYSS_V124, "Catacomb Abyss v1.24",
            GameId.CATACOMB_ARMAGEDDON_V102, "Catacomb Armageddon v1.02",
            GameId.CATACOMB_APOCALYPSE_V101, "Catacomb Apocalypse v1.01",
            GameId.CATACOMB_3D_V100, "Catacomb 3-D v1.00",
            GameId.CATACOMB_3D_V122, "Catacomb 3-D v1.22");

    private final Map<GameId, GameDetection> detectors = new EnumMap<>(GameId.class);

    public Finder(ConfigurationSettings config) {
        for (GameId gameId : GameId.getAllGameIds()) {
            detectors.put(gameId, new GameDetection());
        }

        findGamesInWorkingPath();
        loadPaths(config);
        findGOGPack();
    }

    public void findGamesInWorkingPath() {
        findInPath(Path.of("").toAbsolutePath());
    }

    public void findGOGPack() {
        Path gogPath = getCatacombsPackGOGPath();
        if (gogPath == null) {
            Logging.getInstance().addLogMessage("Path to GOG Catacombs Pack not found");
            return;
        }

        for (Map.Entry<GameId, String> entry : GOG_FOLDERS.entrySet()) {
            GameId gameId = entry.getKey();
            String gogFolder = entry.getValue();
            Map<String, Long> files = GAME_FILES.get(gameId);
            if (!gogFolder.isEmpty() && !files.isEmpty() && getGameScore(gameId) != 0) {
                detectors.get(gameId).getDetectionReport(gameId, gogPath.resolve(gogFolder), files);
            }
        }
    }

    public void findInPath(Path path) {
        for (GameId gameId : GameId.getAllGameIds()) {
            Map<String, Long> files = GAME_FILES.get(gameId);
            if (!files.isEmpty() && getGameScore(gameId) != 0) {
                detectors.get(gameId).getDetectionReport(gameId, path, files);
            }
        }
    }

    public void loadPaths(ConfigurationSettings config) {
        for (GameId gameId : GameId.getAllGameIds()) {
            Map<String, Long> files = GAME_FILES.get(gameId);
            String configuredPath = config.getCVarString(CONFIG_IDS.get(gameId)).get();
            if (!files.isEmpty() && getGameScore(gameId) != 0 && configuredPath != null && !configuredPath.isEmpty()) {
                detectors.get(gameId).getDetectionReport(gameId, Path.of(configuredPath), files);
            }
        }
    }

    public void safePaths(ConfigurationSettings config) {
        for (GameId gameId : GameId.getAllGameIds()) {
            if (getGameScore(gameId) == 0 && getGameFolder(gameId) != null) {
                config.getCVarString(CONFIG_IDS.get(gameId)).set(getGameFolder(gameId).toString());
            }
        }
    }

    public GameDetection getGameDetector(GameId id) {
        return detectors.get(id);
    }

    public GameDetection.DetectionReport getGameReport(GameId id) {
        return detectors.get(id).getBestMatch();
    }

    public String getGameName(GameId id) {
        return GAME_NAMES.getOrDefault(id, "");
    }

    public int getGameScore(GameId id) {
        return getGameReport(id).score;
    }

    public Path getGameFolder(GameId id) {
        return getGameReport(id).folder;
    }

    private static Path getCatacombsPackGOGPath() {
        String os = System.getProperty("os.name", "").toLowerCase();
        if (os.contains("win")) {
            for (String candidate : new String[] {
                    "C:\\GOG Games\\Catacombs Pack",
                    "C:\\Program Files (x86)\\GOG Galaxy\\Games\\Catacombs Pack",
                    "C:\\Program Files\\GOG Galaxy\\Games\\Catacombs Pack"
            }) {
                Path p = Path.of(candidate);
                if (Files.exists(p)) {
                    Logging.getInstance().addLogMessage("Catacombs Pack is present at: " + p);
                    return p;
                }
            }
            return null;
        }
        if (os.contains("linux")) {
            String home = System.getProperty("user.home", "");
            if (!home.isEmpty()) {
                Path winePath = Path.of(home, ".wine", "dosdevices", "c:", "GOG Games", "Catacombs Pack");
                if (Files.exists(winePath)) {
                    Logging.getInstance().addLogMessage("Catacombs Pack is present in default Wine target location");
                    return winePath;
                }
            }
        }
        return null;
    }
}
