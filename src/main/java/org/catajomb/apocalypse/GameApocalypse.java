package org.catajomb.apocalypse;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import org.catajomb.engine.Actor;
import org.catajomb.engine.ActorDirection;
import org.catajomb.engine.AudioPlayer;
import org.catajomb.engine.AudioRepository;
import org.catajomb.engine.ConfigurationSettings;
import org.catajomb.engine.Decorate;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.EgaGraph;
import org.catajomb.engine.ExtraMenu;
import org.catajomb.engine.Font;
import org.catajomb.engine.GameId;
import org.catajomb.engine.GameMaps;
import org.catajomb.engine.IGame;
import org.catajomb.engine.IIntroView;
import org.catajomb.engine.IMenu;
import org.catajomb.engine.IRenderer;
import org.catajomb.engine.ISavedGameConverter;
import org.catajomb.engine.KeyId;
import org.catajomb.engine.Level;
import org.catajomb.engine.ManaBar;
import org.catajomb.engine.PlayerInput;
import org.catajomb.engine.PlayerInventory;
import org.catajomb.engine.RenderableText;
import org.catajomb.engine.RenderableTiles;
import org.catajomb.engine.SavedGameInDosFormatConfig;
import org.catajomb.engine.SavedGamesInDosFormat;
import org.catajomb.engine.ViewPorts;
import org.catajomb.input.KeyCode;

/**
 * Game definition for The Catacomb Apocalypse v1.01.
 */
public class GameApocalypse implements IGame {
    private static final String APOCALYPSE_NAME = "Catacomb Apocalypse v1.01";

    private static final List<List<Integer>> WALL_SKELETON_ANIMATIONS = List.of(List.of(0));

    private static final ViewPorts.ViewPortRect3D ORIGINAL_3D_VIEW_AREA =
            new ViewPorts.ViewPortRect3D(0, 120, 320, 120);

    private static final ManaBar.ManaBarConfig MANA_BAR_CONFIG =
            new ManaBar.ManaBarConfig(ORIGINAL_3D_VIEW_AREA.width / 2, 114, EgaColor.EGA_BRIGHT_CYAN, EgaColor.EGA_CYAN);

    private static final CatalogInfo CATALOG_INFO = new CatalogInfo(
            "Hints & Solutions",
            List.of(
                    "HINT01.HNT", "HINT02.HNT", "HINT03.HNT", "HINT04.HNT", "HINT05.HNT",
                    "HINT06.HNT", "HINT07.HNT", "HINT08.HNT", "HINT09.HNT", "HINT10.HNT",
                    "HINT11.HNT", "HINT12.HNT", "HINT13.HNT", "HINT14.HNT", "HINT15.HNT",
                    "HINT16.HNT", "HINT17.HNT", "HINT18.HNT", "HINT19.HNT"));

    private final GameId gameId = GameId.CATACOMB_APOCALYPSE_V101;
    private final Path gamePath;
    private final IRenderer renderer;
    private final SavedGameConverterApocalypse savedGameConverter = new SavedGameConverterApocalypse();
    private GameMaps gameMaps;
    private EgaGraph egaGraph;
    private AudioRepository audioRepository;
    private AudioPlayer audioPlayer;
    private IIntroView introView;

    public GameApocalypse(Path gamePath, IRenderer renderer) {
        this.gamePath = gamePath;
        this.renderer = renderer;
    }

