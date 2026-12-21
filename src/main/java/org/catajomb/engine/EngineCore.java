package org.catajomb.engine;

import org.catajomb.audio.MusicMode;
import org.catajomb.audio.SoundDriver;
import org.catajomb.audio.SoundMode;
import org.catajomb.input.GamepadAxis;
import org.catajomb.input.GamepadButton;
import org.catajomb.input.KeyCode;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Main engine orchestrator managing frame updates, AI, player physics, rendering, and saves.
 */
public class EngineCore {
    public static final String QUICKSAVE_NAME = "quicksave";

    private static final int VERSION_MAJOR = 0;
    private static final int VERSION_MINOR = 5;
    private static final int VERSION_LEVEL = 7;
    private static final String VERSION_PHASE = "Beta";

    private static final int VICTORY_STATE_PLAY_GET_BOLT = 0;
    private static final int VICTORY_STATE_PLAYING_GET_BOLT = 1;
    private static final int VICTORY_STATE_PLAY_GET_NUKE = 2;
    private static final int VICTORY_STATE_PLAYING_GET_NUKE = 3;
    private static final int VICTORY_STATE_PLAY_GET_POTION = 4;
    private static final int VICTORY_STATE_PLAYING_GET_POTION = 5;
    private static final int VICTORY_STATE_PLAY_GET_KEY = 6;
    private static final int VICTORY_STATE_PLAYING_GET_KEY = 7;
    private static final int VICTORY_STATE_PLAY_GET_SCROLL = 8;
    private static final int VICTORY_STATE_PLAYING_GET_SCROLL = 9;
    private static final int VICTORY_STATE_PLAY_GET_POINT = 10;
    private static final int VICTORY_STATE_PLAYING_GET_POINT = 11;
    private static final int VICTORY_STATE_DONE = 12;

    private static final int NOT_READING_ANY_SCROLL = 255;
    private static final float[] ASPECT_RATIOS = { 4.0f / 3.0f, 10.0f };
    private static final String[] KEY_NAMES = { "RED", "YELLOW", "GREEN", "BLUE" };

    private enum State {
        INTRODUCTION,
        REQUEST_DIFFICULTY_LEVEL,
        SHOW_DIFFICULTY_LEVEL,
        STAND_BEFORE_GATE,
        ENTERING_LEVEL,
        IN_GAME,
        WARP_CHEAT_DIALOG,
        GOD_MODE_CHEAT_DIALOG,
        FREE_ITEMS_CHEAT_DIALOG,
        VICTORY,
        VERIFY_GATE_EXIT,
        EXIT_GAME,
        HELP,
        AUTO_MAP_DIALOG,
        BACK_FOR_MORE
    }

    private final IGame game;
    private final ConfigurationSettings configurationSettings;
    private final ISystem system;
    private final PlayerInput playerInput;

    // Timers
    private long timeStampOfPlayerCurrentFrame = 0L;
    private long timeStampOfPlayerPreviousFrame = 0L;
    private long timeStampOfWorldCurrentFrame = 0L;
    private long timeStampOfWorldPreviousFrame = 0L;

    // Persisted game state
    private Level level = null;
    private final PlayerInventory playerInventory;
    private IGame.DifficultyLevel difficultyLevel = IGame.DifficultyLevel.EASY;
    private boolean godModeIsOn = false;

    // Volatile state
    private final FramesCounter framesCounter = new FramesCounter();
    private KeyId keyToTake = KeyId.NO_KEY;
    private int victoryState = VICTORY_STATE_PLAY_GET_BOLT;
    private String messageInPopup = "";
    private State state = State.INTRODUCTION;
    private String statusMessage = null;
    private final Radar radarModel = new Radar();
    private int readingScroll = NOT_READING_ANY_SCROLL;
    private boolean takingChest = false;
    private int warpToLevel = 0;
    private final StringBuilder warpCheatTextField = new StringBuilder();
    private final PlayerActions playerActions = new PlayerActions();
    private int lastFreezeTimeTick = 0;
    private long timeStampEndOfStatusMessage = 0L;
    private long startTakeKey = 0L;
    private long timeStampToEnterGame = 0L;
    private long timeStampLastMouseMoveForward = 0L;
    private long timeStampLastMouseMoveBackward = 0L;
    private long timeStampFadeEffect = 0L;
    private final IMenu menu;
    private final GameTimer gameTimer = new GameTimer();
    private final List<String> savedGames = new ArrayList<>();
    private final boolean scrollsArePresent;
    private final Score score = new Score();
    private final FadeEffect fadeEffect = new FadeEffect();
    private boolean setOverlayOnNextDraw = false;
    private final AutoMap autoMap = new AutoMap();
    private final Renderable3DScene renderable3DScene;
    private final RenderableAutoMapIso renderableAutoMapIso;
    private final RenderableAutoMapTopDown renderableAutoMapTopDown;
    private final ManaBar manaBar;
    private final OverscanBorder overscanBorder = new OverscanBorder();
    private final RenderableOverscanBorder renderableOverscanBorder = new RenderableOverscanBorder(overscanBorder);
    private boolean insideBorderFlashLocation = false;
    private final LevelStatistics levelStatistics = new LevelStatistics();
    private final RenderableLevelStatistics renderableLevelStatistics = new RenderableLevelStatistics(levelStatistics);
    private final SavedGamesInDosFormat savedGamesInDosFormat;

    public EngineCore(
            IGame game,
            ISystem system,
            PlayerInput playerInput,
            ConfigurationSettings configurationSettings) {
        this.game = game;
        this.system = system;
        this.playerInput = playerInput;
        this.configurationSettings = configurationSettings;
        this.playerInventory = new PlayerInventory(game);
        this.scrollsArePresent = areScrollsPresent();

        EgaGraph egaGraph = game.getEgaGraph();
        ViewPorts.ViewPortRect3D viewArea = game.getOriginal3DViewArea();
        this.renderable3DScene = new Renderable3DScene(viewArea);
        this.renderableAutoMapIso = new RenderableAutoMapIso(
                (egaGraph != null) ? egaGraph.getFont(3) : null, viewArea);
        this.renderableAutoMapTopDown = new RenderableAutoMapTopDown(
                (egaGraph != null) ? egaGraph.getFont(3) : null,
                viewArea,
                (egaGraph != null) ? egaGraph.getTilesSize16() : null,
                (egaGraph != null) ? egaGraph.getTilesSize16Masked() : null);
        this.manaBar = new ManaBar(game.getManaBarConfig());
        this.savedGamesInDosFormat = new SavedGamesInDosFormat(game.getSavedGameInDosFormatConfig());

        this.gameTimer.reset();

        Path savedGamesPath = system.getSavedGamesPath().resolve(game.getSavedGamesPath());
        system.getSavedGameNamesFromFolder(savedGamesPath, savedGames);

        loadDosSavedGames();

        this.menu = game.createMenu(configurationSettings, playerInput, savedGames, savedGamesInDosFormat);

        // Pre-load game data
        game.getAudioRepository();
        game.getGameMaps();
    }

    private void loadDosSavedGames() {
        if (game.isCatacomb3D()) {
            Path gameDataPath = Path.of(configurationSettings.getCVarString(
                    game.getId() == GameId.CATACOMB_3D_V100
                            ? ConfigurationSettings.CVAR_ID_PATH_CATACOMB3D_V100
                            : ConfigurationSettings.CVAR_ID_PATH_CATACOMB3D_V122).get());
            for (int index = 0; index < 10; index++) {
                Path fullFilename = gameDataPath.resolve("SAVEGAM" + index + ".C3D");
                if (Files.exists(fullFilename)) {
                    try {
                        savedGamesInDosFormat.addSavedGame(new FileChunk(Files.readAllBytes(fullFilename)));
                    } catch (IOException ignored) {
                    }
                }
            }
        } else {
            int cvarId = switch (game.getId()) {
                case CATACOMB_ABYSS_V112 -> ConfigurationSettings.CVAR_ID_PATH_ABYSS_V112;
                case CATACOMB_ABYSS_V113 -> ConfigurationSettings.CVAR_ID_PATH_ABYSS_V113;
                case CATACOMB_ABYSS_V124 -> ConfigurationSettings.CVAR_ID_PATH_ABYSS_V124;
                case CATACOMB_ARMAGEDDON_V102 -> ConfigurationSettings.CVAR_ID_PATH_ARMAGEDDON_V102;
                default -> ConfigurationSettings.CVAR_ID_PATH_APOCALYPSE_V101;
            };
            Path gameDataPath = Path.of(configurationSettings.getCVarString(cvarId).get());
            List<String> filesFound = new ArrayList<>();
            system.getSavedGameNamesFromFolder(gameDataPath, filesFound);
            for (String filename : filesFound) {
                Path fullFilename = gameDataPath.resolve(filename + ".SAV");
                if (Files.exists(fullFilename)) {
                    try {
                        savedGamesInDosFormat.addSavedGame(
                                new FileChunk(Files.readAllBytes(fullFilename)), filename);
                    } catch (IOException ignored) {
                    }
                }
            }
        }
    }

    public static String getVersionInfo() {
        return VERSION_MAJOR + "." + VERSION_MINOR + "." + VERSION_LEVEL + " " + VERSION_PHASE;
    }

    private void loadLevel(int mapIndex) {
        int health = (level == null) ? 100 : level.getPlayerActor().getHealth();
        unloadLevel();

        Logging.getInstance().addLogMessage("Loading map " + mapIndex + " from start");
        level = game.getGameMaps().getLevelFromStart(mapIndex);

        if (configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_PREVENT_SOFTLOCK).isEnabled()) {
            if (game.getId() == GameId.CATACOMB_ARMAGEDDON_V102 && level.getLevelIndex() == 0) {
                level.setFloorTile(29, 24, 8);
                level.setFloorTile(2, 19, 256);
            }
        }

        if (game.getId() == GameId.CATACOMB_ABYSS_V112
                || game.getId() == GameId.CATACOMB_ABYSS_V113
                || game.getId() == GameId.CATACOMB_ABYSS_V124) {
            if (level.getLevelIndex() == 5) {
                level.setFloorTile(7, 17, 0);
            }
            if (level.getLevelIndex() == 7) {
                level.setWallTile(19, 25, 190);
            }
        }

        if (game.getId() == GameId.CATACOMB_ARMAGEDDON_V102 && level.getLevelIndex() == 7) {
            level.setWallTile(2, 10, 41);
            level.setWallTile(3, 10, 41);
            level.setWallTile(4, 10, 41);
        }

