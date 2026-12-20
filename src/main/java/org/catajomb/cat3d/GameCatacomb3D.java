package org.catajomb.cat3d;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import org.catajomb.engine.Actor;
import org.catajomb.engine.ActorDirection;
import org.catajomb.engine.AudioPlayer;
import org.catajomb.engine.AudioRepository;
import org.catajomb.engine.ConfigurationSettings;
import org.catajomb.engine.Decorate;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.EgaGraph;
import org.catajomb.engine.GameId;
import org.catajomb.engine.GameMaps;
import org.catajomb.engine.HighScores;
import org.catajomb.engine.IGame;
import org.catajomb.engine.IIntroView;
import org.catajomb.engine.IMenu;
import org.catajomb.engine.IRenderer;
import org.catajomb.engine.ISavedGameConverter;
import org.catajomb.engine.Level;
import org.catajomb.engine.ManaBar;
import org.catajomb.engine.Picture;
import org.catajomb.engine.PlayerInput;
import org.catajomb.engine.PlayerInventory;
import org.catajomb.engine.RenderableText;
import org.catajomb.engine.RenderableTiles;
import org.catajomb.engine.SavedGameInDosFormatConfig;
import org.catajomb.engine.SavedGamesInDosFormat;
import org.catajomb.engine.ViewPorts;
import org.catajomb.input.KeyCode;

/**
 * Game definition for Catacomb 3-D: The Descent (v1.00 and v1.22).
 */
public class GameCatacomb3D implements IGame {
    private static final String NAME_V100 = "Catacomb 3-D v1.00";
    private static final String NAME_V122 = "Catacomb 3-D v1.22";

    private static final List<List<Integer>> WALL_SKELETON_ANIMATIONS = List.of(List.of(0));
    private static final ViewPorts.ViewPortRect3D ORIGINAL_3D_VIEW_AREA =
            new ViewPorts.ViewPortRect3D(0, 144, 264, 144);
    private static final ManaBar.ManaBarConfig MANA_BAR_CONFIG =
            new ManaBar.ManaBarConfig(ORIGINAL_3D_VIEW_AREA.width / 2, 138,
                    EgaColor.EGA_BRIGHT_WHITE, EgaColor.EGA_LIGHT_GRAY);
    private static final CatalogInfo CATALOG_INFO = new CatalogInfo("", List.of("NotAvailable"));

    private final GameId gameId;
    private final Path gamePath;
    private final Path configPath;
    private final IRenderer renderer;
    private final HighScores highScores = new HighScores();
    private final SavedGameConverterCatacomb3D savedGameConverter;
    private GameMaps gameMaps;
    private EgaGraph egaGraph;
    private AudioRepository audioRepository;
    private AudioPlayer audioPlayer;
    private IIntroView introView;

    public GameCatacomb3D(GameId gameId, Path gamePath, Path configPath, IRenderer renderer) {
        this.gameId = gameId;
        this.gamePath = gamePath;
        this.configPath = configPath;
        this.renderer = renderer;
        this.savedGameConverter = new SavedGameConverterCatacomb3D(gameId);

        if (!highScores.loadFromFile(configPath)) {
            highScores.loadFromFile(gamePath);
        }
    }

    @Override
    public void close() {
        highScores.storeToFile(configPath);
    }

