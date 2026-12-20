package org.catajomb.system;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import org.catajomb.abyss.GameAbyss;
import org.catajomb.apocalypse.GameApocalypse;
import org.catajomb.armageddon.GameArmageddon;
import org.catajomb.audio.SoundDriver;
import org.catajomb.cat3d.GameCatacomb3D;
import org.catajomb.engine.CommandLineParser;
import org.catajomb.engine.ConfigurationSettings;
import org.catajomb.engine.EngineCore;
import org.catajomb.engine.GameId;
import org.catajomb.engine.GameSelection;
import org.catajomb.engine.IGame;
import org.catajomb.engine.IRenderer;
import org.catajomb.engine.Logging;
import org.catajomb.engine.PlayerInput;
import org.catajomb.input.KeyCode;

/**
 * Application entry point for Catajomb (Java / LWJGL Vulkan &amp; OpenGL port of Catacomb 3-D / Abyss).
 */
public final class CatajombMain {
    private CatajombMain() {
    }

    public static void main(String[] args) {
        org.lwjgl.system.Configuration.STACK_SIZE.set(512);
        CommandLineParser commandLineParser = new CommandLineParser();
        commandLineParser.parse(args);

        SystemJava system = new SystemJava();
        if (!commandLineParser.getSaveDir().isEmpty()) {
            Path customSaveDir = Path.of(commandLineParser.getSaveDir());
            system.createPath(customSaveDir);
            system.setCustomizedSavedGamesPath(customSaveDir);
        }

        Path logFile = commandLineParser.getFilenameLog().isEmpty()
                ? system.getConfigurationFilePath().resolve("Catajomb_log.txt")
                : Path.of(commandLineParser.getFilenameLog());
        Logging.getInstance().setLogFile(logFile);

        Logging.getInstance().addLogMessage("Initializing Catajomb " + EngineCore.getVersionInfo());
        Logging.getInstance().addLogMessage("OS: " + system.getOSVersion());
        Logging.getInstance().addLogMessage("64-bit: " + system.isBuiltIn64Bit());
        Logging.getInstance().addLogMessage("Saved games path: " + system.getSavedGamesPath());

        Path configFilePath = commandLineParser.getFilenameIni().isEmpty()
                ? system.getConfigurationFilePath().resolve("Catajomb.ini")
                : Path.of(commandLineParser.getFilenameIni());
        ConfigurationSettings config = new ConfigurationSettings();
        config.loadFromFile(configFilePath);

        SoundDriver.getInstance().startup();

        Finder finder = new Finder(config);
        PlayerInput playerInput = new PlayerInput();
        WindowGLFW window = new WindowGLFW();

        int initialWidth = config.getCVarInt(ConfigurationSettings.CVAR_ID_WINDOWED_SCREEN_WIDTH).getValue();
        int initialHeight = config.getCVarInt(ConfigurationSettings.CVAR_ID_WINDOWED_SCREEN_HEIGHT).getValue();
        IRenderer renderer;
        boolean windowCreated;
        if (commandLineParser.useOpenGL()) {
            RendererOpenGL glRenderer = new RendererOpenGL();
            renderer = glRenderer;
            windowCreated = window.createGLWindow(initialWidth, initialHeight, renderer, playerInput, config);
        } else {
            RendererVulkan vkRenderer = new RendererVulkan();
            renderer = vkRenderer;
            windowCreated = window.createVulkanWindow(initialWidth, initialHeight, renderer, playerInput, config);
            if (windowCreated) {
                vkRenderer.attachWindow(window.getWindowHandle());
            }
        }
        if (!windowCreated) {
            SoundDriver.getInstance().shutdown();
            return;
        }

        try {
            renderer.setup();
            Logging.getInstance().addLogMessage("Graphics API version: " + renderer.getGraphicsApiVersion());
            Logging.getInstance().addLogMessage("Graphics vendor: " + renderer.getGraphicsAdapterVendor());
            Logging.getInstance().addLogMessage("Graphics device: " + renderer.getGraphicsAdapterModel());

            GameId gameToStart = commandLineParser.gameIdToStart();
            if (gameToStart == GameId.NOT_DETECTED || !isGameLaunchable(finder, gameToStart)) {
                gameToStart = runGameSelection(window, renderer, system, finder, playerInput);
            }

            finder.safePaths(config);
            config.storeToFile(configFilePath);

            if (gameToStart != GameId.NOT_DETECTED && !window.shouldClose()) {
                IGame game = createGame(gameToStart, finder.getGameFolder(gameToStart),
                        system.getConfigurationFilePath(), renderer);
                if (game != null) {
                    try {
                        runGameLoop(game, system, playerInput, config, renderer, window);
                    } finally {
                        game.close();
                    }
                }
            }
        } finally {
            finder.safePaths(config);
            config.storeToFile(configFilePath);
            SoundDriver.getInstance().shutdown();
            renderer.destroy();
            window.destroy();
        }
    }