        game.spawnActors(level, difficultyLevel);
        renderable3DScene.updateCamera(
                level.getPlayerActor().getX(),
                level.getPlayerActor().getY(),
                level.getPlayerActor().getAngle(),
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_CAMERA_POSITION).getItemIndex()
                        == ConfigurationSettings.CVAR_ITEM_ID_CAMERA_BEHIND_PLAYER);

        int initialPlayerHealth = level.getPlayerActor().getDecorateActor().initialHealth;
        if (health > initialPlayerHealth) {
            health = initialPlayerHealth;
        }
        level.getPlayerActor().setHealth(health);
        autoMap.resetOrigin(level,
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_AUTO_MAP_MODE).getItemIndex());
        levelStatistics.setCountersAtStartOfLevel(level);

        timeStampOfPlayerCurrentFrame = 0L;
        timeStampOfPlayerPreviousFrame = 0L;
        timeStampOfWorldCurrentFrame = 0L;
        timeStampOfWorldPreviousFrame = 0L;
        timeStampLastMouseMoveForward = 0L;
        timeStampLastMouseMoveBackward = 0L;
        gameTimer.reset();
        playerActions.resetForNewLevel();
        manaBar.reset(configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_MANA_BAR).isEnabled());
        if (game.getId() == GameId.CATACOMB_ABYSS_V112) {
            displayStatusMessage("", 3000);
        } else if (difficultyLevel == IGame.DifficultyLevel.EASY) {
            displayStatusMessage("*** NOVICE ***", 3000);
        } else {
            displayStatusMessage("*** WARRIOR ***", 3000);
        }
        warpToLevel = mapIndex;
    }

    public void drawScene(IRenderer renderer) {
        framesCounter.addFrame(gameTimer.getActualTime());

        if (setOverlayOnNextDraw) {
            fadeEffect.setOverlay(renderer);
            timeStampFadeEffect = gameTimer.getActualTime();
            setOverlayOnNextDraw = false;
            gameTimer.pause();
        }

        IRenderer.TextureFilterSetting filter =
                (configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_TEXTURE_FILTER).getItemIndex()
                        == ConfigurationSettings.CVAR_ITEM_ID_TEXTURE_FILTER_NEAREST)
                        ? IRenderer.TextureFilterSetting.NEAREST
                        : IRenderer.TextureFilterSetting.LINEAR;
        int textureUpscaleIndex = configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_TEXTURE_UPSCALE).getItemIndex();
        IRenderer.TextureUpscaleSetting textureUpscale = switch (textureUpscaleIndex) {
            case ConfigurationSettings.CVAR_ITEM_ID_TEXTURE_UPSCALE_SCALE2X -> IRenderer.TextureUpscaleSetting.SCALE_2X;
            case ConfigurationSettings.CVAR_ITEM_ID_TEXTURE_UPSCALE_SCALE4X -> IRenderer.TextureUpscaleSetting.SCALE_4X;
            default -> IRenderer.TextureUpscaleSetting.OFF;
        };
        boolean vSync = configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_VSYNC).isEnabled();
        renderer.setFrameSettings(new IRenderer.FrameSettings(filter, vSync, textureUpscale));

        float aspectRatio = ASPECT_RATIOS[
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_ASPECT_RATIO).getItemIndex()];
        float statusBarScale = ConfigurationSettings.getStatusBarScale(
                configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_STATUS_BAR_SIZE).getItemIndex());
        boolean reducedStatusBar = (statusBarScale < 0.999f) && !game.isCatacomb3D();

        if (state == State.AUTO_MAP_DIALOG && level != null) {
            int autoMapMode = configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_AUTO_MAP_MODE).getItemIndex();
            if (autoMapMode == ConfigurationSettings.CVAR_ITEM_ID_AUTO_MAP_ISOMETRIC) {
                renderableAutoMapIso.setFullHeightView(reducedStatusBar);
                autoMap.setupIso(renderableAutoMapIso, game.getEgaGraph(), level, aspectRatio);
                renderer.renderAutoMapIso(renderableAutoMapIso);
            } else if (autoMapMode == ConfigurationSettings.CVAR_ITEM_ID_AUTO_MAP_TOP_DOWN
                    || autoMapMode == ConfigurationSettings.CVAR_ITEM_ID_AUTO_MAP_TOP_DOWN_HD) {
                renderableAutoMapTopDown.setFullHeightView(reducedStatusBar);
                int tileSize = (autoMapMode == ConfigurationSettings.CVAR_ITEM_ID_AUTO_MAP_TOP_DOWN) ? 16 : 64;
                autoMap.setupTopDown(renderableAutoMapTopDown, game.getEgaGraph(), level, aspectRatio,
                        tileSize, renderer.getAdditionalMarginDueToWideScreen(aspectRatio));
                renderer.renderAutoMapTopDown(renderableAutoMapTopDown);
            }
        } else {
            if (!menu.isActive() || game.isCatacombAdventureSeries()) {
                if (readingScroll == NOT_READING_ANY_SCROLL
                        && (state == State.IN_GAME || state == State.WARP_CHEAT_DIALOG
                        || state == State.GOD_MODE_CHEAT_DIALOG || state == State.FREE_ITEMS_CHEAT_DIALOG
                        || state == State.AUTO_MAP_DIALOG
                        || (state == State.VICTORY && victoryState != VICTORY_STATE_DONE)
                        || state == State.VERIFY_GATE_EXIT)) {
                    boolean dynamicLighting = configurationSettings
                            .getCVarBool(ConfigurationSettings.CVAR_ID_DYNAMIC_LIGHTING).isEnabled();
                    float wallHeight = (configurationSettings
                            .getCVarEnum(ConfigurationSettings.CVAR_ID_WALL_HEIGHT).getItemIndex()
                            == ConfigurationSettings.CVAR_ITEM_ID_WALL_HEIGHT_DOUBLE)
                            ? Renderable3DScene.WALL_HEIGHT_DOUBLE
                            : Renderable3DScene.WALL_HEIGHT_NORMAL;
                    renderable3DScene.prepareFrame(
                            aspectRatio,
                            level.getPlayerActor().getX(),
                            level.getPlayerActor().getY(),
                            level.getPlayerActor().getAngle(),
                            configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_DEPTH_SHADING).isEnabled(),
                            configurationSettings.getCVarInt(ConfigurationSettings.CVAR_ID_FOV).getValue(),
                            renderer.isOriginalScreenResolutionSupported()
                                    && configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_SCREEN_RESOLUTION).getItemIndex()
                                    == ConfigurationSettings.CVAR_ITEM_ID_SCREEN_RESOLUTION_ORIGINAL,
                            configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_CAMERA_POSITION).getItemIndex()
                                    == ConfigurationSettings.CVAR_ITEM_ID_CAMERA_BEHIND_PLAYER,
                            dynamicLighting,
                            wallHeight);
                    level.updateVisibilityMap(renderable3DScene.getCameraX(), renderable3DScene.getCameraY());
                    level.setup3DScene(
                            game.getEgaGraph(),
                            renderable3DScene,
                            timeStampOfWorldCurrentFrame,
                            gameTimer.getTicksForWorld());
                    if (dynamicLighting && state == State.IN_GAME && readingScroll == NOT_READING_ANY_SCROLL) {
                        float handGlow = Math.max(
                                playerActions.getHandHeight() / 72.0f,
                                playerActions.getShotPower() / 56.0f);
                        if (handGlow > 0.0f) {
                            float angleRad = GameMath.degreesToRadians(level.getPlayerActor().getAngle());
                            float lx = level.getPlayerActor().getX() + 0.25f * (float) Math.sin(angleRad);
                            float ly = level.getPlayerActor().getY() - 0.25f * (float) Math.cos(angleRad);
                            float flicker = 0.94f + 0.06f * (float) Math.sin(timeStampOfPlayerCurrentFrame * 0.04);
                            renderable3DScene.addDynamicLight(new DynamicLight(
                                    lx, ly, 1.55f,
                                    1.0f, 0.78f, 0.42f,
                                    4.5f,
                                    0.95f * handGlow * flicker));
                        }
                    }
                    renderable3DScene.setFullHeightView(reducedStatusBar);
                    boolean pathTracing = renderer.isRayTracingSupported()
                            && configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_PATH_TRACING).isEnabled();
                    boolean rayTracing = renderer.isRayTracingSupported()
                            && configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_RAY_TRACING).isEnabled();
                    boolean anyRt = pathTracing || rayTracing;
                    renderable3DScene.setPathTracing(pathTracing);
                    renderable3DScene.setRayTracing(rayTracing);
                    renderable3DScene.setRtReflections(anyRt
                            && configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_RT_REFLECTIONS).isEnabled());
                    renderable3DScene.setSurfaceRelief(anyRt
                            && configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_SURFACE_RELIEF).isEnabled());
                    renderable3DScene.setVolumetricFog(anyRt
                            && configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_VOLUMETRIC_FOG).isEnabled());
                    renderable3DScene.setRtDenoising(anyRt
                            ? configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_RT_DENOISING).getItemIndex()
                            : ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_OFF);
                    renderable3DScene.finalizeFrame();
                    renderer.render3DScene(renderable3DScene);
                }
            }
        }

        renderer.prepare2DRendering(state == State.HELP);

        if (state == State.HELP) {
            drawTiledWindow(renderer, 1, 1, 78, 23);
            game.drawHelpPage();
        }

        int baseStatusBarTopY = game.isCatacomb3D() ? 144 : 120;
        int statusBarTopY = reducedStatusBar
                ? Renderable3DScene.computeStatusBarTopY(baseStatusBarTopY, statusBarScale)
                : baseStatusBarTopY;

        if (state == State.IN_GAME) {
            if (readingScroll != NOT_READING_ANY_SCROLL) {
                game.drawScroll(readingScroll);
            } else {
                if (playerActions.getHandHeight() > 0) {
                    int pictureIndex = game.getEgaGraph().getHandPictureIndex();
                    if (game.isCatacomb3D() && playerActions.getShotPower() > 0
                            && (gameTimer.getTicksForPlayer() % 16) < 8) {
                        pictureIndex++;
                    }
                    Picture handPicture = game.getEgaGraph().getMaskedPicture(pictureIndex);
                    int offsetX = game.isCatacomb3D() ? 92 : 120;
                    renderer.render2DPictureSegment(handPicture, offsetX,
                            statusBarTopY - playerActions.getHandHeight(), 0, 0,
                            handPicture.getImageWidth(), playerActions.getHandHeight());
                }
                manaBar.draw(renderer, statusBarTopY - baseStatusBarTopY);
            }
        }

        String locationMessage = resolveLocationMessage();

        if (((state == State.IN_GAME || state == State.ENTERING_LEVEL || state == State.WARP_CHEAT_DIALOG
                || state == State.GOD_MODE_CHEAT_DIALOG || state == State.FREE_ITEMS_CHEAT_DIALOG
                || state == State.AUTO_MAP_DIALOG || state == State.VERIFY_GATE_EXIT || state == State.EXIT_GAME)
                && (!menu.isActive() || game.isCatacombAdventureSeries()))
                || (state == State.VICTORY && game.isCatacombAdventureSeries())) {
            int playerHealth = (level != null) ? level.getPlayerActor().getHealth() : 100;
            float playerAngle = (level != null) ? level.getPlayerActor().getAngle() : 0.0f;
            int levelIndex = (level != null) ? level.getLevelIndex() : 0;
            int margin = renderer.getAdditionalMarginDueToWideScreen(aspectRatio);
            if (reducedStatusBar) {
                renderer.push2DTransform(160.0f, 200.0f, statusBarScale);
            }
            try {
                game.drawStatusBar(playerHealth, locationMessage, playerInventory, margin,
                        playerAngle, levelIndex, playerActions.getShotPower(), score.getPoints());

                if (state != State.VICTORY && game.isCatacombAdventureSeries()) {
                    drawAdventureStatusAndRadar(renderer);
                }
            } finally {
                if (reducedStatusBar) {
                    renderer.pop2DTransform();
                }
            }
        }

        drawStateOverlays(renderer, aspectRatio);

        if (state == State.IN_GAME || state == State.ENTERING_LEVEL) {
            if (timeStampFadeEffect + 1000L > gameTimer.getActualTime()) {
                fadeEffect.drawOverlay(renderer, gameTimer.getActualTime() - timeStampFadeEffect);
            } else if (timeStampFadeEffect != 0L && !menu.isActive() && messageInPopup.isEmpty()
                    && readingScroll == NOT_READING_ANY_SCROLL && level != null
                    && !level.getPlayerActor().isDead()) {
                timeStampFadeEffect = 0L;
                gameTimer.resume();
            }
        }

        if (menu.isActive()) {
            if (game.isCatacombAdventureSeries()) {
                drawTiledWindow(renderer, 2, 1, 36, 13);
            }
            menu.draw(renderer, game.getEgaGraph(), game.getMenuCursorPic(), gameTimer.getActualTime());
        }

        drawFpsOverlay(renderer, aspectRatio);

        int margin = renderer.getAdditionalMarginDueToWideScreen(aspectRatio);
        renderableOverscanBorder.draw(renderer, margin, gameTimer.getActualTime(), state == State.HELP);

        renderer.unprepare2DRendering();
    }

    private String resolveLocationMessage() {
        if (state != State.IN_GAME && state != State.VICTORY && state != State.VERIFY_GATE_EXIT) {
            return "";
        }
        if (level.getPlayerActor().isDead() || (state == State.VICTORY && victoryState == VICTORY_STATE_DONE)) {
            return "Press ESC to open the menu.";
        }
        if (state == State.VERIFY_GATE_EXIT) {
            return "Pass this way?      Y/N";
        }
        if (readingScroll != NOT_READING_ANY_SCROLL) {
            return "Press ENTER to exit.";
        }
        int floorTile = level.getWallTile((int) level.getPlayerActor().getX(), (int) level.getPlayerActor().getY());
        if (floorTile > 180 && level.getLevelIndex() < game.getEgaGraph().getNumberOfWorldLocationNames()) {
            LevelLocationNames names = game.getEgaGraph().getWorldLocationNames(level.getLevelIndex());
            int locIdx = floorTile - 180;
            String msg = names.getLocationName(locIdx);
            boolean borderShouldFlash = names.borderShouldFlash(locIdx);
            if (!insideBorderFlashLocation && borderShouldFlash) {
                insideBorderFlashLocation = true;
                overscanBorder.setColor(gameTimer.getActualTime(), 15 | 56, GameMath.ticksToMilliseconds(20L));
            } else if (insideBorderFlashLocation && !borderShouldFlash) {
                insideBorderFlashLocation = false;
            }
            return msg;
        }
        return "";
    }

    private void drawAdventureStatusAndRadar(IRenderer renderer) {
        long remainingFreezeTime = gameTimer.getRemainingFreezeTime();
        int remainingFreezeTimeTicks = (int) ((remainingFreezeTime * 70L) / 30000L);
        if (remainingFreezeTimeTicks != lastFreezeTimeTick) {
            lastFreezeTimeTick = remainingFreezeTimeTicks;
            game.playSoundFreezeTimeTick(lastFreezeTimeTick);
        }
        String freezeMessage = "Time Stopped: " + remainingFreezeTimeTicks;
        String statusText = (statusMessage != null) ? statusMessage
                : (readingScroll != NOT_READING_ANY_SCROLL) ? "Reading Scroll"
                : (remainingFreezeTime != 0) ? freezeMessage
                : playerActions.getStatusMessage();
        RenderableText rt = new RenderableText(game.getEgaGraph().getFont(3));
        rt.centered(statusText, EgaColor.EGA_BRIGHT_YELLOW, 156, 189);
        renderer.renderText(rt);

        if (state == State.IN_GAME || state == State.WARP_CHEAT_DIALOG
                || state == State.GOD_MODE_CHEAT_DIALOG || state == State.FREE_ITEMS_CHEAT_DIALOG
                || state == State.AUTO_MAP_DIALOG || state == State.VERIFY_GATE_EXIT) {
            float radarCenterX = 276.5f;
            float radarCenterY = 153.5f;
            float radarXRadius = 21.0f;
            float radarYRadius = 15.0f;
            float playerAngleInRadians = GameMath.degreesToRadians(level.getPlayerActor().getAngle());
            float northOffsetX = radarXRadius * (float) Math.sin(playerAngleInRadians);
            float northOffsetY = radarYRadius * (float) Math.cos(playerAngleInRadians);
            int northScreenX = (int) (radarCenterX - northOffsetX - 4.5f);
            int northScreenY = (int) (radarCenterY - northOffsetY - 2.5f);
            renderer.render2DPicture(game.getEgaGraph().getSprite(game.getNorthIconSprite()), northScreenX, northScreenY);
            renderer.render2DBar((int) radarCenterX, (int) radarCenterY, 1, 1, EgaColor.EGA_BRIGHT_WHITE);

            for (int blipIndex = 0; blipIndex < radarModel.getNumberOfBlips(); blipIndex++) {
                Radar.RadarBlip blip = radarModel.getRadarBlip(blipIndex);
                renderer.render2DBar((int) (radarCenterX + blip.offsetX()),
                        (int) (radarCenterY + blip.offsetY()), 1, 1, blip.color());
            }
        }
    }

    private void drawStateOverlays(IRenderer renderer, float aspectRatio) {
        if (state == State.ENTERING_LEVEL) {
            int margin = renderer.getAdditionalMarginDueToWideScreen(aspectRatio);
            RenderableText rt = new RenderableText(game.getEgaGraph().getFont(3));
            if (game.isCatacomb3D()) {
                renderer.render2DBar(-margin, 0, 264 + (2 * margin), 144, EgaColor.EGA_BRIGHT_BLUE);
                renderer.render2DPicture(game.getEgaGraph().getPicture(159), 57, 52);
                rt.centered(level.getLevelName(), EgaColor.EGA_DARK_GRAY, 132, 76);
            } else {
                renderer.render2DBar(-margin, 0, 320 + (2 * margin), 120, EgaColor.EGA_BLACK);
                int width = level.getLevelName().length();
                if (width == 0) {
                    String enterAreaText = (game.getId() == GameId.CATACOMB_ARMAGEDDON_V102)
                            ? "You enter a new area ..."
                            : "A new challenge awaits you.";
                    drawCenteredTiledWindow(renderer, enterAreaText.length(), 3);
                    rt.centered(enterAreaText, EgaColor.EGA_DARK_GRAY, 160, 56);
                } else {
                    if (width < 20) {
                        width = 20;
                    }
                    drawCenteredTiledWindow(renderer, width, 5);
                    rt.centered("You have arrived at", EgaColor.EGA_DARK_GRAY, 160, 49);
                    rt.centered(level.getLevelName(), EgaColor.EGA_DARK_GRAY, 160, 58);
                }
            }
            renderer.renderText(rt);
        }

        if (state == State.IN_GAME && !messageInPopup.isEmpty()) {
            int popupWidthInTiles = messageInPopup.length() > 24 ? 30 : 20;
            drawCenteredTiledWindow(renderer, popupWidthInTiles, 4);
            RenderableText rt = new RenderableText(game.getEgaGraph().getFont(3));
            rt.centered(messageInPopup, EgaColor.EGA_DARK_GRAY, 160, 49);
            renderer.renderText(rt);
        }

        if (state == State.WARP_CHEAT_DIALOG) {
            drawCenteredTiledWindow(renderer, 26, 3);
            boolean startsAtZero = game.isCatacombAdventureSeries();
            int firstLevel = startsAtZero ? 0 : 1;
            int totalLevels = game.getGameMaps().getNumberOfLevels();
            int lastLevel = startsAtZero ? (totalLevels - 1) : totalLevels;
            String warpText = "Warp to which level(" + firstLevel + "-" + lastLevel + "):" + warpCheatTextField;
            RenderableText rt = new RenderableText(game.getEgaGraph().getFont(3));
            rt.leftAligned(warpText, EgaColor.EGA_DARK_GRAY, 70, 56);
            renderer.renderText(rt);
        }

        if (state == State.AUTO_MAP_DIALOG && level != null) {
            int autoMapMode = configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_AUTO_MAP_MODE).getItemIndex();
            if (autoMapMode == ConfigurationSettings.CVAR_ITEM_ID_AUTO_MAP_ORIGINAL) {
                autoMap.drawClassic(renderer, game.getEgaGraph(), level,
                        renderer.getAdditionalMarginDueToWideScreen(aspectRatio));
            } else {
                renderableLevelStatistics.draw(
                        renderer,
                        game.getEgaGraph().getFont(3),
                        renderer.getAdditionalMarginDueToWideScreen(aspectRatio),
                        gameTimer.getMillisecondsForPlayer(),
                        level.getGroundColor());
            }
        }

        if (state == State.GOD_MODE_CHEAT_DIALOG) {
            drawCenteredTiledWindow(renderer, 12, 2);
            RenderableText rt = new RenderableText(game.getEgaGraph().getFont(3));
            rt.centered(godModeIsOn ? "God mode ON" : "God mode OFF", EgaColor.EGA_DARK_GRAY, 160, 52);
            renderer.renderText(rt);
        }

        if (state == State.FREE_ITEMS_CHEAT_DIALOG) {
            drawCenteredTiledWindow(renderer, 12, 2);
            RenderableText rt = new RenderableText(game.getEgaGraph().getFont(3));
            rt.centered("Free items!", EgaColor.EGA_DARK_GRAY, 160, 52);
            renderer.renderText(rt);
        }

        if (level != null && level.getPlayerActor().isDead()
                && playerInventory.getPotions() > 0 && game.isCatacombAdventureSeries()) {
            drawCenteredTiledWindow(renderer, 35, 3);
            RenderableText rt = new RenderableText(game.getEgaGraph().getFont(3));
            rt.centered("You should use your Cure Potions wisely", EgaColor.EGA_DARK_GRAY, 160, 56);
            renderer.renderText(rt);
        }

        if (state == State.VICTORY && victoryState == VICTORY_STATE_DONE) {
            game.drawFinal();
        }
        if (state == State.INTRODUCTION) {
            game.getIntroView().drawIntroduction(timeStampOfPlayerCurrentFrame);
        }
        if (state == State.REQUEST_DIFFICULTY_LEVEL) {
            game.getIntroView().drawRequestDifficultyLevel(playerInput.isGameControllerDetected());
        }
        if (state == State.SHOW_DIFFICULTY_LEVEL && difficultyLevel == IGame.DifficultyLevel.EASY) {
            game.getIntroView().drawNoviceSelected();
        }
        if (state == State.SHOW_DIFFICULTY_LEVEL && difficultyLevel == IGame.DifficultyLevel.HARD) {
            game.getIntroView().drawWarriorSelected();
        }
        if (state == State.STAND_BEFORE_GATE) {
            game.getIntroView().drawStandBeforeGate();
        }
        if (state == State.BACK_FOR_MORE) {
            game.getIntroView().drawBackForMore();
        }
    }

    private void drawFpsOverlay(IRenderer renderer, float aspectRatio) {
        int showFpsMode = configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_SHOW_FPS_MODE).getItemIndex();
        if (showFpsMode != ConfigurationSettings.CVAR_ITEM_ID_SHOW_FPS_OFF) {
            int offsetX = 6 - renderer.getAdditionalMarginDueToWideScreen(aspectRatio);
            String fpsStr = (showFpsMode == ConfigurationSettings.CVAR_ITEM_ID_SHOW_FPS_MINIMAL)
                    ? Integer.toString(framesCounter.getFramesPerSecond())
                    : (framesCounter.getFramesPerSecond() + " FPS");
            RenderableText rt10 = new RenderableText(DefaultFont.get(renderer, 10));
            rt10.leftAligned(fpsStr, EgaColor.EGA_BRIGHT_YELLOW, offsetX, 2);
            renderer.renderText(rt10);

            if (showFpsMode == ConfigurationSettings.CVAR_ITEM_ID_SHOW_FPS_EXTENDED) {
                String dims = renderer.getWindowWidth() + " x " + renderer.getWindowHeight();
                RenderableText rt7 = new RenderableText(DefaultFont.get(renderer, 7));
                rt7.leftAligned(dims, EgaColor.EGA_BRIGHT_YELLOW, offsetX, 14);
                rt7.leftAligned(renderer.getGraphicsApiVersion(), EgaColor.EGA_BRIGHT_YELLOW, offsetX, 22);
                rt7.leftAligned(renderer.getGraphicsAdapterVendor(), EgaColor.EGA_BRIGHT_YELLOW, offsetX, 30);
                rt7.leftAligned(renderer.getGraphicsAdapterModel(), EgaColor.EGA_BRIGHT_YELLOW, offsetX, 38);
                renderer.renderText(rt7);
            }
        }
    }

    private void drawCenteredTiledWindow(IRenderer renderer, int width, int height) {
        drawTiledWindow(renderer, (40 - width) / 2, (15 - height) / 2, width, height);
    }

    private void drawTiledWindow(IRenderer renderer, int x, int y, int width, int height) {
        renderer.render2DBar(x * 8, y * 8, width * 8, height * 8, EgaColor.EGA_LIGHT_GRAY);
        RenderableTiles tiles = new RenderableTiles(game.getEgaGraph().getTilesSize8Masked());
        tiles.drawWindow(x, y, width, height);
        renderer.renderTiles(tiles);
    }

    private void enterKeyReleased() {
        if (readingScroll != NOT_READING_ANY_SCROLL) {
            readingScroll = NOT_READING_ANY_SCROLL;
            if (!takingChest) {
                gameTimer.resume();
            }
        }

        if (state == State.INTRODUCTION) {
            if (game.isCatacomb3D()) {
                openMenu();
            } else if (game.getId() == GameId.CATACOMB_ABYSS_V112) {
                state = State.STAND_BEFORE_GATE;
                difficultyLevel = IGame.DifficultyLevel.HARD;
            } else {
                state = State.REQUEST_DIFFICULTY_LEVEL;
            }
        } else if (state == State.SHOW_DIFFICULTY_LEVEL) {
            state = State.STAND_BEFORE_GATE;
        } else if (state == State.STAND_BEFORE_GATE) {
            state = State.ENTERING_LEVEL;
            timeStampToEnterGame = gameTimer.getActualTime() + 2000L;
            warpToLevel = 0;
        } else if (state == State.WARP_CHEAT_DIALOG) {
            state = State.IN_GAME;
            int levelIndexOnScreen = 0;
            try {
                if (warpCheatTextField.length() > 0) {
                    levelIndexOnScreen = Integer.parseInt(warpCheatTextField.toString());
                }
            } catch (NumberFormatException ignored) {
            }
            int levelIndexInGameMaps = game.isCatacomb3D() ? (levelIndexOnScreen - 1) : levelIndexOnScreen;
            if (levelIndexInGameMaps >= 0 && levelIndexInGameMaps < game.getGameMaps().getNumberOfLevels()) {
                warpToLevel = levelIndexInGameMaps;
            }
            warpCheatTextField.setLength(0);
            if (!takingChest) {
                gameTimer.resume();
            }
        } else if (state == State.GOD_MODE_CHEAT_DIALOG
                || state == State.FREE_ITEMS_CHEAT_DIALOG
                || state == State.AUTO_MAP_DIALOG) {
            state = State.IN_GAME;
            if (!takingChest) {
                gameTimer.resume();
            }
        }
    }

    public boolean think() {
        long currentTimestampOfPlayer = gameTimer.getMillisecondsForPlayer();
        long currentTimestampOfWorld = gameTimer.getMilliSecondsForWorld();

        timeStampOfPlayerPreviousFrame = timeStampOfPlayerCurrentFrame;
        timeStampOfPlayerCurrentFrame = currentTimestampOfPlayer;
        timeStampOfWorldPreviousFrame = timeStampOfWorldCurrentFrame;
        timeStampOfWorldCurrentFrame = currentTimestampOfWorld;
        if (timeStampOfPlayerPreviousFrame == 0L) {
            return false;
        }

        syncAudioDriverModes();

        if (menu.isActive()) {
            menu.setSaveGameEnabled((state == State.IN_GAME || state == State.WARP_CHEAT_DIALOG
                    || state == State.GOD_MODE_CHEAT_DIALOG || state == State.FREE_ITEMS_CHEAT_DIALOG
                    || state == State.AUTO_MAP_DIALOG) && !level.getPlayerActor().isDead());
            IMenu.MenuCommand command = menu.processInput(playerInput);
            switch (command) {
                case START_NEW_GAME -> {
                    if (game.getId() == GameId.CATACOMB_ABYSS_V112) {
                        startNewGameWithoutDifficultySelection();
                    } else {
                        startNewGameWithDifficultySelection();
                    }
                }
                case START_NEW_GAME_EASY -> {
                    difficultyLevel = IGame.DifficultyLevel.EASY;
                    startNewGame();
                    closeMenu();
                }
                case START_NEW_GAME_NORMAL -> {
                    difficultyLevel = IGame.DifficultyLevel.NORMAL;
                    startNewGame();
                    closeMenu();
                }
                case START_NEW_GAME_HARD -> {
                    difficultyLevel = IGame.DifficultyLevel.HARD;
                    startNewGame();
                    closeMenu();
                }
                case EXIT_GAME -> {
                    state = State.EXIT_GAME;
                    if (game.isCatacombAdventureSeries()) {
                        displayStatusMessage("FARE THEE WELL!", 2000);
                    }
                    gameTimer.resume();
                }
                case END_GAME -> {
                    unloadLevel();
                    state = State.INTRODUCTION;
                    gameTimer.reset();
                }
                case SAVE_GAME -> {
                    String saveGameName = menu.getNewSaveGameName();
                    if (storeGameToFile(saveGameName)) {
                        menu.showSavingPopup(saveGameName, gameTimer.getActualTime());
                        if (!savedGames.contains(saveGameName)) {
                            savedGames.add(saveGameName);
                            playerInput.clearJustPressed();
                            menu.addNewSavedGame(playerInput, saveGameName);
                            return false;
                        }
                    }
                }
                case LOAD_GAME -> {
                    loadGameFromFile(menu.getNewSaveGameName());
                    startMusicIfNeeded();
                    playerInput.clearJustPressed();
                    return false;
                }
                case LOAD_DOS_GAME -> {
                    loadDosGameFromFile(menu.getNewSaveGameName());
                    startMusicIfNeeded();
                    playerInput.clearJustPressed();
                    return false;
                }
                case CLOSE_MENU -> {
                    closeMenu();
                    startMusicIfNeeded();
                    playerInput.clearJustPressed();
                    return false;
                }
                case NONE -> {
                }
            }
        } else {
            processNonMenuInputAndWorld();
        }

        if ((state == State.IN_GAME || state == State.ENTERING_LEVEL) && level == null) {
            loadLevel(warpToLevel);
        }

        if (timeStampOfPlayerCurrentFrame > timeStampEndOfStatusMessage) {
            statusMessage = null;
        }

        if (state == State.EXIT_GAME && statusMessage == null) {
            return true;
        }

        playerInput.clearJustPressed();
        return false;
    }

    private void syncAudioDriverModes() {
        SoundDriver driver = SoundDriver.getInstance();
        SoundMode soundMode = driver.getSoundMode();
        int soundModeIndex = configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_SOUND_MODE).getItemIndex();
        if (soundModeIndex == ConfigurationSettings.CVAR_ITEM_ID_SOUND_MODE_OFF && soundMode != SoundMode.OFF) {
            driver.setSoundMode(SoundMode.OFF);
        } else if (soundModeIndex == ConfigurationSettings.CVAR_ITEM_ID_SOUND_MODE_PC_SPEAKER
                && soundMode != SoundMode.PC) {
            driver.setSoundMode(SoundMode.PC);
        } else if (soundModeIndex == ConfigurationSettings.CVAR_ITEM_ID_SOUND_MODE_ADLIB
                && soundMode != SoundMode.ADLIB) {
            driver.setSoundMode(SoundMode.ADLIB);
        }

        MusicMode musicMode = driver.getMusicMode();
        boolean adlibMusic = isMusicSetToAdlibInConfiguration();
        if (adlibMusic && musicMode == MusicMode.OFF) {
            driver.setMusicMode(MusicMode.ADLIB);
        } else if (!adlibMusic && musicMode == MusicMode.ADLIB) {
            driver.setMusicMode(MusicMode.OFF);
        }
    }

    private void processNonMenuInputAndWorld() {
        if (state == State.IN_GAME) {
            if (score.update(timeStampOfPlayerCurrentFrame)) {
                game.playSoundGetPoints();
            }

            ControlAction[] actions = ControlAction.values();
            for (int i = ControlAction.MOVE_FORWARD.ordinal(); i < actions.length; i++) {
                playerActions.setActionActive(actions[i], isActionActive(actions[i]));
            }

            if (!configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_MOUSE_LOOK).isEnabled()) {
                if (!isActionActive(ControlAction.MOVE_FORWARD)) {
                    if (playerInput.getRelativeMouseYPos() < -1.0f) {
                        timeStampLastMouseMoveForward = timeStampOfPlayerCurrentFrame;
                    }
                    if (timeStampLastMouseMoveForward + 100L > timeStampOfPlayerCurrentFrame) {
                        playerActions.setActionActive(ControlAction.MOVE_FORWARD, true);
                    }
                }
                if (!isActionActive(ControlAction.MOVE_BACKWARD)) {
                    if (playerInput.getRelativeMouseYPos() > 1.0f) {
                        timeStampLastMouseMoveBackward = timeStampOfPlayerCurrentFrame;
                    }
                    if (timeStampLastMouseMoveBackward + 100L > timeStampOfPlayerCurrentFrame) {
                        playerActions.setActionActive(ControlAction.MOVE_BACKWARD, true);
                    }
                }
            }
        }

        if (state == State.WARP_CHEAT_DIALOG) {
            for (int d = 0; d <= 9; d++) {
                KeyCode key = KeyCode.values()[KeyCode.KEY_0.ordinal() + d];
                if (playerInput.isKeyJustPressed(key)) {
                    textFieldInput((char) ('0' + d));
                }
            }
            for (int d = 1; d <= 9; d++) {
                KeyCode kp = KeyCode.values()[KeyCode.KP_1.ordinal() + (d - 1)];
                if (playerInput.isKeyJustPressed(kp)) {
                    textFieldInput((char) ('0' + d));
                }
            }
            if (playerInput.isKeyJustPressed(KeyCode.KP_0)) {
                textFieldInput('0');
            }
            if (playerInput.isKeyJustPressed(KeyCode.BACKSPACE)) {
                backspacePressed();
            }
        }

        if (playerInput.isKeyPressed(KeyCode.F10)
                && state == State.INTRODUCTION
                && game.getId() == GameId.CATACOMB_ABYSS_V113) {
            menu.openDemo();
        }

        if (!playerInput.hasFocus() && state == State.IN_GAME && !menu.isActive()) {
            openMenu();
            game.getAudioPlayer().stopMusic();
            playerInput.clearAll();
        }

        if (playerInput.isKeyJustPressed(KeyCode.RETURN)
                || playerInput.isGameControllerButtonJustPressed(GamepadButton.SOUTH)) {
            enterKeyReleased();
        }

        if (state == State.AUTO_MAP_DIALOG && level != null) {
            float statusBarScale = ConfigurationSettings.getStatusBarScale(
                    configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_STATUS_BAR_SIZE).getItemIndex());
            boolean reducedStatusBar = (statusBarScale < 0.999f) && !game.isCatacomb3D();
            autoMap.processInput(
                    playerInput,
                    level,
                    gameTimer.getActualTime(),
                    configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_AUTO_MAP_MODE).getItemIndex(),
                    Renderable3DScene.computeActive3DViewArea(game.getOriginal3DViewArea(), reducedStatusBar));
        }

        if (playerInput.isKeyPressed(game.getCheatsKeyCode())) {
            if (playerInput.isKeyPressed(KeyCode.W)) {
                showWarpCheatDialog();
            }
            if (playerInput.isKeyPressed(KeyCode.G)) {
                showGodModeCheatDialog();
            }
            if (playerInput.isKeyPressed(KeyCode.I)) {
                showFreeItemsCheatDialog();
            }
            if (playerInput.isKeyPressed(KeyCode.Z)) {
                freezeTimeCheat();
            }
            if (playerInput.isKeyPressed(KeyCode.O)) {
                showAutoMap(true);
            }
            if (playerInput.isKeyPressed(KeyCode.E)) {
                if (game.isCatacomb3D() && state == State.IN_GAME
                        && level.getLevelIndex() + 1 < game.getGameMaps().getNumberOfLevels()) {
                    warpToLevel = level.getLevelIndex() + 1;
                }
            }
        } else {
            if (state == State.IN_GAME) {
                for (int i = 0; i < 8; i++) {
                    KeyCode digitKey = KeyCode.values()[KeyCode.KEY_1.ordinal() + i];
                    if (playerInput.isKeyJustPressed(digitKey)) {
                        readScroll(i);
                    }
                }
            }

            if (playerInput.isKeyJustPressed(KeyCode.N)
                    || playerInput.isGameControllerButtonJustPressed(GamepadButton.EAST)) {
                keyNPressed();
            }
            if (state == State.IN_GAME && isActionJustPressed(ControlAction.USE_POTION)) {
                playerUsesPotion();
            }
            if (isActionJustPressed(ControlAction.SHOW_AUTO_MAP)) {
                if (state == State.IN_GAME) {
                    showAutoMap(false);
                } else if (state == State.AUTO_MAP_DIALOG) {
                    state = State.IN_GAME;
                    if (!takingChest) {
                        gameTimer.resume();
                    }
                }
            }
            if (playerInput.isKeyJustPressed(KeyCode.W)
                    || playerInput.isGameControllerButtonJustPressed(GamepadButton.WEST)) {
                keyWPressed();
            }
            if (playerInput.isKeyJustPressed(KeyCode.Y)
                    || playerInput.isGameControllerButtonJustPressed(GamepadButton.SOUTH)) {
                keyYPressed();
            }
        }

        if (playerInput.isKeyPressed(KeyCode.F2)) {
            menu.openSoundMenu();
            game.getAudioPlayer().stopMusic();
            gameTimer.pause();
        }
        if (playerInput.isKeyPressed(KeyCode.F3)) {
            menu.openSaveGameMenu();
            game.getAudioPlayer().stopMusic();
            gameTimer.pause();
        }
        if (playerInput.isKeyPressed(KeyCode.F4)) {
            if (state == State.INTRODUCTION && game.getIntroView().canShowBackForMore()) {
                state = State.BACK_FOR_MORE;
            }
            menu.openRestoreGameMenu();
            game.getAudioPlayer().stopMusic();
            gameTimer.pause();
        }
        if (playerInput.isKeyJustPressed(KeyCode.F5)) {
            quickSave();
        }
        if (playerInput.isKeyJustPressed(KeyCode.F6)) {
            if (quickLoad()) {
                return;
            }
        }

        if (state != State.HELP
                && state != State.WARP_CHEAT_DIALOG
                && state != State.GOD_MODE_CHEAT_DIALOG
                && state != State.FREE_ITEMS_CHEAT_DIALOG
                && (playerInput.isKeyJustPressed(KeyCode.ESCAPE)
                || playerInput.isGameControllerButtonJustPressed(GamepadButton.START))) {
            openMenu();
            game.getAudioPlayer().stopMusic();
            if (level != null && level.getPlayerActor().isDead()) {
                score.updateAll();
                menu.checkHighScore(level.getLevelIndex(), score.getPoints());
            }
        } else if (state == State.HELP) {
            if (game.processInputOnHelpPage(playerInput)) {
                state = (level == null) ? State.INTRODUCTION : State.IN_GAME;
            }
        } else if ((state == State.IN_GAME
                || (state == State.INTRODUCTION && game.getId() == GameId.CATACOMB_ABYSS_V112))
                && game.isCatacombAdventureSeries()
                && playerInput.isKeyJustPressed(KeyCode.F1)) {
            state = State.HELP;
            if (menu.isActive()) {
                menu.setActive(false);
            }
        } else if (state == State.VICTORY && victoryState == VICTORY_STATE_DONE
                && playerInput.isAnyKeyPressed()) {
            score.updateAll();
            menu.setActive(true);
            menu.checkHighScore(level.getLevelIndex(), score.getPoints());
        } else if ((state == State.WARP_CHEAT_DIALOG
                || state == State.GOD_MODE_CHEAT_DIALOG
                || state == State.FREE_ITEMS_CHEAT_DIALOG)
                && playerInput.isKeyJustPressed(KeyCode.ESCAPE)) {
            state = State.IN_GAME;
            warpCheatTextField.setLength(0);
            if (!takingChest) {
                gameTimer.resume();
            }
        }

        if (state == State.ENTERING_LEVEL && timeStampToEnterGame < gameTimer.getActualTime()) {
            state = State.IN_GAME;
            setOverlayOnNextDraw = true;
            startMusicIfNeeded();
        }

        if (state == State.VICTORY) {
            updateVictorySequence();
        }

        if (state == State.IN_GAME) {
            updateInGameFrame();
        }
    }

    private void updateVictorySequence() {
        switch (victoryState) {
            case VICTORY_STATE_PLAY_GET_BOLT -> {
                game.playSoundGetBolt();
                victoryState++;
            }
            case VICTORY_STATE_PLAY_GET_NUKE -> {
                game.playSoundGetNuke();
                victoryState++;
            }
            case VICTORY_STATE_PLAY_GET_POTION -> {
                game.playSoundGetPotion();
                victoryState++;
            }
            case VICTORY_STATE_PLAY_GET_KEY -> {
                game.playSoundGetKey();
                victoryState++;
            }
            case VICTORY_STATE_PLAY_GET_SCROLL -> {
                game.playSoundGetScroll();
                victoryState++;
            }
            case VICTORY_STATE_PLAY_GET_POINT -> {
                game.playSoundGetPoints();
                victoryState++;
            }
            case VICTORY_STATE_PLAYING_GET_BOLT,
                    VICTORY_STATE_PLAYING_GET_NUKE,
                    VICTORY_STATE_PLAYING_GET_POTION,
                    VICTORY_STATE_PLAYING_GET_KEY,
                    VICTORY_STATE_PLAYING_GET_SCROLL,
                    VICTORY_STATE_PLAYING_GET_POINT -> {
                if (!game.getAudioPlayer().isPlaying()) {
                    victoryState++;
                }
            }
            default -> {
            }
        }
    }

    private void updateInGameFrame() {
        boolean manaBarEnabledInConfig = configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_MANA_BAR).isEnabled();
        if (manaBarEnabledInConfig != manaBar.isEnabled()) {
            manaBar.reset(manaBarEnabledInConfig);
        }

        if (!level.getPlayerActor().isDead()) {
            if (keyToTake != KeyId.NO_KEY) {
                if (game.isCatacomb3D()) {
                    playerInventory.takeKey(keyToTake.ordinal());
                    startTakeKey = 0L;
                    keyToTake = KeyId.NO_KEY;
                    game.playSoundUseKey();
                } else if (startTakeKey != 0L) {
                    if (startTakeKey + 2000L < gameTimer.getActualTime()) {
                        messageInPopup = "";
                        playerInventory.takeKey(keyToTake.ordinal());
                        gameTimer.resume();
                        startTakeKey = 0L;
                        keyToTake = KeyId.NO_KEY;
                    }
                } else {
                    startTakeKey = gameTimer.getActualTime();
                    gameTimer.pause();
                    messageInPopup = "You use a " + getKeyName(keyToTake) + " key";
                    game.playSoundUseKey();
                }
            }

            if (!messageInPopup.isEmpty() && startTakeKey == 0L && playerInput.isAnyKeyPressed()) {
                messageInPopup = "";
                gameTimer.resume();
            }

            if (timeStampOfPlayerCurrentFrame > timeStampOfPlayerPreviousFrame) {
                updatePlayerMovementAndWeapons();
                thinkActors();
                thinkNonBlockingActors();
            }

            if (readingScroll == NOT_READING_ANY_SCROLL) {
                if (takingChest) {
                    if (!game.getAudioPlayer().isPlaying()) {
                        if (playerInventory.hasItemsInChest()) {
                            playerInventory.giveNextItemInChest();
                        } else {
                            takingChest = false;
                            gameTimer.resume();
                        }
                    }
                } else if (playerInventory.hasItemsInChest()) {
                    playerInventory.giveNextItemInChest();
                }
            }
        }

        if (level.getPlayerActor().isDead() && !gameTimer.isPaused()) {
            gameTimer.pause();
            if (game.isCatacomb3D()) {
                setOverlayOnNextDraw = true;
            }
        }

        radarModel.resetRadar(level.getPlayerActor(), playerInventory, timeStampOfPlayerCurrentFrame);
        int mapSize = level.getLevelWidth() * level.getLevelHeight();
        radarModel.addActors(level.getBlockingActors(), mapSize);
        radarModel.addActors(level.getNonBlockingActors(), level.getMaxNonBlockingActors());

        if (level.getLevelIndex() != warpToLevel && state != State.VERIFY_GATE_EXIT && keyToTake == KeyId.NO_KEY) {
            loadLevel(warpToLevel);
            playerActions.resetForNewLevel();
            state = State.ENTERING_LEVEL;
            timeStampToEnterGame = gameTimer.getActualTime() + 2000L;
            if (game.isCatacomb3D()) {
                setOverlayOnNextDraw = true;
                timeStampToEnterGame += 1000L;
                game.getAudioPlayer().stopMusic();
            }
        }
    }

    private void updatePlayerMovementAndWeapons() {
        manaBar.update(timeStampOfPlayerCurrentFrame);

        float degreesPerTic = playerActions.getActionActive(ControlAction.QUICK_TURN) ? 3.0f : 1.0f;
        long deltaTimeInMs = timeStampOfPlayerCurrentFrame - timeStampOfPlayerPreviousFrame;
        long truncatedDeltaTimeInMs = Math.min(deltaTimeInMs, 50L);
        float deltaTimeInTics = GameMath.millisecondsToTicks(truncatedDeltaTimeInMs);
        float turnSpeedFactor = configurationSettings.getCVarInt(ConfigurationSettings.CVAR_ID_TURN_SPEED).getValue() / 100.0f;

        if (playerActions.getActionActive(ControlAction.TURN_LEFT) && !playerActions.getActionActive(ControlAction.STRAFE)) {
            level.getPlayerActor().setAngle(
                    level.getPlayerActor().getAngle() - (degreesPerTic * deltaTimeInTics * turnSpeedFactor));
        }
        if (playerActions.getActionActive(ControlAction.TURN_RIGHT) && !playerActions.getActionActive(ControlAction.STRAFE)) {
            level.getPlayerActor().setAngle(
                    level.getPlayerActor().getAngle() + (degreesPerTic * deltaTimeInTics * turnSpeedFactor));
        }

        short rightAxisX = playerInput.getGameControllerAxisPressed(GamepadAxis.RIGHTX);
        int minAxis = 10000;
        if (rightAxisX < -minAxis) {
            float factor = (float) rightAxisX / -32768.0f;
            float sensitivityFactor =
                    configurationSettings.getCVarInt(ConfigurationSettings.CVAR_ID_GAME_CONTROLLER_AIM_SENSITIVITY).getValue() * 0.1f;
            level.getPlayerActor().setAngle(
                    level.getPlayerActor().getAngle() - (degreesPerTic * deltaTimeInTics * factor * sensitivityFactor));
        } else if (rightAxisX > minAxis) {
            float factor = (float) rightAxisX / 32767.0f;
            float sensitivityFactor =
                    configurationSettings.getCVarInt(ConfigurationSettings.CVAR_ID_GAME_CONTROLLER_AIM_SENSITIVITY).getValue() * 0.1f;
            level.getPlayerActor().setAngle(
                    level.getPlayerActor().getAngle() + (degreesPerTic * deltaTimeInTics * factor * sensitivityFactor));
        }

        if (Math.abs(playerInput.getRelativeMouseXPos()) > 0.001f) {
            float mouseMovement = playerInput.getRelativeMouseXPos() * deltaTimeInTics
                    * (configurationSettings.getCVarInt(ConfigurationSettings.CVAR_ID_MOUSE_SENSITIVITY).getValue() / 50.0f);
            level.getPlayerActor().setAngle(level.getPlayerActor().getAngle() + mouseMovement);
        }

        float playerSpeed = 5120.0f / 65536.0f;
        float ticks = GameMath.millisecondsToTicks(truncatedDeltaTimeInMs);
        boolean isRunning = configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_ALWAYS_RUN).isEnabled()
                != playerActions.getActionActive(ControlAction.RUN);
        float distance = isRunning ? (playerSpeed * ticks * 1.5f) : (playerSpeed * ticks);

        boolean strafeLeft = playerActions.getActionActive(ControlAction.STRAFE_LEFT)
                || (playerActions.getActionActive(ControlAction.STRAFE) && playerActions.getActionActive(ControlAction.TURN_LEFT))
                || (playerInput.getGameControllerAxisPressed(GamepadAxis.LEFTX) < -minAxis);
        boolean strafeRight = playerActions.getActionActive(ControlAction.STRAFE_RIGHT)
                || (playerActions.getActionActive(ControlAction.STRAFE) && playerActions.getActionActive(ControlAction.TURN_RIGHT))
                || (playerInput.getGameControllerAxisPressed(GamepadAxis.LEFTX) > minAxis);
        boolean moveForward = playerActions.getActionActive(ControlAction.MOVE_FORWARD)
                || (playerInput.getGameControllerAxisPressed(GamepadAxis.LEFTY) < -minAxis);
        boolean moveBackward = playerActions.getActionActive(ControlAction.MOVE_BACKWARD)
                || (playerInput.getGameControllerAxisPressed(GamepadAxis.LEFTY) > minAxis);

        if (moveForward && strafeLeft) {
            thrust(315, distance);
        } else if (moveBackward && strafeLeft) {
            thrust(225, distance);
        } else if (moveForward && strafeRight) {
            thrust(45, distance);
        } else if (moveBackward && strafeRight) {
            thrust(135, distance);
        } else if (moveForward) {
            thrust(0, distance);
        } else if (moveBackward) {
            thrust(180, distance);
        } else if (strafeLeft) {
            thrust(270, distance);
        } else if (strafeRight) {
            thrust(90, distance);
        }

        boolean autoFire = configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_AUTO_FIRE).isEnabled();
        boolean shoot = game.isCatacombAdventureSeries()
                ? playerActions.updateShoot(timeStampOfPlayerCurrentFrame, autoFire, manaBar)
                : playerActions.updateShootWithCharge(timeStampOfPlayerCurrentFrame, autoFire, manaBar);
        if (shoot) {
            int projectileId = level.getPlayerActor().getDecorateActor().projectileId;
            if (playerActions.getShotPower() == 56 && !playerActions.getActionActive(ControlAction.SHOOT)) {
                projectileId++;
                game.playSoundBoom();
            } else {
                game.playSoundShoot();
            }
            Decorate.DecorateActor projDecorate = game.getDecorateActors().get(projectileId);
            if (projDecorate != null) {
                Actor projectile = new Actor(level.getPlayerActor().getX(), level.getPlayerActor().getY(),
                        timeStampOfPlayerCurrentFrame, projDecorate);
                projectile.setAngle(level.getPlayerActor().getAngle());
                projectile.setActive(true);
                level.addNonBlockingActor(projectile);
            }
        }

        if (playerActions.isReadyToShootBolt(timeStampOfPlayerCurrentFrame)) {
            if (playerInventory.takeBolt()) {
                playerActions.shootBolt(timeStampOfPlayerCurrentFrame);
                game.playSoundUseBolt();
            } else {
                game.playSoundNoItem();
            }
        }

        if (playerActions.updateContinueBolt(timeStampOfPlayerCurrentFrame)) {
            int baseProjId = level.getPlayerActor().getDecorateActor().projectileId;
            int projectileId = game.isCatacomb3D() ? (baseProjId + 1) : baseProjId;
            Decorate.DecorateActor projDecorate = game.getDecorateActors().get(projectileId);
            if (projDecorate != null) {
                Actor projectile = new Actor(level.getPlayerActor().getX(), level.getPlayerActor().getY(),
                        timeStampOfWorldCurrentFrame, projDecorate);
                projectile.setAngle(level.getPlayerActor().getAngle());
                projectile.setActive(true);
                level.addNonBlockingActor(projectile);
            }
        }

        if (playerActions.updateShootNuke(timeStampOfPlayerCurrentFrame)) {
            if (playerInventory.takeNuke()) {
                game.playSoundUseNuke();
                Decorate.DecorateActor projDecorate =
                        game.getDecorateActors().get(level.getPlayerActor().getDecorateActor().projectileId + 1);
                if (projDecorate != null) {
                    for (int i = 0; i < 16; i++) {
                        Actor projectile = new Actor(level.getPlayerActor().getX(), level.getPlayerActor().getY(),
                                timeStampOfWorldCurrentFrame, projDecorate);
                        projectile.setAngle(i * 22.5f);
                        projectile.setActive(true);
                        level.addNonBlockingActor(projectile);
                    }
                }
            } else {
                game.playSoundNoItem();
            }
        }
    }

    private void thinkActors() {
        int width = level.getLevelWidth();
        int mapSize = width * level.getLevelHeight();
        Actor[] blocking = level.getBlockingActors();
        for (int i = 0; i < mapSize; i++) {
            Actor actor = blocking[i];
            if (actor != null) {
                if (!actor.isActive() && level.isTileVisibleForPlayer(i % width, i / width)) {
                    actor.setActive(true);
                }
                if (actor.isActive()) {
                    performActionOnActor(actor);
                    if (blocking[i] != null) {
                        blocking[i].think(timeStampOfWorldCurrentFrame);
                    }
                }
            }
        }
    }

    private void thinkNonBlockingActors() {
        Actor[] nonBlocking = level.getNonBlockingActors();
        for (int i = 0; i < level.getMaxNonBlockingActors(); i++) {
            if (nonBlocking[i] != null) {
                performActionOnActor(nonBlocking[i]);
                if (nonBlocking[i] != null) {
                    nonBlocking[i].think(timeStampOfWorldCurrentFrame);
                }
            }
        }
    }

    private void performActionOnActor(Actor actor) {
        Decorate.ActorAction action = actor.getAction();
        if (isOneTimeAction(action) && actor.isActionPerformed()) {
            return;
        }

        switch (action) {
            case ACTION_CHASE -> chase(actor, true, Level.ChaseTarget.CHASE_PLAYER);
            case ACTION_CHASE_LIKE_MAGE -> chaseLikeMage(actor);
            case ACTION_CHASE_LIKE_EYE -> {
                chaseLikeMage(actor);
                int simplifiedTimestamp = (int) ((timeStampOfWorldCurrentFrame % 1000L) / 250L);
                if (simplifiedTimestamp != actor.getTemp2()) {
                    actor.setTemp2(simplifiedTimestamp);
                    tryToShootPlayerWithProjectile(actor);
                }
            }
            case ACTION_CHASE_LIKE_INVIS_DUDE -> {
                if (actor.getTimeToNextAction() == 0L) {
                    actor.setTimeToNextAction(timeStampOfWorldCurrentFrame + ThreadLocalRandom.current().nextInt(10000));
                }
                if (timeStampOfWorldCurrentFrame >= actor.getTimeToNextAction()) {
                    actor.setState(Decorate.DecorateStateId.STATE_ID_PEEK, timeStampOfWorldCurrentFrame);
                    actor.setTimeToNextAction(0L);
                } else {
                    chase(actor, true, Level.ChaseTarget.CHASE_PLAYER);
                }
            }
            case ACTION_RUN_AWAY -> runAway(actor);
            case ACTION_BOUNCE -> bounce(actor);
            case ACTION_HIDE, ACTION_STATUE, ACTION_HANGING_SKELETON -> {
                if (actor.getTimeToNextAction() == 0L) {
                    actor.setTimeToNextAction(timeStampOfWorldCurrentFrame + GameMath.ticksToMilliseconds(actor.getTemp2()));
                    actor.setSolid(action == Decorate.ActorAction.ACTION_STATUE);
                }
                if (timeStampOfWorldCurrentFrame >= actor.getTimeToNextAction()) {
                    if (Math.abs(level.getPlayerActor().getX() - actor.getX()) > 1.1f + actor.getDecorateActor().size
                            || Math.abs(level.getPlayerActor().getY() - actor.getY()) > 1.1f + actor.getDecorateActor().size) {
                        actor.setState(Decorate.DecorateStateId.STATE_ID_RISE, timeStampOfWorldCurrentFrame);
                        actor.setSolid(true);
                        actor.setTimeToNextAction(0L);
                    }
                }
            }
            case ACTION_CHASE_LIKE_WET_MAN -> {
                if (actor.getTimeToNextAction() == 0L) {
                    actor.setTimeToNextAction(timeStampOfWorldCurrentFrame + 4000L
                            + (ThreadLocalRandom.current().nextInt(4) * 1000L));
                }
                if (timeStampOfWorldCurrentFrame >= actor.getTimeToNextAction()
                        && (Math.abs(level.getPlayerActor().getX() - actor.getX()) > 1.1f + actor.getDecorateActor().size
                        || Math.abs(level.getPlayerActor().getY() - actor.getY()) > 1.1f + actor.getDecorateActor().size)) {
                    actor.setState(Decorate.DecorateStateId.STATE_ID_SINK, timeStampOfWorldCurrentFrame);
                    actor.setTimeToNextAction(0L);
                } else {
                    chase(actor, true, Level.ChaseTarget.CHASE_PLAYER);
                }
            }
            case ACTION_CHASE_LIKE_RUNNING_EYE -> chaseLikeRunningEye(actor);
            case ACTION_HIDE_UNDER_WATER -> {
                if (actor.getTimeToNextAction() == 0L) {
                    actor.setSolid(false);
                    actor.setTimeToNextAction(timeStampOfWorldCurrentFrame + 4000L
                            + (ThreadLocalRandom.current().nextInt(4) * 1000L));
                }
                if (timeStampOfWorldCurrentFrame >= actor.getTimeToNextAction()
                        || (Math.abs(level.getPlayerActor().getX() - actor.getX()) < 2.0f + actor.getDecorateActor().size
                        && Math.abs(level.getPlayerActor().getY() - actor.getY()) < 2.0f + actor.getDecorateActor().size)) {
                    if (Math.abs(level.getPlayerActor().getX() - actor.getX()) > 1.1f + actor.getDecorateActor().size
                            || Math.abs(level.getPlayerActor().getY() - actor.getY()) > 1.1f + actor.getDecorateActor().size) {
                        actor.setState(Decorate.DecorateStateId.STATE_ID_RISE, timeStampOfWorldCurrentFrame);
                        actor.setSolid(true);
                        actor.setActionPerformed(true);
                        actor.setTimeToNextAction(0L);
                    }
                } else if ((timeStampOfWorldCurrentFrame / 1000L) % 10L == 0L) {
                    boolean isPeekAltAvail = actor.getDecorateActor().states.containsKey(Decorate.DecorateStateId.STATE_ID_PEEK_ALTERNATIVE);
                    Decorate.DecorateStateId newState = (isPeekAltAvail && ThreadLocalRandom.current().nextInt(2) == 0)
                            ? Decorate.DecorateStateId.STATE_ID_PEEK_ALTERNATIVE
                            : Decorate.DecorateStateId.STATE_ID_PEEK;
                    actor.setState(newState, timeStampOfWorldCurrentFrame);
                    actor.setActionPerformed(true);
                } else {
                    chase(actor, true, Level.ChaseTarget.CHASE_PLAYER);
                }
            }
            case ACTION_ATTACK -> {
                if (actor.getDecorateActor().damage > 0) {
                    if (actor.wouldCollideWithActor(level.getPlayerActor().getX(), level.getPlayerActor().getY(), 1.1f)) {
                        if (!godModeIsOn) {
                            int baseDamage = actor.getDecorateActor().damage;
                            int damage = (difficultyLevel == IGame.DifficultyLevel.EASY && game.isCatacombAdventureSeries())
                                    ? (baseDamage / 2) : baseDamage;
                            damagePlayer(damage, true);
                        }
                    }
                } else {
                    tryToShootPlayerWithProjectile(actor);
                }
                actor.setActionPerformed(true);
            }
            case ACTION_DROP_ITEM -> {
                actor.setActionPerformed(true);
                int itemId = actor.getTemp1();
                if (itemId != 0) {
                    Decorate.DecorateActor itemDecorate = game.getDecorateActors().get(itemId);
                    if (itemDecorate != null) {
                        Actor actorItem = new Actor(actor.getX(), actor.getY(), timeStampOfWorldCurrentFrame, itemDecorate);
                        actorItem.setActive(true);
                        level.addNonBlockingActor(actorItem);
                    }
                }
                game.playSoundBossDeath();
                levelStatistics.updateItems(level);
            }
            case ACTION_SPAWN_SKELETON -> performSpawnSkeleton(actor);
            case ACTION_REMOVE -> {
                level.removeActor(actor);
                levelStatistics.updateItems(level);
            }
            case ACTION_WAIT_FOR_PICKUP, ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE -> {
                actor.setSolid(false);
                if (Math.abs(level.getPlayerActor().getX() - actor.getX())
                        < level.getPlayerActor().getDecorateActor().size + actor.getDecorateActor().size
                        && Math.abs(level.getPlayerActor().getY() - actor.getY())
                        < level.getPlayerActor().getDecorateActor().size + actor.getDecorateActor().size) {
                    actor.setState(Decorate.DecorateStateId.STATE_ID_PICKUP, timeStampOfWorldCurrentFrame);
                }
            }
            case ACTION_ITEM_DESTROYED -> {
                boolean isBonusItem = actor.getDecorateActor().initialState == Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP;
                if (isBonusItem) {
                    displayStatusMessage("Item destroyed", 80 * 14);
                    overscanBorder.setColor(gameTimer.getActualTime(), 14 | 56, GameMath.ticksToMilliseconds(16L));
                }
                level.spawnBigExplosion(actor.getX(), actor.getY(), 12, 16 << 16,
                        timeStampOfWorldCurrentFrame, game.getExplosionActor());
                actor.setActionPerformed(true);
                levelStatistics.updateItems(level);
            }
            case ACTION_FREEZE_TIME -> {
                freezeTimeCheat();
                actor.setSolid(false);
                actor.setActionPerformed(true);
            }
            case ACTION_GIVE_CHEST -> {
                playerInventory.giveChest(PlayerInventory.generateRandomChestContent());
                if (!configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_INSTANT_CHESTS).isEnabled()) {
                    takingChest = true;
                    gameTimer.pause();
                }
                actor.setActionPerformed(true);
            }
            case ACTION_GIVE_BOLT -> {
                playerInventory.giveBolt();
                actor.setActionPerformed(true);
            }
            case ACTION_GIVE_NUKE -> {
                playerInventory.giveNuke();
                actor.setActionPerformed(true);
            }
            case ACTION_GIVE_POTION -> {
                playerInventory.givePotion();
                actor.setActionPerformed(true);
            }
            case ACTION_GIVE_KEY -> {
                playerInventory.giveKey((int) actor.getDecorateActor().actionParameter);
                actor.setActionPerformed(true);
            }
            case ACTION_GIVE_GEM -> {
                playerInventory.giveGem((int) actor.getDecorateActor().actionParameter);
                actor.setActionPerformed(true);
            }
            case ACTION_GIVE_POINTS -> {
                score.addPoints((int) actor.getDecorateActor().actionParameter);
                actor.setActionPerformed(true);
            }
            case ACTION_GIVE_POINTS_FOR_CHEST -> {
                score.addPoints((level.getLevelIndex() + 1) * 100);
                game.playSoundGetPoints();
                actor.setActionPerformed(true);
            }
            case ACTION_GIVE_SCROLL -> {
                int scrollId = (int) actor.getDecorateActor().actionParameter;
                playerInventory.giveScroll(scrollId);
                readScroll(scrollId);
                actor.setActionPerformed(true);
            }
            case ACTION_EXPLODE_WALL_1 -> {
                int x = actor.getTileX();
                int y = actor.getTileY();
                Decorate.DecorateActor explodingWallActor = game.getExplodingWallActor();
                if (x > 1 && level.isExplosiveWall(x - 1, y)) {
                    level.explodeWall(x - 1, y, timeStampOfWorldCurrentFrame, explodingWallActor);
                }
                if (x < level.getLevelWidth() - 2 && level.isExplosiveWall(x + 1, y)) {
                    level.explodeWall(x + 1, y, timeStampOfWorldCurrentFrame, explodingWallActor);
                }
                if (y > 1 && level.isExplosiveWall(x, y - 1)) {
                    level.explodeWall(x, y - 1, timeStampOfWorldCurrentFrame, explodingWallActor);
                }
                if (y < level.getLevelHeight() - 2 && level.isExplosiveWall(x, y + 1)) {
                    level.explodeWall(x, y + 1, timeStampOfWorldCurrentFrame, explodingWallActor);
                }
                int tileExplosion = game.getGameMaps().getTileWallExplosion(level.isWaterLevel());
                level.setWallTile(x, y, tileExplosion);
                level.setFloorTile(x, y, level.getFloorTile(x, y) & 0xFF);
                actor.setActionPerformed(true);
            }
            case ACTION_EXPLODE_WALL_2 -> {
                int tileExplosion = game.getGameMaps().getTileWallExplosion(level.isWaterLevel()) + 1;
                level.setWallTile(actor.getTileX(), actor.getTileY(), tileExplosion);
                actor.setActionPerformed(true);
            }
            case ACTION_EXPLODE_WALL_3 -> {
                int tileExplosion = game.getGameMaps().getTileWallExplosion(level.isWaterLevel()) + 2;
                level.setWallTile(actor.getTileX(), actor.getTileY(), tileExplosion);
                actor.setActionPerformed(true);
            }
            case ACTION_EXPLODE_WALL_4 -> {
                level.setWallTile(actor.getTileX(), actor.getTileY(), 0);
                level.setFloorTile(actor.getTileX(), actor.getTileY(), 0);
                actor.setActionPerformed(true);
                levelStatistics.updateSecrets(level);
            }
            case ACTION_WARP_TO_OTHER_LEVEL -> {
                if (game.isCatacomb3D()) {
                    int wallTile = level.getWallTile(actor.getTileX(), actor.getTileY());
                    warpToLevel = (wallTile > 180) ? ((wallTile - 181) & 0xFF) : ((level.getLevelIndex() + 1) & 0xFF);
                } else {
                    warpToLevel = (level.getFloorTile(actor.getTileX(), actor.getTileY() + 1) >>> 8) & 0xFF;
                }
                game.playSoundWarpUpOrDown(true);
                actor.setActionPerformed(true);
            }
            case ACTION_WARP_INSIDE_LEVEL -> {
                warpInsideLevel(actor);
                game.playSoundWarp();
                actor.setActionPerformed(true);
            }
            case ACTION_EXPLOSION_DELAY -> {
                if (actor.getTimeToNextAction() == 0L) {
                    actor.setTimeToNextAction(timeStampOfWorldCurrentFrame + GameMath.ticksToMilliseconds(actor.getTemp2()));
                }
                if (timeStampOfWorldCurrentFrame >= actor.getTimeToNextAction()) {
                    actor.setState(Decorate.DecorateStateId.STATE_ID_DYING, timeStampOfWorldCurrentFrame);
                    actor.setTimeToNextAction(0L);
                    game.playSoundBoom();
                }
            }
            case ACTION_FORCE_FIELD -> {
                if (level.getPlayerActor().wouldCollideWithActor(actor.getX(), actor.getY(), actor.getDecorateActor().size)) {
                    if (!godModeIsOn) {
                        int baseDamage = (actor.getTemp2() > 0) ? (actor.getTemp2() & 0xFF) : actor.getDecorateActor().damage;
                        int damage = (difficultyLevel == IGame.DifficultyLevel.EASY && game.isCatacombAdventureSeries())
                                ? (baseDamage / 2) : baseDamage;
                        damagePlayer(damage, true);
                    }
                }
                actor.setActionPerformed(true);
            }
            case ACTION_PLAYER_PROJECTILE, ACTION_MONSTER_PROJECTILE -> performProjectileMove(actor, action);
            case ACTION_EXPLODE_SOUND -> {
                game.playSoundBodyExplode();
                actor.setActionPerformed(true);
            }
            case ACTION_SMALL_MONSTER_SOUND -> {
                game.playSoundSmallMonster();
                actor.setActionPerformed(true);
            }
            case ACTION_LARGE_MONSTER_SOUND -> {
                game.playSoundLargeMonster();
                actor.setActionPerformed(true);
            }
            case ACTION_PORTAL_SOUND -> {
                game.playSoundPortal();
                actor.setActionPerformed(true);
            }
            case ACTION_BURNING_TREE -> {
                int fireFrame = actor.getTemp1();
                int nextFireFrame = ThreadLocalRandom.current().nextInt(2);
                if (fireFrame == 3) {
                    actor.setAnimationFrame(nextFireFrame == 0 ? 1 : 2);
                    fireFrame = 4;
                } else if (fireFrame == 4) {
                    actor.setAnimationFrame(nextFireFrame == 0 ? 0 : 2);
                    fireFrame = 5;
                } else {
                    actor.setAnimationFrame(nextFireFrame == 0 ? 0 : 1);
                    fireFrame = 3;
                }
                actor.setTemp1(fireFrame);

                if (level.getPlayerActor().wouldCollideWithActor(actor.getX(), actor.getY(), 1.1f)) {
                    if (!godModeIsOn) {
                        damagePlayer(1, false);
                    }
                }
                actor.setActionPerformed(true);
            }
            case ACTION_FLASH -> {
                if (actor.getTemp2() == 0) {
                    int flashFrame = actor.getTemp1();
                    actor.setAnimationFrame(flashFrame);
                    actor.setTemp1((flashFrame + 1) % 3);
                    actor.setTemp2(1);
                } else {
                    actor.setState(Decorate.DecorateStateId.STATE_ID_WALK, timeStampOfWorldCurrentFrame);
                    actor.setTemp2(0);
                }
                actor.setActionPerformed(true);
            }
            case ACTION_HARMLESS_BUNNY -> {
                if (actor.getTimeToNextAction() == 0L) {
                    actor.setTimeToNextAction(timeStampOfWorldCurrentFrame + GameMath.ticksToMilliseconds(actor.getTemp2()));
                    actor.setSolid(false);
                }
                if (timeStampOfWorldCurrentFrame >= actor.getTimeToNextAction()) {
                    if (Math.abs(level.getPlayerActor().getX() - actor.getX()) > 1.1f + actor.getDecorateActor().size
                            || Math.abs(level.getPlayerActor().getY() - actor.getY()) > 1.1f + actor.getDecorateActor().size) {
                        actor.setX((float) actor.getTileX() + 0.5f);
                        actor.setY((float) actor.getTileY() + 0.5f);
                        actor.setState(Decorate.DecorateStateId.STATE_ID_RISE, timeStampOfWorldCurrentFrame);
                        actor.setSolid(true);
                        actor.setTimeToNextAction(0L);
                    }
                } else {
                    bunnyHopping(actor);
                }
            }
            case ACTION_FAKE_WALL -> {
                boolean playerTouchesFakeWall = Math.abs(level.getPlayerActor().getX() - actor.getX())
                        < 0.9f + actor.getDecorateActor().size
                        && Math.abs(level.getPlayerActor().getY() - actor.getY())
                        < 0.9f + actor.getDecorateActor().size;
                level.setWallTile(actor.getTileX(), actor.getTileY(), playerTouchesFakeWall ? 0 : actor.getTemp1());
            }
            case ACTION_VICTORY -> {
                state = State.VICTORY;
                victoryState = VICTORY_STATE_PLAY_GET_POINT;
            }
            case ACTION_NONE -> {
            }
            default -> Logging.getInstance().fatalError("Unknown action (" + action + ") for actor with id ("
                    + actor.getDecorateActor().id + ") and state (" + actor.getState() + ")");
        }
    }

    private void damagePlayer(int damage, boolean showStatusMessage) {
        level.getPlayerActor().damage(damage);
        game.playSoundPlayerHurt(level.getPlayerActor().getHealth());
        int borderSignal = game.isCatacombAdventureSeries() ? 12 : 5;
        overscanBorder.setColor(gameTimer.getActualTime(), borderSignal, GameMath.ticksToMilliseconds(16L));
        if (showStatusMessage) {
            displayStatusMessage("Damaging blows!", (int) GameMath.ticksToMilliseconds(80L));
        }
    }

    private void performSpawnSkeleton(Actor actor) {
        boolean spawnSkeleton = false;
        if (!actor.isSolid()) {
            actor.setSolid(true);
        }
        if (timeStampOfWorldCurrentFrame >= actor.getTimeToNextAction()) {
            boolean tileFound = false;
            int[] xofs = { 0, 0, -1, 1 };
            int[] yofs = { -1, 1, 0, 0 };
            List<List<Integer>> wallSkeletonAnimations = game.getWallSkeletonAnimations();

            for (int loop = 0; loop < 4 && !tileFound; loop++) {
                int tx = actor.getTileX() + xofs[loop];
                int ty = actor.getTileY() + yofs[loop];
                int tile = level.getWallTile(tx, ty);
                for (int anim = 0; anim < wallSkeletonAnimations.size() && !tileFound; anim++) {
                    List<Integer> wallAnim = wallSkeletonAnimations.get(anim);
                    for (int frame = 0; frame < wallAnim.size() - 1 && !tileFound; frame++) {
                        if (wallAnim.get(frame) == tile) {
                            tileFound = true;
                            level.setWallTile(tx, ty, wallAnim.get(frame + 1));
                            if (frame == wallAnim.size() - 2) {
                                spawnSkeleton = true;
                            } else {
                                actor.setTimeToNextAction(timeStampOfWorldCurrentFrame + 2000L);
                            }
                        }
                    }
                }
            }

            if (spawnSkeleton) {
                level.addNonBlockingActor(actor);
                actor.setActionPerformed(true);
                int skeletonId = (int) actor.getDecorateActor().actionParameter;
                Decorate.DecorateActor skeletonDecorate = game.getDecorateActors().get(skeletonId);
                if (skeletonDecorate != null) {
                    Actor skeletonActor = new Actor(actor.getX(), actor.getY(),
                            timeStampOfWorldCurrentFrame, skeletonDecorate);
                    skeletonActor.setTile(actor.getTileX(), actor.getTileY());
                    Actor[] blocking = level.getBlockingActors();
                    int mapSize = level.getLevelWidth() * level.getLevelHeight();
                    for (int i = 0; i < mapSize; i++) {
                        if (blocking[i] == actor) {
                            blocking[i] = skeletonActor;
                        }
                    }
                }
            }
        }
    }

    private void performProjectileMove(Actor actor, Decorate.ActorAction action) {
        float speed = actor.getDecorateActor().speed;
        if (speed <= 0.0f) {
            return;
        }
        long deltaTime = timeStampOfWorldCurrentFrame - timeStampOfWorldPreviousFrame;
        long truncatedDeltaTime = Math.min(deltaTime, 50L);
        float distance = Math.min(1.0f, speed * ((float) truncatedDeltaTime / 14.3f) / 65536.0f);
        float angleInRadians = GameMath.degreesToRadians(actor.getAngle());
        float xmove = distance * (float) Math.sin(angleInRadians);
        float ymove = -distance * (float) Math.cos(angleInRadians);

        float basex = actor.getX() + xmove;
        float basey = actor.getY() + ymove;
        float size = actor.getDecorateActor().size;
        float radius = size + 1.0f;

        int xl = (radius > basex) ? 0 : (int) (basex - radius);
        int xh = Math.min((int) Math.ceil(basex + radius), level.getLevelWidth() - 1);
        int yl = (radius > basey) ? 0 : (int) (basey - radius);
        int yh = Math.min((int) Math.ceil(basey + radius), level.getLevelHeight() - 1);

        boolean moveOk = basex >= 0.0f && basey >= 0.0f
                && basex < level.getLevelWidth() && basey < level.getLevelHeight();
        for (int y = yl; moveOk && y <= yh; y++) {
            for (int x = xl; x <= xh; x++) {
                boolean touchesTile = (Math.abs(basex - x - 0.5f) < size + 0.5f)
                        && (Math.abs(basey - y - 0.5f) < size + 0.5f);
                if (touchesTile && level.isSolidWall(x, y)) {
                    game.playSoundShootWall();
                    moveOk = false;
                }
                if (touchesTile && level.isExplosiveWall(x, y)) {
                    if (action == Decorate.ActorAction.ACTION_PLAYER_PROJECTILE) {
                        level.explodeWall(x, y, timeStampOfWorldCurrentFrame, game.getExplodingWallActor());
                    }
                    moveOk = false;
                }

                Actor otherActor = level.getBlockingActor(x, y);
                if (otherActor != null && action == Decorate.ActorAction.ACTION_PLAYER_PROJECTILE) {
                    boolean hittable = ((otherActor.isSolid()
                            && otherActor.getState() != Decorate.DecorateStateId.STATE_ID_RISE
                            && otherActor.getState() != Decorate.DecorateStateId.STATE_ID_SINK)
                            || otherActor.getAction() == Decorate.ActorAction.ACTION_WAIT_FOR_PICKUP_DESTRUCTABLE
                            || otherActor.getAction() == Decorate.ActorAction.ACTION_FORCE_FIELD
                            || otherActor.getAction() == Decorate.ActorAction.ACTION_HANGING_SKELETON
                            || otherActor.getAction() == Decorate.ActorAction.ACTION_BURNING_TREE);
                    if (hittable
                            && Math.abs(basex - otherActor.getX()) < size + otherActor.getDecorateActor().size
                            && Math.abs(basey - otherActor.getY()) < size + otherActor.getDecorateActor().size) {
                        if (otherActor.getAction() == Decorate.ActorAction.ACTION_STATUE
                                || otherActor.getAction() == Decorate.ActorAction.ACTION_HANGING_SKELETON
                                || otherActor.getAction() == Decorate.ActorAction.ACTION_BURNING_TREE
                                || otherActor.getState() == Decorate.DecorateStateId.STATE_ID_DECORATION) {
                            game.playSoundShootWall();
                        } else {
                            int damage = actor.getDecorateActor().damage;
                            if (difficultyLevel == IGame.DifficultyLevel.EASY && game.isCatacombAdventureSeries()) {
                                otherActor.damageInEasyMode(damage);
                            } else {
                                otherActor.damage(damage);
                            }
                            game.getAudioPlayer().play(otherActor.getDecorateActor().hitSound);

                            if (otherActor.isDead()) {
                                otherActor.setState(Decorate.DecorateStateId.STATE_ID_DYING, timeStampOfWorldCurrentFrame);
                                otherActor.setSolid(false);
                                Decorate.DecorateState deadState =
                                        otherActor.getDecorateActor().states.get(Decorate.DecorateStateId.STATE_ID_DEAD);
                                Decorate.ActorAction deadAction = (deadState != null && !deadState.animation().isEmpty())
                                        ? deadState.animation().get(0).action()
                                        : Decorate.ActorAction.ACTION_NONE;
                                if (deadAction != Decorate.ActorAction.ACTION_BURNING_TREE) {
                                    level.addNonBlockingActor(otherActor);
                                    level.setBlockingActor(x, y, null);
                                }
                                levelStatistics.updateMonstersKilled(level);
                            } else {
                                handleEnemyPainChance(otherActor);
                            }
                        }
                        moveOk = false;
                    }
                }
            }
        }

        if (action == Decorate.ActorAction.ACTION_MONSTER_PROJECTILE) {
            if (level.getPlayerActor().wouldCollideWithActor(basex, basey, size)) {
                if (!godModeIsOn) {
                    int baseDamage = (actor.getTemp2() > 0 && actor.getDecorateActor().id == 74)
                            ? (actor.getTemp2() & 0xFF)
                            : actor.getDecorateActor().damage;
                    int damage = (difficultyLevel == IGame.DifficultyLevel.EASY
                            && game.isCatacombAdventureSeries() && baseDamage > 1)
                            ? (baseDamage / 2) : baseDamage;
                    damagePlayer(damage, true);
                }
                moveOk = false;
            }
        }

        if (moveOk) {
            actor.setX(basex);
            actor.setY(basey);
        } else {
            actor.setState(Decorate.DecorateStateId.STATE_ID_DYING, timeStampOfWorldCurrentFrame);
        }
    }

    private void handleEnemyPainChance(Actor otherActor) {
        GameId gid = game.getId();
        int oid = otherActor.getDecorateActor().id;
        ThreadLocalRandom rng = ThreadLocalRandom.current();
        if (gid == GameId.CATACOMB_ARMAGEDDON_V102 && oid == 56 && rng.nextInt(8) != 0) {
            return;
        }
        if (gid == GameId.CATACOMB_APOCALYPSE_V101 && oid == 64 && rng.nextInt(5) != 0) {
            return;
        }
        if (gid == GameId.CATACOMB_APOCALYPSE_V101 && (oid == 57 || oid == 62) && rng.nextInt(8) != 0) {
            return;
        }
        otherActor.setState(Decorate.DecorateStateId.STATE_ID_PAIN, timeStampOfWorldCurrentFrame);
    }

    private void chaseLikeMage(Actor actor) {
        if (actor.getTimeToNextAction() == 0L) {
            actor.setTimeToNextAction(timeStampOfWorldCurrentFrame + 10000L);
        }
        if (timeStampOfWorldCurrentFrame >= actor.getTimeToNextAction()) {
            if (ThreadLocalRandom.current().nextInt(2) == 0) {
                actor.setTemp1(Level.ChaseTarget.CHASE_PLAYER.ordinal());
            } else {
                actor.setTemp1(ThreadLocalRandom.current().nextInt(4) + 1);
            }
            actor.setTimeToNextAction(timeStampOfWorldCurrentFrame + 10000L);
        }
        Level.ChaseTarget target = Level.ChaseTarget.values()[actor.getTemp1()];
        chase(actor, true, target);
    }

    private void tryToShootPlayerWithProjectile(Actor actor) {
        int angleInt = level.angleNearPlayer(actor);
        if (angleInt != -1 && actor.getDecorateActor().projectileId != 0) {
            Decorate.DecorateActor projDecorate = game.getDecorateActors().get(actor.getDecorateActor().projectileId);
            if (projDecorate != null) {
                Actor projectile = new Actor(actor.getX(), actor.getY(),
                        timeStampOfWorldCurrentFrame, projDecorate);
                if (actor.getTemp2() > 0 && actor.getDecorateActor().initialHealth == 100) {
                    projectile.setTemp2(actor.getTemp2());
                }
                projectile.setAngle((float) angleInt);
                level.addNonBlockingActor(projectile);
            }
        }
    }

    private String getKeyName(KeyId keyId) {
        int idx = keyId.ordinal();
        return (idx < KEY_NAMES.length) ? KEY_NAMES[idx] : "";
    }

    private boolean clipXMove(float xmove) {
        float basex = level.getPlayerActor().getX() + xmove;
        float basey = level.getPlayerActor().getY();
        float radius = level.getPlayerActor().getDecorateActor().size + 1.0f;

        int xl = (radius > basex) ? 0 : (int) (basex - radius);
        int xh = Math.min((int) (basex + radius), level.getLevelWidth() - 1);
        int yl = (radius > basey) ? 0 : (int) (basey - radius);
        int yh = Math.min((int) (basey + radius), level.getLevelHeight() - 1);

        boolean moveOk = true;
        for (int y = yl; y <= yh; y++) {
            for (int x = xl; x <= xh; x++) {
                moveOk &= clipWithTile(x, y, basex, basey);
            }
        }
        if (moveOk) {
            level.getPlayerActor().setX(basex);
        }
        return moveOk;
    }

    private boolean clipYMove(float ymove) {
        float basex = level.getPlayerActor().getX();
        float basey = level.getPlayerActor().getY() + ymove;
        float radius = level.getPlayerActor().getDecorateActor().size + 1.0f;

        int xl = (radius > basex) ? 0 : (int) (basex - radius);
        int xh = Math.min((int) (basex + radius), level.getLevelWidth() - 1);
        int yl = (radius > basey) ? 0 : (int) (basey - radius);
        int yh = Math.min((int) (basey + radius), level.getLevelHeight() - 1);

        boolean moveOk = true;
        for (int y = yl; y <= yh; y++) {
            for (int x = xl; x <= xh; x++) {
                moveOk &= clipWithTile(x, y, basex, basey);
            }
        }
        if (moveOk) {
            level.getPlayerActor().setY(basey);
        }
        return moveOk;
    }

    private boolean clipWithTile(int tileX, int tileY, float playerX, float playerY) {
        boolean moveOk = true;
        float playerSize = level.getPlayerActor().getDecorateActor().size;
        boolean playerTouchesTile = (Math.abs(playerX - tileX - 0.5f) < playerSize + 0.5f)
                && (Math.abs(playerY - tileY - 0.5f) < playerSize + 0.5f);

        if (playerTouchesTile && level.isSolidWall(tileX, tileY)) {
            moveOk = false;
            if (game.isCatacomb3D() && state == State.IN_GAME && !game.getAudioPlayer().isPlaying()) {
                game.getAudioPlayer().play(0);
            }
        }

        if (playerTouchesTile && gameTimer.getRemainingFreezeTime() == 0L && level.isDoor(tileX, tileY)) {
            moveOk = false;
            KeyId requiredKey = level.getRequiredKeyForDoor(tileX, tileY);
            if (requiredKey != KeyId.NO_KEY && playerInventory.getKeys(requiredKey.ordinal()) == 0) {
                if (game.isCatacombAdventureSeries()) {
                    gameTimer.pause();
                    messageInPopup = "You need a " + getKeyName(requiredKey) + " key";
                    waitForAnyKeyPressed();
                    game.playSoundHitGate();
                }
            } else {
                if (requiredKey != KeyId.NO_KEY) {
                    keyToTake = requiredKey;
                }
                if (level.isBlockedDoor(tileX, tileY)) {
                    if (game.isCatacombAdventureSeries()) {
                        gameTimer.pause();
                        messageInPopup = (game.getId() == GameId.CATACOMB_ARMAGEDDON_V102
                                || game.getId() == GameId.CATACOMB_APOCALYPSE_V101)
                                ? "This door is permanently blocked"
                                : "The door is blocked";
                        waitForAnyKeyPressed();
                        game.playSoundHitGate();
                    }
                } else if (level.isRemovableDoor(tileX, tileY) || game.isCatacomb3D()) {
                    level.setWallTile(tileX, tileY, 0);
                    level.setFloorTile(tileX, tileY, 0);
                    if (requiredKey != KeyId.NO_KEY) {
                        clearConnectedDoors(tileX, tileY, requiredKey);
                    }
                } else if (level.isExitDoor(tileX, tileY)) {
                    warpToLevel = (level.getLevelIndex() + 1) & 0xFF;
                    gameTimer.pause();
                    game.playSoundHitGate();
                    state = State.VERIFY_GATE_EXIT;
                } else {
                    warpToLevel = (level.getFloorTile(tileX, tileY) >>> 8) & 0xFF;
                    gameTimer.pause();
                    game.playSoundHitGate();
                    state = State.VERIFY_GATE_EXIT;
                }
            }
        }

        if (playerTouchesTile && level.isVictoryDoor(tileX, tileY)) {
            moveOk = false;
            state = State.VICTORY;
        }

        Actor actor = level.getBlockingActor(tileX, tileY);
        if (actor != null && actor.wouldCollideWithActor(playerX, playerY, playerSize)) {
            moveOk = false;
        }
        return moveOk;
    }

    private void clearConnectedDoors(int tileX, int tileY, KeyId requiredKey) {
        int x = tileX - 1;
        while (x > 0 && level.getRequiredKeyForDoor(x, tileY) == requiredKey) {
            level.setWallTile(x, tileY, 0);
            level.setFloorTile(x, tileY, 0);
            x--;
        }
        x = tileX + 1;
        while (x < level.getLevelWidth() - 1 && level.getRequiredKeyForDoor(x, tileY) == requiredKey) {
            level.setWallTile(x, tileY, 0);
            level.setFloorTile(x, tileY, 0);
            x++;
        }
        int y = tileY - 1;
        while (y > 0 && level.getRequiredKeyForDoor(tileX, y) == requiredKey) {
            level.setWallTile(tileX, y, 0);
            level.setFloorTile(tileX, y, 0);
            y--;
        }
        y = tileY + 1;
        while (y < level.getLevelHeight() - 1 && level.getRequiredKeyForDoor(tileX, y) == requiredKey) {
            level.setWallTile(tileX, y, 0);
            level.setFloorTile(tileX, y, 0);
            y++;
        }
    }

    private void selectDifficultyLevelNovice() {
        difficultyLevel = IGame.DifficultyLevel.EASY;
        state = State.SHOW_DIFFICULTY_LEVEL;
    }

    private void selectDifficultyLevelWarrior() {
        if (state == State.REQUEST_DIFFICULTY_LEVEL) {
            difficultyLevel = IGame.DifficultyLevel.HARD;
            state = State.SHOW_DIFFICULTY_LEVEL;
        }
    }

    private void thrust(int angle, float distance) {
        if (state != State.IN_GAME || readingScroll != NOT_READING_ANY_SCROLL) {
            return;
        }
        if (!game.getAudioPlayer().isPlaying()) {
            long ticks = gameTimer.getTicksForPlayer();
            if ((ticks >>> 5) != ((ticks - 2) >>> 5)) {
                game.playSoundWalk((ticks & 32L) == 0L);
            }
        }
        float thrustAngleInRadians = GameMath.degreesToRadians(level.getPlayerActor().getAngle() + 180.0f + angle);
        float xmove = -distance * (float) Math.sin(thrustAngleInRadians);
        float ymove = distance * (float) Math.cos(thrustAngleInRadians);

        float playerPosXBefore = level.getPlayerActor().getX();
        float playerPosYBefore = level.getPlayerActor().getY();

        boolean moveOk = clipXMove(xmove);
        if (messageInPopup.isEmpty()) {
            moveOk &= clipYMove(ymove);
        }

        if (!moveOk && game.isCatacomb3D()
                && configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_STICKY_WALLS).isEnabled()) {
            level.getPlayerActor().setX(playerPosXBefore);
            level.getPlayerActor().setY(playerPosYBefore);
        }
    }

    private void readScroll(int scrollIndex) {
        if (playerInventory.getScroll(scrollIndex) && scrollsArePresent) {
            gameTimer.pause();
            readingScroll = scrollIndex;
        }
    }

    private void keyWPressed() {
        if (state == State.REQUEST_DIFFICULTY_LEVEL) {
            selectDifficultyLevelWarrior();
        }
    }

    private boolean chase(Actor actor, boolean diagonal, Level.ChaseTarget target) {
        int speed = actor.getDecorateActor().speed;
        if (actor.getState() == Decorate.DecorateStateId.STATE_ID_HIDDEN) {
            GameId gid = game.getId();
            int aid = actor.getDecorateActor().id;
            if (((gid == GameId.CATACOMB_ABYSS_V112 || gid == GameId.CATACOMB_ABYSS_V113
                    || gid == GameId.CATACOMB_ABYSS_V124 || gid == GameId.CATACOMB_ARMAGEDDON_V102) && aid == 61)
                    || (gid == GameId.CATACOMB_APOCALYPSE_V101 && aid == 54)) {
                speed = 1200;
            } else if (gid == GameId.CATACOMB_APOCALYPSE_V101 && aid == 65) {
                speed = 1700;
            }
        }

        long deltaTimeInMs = timeStampOfWorldCurrentFrame - timeStampOfWorldPreviousFrame;
        long truncatedDeltaTimeInMs = Math.min(deltaTimeInMs, 50L);
        float move = (float) speed * ((float) truncatedDeltaTimeInMs / 14.3f) / 65536.0f;

        while (move > 0.0f) {
            if (actor.getState() == Decorate.DecorateStateId.STATE_ID_WALK
                    || actor.getState() == Decorate.DecorateStateId.STATE_ID_PAIN) {
                if (actor.getDecorateActor().damage > 0) {
                    boolean performRandomAttack = game.isCatacombAdventureSeries()
                            && truncatedDeltaTimeInMs > 0
                            && (ThreadLocalRandom.current().nextInt((int) (5000L / truncatedDeltaTimeInMs)) == 0);
                    boolean playerInRange = actor.wouldCollideWithActor(
                            level.getPlayerActor().getX(), level.getPlayerActor().getY(), 1.0f);
                    if (playerInRange || performRandomAttack) {
                        actor.setState(Decorate.DecorateStateId.STATE_ID_ATTACK, timeStampOfWorldCurrentFrame);
                        return true;
                    }
                } else if (actor.getDecorateActor().projectileId != 0
                        && truncatedDeltaTimeInMs > 0
                        && ThreadLocalRandom.current().nextInt((int) (500L / truncatedDeltaTimeInMs)) == 0
                        && level.angleNearPlayer(actor) != -1) {
                    actor.setState(Decorate.DecorateStateId.STATE_ID_ATTACK, timeStampOfWorldCurrentFrame);
                }
            }

            if (actor.wouldCollideWithActor(level.getPlayerActor().getX(), level.getPlayerActor().getY(), 1.0f)) {
                return true;
            }

            if (move < actor.getDistanceToTarget()) {
                level.moveActor(actor, move);
                break;
            }

            level.getBlockingActors()[(actor.getTileY() * level.getLevelWidth()) + actor.getTileX()] = null;
            if (actor.getDirection() == ActorDirection.NODIR) {
                actor.setDirection(ActorDirection.NORTH);
            }

            move -= actor.getDistanceToTarget();
            actor.setX((float) actor.getTileX() + 0.5f);
            actor.setY((float) actor.getTileY() + 0.5f);

            level.chaseThink(actor, diagonal, target);

            level.getBlockingActors()[(actor.getTileY() * level.getLevelWidth()) + actor.getTileX()] = actor;
            if (actor.targetReached()) {
                break;
            }
        }
        return false;
    }

    private void runAway(Actor actor) {
        int speed = actor.getDecorateActor().speed;
        long deltaTimeInMs = timeStampOfWorldCurrentFrame - timeStampOfWorldPreviousFrame;
        long truncatedDeltaTimeInMs = Math.min(deltaTimeInMs, 50L);
        float move = (float) speed * ((float) truncatedDeltaTimeInMs / 14.3f) / 65536.0f;

        while (move > 0.0f) {
            if (actor.wouldCollideWithActor(level.getPlayerActor().getX(), level.getPlayerActor().getY(), 1.0f)) {
                break;
            }
            if (move < actor.getDistanceToTarget()) {
                level.moveActor(actor, move);
                break;
            }
            level.getBlockingActors()[(actor.getTileY() * level.getLevelWidth()) + actor.getTileX()] = null;
            if (actor.getDirection() == ActorDirection.NODIR) {
                actor.setDirection(ActorDirection.NORTH);
            }
            move -= actor.getDistanceToTarget();
            actor.setX((float) actor.getTileX() + 0.5f);
            actor.setY((float) actor.getTileY() + 0.5f);

            level.runAwayThink(actor);

            level.getBlockingActors()[(actor.getTileY() * level.getLevelWidth()) + actor.getTileX()] = actor;
            if (actor.targetReached()) {
                break;
            }
        }
    }

    private void bounce(Actor actor) {
        int speed = actor.getDecorateActor().speed;
        long deltaTimeInMs = timeStampOfWorldCurrentFrame - timeStampOfWorldPreviousFrame;
        long truncatedDeltaTimeInMs = Math.min(deltaTimeInMs, 50L);
        float move = (float) speed * ((float) truncatedDeltaTimeInMs / 14.3f) / 65536.0f;

        while (move > 0.0f) {
            if (actor.wouldCollideWithActor(level.getPlayerActor().getX(), level.getPlayerActor().getY(), 1.0f)
                    && actor.getTemp2() == 0) {
                actor.setTemp2(1);
                actor.setState(Decorate.DecorateStateId.STATE_ID_ATTACK, timeStampOfWorldCurrentFrame);
            }
            if (move < actor.getDistanceToTarget()) {
                level.moveActor(actor, move);
                break;
            }
            level.getBlockingActors()[(actor.getTileY() * level.getLevelWidth()) + actor.getTileX()] = null;
            move -= actor.getDistanceToTarget();
            actor.setX((float) actor.getTileX() + 0.5f);
            actor.setY((float) actor.getTileY() + 0.5f);

            if (!level.walk(actor)) {
                ActorDirection reverseDirection = switch (actor.getDirection()) {
                    case NORTH -> ActorDirection.SOUTH;
                    case SOUTH -> ActorDirection.NORTH;
                    case WEST -> ActorDirection.EAST;
                    default -> ActorDirection.WEST;
                };
                actor.setDirection(reverseDirection);
                actor.setTemp2(0);
            }

            level.getBlockingActors()[(actor.getTileY() * level.getLevelWidth()) + actor.getTileX()] = actor;
            if (actor.targetReached()) {
                break;
            }
        }
    }

    private void chaseLikeRunningEye(Actor actor) {
        int speed = actor.getDecorateActor().speed;
        long deltaTimeInMs = timeStampOfWorldCurrentFrame - timeStampOfWorldPreviousFrame;
        long truncatedDeltaTimeInMs = Math.min(deltaTimeInMs, 50L);
        float move = (float) speed * ((float) truncatedDeltaTimeInMs / 14.3f) / 65536.0f;

        while (move > 0.0f) {
            if (actor.wouldCollideWithActor(level.getPlayerActor().getX(), level.getPlayerActor().getY(), 1.0f)) {
                break;
            }
            if (move < actor.getDistanceToTarget()) {
                level.moveActor(actor, move);
                break;
            }
            level.getBlockingActors()[(actor.getTileY() * level.getLevelWidth()) + actor.getTileX()] = null;
            if (actor.getDirection() == ActorDirection.NODIR) {
                actor.setDirection(ActorDirection.NORTH);
            }
            move -= actor.getDistanceToTarget();
            actor.setX((float) actor.getTileX() + 0.5f);
            actor.setY((float) actor.getTileY() + 0.5f);

            int newTemp2 = level.getFloorTile(actor.getTileX(), actor.getTileY()) >>> 8;
            if (newTemp2 != 0) {
                actor.setTemp2(newTemp2);
            }
            int temp2 = actor.getTemp2();
            ActorDirection dir = (temp2 == 1) ? ActorDirection.NORTH
                    : (temp2 == 2) ? ActorDirection.EAST
                    : (temp2 == 3) ? ActorDirection.SOUTH
                    : ActorDirection.WEST;
            actor.setDirection(dir);
            level.walk(actor);

            level.getBlockingActors()[(actor.getTileY() * level.getLevelWidth()) + actor.getTileX()] = actor;
            if (actor.targetReached()) {
                break;
            }
        }
    }

    private void bunnyHopping(Actor actor) {
        ActorDirection[][] validDir = {
                { ActorDirection.WEST, ActorDirection.EAST },
                { ActorDirection.NORTH, ActorDirection.SOUTH },
                { ActorDirection.EAST, ActorDirection.WEST },
                { ActorDirection.SOUTH, ActorDirection.NORTH },
                { ActorDirection.NORTHWEST, ActorDirection.SOUTHEAST },
                { ActorDirection.NORTHEAST, ActorDirection.SOUTHWEST },
                { ActorDirection.SOUTHEAST, ActorDirection.NORTHWEST },
                { ActorDirection.SOUTHWEST, ActorDirection.NORTHEAST }
        };

        float playerAngle = level.getPlayerActor().getAngle();
        ActorDirection playerDir;
        if (playerAngle > 337 || playerAngle <= 22) {
            playerDir = ActorDirection.NORTH;
        } else if (playerAngle <= 67) {
            playerDir = ActorDirection.NORTHEAST;
        } else if (playerAngle <= 112) {
            playerDir = ActorDirection.EAST;
        } else if (playerAngle <= 157) {
            playerDir = ActorDirection.SOUTHEAST;
        } else if (playerAngle <= 202) {
            playerDir = ActorDirection.SOUTH;
        } else if (playerAngle <= 247) {
            playerDir = ActorDirection.SOUTHWEST;
        } else if (playerAngle <= 292) {
            playerDir = ActorDirection.WEST;
        } else {
            playerDir = ActorDirection.NORTHWEST;
        }

        // Note C++ indexed valid_dir[player_dir] using actorDirection enum order where NE..NW start at 4
        int validIdx = switch (playerDir) {
            case NORTH -> 0;
            case EAST -> 1;
            case SOUTH -> 2;
            case WEST -> 3;
            case NORTHEAST -> 4;
            case SOUTHEAST -> 5;
            case SOUTHWEST -> 6;
            default -> 7;
        };
        actor.setDirection(validDir[validIdx][actor.getState() == Decorate.DecorateStateId.STATE_ID_HIDDEN ? 0 : 1]);

        if (actor.getTemp1() == 0) {
            actor.setTemp1(1000 + ThreadLocalRandom.current().nextInt(2000));
        }

        float harmlessBunnySpeed = 300.0f;
        long deltaTimeInMs = timeStampOfWorldCurrentFrame - timeStampOfWorldPreviousFrame;
        long truncatedDeltaTimeInMs = Math.min(deltaTimeInMs, 50L);
        float move = harmlessBunnySpeed * ((float) truncatedDeltaTimeInMs / 14.3f) / 65536.0f;

        float x = actor.getX();
        float y = actor.getY();
        switch (actor.getDirection()) {
            case NORTH -> y -= move;
            case NORTHEAST -> { x += move; y -= move; }
            case EAST -> x += move;
            case SOUTHEAST -> { x += move; y += move; }
            case SOUTH -> y += move;
            case SOUTHWEST -> { x -= move; y += move; }
            case WEST -> x -= move;
            case NORTHWEST -> { x -= move; y -= move; }
            case NODIR -> { }
        }

        if (x > actor.getTileX() + 0.2f && x < actor.getTileX() + 0.8f
                && y > actor.getTileY() + 0.2f && y < actor.getTileY() + 0.8f
                && move < actor.getTemp1() / 10000.0f) {
            actor.setX(x);
            actor.setY(y);
            actor.setTemp1(actor.getTemp1() - (int) (move * 10000.0f));
        } else {
            actor.setTemp1(1000 + ThreadLocalRandom.current().nextInt(2000));
            actor.setState(
                    actor.getState() == Decorate.DecorateStateId.STATE_ID_PEEK_ALTERNATIVE
                            ? Decorate.DecorateStateId.STATE_ID_PEEK
                            : Decorate.DecorateStateId.STATE_ID_PEEK_ALTERNATIVE,
                    timeStampOfWorldCurrentFrame);
        }
    }

    private void warpInsideLevel(Actor sourceWarp) {
        for (int y = 0; y < level.getLevelHeight(); y++) {
            for (int x = 0; x < level.getLevelWidth(); x++) {
                Actor actor = level.getBlockingActor(x, y);
                if (actor != null && actor != sourceWarp
                        && actor.getDecorateActor().spawnOnAllDifficulties
                        == sourceWarp.getDecorateActor().spawnOnAllDifficulties) {
                    level.getPlayerActor().setX(actor.getX());
                    level.getPlayerActor().setY(actor.getY());
                    thrust(0, 0.5f);
                    thrust(0, 0.5f);
                    thrust(0, 0.5f);
                    level.updateVisibilityMap(renderable3DScene.getCameraX(), renderable3DScene.getCameraY());
                }
            }
        }
        setOverlayOnNextDraw = true;
    }

    private void displayStatusMessage(String message, int delayInMs) {
        this.statusMessage = message;
        this.timeStampEndOfStatusMessage = timeStampOfPlayerCurrentFrame + delayInMs;
    }

    private void keyNPressed() {
        if (state == State.REQUEST_DIFFICULTY_LEVEL) {
            selectDifficultyLevelNovice();
        } else if (state == State.VERIFY_GATE_EXIT) {
            state = State.IN_GAME;
            warpToLevel = level.getLevelIndex();
            gameTimer.resume();
            if (keyToTake != KeyId.NO_KEY) {
                keyToTake = KeyId.NO_KEY;
            }
        }
    }

    private void keyYPressed() {
        if (state == State.VERIFY_GATE_EXIT) {
            state = State.IN_GAME;
            gameTimer.resume();
        }
    }

    private void playerUsesPotion() {
        int initialHealth = level.getPlayerActor().getDecorateActor().initialHealth;
        if (!level.getPlayerActor().isDead() && level.getPlayerActor().getHealth() < initialHealth) {
            if (playerInventory.usePotion()) {
                level.getPlayerActor().setHealth(initialHealth);
                displayStatusMessage("Curing", (int) GameMath.ticksToMilliseconds(30L));
            }
        }
    }

    private void showGodModeCheatDialog() {
        if (state == State.IN_GAME && level != null && level.getPlayerActor().getHealth() > 0) {
            state = State.GOD_MODE_CHEAT_DIALOG;
            godModeIsOn = !godModeIsOn;
            gameTimer.pause();
        }
    }

    private void showWarpCheatDialog() {
        if (state == State.IN_GAME && level != null && level.getPlayerActor().getHealth() > 0) {
            state = State.WARP_CHEAT_DIALOG;
            gameTimer.pause();
        }
    }

    private void showFreeItemsCheatDialog() {
        if (state == State.IN_GAME && level != null && level.getPlayerActor().getHealth() > 0) {
            state = State.FREE_ITEMS_CHEAT_DIALOG;
            for (int i = 0; i < 4; i++) {
                playerInventory.giveBolt();
                playerInventory.giveNuke();
                playerInventory.givePotion();
                playerInventory.giveKey(i);
            }
            for (int i = 0; i < 5; i++) {
                playerInventory.giveGem(i);
            }
            for (int i = 0; i < 8; i++) {
                playerInventory.giveScroll(i);
            }
            gameTimer.pause();
        }
    }

    private void showAutoMap(boolean cheat) {
        if (state == State.IN_GAME && level != null) {
            state = State.AUTO_MAP_DIALOG;
            autoMap.setCheat(cheat);
            autoMap.resetOrigin(level,
                    configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_AUTO_MAP_MODE).getItemIndex());
            gameTimer.pause();
        }
    }

    private void textFieldInput(char c) {
        if (warpCheatTextField.length() < 2) {
            warpCheatTextField.append(c);
        }
    }

    private void backspacePressed() {
        if (warpCheatTextField.length() > 0) {
            warpCheatTextField.setLength(warpCheatTextField.length() - 1);
        }
    }

    private void freezeTimeCheat() {
        if (state != State.IN_GAME) {
            return;
        }
        if (gameTimer.getRemainingFreezeTime() == 0L) {
            game.playSoundFreezeTime();
        }
        gameTimer.freezeTime();
    }

    private void waitForAnyKeyPressed() {
        for (ControlAction action : new ControlAction[]{
                ControlAction.MOVE_FORWARD, ControlAction.MOVE_BACKWARD, ControlAction.SHOOT,
                ControlAction.SHOOT_ZAPPPER, ControlAction.SHOOT_XTERMINATOR,
                ControlAction.STRAFE_LEFT, ControlAction.STRAFE_RIGHT,
                ControlAction.TURN_LEFT, ControlAction.TURN_RIGHT,
                ControlAction.QUICK_TURN, ControlAction.RUN
        }) {
            playerActions.setActionActive(action, false);
        }
    }

    public boolean requiresMouseCapture() {
        return !menu.isActive() && (state == State.ENTERING_LEVEL
                || state == State.IN_GAME
                || state == State.WARP_CHEAT_DIALOG
                || state == State.GOD_MODE_CHEAT_DIALOG
                || state == State.FREE_ITEMS_CHEAT_DIALOG
                || state == State.AUTO_MAP_DIALOG
                || state == State.VICTORY
                || state == State.VERIFY_GATE_EXIT);
    }

    private static boolean isOneTimeAction(Decorate.ActorAction action) {
        return switch (action) {
            case ACTION_ATTACK, ACTION_DROP_ITEM, ACTION_SPAWN_SKELETON, ACTION_ITEM_DESTROYED,
                    ACTION_FREEZE_TIME, ACTION_GIVE_CHEST, ACTION_GIVE_BOLT, ACTION_GIVE_NUKE,
                    ACTION_GIVE_POTION, ACTION_GIVE_KEY, ACTION_GIVE_GEM, ACTION_GIVE_SCROLL,
                    ACTION_GIVE_POINTS, ACTION_GIVE_POINTS_FOR_CHEST,
                    ACTION_EXPLODE_WALL_1, ACTION_EXPLODE_WALL_2, ACTION_EXPLODE_WALL_3, ACTION_EXPLODE_WALL_4,
                    ACTION_WARP_TO_OTHER_LEVEL, ACTION_WARP_INSIDE_LEVEL, ACTION_FORCE_FIELD,
                    ACTION_EXPLODE_SOUND, ACTION_SMALL_MONSTER_SOUND, ACTION_LARGE_MONSTER_SOUND,
                    ACTION_PORTAL_SOUND, ACTION_BURNING_TREE, ACTION_FLASH, ACTION_VICTORY -> true;
            default -> false;
        };
    }

    private void openMenu() {
        menu.setActive(true);
        if (state == State.IN_GAME || state == State.ENTERING_LEVEL) {
            gameTimer.pause();
        }
        if (game.isCatacombAdventureSeries()) {
            game.playSoundWarpUpOrDown(true);
        }
    }

    private void closeMenu() {
        menu.setActive(false);
        if (state == State.IN_GAME && !takingChest) {
            gameTimer.resume();
        }
        if (game.isCatacombAdventureSeries()) {
            game.playSoundWarpUpOrDown(false);
        }
    }

    private boolean isActionActive(ControlAction action) {
        ControlsMap cmap = configurationSettings.getControlsMap();
        for (KeyCode key : cmap.getKeysFromAction(action)) {
            if (playerInput.isKeyPressed(key)) {
                return true;
            }
        }
        for (int button : cmap.getMouseButtonsFromAction(action)) {
            if (playerInput.isMouseButtonPressed(button)) {
                return true;
            }
        }
        for (GamepadButton gpButton : cmap.getGameControllerButtonsFromAction(action)) {
            if (playerInput.isGameControllerButtonPressed(gpButton)) {
                return true;
            }
        }
        int minAxis = 5000;
        for (GamepadAxis gpAxis : cmap.getGameControllerAxisFromAction(action)) {
            if ((gpAxis == GamepadAxis.LEFT_TRIGGER
                    && playerInput.getGameControllerAxisPressed(GamepadAxis.LEFT_TRIGGER) > minAxis)
                    || (gpAxis == GamepadAxis.RIGHT_TRIGGER
                    && playerInput.getGameControllerAxisPressed(GamepadAxis.RIGHT_TRIGGER) > minAxis)) {
                return true;
            }
        }
        return false;
    }

    private boolean isActionJustPressed(ControlAction action) {
        ControlsMap cmap = configurationSettings.getControlsMap();
        for (KeyCode key : cmap.getKeysFromAction(action)) {
            if (playerInput.isKeyJustPressed(key)) {
                return true;
            }
        }
        for (int button : cmap.getMouseButtonsFromAction(action)) {
            if (playerInput.isMouseButtonJustPressed(button)) {
                return true;
            }
        }
        for (GamepadButton gpButton : cmap.getGameControllerButtonsFromAction(action)) {
            if (playerInput.isGameControllerButtonJustPressed(gpButton)) {
                return true;
            }
        }
        return false;
    }

    private void startNewGameWithDifficultySelection() {
        state = State.REQUEST_DIFFICULTY_LEVEL;
        playerInventory.resetForNewGame();
        unloadLevel();
        score.reset();
    }

    private void startNewGameWithoutDifficultySelection() {
        state = State.STAND_BEFORE_GATE;
        difficultyLevel = IGame.DifficultyLevel.HARD;
        playerInventory.resetForNewGame();
        unloadLevel();
        score.reset();
    }

    private void startNewGame() {
        state = State.ENTERING_LEVEL;
        playerInventory.resetForNewGame();
        unloadLevel();
        timeStampToEnterGame = gameTimer.getActualTime() + 2000L;
        warpToLevel = 0;
        score.reset();
    }

    private void unloadLevel() {
        level = null;
    }

    public boolean storeGameToFileWithFullPath(Path filename) {
        if (level == null) {
            return false;
        }
        try (OutputStream out = new BufferedOutputStream(Files.newOutputStream(filename))) {
            byte[] header = "CATACOMBGL\0".getBytes(StandardCharsets.US_ASCII);
            out.write(header);
            LittleEndianStream.writeUInt8(out, VERSION_MAJOR);
            LittleEndianStream.writeUInt8(out, VERSION_MINOR);
            LittleEndianStream.writeUInt8(out, game.getId().getPersistentId());
            LittleEndianStream.writeInt32(out, difficultyLevel.ordinal());
            LittleEndianStream.writeBoolean(out, godModeIsOn);
            playerInventory.storeToFile(out);
            level.storeToFile(out);
            gameTimer.storeToStream(out);
            LittleEndianStream.writeUInt32(out, score.getPoints());
            return true;
        } catch (IOException e) {
            Logging.getInstance().addLogMessage("WARNING: Unable to write to file " + filename);
            return false;
        }
    }

    private boolean storeGameToFile(String filename) {
        Path filenamePathForGame = system.getSavedGamesPath().resolve(game.getSavedGamesPath());
        if (system.createPath(filenamePathForGame)) {
            return storeGameToFileWithFullPath(filenamePathForGame.resolve(filename + ".sav"));
        } else {
            Logging.getInstance().addLogMessage("WARNING: Unable to create path " + filenamePathForGame);
            return false;
        }
    }

    boolean quickSave() {
        if (state != State.IN_GAME || level == null
                || (level.getPlayerActor() != null && level.getPlayerActor().isDead())) {
            return false;
        }
        if (!storeGameToFile(QUICKSAVE_NAME)) {
            displayStatusMessage("Save Failed!", 2000);
            return false;
        }
        if (!savedGames.contains(QUICKSAVE_NAME)) {
            savedGames.add(QUICKSAVE_NAME);
            if (menu != null) {
                menu.addNewSavedGame(playerInput, QUICKSAVE_NAME);
            }
        }
        Logging.getInstance().addLogMessage("Quicksaved game to " + QUICKSAVE_NAME + ".sav");
        displayStatusMessage("Quicksaved!", 2000);
        return true;
    }

    boolean quickLoad() {
        if (state == State.EXIT_GAME) {
            return false;
        }
        if (loadGameFromFile(QUICKSAVE_NAME)) {
            startMusicIfNeeded();
            displayStatusMessage("Quickloaded!", 2000);
            return true;
        }
        displayStatusMessage("No Quicksave", 2000);
        return false;
    }

    String getStatusMessage() {
        return statusMessage;
    }

    Level getCurrentLevel() {
        return level;
    }

    GameTimer getGameTimer() {
        return gameTimer;
    }

    void setInGameLevelForTest(Level testLevel) {
        this.level = testLevel;
        this.warpToLevel = testLevel.getLevelIndex();
        this.state = State.IN_GAME;
    }

    public boolean loadGameFromFileWithFullPath(Path filename) {
        if (!Files.exists(filename)) {
            Logging.getInstance().addLogMessage("WARNING: Unable to open file " + filename);
            return false;
        }
        try (InputStream in = new BufferedInputStream(Files.newInputStream(filename))) {
            Logging.getInstance().addLogMessage("Loading saved game " + filename);
            byte[] header = in.readNBytes(11);
            if (header.length < 11) {
                Logging.getInstance().addLogMessage("WARNING: Unable to read header from " + filename);
                return false;
            }
            int versionMajorRead = LittleEndianStream.readUInt8(in);
            int versionMinorRead = LittleEndianStream.readUInt8(in);
            LittleEndianStream.readUInt8(in); // gameId
            int diffOrd = LittleEndianStream.readInt32(in);
            IGame.DifficultyLevel[] diffs = IGame.DifficultyLevel.values();
            difficultyLevel = (diffOrd >= 0 && diffOrd < diffs.length) ? diffs[diffOrd] : IGame.DifficultyLevel.EASY;
            godModeIsOn = LittleEndianStream.readBoolean(in);
            playerInventory.loadFromFile(in);
            unloadLevel();
            level = game.getGameMaps().getLevelFromSavedGame(in);
            level.loadActorsFromFile(in, game.getDecorateActors());
            renderable3DScene.updateCamera(
                    level.getPlayerActor().getX(),
                    level.getPlayerActor().getY(),
                    level.getPlayerActor().getAngle(),
                    configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_CAMERA_POSITION).getItemIndex()
                            == ConfigurationSettings.CVAR_ITEM_ID_CAMERA_BEHIND_PLAYER);
            if (versionMajorRead > 0 || versionMinorRead >= 5) {
                level.loadFogOfWarFromFile(in);
            }
            gameTimer.loadFromStream(in);
            if (versionMajorRead > 0 || versionMinorRead >= 4) {
                long points = LittleEndianStream.readUInt32(in);
                score.setPoints(points);
            }

            Level levelFromScratch = game.getGameMaps().getLevelFromStart(level.getLevelIndex());
            game.spawnActors(levelFromScratch, difficultyLevel);
            levelStatistics.setCountersAtStartOfLevel(levelFromScratch);

            levelStatistics.updateMonstersKilled(level);
            levelStatistics.updateSecrets(level);
            levelStatistics.updateItems(level);

            playerActions.resetForNewLevel();
            manaBar.reset(configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_MANA_BAR).isEnabled());
            takingChest = false;
            readingScroll = NOT_READING_ANY_SCROLL;
            keyToTake = KeyId.NO_KEY;
            warpToLevel = level.getLevelIndex();
            if (menu != null) {
                menu.setActive(false);
            }
            state = State.IN_GAME;

            timeStampOfPlayerCurrentFrame = gameTimer.getMillisecondsForPlayer();
            timeStampOfPlayerPreviousFrame = timeStampOfPlayerCurrentFrame;
            timeStampOfWorldCurrentFrame = gameTimer.getMilliSecondsForWorld();
            timeStampOfWorldPreviousFrame = timeStampOfWorldCurrentFrame;
            timeStampFadeEffect = 0L;
            return true;
        } catch (IOException e) {
            Logging.getInstance().addLogMessage("WARNING: Unable to open file " + filename);
            return false;
        }
    }

    private boolean loadGameFromFile(String filename) {
        Path fullPath = system.getSavedGamesPath().resolve(game.getSavedGamesPath()).resolve(filename + ".sav");
        return loadGameFromFileWithFullPath(fullPath);
    }

    private void loadDosGameFromFile(String filename) {
        SavedGameInDosFormat savedGame = savedGamesInDosFormat.getSavedGameInDosFormat(filename);
        if (savedGame == null) {
            Logging.getInstance().addLogMessage("ERROR: Unable to load DOS saved game " + filename);
            return;
        }
        playerInventory.loadFromDosGame(savedGame);
        unloadLevel();
        level = game.getGameMaps().getLevelFromDosSavedGame(savedGame);
        level.loadActorsFromDosSavedGame(savedGame, game.getSavedGameConverter(), game.getDecorateActors());
        score.setPoints(savedGame.getScore());

        difficultyLevel = (savedGame.getDifficulty() == 1) ? IGame.DifficultyLevel.EASY
                : (savedGame.getDifficulty() == 2) ? IGame.DifficultyLevel.NORMAL
                : IGame.DifficultyLevel.HARD;
        godModeIsOn = false;
        gameTimer.reset();
        gameTimer.loadFreezeTimeFromDosSavedGame((short) savedGame.getFreezeTime());

        Level levelFromScratch = game.getGameMaps().getLevelFromStart(level.getLevelIndex());
        game.spawnActors(levelFromScratch, difficultyLevel);
        levelStatistics.setCountersAtStartOfLevel(levelFromScratch);

        levelStatistics.updateMonstersKilled(level);
        levelStatistics.updateSecrets(level);
        levelStatistics.updateItems(level);

        playerActions.resetForNewLevel();
        manaBar.reset(configurationSettings.getCVarBool(ConfigurationSettings.CVAR_ID_MANA_BAR).isEnabled());
        warpToLevel = level.getLevelIndex();
        timeStampEndOfStatusMessage = 0L;
        menu.setActive(false);
        state = State.IN_GAME;

        timeStampOfPlayerPreviousFrame = timeStampOfPlayerCurrentFrame;
        timeStampOfPlayerCurrentFrame = gameTimer.getMillisecondsForPlayer();
        timeStampOfWorldPreviousFrame = timeStampOfWorldCurrentFrame;
        timeStampOfWorldCurrentFrame = gameTimer.getMilliSecondsForWorld();
        timeStampFadeEffect = 0L;
    }

    public int getScreenMode() {
        return configurationSettings.getCVarEnum(ConfigurationSettings.CVAR_ID_SCREEN_MODE).getItemIndex();
    }

    private boolean areScrollsPresent() {
        for (Decorate.DecorateActor actor : game.getDecorateActors().values()) {
            for (Decorate.DecorateState st : actor.states.values()) {
                for (Decorate.DecorateAnimationFrame frame : st.animation()) {
                    if (frame.action() == Decorate.ActorAction.ACTION_GIVE_SCROLL) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private void startMusicIfNeeded() {
        if (isMusicSetToAdlibInConfiguration()
                && (state == State.IN_GAME || state == State.GOD_MODE_CHEAT_DIALOG
                || state == State.FREE_ITEMS_CHEAT_DIALOG || state == State.WARP_CHEAT_DIALOG
                || state == State.AUTO_MAP_DIALOG)
                && (menu == null || !menu.isActive())) {
            if (game.getAudioPlayer() != null) {
                game.getAudioPlayer().startMusic(0);
            }
        }
    }

    private boolean isMusicSetToAdlibInConfiguration() {
        int cvarId = game.isCatacomb3D()
                ? ConfigurationSettings.CVAR_ID_MUSIC_MODE
                : ConfigurationSettings.CVAR_ID_MUSIC_MODE_ADVENTURE_TRILOGY;
        return configurationSettings.getCVarEnum(cvarId).getItemIndex()
                == ConfigurationSettings.CVAR_ITEM_ID_MUSIC_MODE_ADLIB;
    }
}