    @Override
    public void spawnActors(Level level, DifficultyLevel difficultyLevel) {
        Actor[] actors = level.getBlockingActors();
        Actor playerState = new Actor(0.0f, 0.0f, 0L, DecorateApocalypse.DECORATE_PLAYER);
        level.setPlayerActor(playerState);
        int width = level.getLevelWidth();
        ThreadLocalRandom rng = ThreadLocalRandom.current();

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
                    case 5 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_BOLT);
                    case 6 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_NUKE);
                    case 7 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_POTION);
                    case 8 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_KEY_RED);
                    case 9 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_KEY_YELLOW);
                    case 10 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_KEY_GREEN);
                    case 11 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_KEY_BLUE);
                    case 12 -> {
                        Actor aquaMan = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_AQUA_MAN);
                        aquaMan.setTemp2((4 * 60) + rng.nextInt(3 * 60));
                        actors[idx] = aquaMan;
                    }
                    case 13 -> {
                        Actor blob = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_BLOB);
                        blob.setTemp2(rng.nextInt(60) + rng.nextInt(100));
                        actors[idx] = blob;
                    }
                    case 14 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_BUG);
                    case 15 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_CYBORG_DEMON);
                    case 16 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_SHOOTER_EYE);
                    case 17 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_ANDROID_MAGE);
                    case 18 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_INVIS_DUDE);
                    case 19 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_ROBO_TANK);
                    case 20 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_SKELETON);
                    case 21 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_STOMPY);
                    case 22 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_TROLL);
                    case 23 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_WIZARD);
                    case 24, 25 -> {
                        Actor bounce = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_BOUNCE);
                        bounce.setDirection(tile == 24 ? ActorDirection.NORTH : ActorDirection.WEST);
                        actors[idx] = bounce;
                    }
                    case 26 -> {
                        boolean dropKey = (level.getFloorTile(x + 1, y) >>> 8) == 1;
                        int nemesisHealth = level.getFloorTile(x, y + 1) >>> 8;
                        Actor nemesis = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_NEMESIS);
                        nemesis.setTemp1(dropKey ? DecorateApocalypse.ACTOR_ID_BONUS_KEY_RED : DecorateApocalypse.ACTOR_ID_NONE);
                        if (nemesisHealth > 0) {
                            nemesis.setTemp2(nemesisHealth * 3);
                            nemesis.setHealth(nemesisHealth * 10);
                        }
                        actors[idx] = nemesis;
                    }
                    case 27 -> {
                        Actor runningEye = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_RUNNING_EYE);
                        runningEye.setTemp2(level.getFloorTile(x, y + 1) >>> 8);
                        actors[idx] = runningEye;
                    }
                    case 28 -> {
                        Actor ray = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_RAY);
                        ray.setTemp2(rng.nextInt(60) + rng.nextInt(100));
                        actors[idx] = ray;
                    }
                    case 29 -> {
                        Actor timeLord = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_TIME_LORD);
                        timeLord.setTemp2(rng.nextInt(60) + rng.nextInt(100));
                        actors[idx] = timeLord;
                    }
                    case 30 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_DEMON);
                    case 31 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_COLUMN5);
                    case 32 -> {
                        Actor fakeWall = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_FAKE_WALL);
                        fakeWall.setTemp1(level.getWallTile(x, y));
                        fakeWall.setActive(true);
                        actors[idx] = fakeWall;
                    }
                    case 36 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_COLUMN1);
                    case 37 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_FUTURE_FIRE_POT);
                    case 38 -> {
                        int spot = level.getFloorTile(x + 1, y) >>> 8;
                        Actor portal = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_PORTAL);
                        portal.setTemp2(spot * 70);
                        actors[idx] = portal;
                    }
                    case 39 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_FREEZE_TIME);
                    case 40 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_GEM_RED);
                    case 41 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_GEM_GREEN);
                    case 42 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_GEM_BLUE);
                    case 43 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_GEM_YELLOW);
                    case 44 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_GEM_PURPLE);
                    case 45 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_COLUMN2);
                    case 46 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_COLUMN3);
                    case 47 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_FORCE_FIELD);
                    case 48 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_OLD_CHEST);
                    case 49 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L,
                            level.isWaterLevel() ? DecorateApocalypse.DECORATE_WATER_CHEST : DecorateApocalypse.DECORATE_CHEST);
                    case 50 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_COLUMN4);
                    case 51 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_OLD_FIRE_POT);
                    case 52 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_TOMB1);
                    case 53 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateApocalypse.DECORATE_TOMB2);
                    case 64000 -> level.setFloorTile(x + 1, y, 0);
                    default -> {
                    }
                }
            }
        }
    }

    @Override
    public Decorate.DecorateActor getExplosionActor() {
        return DecorateApocalypse.DECORATE_EXPLOSION;
    }

    @Override
    public Decorate.DecorateActor getExplodingWallActor() {
        return DecorateApocalypse.DECORATE_EXPLODING_WALL;
    }

    @Override
    public Decorate.DecorateActor getPlayerActor() {
        return DecorateApocalypse.DECORATE_PLAYER;
    }

    @Override
    public GameMaps getGameMaps() {
        if (gameMaps == null) {
            gameMaps = new GameMaps(GameMapsApocalypse.GAME_MAPS_APOCALYPSE, gamePath);
        }
        return gameMaps;
    }

    @Override
    public EgaGraph getEgaGraph() {
        if (egaGraph == null) {
            egaGraph = new EgaGraph(EgaGraphApocalypse.EGA_GRAPH_APOCALYPSE, gamePath, renderer);
        }
        return egaGraph;
    }

    @Override
    public AudioRepository getAudioRepository() {
        if (audioRepository == null) {
            audioRepository = new AudioRepository(AudioRepositoryApocalypse.AUDIO_REPOSITORY_APOCALYPSE, gamePath);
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
            introView = new IntroViewApocalypse(renderer, getEgaGraph(), gamePath);
        }
        return introView;
    }

    @Override
    public IMenu createMenu(
            ConfigurationSettings configurationSettings,
            PlayerInput playerInput,
            List<String> savedGames,
            SavedGamesInDosFormat savedGamesInDosFormat) {
        return new ExtraMenu(configurationSettings, getAudioPlayer(), playerInput, getEgaGraph(),
                getMenuCursorPic(), savedGames, renderer, getCatalogInfo(), gamePath, savedGamesInDosFormat);
    }

    @Override
    public void drawHelpPage() {
        renderer.render2DBar(0, 0, 640, 200, EgaColor.EGA_LIGHT_GRAY);
        Font font = getEgaGraph().getFont(3);
        RenderableText rt = new RenderableText(font);
        rt.leftAligned("                    SUMMARY OF GAME CONTROLS", EgaColor.EGA_BLUE, 128, 19);
        rt.leftAligned("         ACTION", EgaColor.EGA_RED, 128, 37);
        rt.leftAligned("Arrow keys, joystick, or mouse", EgaColor.EGA_RED, 128, 55);
        rt.leftAligned("TAB or V while turning", EgaColor.EGA_RED, 128, 64);
        rt.leftAligned("ALT or Button 2 while turning", EgaColor.EGA_RED, 128, 73);
        rt.leftAligned("CTRL or Button 1", EgaColor.EGA_RED, 128, 82);
        rt.leftAligned("Z", EgaColor.EGA_RED, 128, 91);
        rt.leftAligned("X or Enter", EgaColor.EGA_RED, 128, 100);
        rt.leftAligned("F1", EgaColor.EGA_RED, 128, 109);
        rt.leftAligned("F2", EgaColor.EGA_RED, 128, 118);
        rt.leftAligned("F3", EgaColor.EGA_RED, 128, 127);
        rt.leftAligned("F4", EgaColor.EGA_RED, 128, 136);
        rt.leftAligned("F5", EgaColor.EGA_RED, 128, 145);
        rt.leftAligned("ESC", EgaColor.EGA_RED, 128, 154);

        rt.leftAligned("   REACTION", EgaColor.EGA_DARK_GRAY, 400, 37);
        rt.leftAligned("Move and turn", EgaColor.EGA_DARK_GRAY, 400, 55);
        rt.leftAligned("Turn quickly (Quick Turn)", EgaColor.EGA_DARK_GRAY, 400, 64);
        rt.leftAligned("Move sideways", EgaColor.EGA_DARK_GRAY, 400, 73);
        rt.leftAligned("Shoot a Missile", EgaColor.EGA_DARK_GRAY, 400, 82);
        rt.leftAligned("Shoot a Zapper", EgaColor.EGA_DARK_GRAY, 400, 91);
        rt.leftAligned("Shoot an Xterminator", EgaColor.EGA_DARK_GRAY, 400, 100);
        rt.leftAligned("Help (this screen)", EgaColor.EGA_DARK_GRAY, 400, 109);
        rt.leftAligned("Sound control", EgaColor.EGA_DARK_GRAY, 400, 118);
        rt.leftAligned("Save game position", EgaColor.EGA_DARK_GRAY, 400, 127);
        rt.leftAligned("Restore a saved game", EgaColor.EGA_DARK_GRAY, 400, 136);
        rt.leftAligned("Joystick control", EgaColor.EGA_DARK_GRAY, 400, 145);
        rt.leftAligned("System options", EgaColor.EGA_DARK_GRAY, 400, 154);
        renderer.renderText(rt);
    }

    @Override
    public boolean processInputOnHelpPage(PlayerInput playerInput) {
        return playerInput.getFirstKeyPressed() != KeyCode.UNKNOWN;
    }

    @Override
    public Map<Integer, Decorate.DecorateActor> getDecorateActors() {
        return DecorateApocalypse.DECORATE_ACTORS;
    }

    @Override
    public String getName() {
        return APOCALYPSE_NAME;
    }

    @Override
    public GameId getId() {
        return gameId;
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
        renderer.render2DPicture(getEgaGraph().getPicture(EgaGraphApocalypse.STATUSPIC), 0, 120);
        Font font = getEgaGraph().getFont(3);
        RenderableText rt = new RenderableText(font);
        RenderableTiles tiles = new RenderableTiles(getEgaGraph().getTilesSize8());
        drawHealth(tiles, health);
        drawKeys(tiles, playerInventory);
        drawBonus(tiles, playerInventory);
        drawGems(playerInventory);
        rt.centered(locationMessage, EgaColor.EGA_BRIGHT_YELLOW, 160, 121);
        renderer.renderText(rt);
        renderer.renderTiles(tiles);
    }

    private void drawHealth(RenderableTiles tiles, int health) {
        tiles.drawNumberRightAligned(112, 177, health);
        int picnum = (health > 75) ? EgaGraphApocalypse.FACE1PIC
                : (health > 50) ? EgaGraphApocalypse.FACE2PIC
                : (health > 25) ? EgaGraphApocalypse.FACE3PIC
                : (health > 0) ? EgaGraphApocalypse.FACE4PIC
                : EgaGraphApocalypse.FACE5PIC;
        renderer.render2DPicture(getEgaGraph().getPicture(picnum), 80, 134);
    }

    private void drawKeys(RenderableTiles tiles, PlayerInventory playerInventory) {
        tiles.drawNumberRightAligned(208, 150, playerInventory.getKeys(KeyId.RED_KEY.ordinal()));
        tiles.drawNumberRightAligned(232, 177, playerInventory.getKeys(KeyId.YELLOW_KEY.ordinal()));
        tiles.drawNumberRightAligned(232, 150, playerInventory.getKeys(KeyId.GREEN_KEY.ordinal()));
        tiles.drawNumberRightAligned(208, 177, playerInventory.getKeys(KeyId.BLUE_KEY.ordinal()));
    }

    private void drawBonus(RenderableTiles tiles, PlayerInventory playerInventory) {
        tiles.drawNumberRightAligned(176, 138, playerInventory.getBolts());
        tiles.drawNumberRightAligned(176, 156, playerInventory.getNukes());
        tiles.drawNumberRightAligned(176, 174, playerInventory.getPotions());
    }

    private void drawGems(PlayerInventory playerInventory) {
        for (int i = 0; i < 5; i++) {
            if (playerInventory.getGem(i)) {
                renderer.render2DPicture(
                        getEgaGraph().getPicture(EgaGraphApocalypse.RADAR_RGEMPIC + i), 256 + (i * 8), 173);
            }
        }
    }

    @Override
    public void drawScroll(int scrollIndex) {
    }

    @Override
    public void drawFinal() {
        renderer.render2DPicture(getEgaGraph().getPicture(EgaGraphApocalypse.FINALEPIC), 0, 0);
    }

    @Override
    public int getMenuCursorPic() {
        return EgaGraphApocalypse.SKULL_SHOTPIC;
    }

    @Override
    public int getNorthIconSprite() {
        return EgaGraphApocalypse.NORTHICONSPR;
    }

    @Override
    public String getSavedGamesPath() {
        return "Apocalypse";
    }

    @Override
    public List<List<Integer>> getWallSkeletonAnimations() {
        return WALL_SKELETON_ANIMATIONS;
    }

    @Override
    public KeyCode getCheatsKeyCode() {
        return KeyCode.BACKSPACE;
    }

    @Override
    public void playSoundBodyExplode() {
        audioPlayer.play(AudioRepositoryApocalypse.BODY_EXPLODESND);
    }

    @Override
    public void playSoundHitGate() {
        audioPlayer.play(AudioRepositoryApocalypse.HIT_GATESND);
    }

    @Override
    public void playSoundPlayerHurt(int playerHealth) {
        if (playerHealth > 33) {
            audioPlayer.play(AudioRepositoryApocalypse.TAKEDAMAGESND);
        } else if (playerHealth > 0) {
            audioPlayer.play(AudioRepositoryApocalypse.TAKEDMGHURTSND);
        } else {
            audioPlayer.play(AudioRepositoryApocalypse.GAMEOVERSND);
        }
    }

    @Override
    public void playSoundGetPotion() {
        audioPlayer.play(AudioRepositoryApocalypse.GETPOTIONSND);
    }

    @Override
    public void playSoundUsePotion() {
        audioPlayer.play(AudioRepositoryApocalypse.USEPOTIONSND);
    }

    @Override
    public void playSoundNoItem() {
        audioPlayer.play(AudioRepositoryApocalypse.NOITEMSND);
    }

    @Override
    public void playSoundGetBolt() {
        audioPlayer.play(AudioRepositoryApocalypse.GETBOLTSND);
    }

    @Override
    public void playSoundGetNuke() {
        audioPlayer.play(AudioRepositoryApocalypse.GETNUKESND);
    }

    @Override
    public void playSoundGetScroll() {
    }

    @Override
    public void playSoundGetGem() {
        audioPlayer.play(AudioRepositoryApocalypse.GETGEMSND);
    }

    @Override
    public void playSoundGetKey() {
        audioPlayer.play(AudioRepositoryApocalypse.GETKEYSND);
    }

    @Override
    public void playSoundGetPoints() {
        audioPlayer.play(AudioRepositoryApocalypse.GETPOINTSSND);
    }

    @Override
    public void playSoundUseKey() {
        audioPlayer.play(AudioRepositoryApocalypse.USEKEYSND);
    }

    @Override
    public void playSoundUseBolt() {
        audioPlayer.play(AudioRepositoryApocalypse.USEBOLTSND);
    }

    @Override
    public void playSoundUseNuke() {
        audioPlayer.play(AudioRepositoryApocalypse.USENUKESND);
    }

    @Override
    public void playSoundFreezeTime() {
        audioPlayer.play(AudioRepositoryApocalypse.FREEZETIMESND);
    }

    @Override
    public void playSoundFreezeTimeTick(int freezeTicks) {
        if (freezeTicks == 0) {
            audioPlayer.play(AudioRepositoryApocalypse.TIMERETURNSND);
        } else if (freezeTicks < 20 && freezeTicks % 2 == 0) {
            audioPlayer.play(AudioRepositoryApocalypse.TICKSND);
        }
    }

    @Override
    public void playSoundWalk(boolean walk1) {
        audioPlayer.play(walk1 ? AudioRepositoryApocalypse.WALK1SND : AudioRepositoryApocalypse.WALK2SND);
    }

    @Override
    public void playSoundBossDeath() {
        audioPlayer.play(AudioRepositoryApocalypse.GRELM_DEADSND);
    }

    @Override
    public void playSoundShoot() {
        audioPlayer.play(AudioRepositoryApocalypse.SHOOTSND);
    }

    @Override
    public void playSoundShootWall() {
        audioPlayer.play(AudioRepositoryApocalypse.SHOOTWALLSND);
    }

    @Override
    public void playSoundBoom() {
        audioPlayer.play(AudioRepositoryApocalypse.BOOMSND);
    }

    @Override
    public void playSoundSmallMonster() {
        audioPlayer.play(AudioRepositoryApocalypse.SMALLMONSTERSND);
    }

    @Override
    public void playSoundLargeMonster() {
        audioPlayer.play(AudioRepositoryApocalypse.LARGEMONSTERSND);
    }

    @Override
    public void playSoundWarpUpOrDown(boolean up) {
        audioPlayer.play(up ? AudioRepositoryApocalypse.WARPUPSND : AudioRepositoryApocalypse.WARPDOWNSND);
    }

    @Override
    public void playSoundWarp() {
        audioPlayer.play(AudioRepositoryApocalypse.WARPSND);
    }

    @Override
    public void playSoundPortal() {
        audioPlayer.play(AudioRepositoryApocalypse.PORTALSND);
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
        return SavedGameInDosFormatConfigApocalypse.CONFIG;
    }

    @Override
    public ISavedGameConverter getSavedGameConverter() {
        return savedGameConverter;
    }

    @Override
    public boolean isCatacomb3D() {
        return false;
    }

    @Override
    public boolean isCatacombAdventureSeries() {
        return true;
    }
}