    private static boolean isGameLaunchable(Finder finder, GameId gameId) {
        return finder.getGameScore(gameId) == 0 && supportsGame(gameId);
    }

    private static boolean supportsGame(GameId gameId) {
        return switch (gameId) {
            case CATACOMB_ABYSS_V112,
                    CATACOMB_ABYSS_V113,
                    CATACOMB_ABYSS_V124,
                    CATACOMB_ARMAGEDDON_V102,
                    CATACOMB_APOCALYPSE_V101,
                    CATACOMB_3D_V100,
                    CATACOMB_3D_V122 -> true;
            default -> false;
        };
    }

    private static IGame createGame(GameId gameId, Path gameFolder, Path configPath, IRenderer renderer) {
        return switch (gameId) {
            case CATACOMB_ABYSS_V112, CATACOMB_ABYSS_V113, CATACOMB_ABYSS_V124 ->
                    new GameAbyss(gameId, gameFolder, renderer);
            case CATACOMB_ARMAGEDDON_V102 ->
                    new GameArmageddon(gameFolder, renderer);
            case CATACOMB_APOCALYPSE_V101 ->
                    new GameApocalypse(gameFolder, renderer);
            case CATACOMB_3D_V100, CATACOMB_3D_V122 ->
                    new GameCatacomb3D(gameId, gameFolder, configPath, renderer);
            default -> {
                Logging.getInstance().addLogMessage("Game not supported: " + gameId);
                yield null;
            }
        };
    }

