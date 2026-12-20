package org.catajomb.engine;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.catajomb.GameStub;
import org.catajomb.abyss.DecorateAbyss;
import org.catajomb.input.KeyCode;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class QuickSaveLoadTest {
    @TempDir
    Path tempDir;

    private static Level createTestLevel() {
        int w = 8;
        int h = 8;
        int[] plane0 = new int[w * h];
        int[] plane2 = new int[w * h];
        Level.LevelInfo info = new Level.LevelInfo("TestLevel", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY);
        List<Level.WallInfo> walls = List.of(new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_OPEN));
        Level level = new Level(0, w, h, plane0, plane2, info, walls);
        Actor player = new Actor(3.5f, 4.5f, 0L, DecorateAbyss.DECORATE_PLAYER);
        player.setHealth(85);
        level.setPlayerActor(player);
        return level;
    }

    private static final class RecordingMenu implements IMenu {
        boolean active = false;
        final List<String> addedSaves = new ArrayList<>();

        @Override
        public boolean isActive() {
            return active;
        }

        @Override
        public void setActive(boolean active) {
            this.active = active;
        }

        @Override
        public MenuCommand processInput(PlayerInput playerInput) {
            return MenuCommand.NONE;
        }

        @Override
        public void draw(IRenderer renderer, EgaGraph egaGraph, int menuCursorPic, long timeStamp) {
        }

        @Override
        public void setSaveGameEnabled(boolean enabled) {
        }

        @Override
        public String getNewSaveGameName() {
            return "";
        }

        @Override
        public void addNewSavedGame(PlayerInput playerInput, String name) {
            addedSaves.add(name);
        }

        @Override
        public void openRestoreGameMenu() {
        }

        @Override
        public void openSaveGameMenu() {
        }

        @Override
        public void openSoundMenu() {
        }

        @Override
        public void openDemo() {
        }

        @Override
        public void checkHighScore(int level, long score) {
        }

        @Override
        public void showSavingPopup(String name, long timeStamp) {
        }
    }

    private static final class TempSystem implements ISystem {
        private final Path root;

        TempSystem(Path root) {
            this.root = root;
        }

        @Override
        public Path getConfigurationFilePath() {
            return root;
        }

        @Override
        public Path getSavedGamesPath() {
            return root;
        }

        @Override
        public void getSavedGameNamesFromFolder(Path path, List<String> filesFound) {
            if (!Files.isDirectory(path)) {
                return;
            }
            try (var stream = Files.list(path)) {
                stream.map(p -> p.getFileName().toString())
                        .filter(n -> n.endsWith(".sav"))
                        .map(n -> n.substring(0, n.length() - 4))
                        .forEach(filesFound::add);
            } catch (IOException ignored) {
            }
        }

        @Override
        public boolean createPath(Path path) {
            try {
                Files.createDirectories(path);
                return true;
            } catch (IOException e) {
                return false;
            }
        }

        @Override
        public String getOSVersion() {
            return "TestOS";
        }

        @Override
        public boolean isBuiltIn64Bit() {
            return true;
        }
    }

    @Test
    void quickSaveAndQuickLoadViaF5AndF6() throws IOException {
        Path mapsFile = tempDir.resolve("GAMEMAPS.TST");
        Files.write(mapsFile, new byte[1]);
        Level.LevelInfo levelInfo = new Level.LevelInfo("TestLevel", EgaColor.EGA_BLACK, EgaColor.EGA_DARK_GRAY);
        List<Level.WallInfo> walls = List.of(new Level.WallInfo(List.of(0), List.of(0), Level.WallType.WT_OPEN));
        GameMaps.GameMapsStaticData staticData = new GameMaps.GameMapsStaticData(
                "GAMEMAPS.TST", new int[] { 0, 1 }, List.of(levelInfo), walls, 0, 0);
        GameMaps gameMaps = new GameMaps(staticData, tempDir) {
            @Override
            public Level getLevelFromStart(int mapIndex) {
                return createTestLevel();
            }
        };

        RecordingMenu menu = new RecordingMenu();
        GameStub game = new GameStub() {
            @Override
            public String getSavedGamesPath() {
                return "testgame";
            }

            @Override
            public GameId getId() {
                return GameId.CATACOMB_ABYSS_V113;
            }

            @Override
            public Map<Integer, Decorate.DecorateActor> getDecorateActors() {
                return Map.of(DecorateAbyss.DECORATE_PLAYER.id, DecorateAbyss.DECORATE_PLAYER);
            }

            @Override
            public GameMaps getGameMaps() {
                return gameMaps;
            }

            @Override
            public IMenu createMenu(
                    ConfigurationSettings cfg,
                    PlayerInput input,
                    List<String> savedGames,
                    SavedGamesInDosFormat dosSaves) {
                return menu;
            }
        };

        PlayerInput playerInput = new PlayerInput();
        ConfigurationSettings config = new ConfigurationSettings();
        EngineCore engine = new EngineCore(game, new TempSystem(tempDir), playerInput, config);

        // Prime timestamps so think() advances past the initial frame guard (timeStampOfPlayerPreviousFrame == 0L).
        try {
            Thread.sleep(5L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        engine.think();
        engine.think();

        // F6 before any quicksave exists reports "No Quicksave" without crashing.
        playerInput.setKeyPressed(KeyCode.F6, true);
        engine.think();
        playerInput.setKeyPressed(KeyCode.F6, false);
        assertEquals("No Quicksave", engine.getStatusMessage());

        // Enter a level and quicksave via F5.
        Level initialLevel = createTestLevel();
        engine.setInGameLevelForTest(initialLevel);
        playerInput.setKeyPressed(KeyCode.F5, true);
        engine.think();
        playerInput.setKeyPressed(KeyCode.F5, false);

        Path saveFile = tempDir.resolve("testgame").resolve(EngineCore.QUICKSAVE_NAME + ".sav");
        assertTrue(Files.exists(saveFile));
        assertTrue(menu.addedSaves.contains(EngineCore.QUICKSAVE_NAME));
        assertEquals("Quicksaved!", engine.getStatusMessage());

        // Mutate player position and kill the player; F5 must NOT overwrite while dead.
        byte[] savedBytes = Files.readAllBytes(saveFile);
        Actor player = engine.getCurrentLevel().getPlayerActor();
        player.setX(6.5f);
        player.setY(2.5f);
        player.setHealth(0);
        assertTrue(player.isDead());

        playerInput.setKeyPressed(KeyCode.F5, true);
        assertFalse(engine.quickSave());
        playerInput.setKeyPressed(KeyCode.F5, false);
        assertEquals(savedBytes.length, Files.size(saveFile));

        // F6 restores the saved live state, position, health, and unpauses GameTimer.
        engine.getGameTimer().pause();
        playerInput.setKeyPressed(KeyCode.F6, true);
        engine.think();
        playerInput.setKeyPressed(KeyCode.F6, false);

        Actor restored = engine.getCurrentLevel().getPlayerActor();
        assertEquals(3.5f, restored.getX(), 1e-4f);
        assertEquals(4.5f, restored.getY(), 1e-4f);
        assertEquals(85, restored.getHealth());
        assertFalse(restored.isDead());
        assertFalse(engine.getGameTimer().isPaused());
        assertEquals("Quickloaded!", engine.getStatusMessage());
    }
}