    @Override
    public void spawnActors(Level level, DifficultyLevel difficultyLevel) {
        Actor[] actors = level.getBlockingActors();
        Actor playerState = new Actor(0.0f, 0.0f, 0L, DecorateCatacomb3D.DECORATE_PLAYER);
        level.setPlayerActor(playerState);
        int width = level.getLevelWidth();

        for (int y = 0; y < level.getLevelHeight(); y++) {
            for (int x = 0; x < width; x++) {
                int tile = level.getFloorTile(x, y);
                int idx = y * width + x;
                switch (tile) {
                    case 1, 2, 3, 4 -> {
                        playerState.setX(x + 0.5f);
                        playerState.setY(y + 0.5f);
                        playerState.setAngle((tile - 1) * 90.0f);
                    }
                    case 5 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_BOLT);
                    case 6 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_NUKE);
                    case 7 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_POTION);
                    case 8 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_KEY_RED);
                    case 9 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_KEY_YELLOW);
                    case 10 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_KEY_GREEN);
                    case 11 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_KEY_BLUE);
                    case 12 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_SCROLL1);
                    case 13 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_SCROLL2);
                    case 14 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_SCROLL3);
                    case 15 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_SCROLL4);
                    case 16 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_SCROLL5);
                    case 17 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_SCROLL6);
                    case 18 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_SCROLL7);
                    case 19 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_SCROLL8);
                    case 20 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_GRELMINAR);
                    case 21 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_CHEST);
                    case 41 -> {
                        if (difficultyLevel == DifficultyLevel.HARD) {
                            actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_TROLL);
                        }
                    }
                    case 36 -> {
                        if (difficultyLevel.ordinal() >= DifficultyLevel.NORMAL.ordinal()) {
                            actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_TROLL);
                        }
                    }
                    case 22 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_TROLL);
                    case 42 -> {
                        if (difficultyLevel == DifficultyLevel.HARD) {
                            actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_ORC);
                        }
                    }
                    case 37 -> {
                        if (difficultyLevel.ordinal() >= DifficultyLevel.NORMAL.ordinal()) {
                            actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_ORC);
                        }
                    }
                    case 23 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_ORC);
                    case 24 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_WARP_TO_LEVEL);
                    case 43 -> {
                        if (difficultyLevel == DifficultyLevel.HARD) {
                            actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_BAT);
                        }
                    }
                    case 38 -> {
                        if (difficultyLevel.ordinal() >= DifficultyLevel.NORMAL.ordinal()) {
                            actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_BAT);
                        }
                    }
                    case 25 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_BAT);
                    case 44 -> {
                        if (difficultyLevel == DifficultyLevel.HARD) {
                            actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_DEMON);
                        }
                    }
                    case 39 -> {
                        if (difficultyLevel.ordinal() >= DifficultyLevel.NORMAL.ordinal()) {
                            actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_DEMON);
                        }
                    }
                    case 26 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_DEMON);
                    case 45 -> {
                        if (difficultyLevel == DifficultyLevel.HARD) {
                            actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_MAGE);
                        }
                    }
                    case 40 -> {
                        if (difficultyLevel.ordinal() >= DifficultyLevel.NORMAL.ordinal()) {
                            actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_MAGE);
                        }
                    }
                    case 27 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_MAGE);
                    case 28 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_NEMESIS);
                    case 29, 30 -> {
                        Actor bounce = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_BOUNCE);
                        bounce.setDirection(tile == 29 ? ActorDirection.NORTH : ActorDirection.WEST);
                        actors[idx] = bounce;
                    }
                    case 31 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_WARP_PORTAL1);
                    case 32 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_WARP_PORTAL2);
                    case 33 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_WARP_PORTAL3);
                    case 34 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateCatacomb3D.DECORATE_WARP_PORTAL4);
                    default -> {
                    }
                }
            }
        }
    }

    @Override
    public Decorate.DecorateActor getExplosionActor() {
        return DecorateCatacomb3D.DECORATE_EXPLOSION;
    }

    @Override
    public Decorate.DecorateActor getExplodingWallActor() {
        return DecorateCatacomb3D.DECORATE_EXPLODING_WALL;
    }

    @Override
    public Decorate.DecorateActor getPlayerActor() {
        return DecorateCatacomb3D.DECORATE_PLAYER;
    }

    @Override
    public GameMaps getGameMaps() {
        if (gameMaps == null) {
            GameMaps.GameMapsStaticData data = (gameId == GameId.CATACOMB_3D_V100)
                    ? GameMapsCatacomb3D.GAME_MAPS_CATACOMB3D_V100
                    : GameMapsCatacomb3D.GAME_MAPS_CATACOMB3D_V122;
            gameMaps = new GameMaps(data, gamePath);
        }
        return gameMaps;
    }

    @Override
    public EgaGraph getEgaGraph() {
        if (egaGraph == null) {
            EgaGraph.EgaGraphStaticData data = (gameId == GameId.CATACOMB_3D_V100)
                    ? EgaGraphCatacomb3D.EGA_GRAPH_CATACOMB3D_V100
                    : EgaGraphCatacomb3D.EGA_GRAPH_CATACOMB3D_V122;
            egaGraph = new EgaGraph(data, gamePath, renderer);
            highScores.loadGraphics(egaGraph, EgaGraphCatacomb3D.HIGHSCORESPIC);
        }
        return egaGraph;
    }

    @Override
    public AudioRepository getAudioRepository() {
        if (audioRepository == null) {
            audioRepository = new AudioRepository(AudioRepositoryCatacomb3D.AUDIO_REPOSITORY_CATACOMB3D, gamePath);
        }
        return audioRepository;
    }

    @Override
    public AudioPlayer getAudioPlayer() {
        if (audioPlayer == null) {
            audioPlayer = new AudioPlayer(getAudioRepository());
        }
        return audioPlayer;
    }

    @Override
    public IIntroView getIntroView() {
        if (introView == null) {
            introView = new IntroViewCatacomb3D(renderer, getEgaGraph(), gamePath, highScores);
        }
        return introView;
    }

    @Override
    public IMenu createMenu(
            ConfigurationSettings configurationSettings,
            PlayerInput playerInput,
            List<String> savedGames,
            SavedGamesInDosFormat savedGamesInDosFormat) {
        return new Catacomb3DMenu(configurationSettings, getAudioPlayer(), playerInput, getEgaGraph(),
                savedGames, highScores, savedGamesInDosFormat, renderer);
    }

    @Override
    public void drawHelpPage() {
    }

    @Override
    public boolean processInputOnHelpPage(PlayerInput playerInput) {
        return false;
    }

    @Override
    public Map<Integer, Decorate.DecorateActor> getDecorateActors() {
        return DecorateCatacomb3D.DECORATE_ACTORS;
    }

    @Override
    public String getName() {
        return (gameId == GameId.CATACOMB_3D_V100) ? NAME_V100 : NAME_V122;
    }

    @Override
    public GameId getId() {
        return gameId;
    }

    private void drawStatusBarWideScreenMargin(int offsetX, int marginWidth) {
        if (marginWidth <= 0) {
            return;
        }
        renderer.render2DBar(offsetX, 144, marginWidth, 56, EgaColor.EGA_LIGHT_GRAY);
        if (marginWidth >= 8) {
            Picture statusPic = getEgaGraph().getPicture(EgaGraphCatacomb3D.STATUSPIC);
            renderer.render2DPictureSegment(statusPic, offsetX, 144, 0, 0, 4, 56);
            renderer.render2DPictureSegment(statusPic, offsetX + marginWidth - 4, 144, 258, 0, 4, 56);
            if (marginWidth > 8) {
                int remaining = marginWidth - 8;
                while (remaining > 0) {
                    int segW = Math.min(10, remaining);
                    renderer.render2DPictureSegment(statusPic, offsetX + marginWidth - 4 - remaining, 144, 50, 0, segW, 56);
                    remaining -= segW;
                }
            }
        }
    }

    @Override
    public void drawStatusBar(
            int health,
            String locationMessage,
            PlayerInventory playerInventory,
            int wideScreenMargin,
            float playerAngle,
            int levelIndex,
            int shotPower,
            long points) {
        Picture statusPic = getEgaGraph().getPicture(EgaGraphCatacomb3D.STATUSPIC);
        Picture sideBarPic = getEgaGraph().getPicture(EgaGraphCatacomb3D.SIDEBARSPIC);
        int sideBarWidth = sideBarPic.getImageWidth();

        renderer.render2DPictureSegment(statusPic, 0, 144, 0, 0, 320 - sideBarWidth, 56);
        renderer.render2DPictureSegment(statusPic, 320 + wideScreenMargin - sideBarWidth - 2, 144,
                320 - sideBarWidth - 2, 0, sideBarWidth + 2, 56);
        renderer.render2DPicture(sideBarPic, 320 + wideScreenMargin - sideBarWidth, 0);

        if (shotPower > 0) {
            Picture shotPowerPic = getEgaGraph().getPicture(EgaGraphCatacomb3D.SHOTPOWERPIC);
            renderer.render2DPictureSegment(shotPowerPic, 320 + wideScreenMargin - sideBarWidth + 8,
                    136 - shotPower, 0, 56 - shotPower, shotPowerPic.getImageWidth(), shotPower);
        }

        int compassIdx = EgaGraphCatacomb3D.COMPAS1PIC + (((int) ((playerAngle + 11.25f) / 22.5f)) % 16);
        renderer.render2DPicture(getEgaGraph().getPicture(compassIdx), 320 + wideScreenMargin - sideBarWidth, 144);

        Decorate.DecorateActor playerDecorate = DecorateCatacomb3D.DECORATE_ACTORS.get(DecorateCatacomb3D.ACTOR_ID_PLAYER);
        int initialHealth = (playerDecorate != null) ? playerDecorate.initialHealth : 64;
        Picture bodyPic = getEgaGraph().getPicture(EgaGraphCatacomb3D.BODYPIC);
        Picture nobodyPic = getEgaGraph().getPicture(EgaGraphCatacomb3D.NOBODYPIC);
        if (health < initialHealth) {
            renderer.render2DPictureSegment(nobodyPic, 320 + wideScreenMargin - sideBarWidth + 8, 8,
                    0, 0, nobodyPic.getImageWidth(), bodyPic.getImageHeight());
        }
        if (health > 0) {
            int h = (int) (bodyPic.getImageHeight() * (health / (float) initialHealth));
            renderer.render2DPictureSegment(bodyPic, 320 + wideScreenMargin - sideBarWidth + 8, 8,
                    0, 0, bodyPic.getImageWidth(), h);
        }
        if (health < 1) {
            if (wideScreenMargin > 0) {
                renderer.render2DBar(-wideScreenMargin, 0, wideScreenMargin, 144, EgaColor.EGA_DARK_GRAY);
                renderer.render2DBar(320 - sideBarWidth, 0, wideScreenMargin, 144, EgaColor.EGA_DARK_GRAY);
            }
            renderer.render2DPicture(getEgaGraph().getPicture(EgaGraphCatacomb3D.DEADPIC), 0, 0);
        }

        RenderableText rt = new RenderableText(getEgaGraph().getFont(3));
        rt.centered(Integer.toString(levelIndex + 1), EgaColor.EGA_BRIGHT_YELLOW, 12, 148);

        int maxItems = 9;
        RenderableTiles tiles = new RenderableTiles(getEgaGraph().getTilesSize8());
        int numBolts = Math.min(playerInventory.getBolts(), maxItems);
        for (int i = 0; i < numBolts; i++) {
            tiles.add(56 + (i * 8), 165, RenderableTiles.TILE_ID_BOLT);
        }
        int numNukes = Math.min(playerInventory.getNukes(), maxItems);
        for (int i = 0; i < numNukes; i++) {
            tiles.add(56 + (i * 8), 175, RenderableTiles.TILE_ID_NUKE);
        }
        int numPotions = Math.min(playerInventory.getPotions(), maxItems);
        for (int i = 0; i < numPotions; i++) {
            tiles.add(56 + (i * 8), 185, RenderableTiles.TILE_ID_POTION);
        }

        int keyTileX = 24;
        for (int i = 0; i < 4; i++) {
            int numKeys = Math.min(playerInventory.getKeys(i), 2);
            for (int j = 0; j < numKeys; j++) {
                tiles.add(keyTileX * 8, 165, RenderableTiles.TILE_ID_FIRST_KEY + i);
                keyTileX++;
            }
        }
        for (int i = 0; i < 8; i++) {
            if (playerInventory.getScroll(i)) {
                tiles.add(192 + (i * 8), 175, RenderableTiles.TILE_ID_FIRST_SCROLL + i);
            }
        }

        String scoreStr = Long.toString(points);
        int scoreX = 256 - (8 * scoreStr.length());
        for (int i = 0; i < scoreStr.length(); i++) {
            tiles.add(scoreX, 185, RenderableTiles.TILE_ID_FIRST_NUMBER + (scoreStr.charAt(i) - '0'));
            scoreX += 8;
        }
        renderer.renderTiles(tiles);

        drawStatusBarWideScreenMargin(-wideScreenMargin, wideScreenMargin);
        drawStatusBarWideScreenMargin(320 - sideBarWidth - 2, wideScreenMargin);

        rt.centered(locationMessage, EgaColor.EGA_BRIGHT_YELLOW, 144, 148);
        renderer.renderText(rt);
    }

    @Override
    public void drawScroll(int scrollIndex) {
        renderer.render2DBar(0, 0, 320, 120, EgaColor.EGA_BLACK);
        renderer.render2DPicture(getEgaGraph().getPicture(EgaGraphCatacomb3D.SCROLLTOPPIC), 0, 0);
        renderer.render2DPicture(getEgaGraph().getPicture(EgaGraphCatacomb3D.SCROLL1PIC + scrollIndex), 0, 32);
    }

    @Override
    public void drawFinal() {
        renderer.render2DPicture(getEgaGraph().getPicture(EgaGraphCatacomb3D.FINALEPIC), 0, 0);
    }

    @Override
    public int getMenuCursorPic() {
        return EgaGraphCatacomb3D.PSHOT1PIC;
    }

    @Override
    public int getNorthIconSprite() {
        return 0;
    }

    @Override
    public String getSavedGamesPath() {
        return "Cat3D";
    }

    @Override
    public List<List<Integer>> getWallSkeletonAnimations() {
        return WALL_SKELETON_ANIMATIONS;
    }

    @Override
    public KeyCode getCheatsKeyCode() {
        return KeyCode.F10;
    }

    @Override
    public void playSoundBodyExplode() {
    }

    @Override
    public void playSoundHitGate() {
    }

    @Override
    public void playSoundPlayerHurt(int playerHealth) {
        if (playerHealth > 33) {
            audioPlayer.play(AudioRepositoryCatacomb3D.TAKEDAMAGESND);
        } else if (playerHealth > 0) {
            audioPlayer.play(AudioRepositoryCatacomb3D.TAKEDMGHURTSND);
        } else {
            audioPlayer.play(AudioRepositoryCatacomb3D.GAMEOVERSND);
        }
    }

    @Override
    public void playSoundGetPotion() {
        audioPlayer.play(AudioRepositoryCatacomb3D.GETPOTIONSND);
    }

    @Override
    public void playSoundUsePotion() {
        audioPlayer.play(AudioRepositoryCatacomb3D.USEPOTIONSND);
    }

    @Override
    public void playSoundNoItem() {
        audioPlayer.play(AudioRepositoryCatacomb3D.NOITEMSND);
    }

    @Override
    public void playSoundGetBolt() {
        audioPlayer.play(AudioRepositoryCatacomb3D.GETBOLTSND);
    }

    @Override
    public void playSoundGetNuke() {
        audioPlayer.play(AudioRepositoryCatacomb3D.GETNUKESND);
    }

    @Override
    public void playSoundGetScroll() {
        audioPlayer.play(AudioRepositoryCatacomb3D.GETSCROLLSND);
    }

    @Override
    public void playSoundGetGem() {
    }

    @Override
    public void playSoundGetKey() {
        audioPlayer.play(AudioRepositoryCatacomb3D.GETKEYSND);
    }

    @Override
    public void playSoundGetPoints() {
        audioPlayer.play(AudioRepositoryCatacomb3D.GETPOINTSSND);
    }

    @Override
    public void playSoundUseKey() {
        audioPlayer.play(AudioRepositoryCatacomb3D.USEKEYSND);
    }

    @Override
    public void playSoundUseBolt() {
        audioPlayer.play(AudioRepositoryCatacomb3D.USEBOLTSND);
    }

    @Override
    public void playSoundUseNuke() {
        audioPlayer.play(AudioRepositoryCatacomb3D.USENUKESND);
    }

    @Override
    public void playSoundFreezeTime() {
    }

    @Override
    public void playSoundFreezeTimeTick(int freezeTicks) {
    }

    @Override
    public void playSoundWalk(boolean walk1) {
        audioPlayer.play(walk1 ? AudioRepositoryCatacomb3D.WALK1SND : AudioRepositoryCatacomb3D.WALK2SND);
    }

    @Override
    public void playSoundBossDeath() {
    }

    @Override
    public void playSoundShoot() {
        audioPlayer.play(AudioRepositoryCatacomb3D.SHOOTSND);
    }

    @Override
    public void playSoundShootWall() {
        audioPlayer.play(AudioRepositoryCatacomb3D.SHOOTWALLSND);
    }

    @Override
    public void playSoundBoom() {
        audioPlayer.play(AudioRepositoryCatacomb3D.BIGSHOOTSND);
    }

    @Override
    public void playSoundSmallMonster() {
    }

    @Override
    public void playSoundLargeMonster() {
    }

    @Override
    public void playSoundWarpUpOrDown(boolean up) {
        audioPlayer.play(up ? AudioRepositoryCatacomb3D.WARPUPSND : AudioRepositoryCatacomb3D.WARPDOWNSND);
    }

    @Override
    public void playSoundWarp() {
    }

    @Override
    public void playSoundPortal() {
    }

    @Override
    public ViewPorts.ViewPortRect3D getOriginal3DViewArea() {
        return ORIGINAL_3D_VIEW_AREA;
    }

    @Override
    public ManaBar.ManaBarConfig getManaBarConfig() {
        return MANA_BAR_CONFIG;
    }

    @Override
    public CatalogInfo getCatalogInfo() {
        return CATALOG_INFO;
    }

    @Override
    public SavedGameInDosFormatConfig getSavedGameInDosFormatConfig() {
        return SavedGameInDosFormatConfigCatacomb3D.CONFIG;
    }

    @Override
    public ISavedGameConverter getSavedGameConverter() {
        return savedGameConverter;
    }

    @Override
    public boolean isCatacomb3D() {
        return true;
    }

    @Override
    public boolean isCatacombAdventureSeries() {
        return false;
    }
}