    private static GameId runGameSelection(
            WindowGLFW window,
            IRenderer renderer,
            SystemJava system,
            Finder finder,
            PlayerInput playerInput) {
        GameSelection gameSelection = new GameSelection(renderer);
        GameSelection.GameSelectionPresentation presentation = new GameSelection.GameSelectionPresentation();

        Path searchFolder = Path.of("").toAbsolutePath();
        List<Path> subFolders = new ArrayList<>();
        system.getSubFolders(searchFolder, subFolders);
        int selectedSubFolder = 0;
        int subFolderOffset = 0;

        while (!window.shouldClose()) {
            window.pollEvents(playerInput);

            if (playerInput.isKeyJustPressed(KeyCode.ESCAPE)) {
                return GameId.NOT_DETECTED;
            }
            if (playerInput.isKeyJustPressed(KeyCode.KEY_1) && isGameLaunchable(finder, GameId.CATACOMB_ABYSS_V124)) {
                return GameId.CATACOMB_ABYSS_V124;
            }
            if (playerInput.isKeyJustPressed(KeyCode.KEY_2) && isGameLaunchable(finder, GameId.CATACOMB_ARMAGEDDON_V102)) {
                return GameId.CATACOMB_ARMAGEDDON_V102;
            }
            if (playerInput.isKeyJustPressed(KeyCode.KEY_3) && isGameLaunchable(finder, GameId.CATACOMB_APOCALYPSE_V101)) {
                return GameId.CATACOMB_APOCALYPSE_V101;
            }
            if (playerInput.isKeyJustPressed(KeyCode.KEY_4) && isGameLaunchable(finder, GameId.CATACOMB_3D_V122)) {
                return GameId.CATACOMB_3D_V122;
            }
            if (playerInput.isKeyJustPressed(KeyCode.KEY_5) && isGameLaunchable(finder, GameId.CATACOMB_ABYSS_V112)) {
                return GameId.CATACOMB_ABYSS_V112;
            }
            if (playerInput.isKeyJustPressed(KeyCode.KEY_6) && isGameLaunchable(finder, GameId.CATACOMB_ABYSS_V113)) {
                return GameId.CATACOMB_ABYSS_V113;
            }
            if (playerInput.isKeyJustPressed(KeyCode.KEY_7) && isGameLaunchable(finder, GameId.CATACOMB_3D_V100)) {
                return GameId.CATACOMB_3D_V100;
            }

            if (playerInput.isKeyJustPressed(KeyCode.DOWN) && selectedSubFolder + 1 < subFolders.size()) {
                selectedSubFolder++;
                if (selectedSubFolder - subFolderOffset >= 4) {
                    subFolderOffset = selectedSubFolder - 3;
                }
            } else if (playerInput.isKeyJustPressed(KeyCode.UP) && selectedSubFolder > 0) {
                selectedSubFolder--;
                if (selectedSubFolder < subFolderOffset) {
                    subFolderOffset = selectedSubFolder;
                }
            } else if ((playerInput.isKeyJustPressed(KeyCode.RETURN) || playerInput.isKeyJustPressed(KeyCode.KP_ENTER))
                    && !subFolders.isEmpty() && selectedSubFolder < subFolders.size()) {
                Path chosen = subFolders.get(selectedSubFolder);
                if ("..".equals(chosen.toString())) {
                    Path parent = searchFolder.getParent();
                    searchFolder = (parent != null) ? parent : Path.of("");
                } else {
                    searchFolder = chosen;
                }
                finder.findInPath(searchFolder);
                system.getSubFolders(searchFolder, subFolders);
                selectedSubFolder = 0;
                subFolderOffset = 0;
            }

            presentation.gameListCatacombsPack = List.of(
                    entry(finder, "[1] Catacomb Abyss v1.24", GameId.CATACOMB_ABYSS_V124),
                    entry(finder, "[2] Catacomb Armageddon", GameId.CATACOMB_ARMAGEDDON_V102),
                    entry(finder, "[3] Catacomb Apocalypse", GameId.CATACOMB_APOCALYPSE_V101),
                    entry(finder, "[4] Catacomb 3-D v1.22", GameId.CATACOMB_3D_V122));
            presentation.gameListShareware = List.of(
                    entry(finder, "[5] Catacomb Abyss v1.12", GameId.CATACOMB_ABYSS_V112),
                    entry(finder, "[6] Catacomb Abyss v1.13", GameId.CATACOMB_ABYSS_V113));
            presentation.gameListCatacomb3DBigBox = List.of(
                    entry(finder, "[7] Catacomb 3-D v1.00", GameId.CATACOMB_3D_V100));
            presentation.searchFolder = searchFolder;
            presentation.subFolders = subFolders;
            presentation.selectedSubFolder = selectedSubFolder;
            presentation.subFolderOffset = subFolderOffset;

            renderer.beginFrame();
            try {
                gameSelection.draw(presentation);
            } finally {
                renderer.endFrame();
            }
            window.swapBuffers();
        }
        return GameId.NOT_DETECTED;
    }

    private static GameSelection.GameListEntry entry(Finder finder, String label, GameId gameId) {
        GameSelection.GameDetectionState state = (finder.getGameScore(gameId) == 0 && supportsGame(gameId))
                ? GameSelection.GameDetectionState.DETECTED
                : GameSelection.GameDetectionState.NOT_DETECTED;
        return new GameSelection.GameListEntry(label, state);
    }

    private static void runGameLoop(
            IGame game,
            SystemJava system,
            PlayerInput playerInput,
            ConfigurationSettings config,
            IRenderer renderer,
            WindowGLFW window) {
        EngineCore engineCore = new EngineCore(game, system, playerInput, config);
        window.setScreenMode(engineCore.getScreenMode());

        while (!window.shouldClose()) {
            window.pollEvents(playerInput);
            if (engineCore.think()) {
                break;
            }

            window.setMouseCaptured(engineCore.requiresMouseCapture());
            window.setScreenMode(engineCore.getScreenMode());

            renderer.beginFrame();
            try {
                engineCore.drawScene(renderer);
            } finally {
                renderer.endFrame();
            }
            window.swapBuffers();
        }
    }
}
