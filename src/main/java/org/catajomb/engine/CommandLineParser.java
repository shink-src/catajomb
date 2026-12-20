package org.catajomb.engine;

import java.util.Locale;

public class CommandLineParser {
    private static final String PARAM_DESCENT = "--descent";
    private static final String PARAM_CAT3D_100 = "--cat3d_100";
    private static final String PARAM_ABYSS = "--abyss";
    private static final String PARAM_ARMAGEDDON = "--armageddon";
    private static final String PARAM_APOCALYPSE = "--apocalypse";
    private static final String PARAM_ABYSS_SW12 = "--abyss_sw12";
    private static final String PARAM_ABYSS_SW13 = "--abyss_sw13";

    private static final String PARAM_INI_FILE = "--ini";
    private static final String PARAM_LOG_FILE = "--log";
    private static final String PARAM_SAVE_DIR = "--savedir";
    private static final String PARAM_OPENGL = "--opengl";

    private String filenameIni = "";
    private String filenameLog = "";
    private String saveDir = "";
    private GameId gameIdToStart = GameId.NOT_DETECTED;
    private boolean useOpenGL = false;

    public void parse(String[] args) {
        if (args == null) {
            return;
        }
        for (int i = 0; i < args.length; i++) {
            String prev = (i > 0) ? args[i - 1] : "";
            String current = args[i];
            if (current == null) {
                continue;
            }
            String currentLower = current.toLowerCase(Locale.ROOT);
            String prevLower = prev != null ? prev.toLowerCase(Locale.ROOT) : "";

            switch (currentLower) {
                case PARAM_DESCENT -> gameIdToStart = GameId.CATACOMB_3D_V122;
                case PARAM_CAT3D_100 -> gameIdToStart = GameId.CATACOMB_3D_V100;
                case PARAM_ABYSS -> gameIdToStart = GameId.CATACOMB_ABYSS_V124;
                case PARAM_APOCALYPSE -> gameIdToStart = GameId.CATACOMB_APOCALYPSE_V101;
                case PARAM_ARMAGEDDON -> gameIdToStart = GameId.CATACOMB_ARMAGEDDON_V102;
                case PARAM_ABYSS_SW12 -> gameIdToStart = GameId.CATACOMB_ABYSS_V112;
                case PARAM_ABYSS_SW13 -> gameIdToStart = GameId.CATACOMB_ABYSS_V113;
                case PARAM_OPENGL -> useOpenGL = true;
                default -> { }
            }

            if (PARAM_INI_FILE.equals(prevLower)) {
                filenameIni = current;
            }
            if (PARAM_LOG_FILE.equals(prevLower)) {
                filenameLog = current;
            }
            if (PARAM_SAVE_DIR.equals(prevLower)) {
                saveDir = current;
            }
        }
    }

    public String getFilenameIni() {
        return filenameIni;
    }

    public String getFilenameLog() {
        return filenameLog;
    }

    public String getSaveDir() {
        return saveDir;
    }

    public GameId gameIdToStart() {
        return gameIdToStart;
    }

    public boolean useOpenGL() {
        return useOpenGL;
    }
}
