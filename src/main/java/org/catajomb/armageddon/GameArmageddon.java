package org.catajomb.armageddon;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import org.catajomb.engine.Actor;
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
 * Game definition for The Catacomb Armageddon v1.02.
 */
public class GameArmageddon implements IGame {
    private static final String ARMAGEDDON_NAME = "Catacomb Armageddon v1.02";

    private static final List<List<Integer>> WALL_SKELETON_ANIMATIONS = List.of(
            List.of(66, 68, 21),
            List.of(67, 69, 21));

    private static final ViewPorts.ViewPortRect3D ORIGINAL_3D_VIEW_AREA =
            new ViewPorts.ViewPortRect3D(0, 120, 320, 120);

    private static final ManaBar.ManaBarConfig MANA_BAR_CONFIG =
            new ManaBar.ManaBarConfig(ORIGINAL_3D_VIEW_AREA.width / 2, 114, EgaColor.EGA_BRIGHT_RED, EgaColor.EGA_RED);

    private static final CatalogInfo CATALOG_INFO = new CatalogInfo(
            "Hints & Solutions",
            List.of(
                    "HINT01.HNT", "HINT02.HNT", "HINT03.HNT", "HINT04.HNT", "HINT05.HNT",
                    "HINT06.HNT", "HINT07.HNT", "HINT08.HNT", "HINT09.HNT", "HINT10.HNT",
                    "HINT11.HNT", "HINT12.HNT", "HINT13.HNT", "HINT14.HNT", "HINT15.HNT",
                    "HINT16.HNT", "HINT17.HNT", "HINT18.HNT", "HINT19.HNT", "HINT20.HNT"));

    private final GameId gameId = GameId.CATACOMB_ARMAGEDDON_V102;
    private final Path gamePath;
    private final IRenderer renderer;
    private final SavedGameConverterArmageddon savedGameConverter = new SavedGameConverterArmageddon();
    private GameMaps gameMaps;
    private EgaGraph egaGraph;
    private AudioRepository audioRepository;
    private AudioPlayer audioPlayer;
    private IIntroView introView;
    private int zombieBaseDelay = 0;

    public GameArmageddon(Path gamePath, IRenderer renderer) {
        this.gamePath = gamePath;
        this.renderer = renderer;
    }

    @Override
    public void spawnActors(Level level, DifficultyLevel difficultyLevel) {
        Actor[] actors = level.getBlockingActors();
        Actor playerState = new Actor(0.0f, 0.0f, 0L, DecorateArmageddon.DECORATE_PLAYER);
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
                    case 5 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_BOLT);
                    case 6 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_NUKE);
                    case 7 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_POTION);
                    case 8 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_KEY_RED);
                    case 9 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_KEY_YELLOW);
                    case 10 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_KEY_GREEN);
                    case 11 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_KEY_BLUE);
                    case 20 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_RED_DEMON);
                    case 21 -> {
                        int below = level.getFloorTile(x, y + 1);
                        int viperDelay;
                        if (below != 0) {
                            viperDelay = (below >>> 8) * 30;
                        } else {
                            int cur = (2 * 60) + rng.nextInt(4 * 60);
                            viperDelay = zombieBaseDelay + cur;
                            zombieBaseDelay += cur;
                            if (zombieBaseDelay > 8 * 60) {
                                zombieBaseDelay = 0;
                            }
                        }
                        Actor viper = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_VIPER);
                        viper.setTemp2(viperDelay);
                        actors[idx] = viper;
                    }
                    case 22 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_WRETCHED_POX);
                    case 23 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_SUCCUBUS);
                    case 24 -> {
                        int dragonDelay = (5 * 60) + rng.nextInt(5 * 60);
                        Actor dragon = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_DRAGON);
                        dragon.setTemp2(dragonDelay);
                        actors[idx] = dragon;
                    }
                    case 25 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_BAT);
                    case 26 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_EYE);
                    case 27 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_MAGE);
                    case 28 -> {
                        boolean dropKey = (level.getFloorTile(x + 1, y) >>> 8) == 1;
                        int nemesisHealth = level.getFloorTile(x, y + 1) >>> 8;
                        Actor nemesis = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_NEMESIS);
                        nemesis.setTemp1(dropKey ? DecorateArmageddon.ACTOR_ID_BONUS_KEY_RED : DecorateArmageddon.ACTOR_ID_NONE);
                        if (nemesisHealth > 0) {
                            nemesis.setTemp2(nemesisHealth * 3);
                            nemesis.setHealth(nemesisHealth * 10);
                        }
                        actors[idx] = nemesis;
                    }
                    case 30 -> {
                        int below = level.getFloorTile(x, y + 1);
                        int antDelay = (below != 0) ? ((below >>> 8) * 30) : ((2 * 60) + rng.nextInt(5 * 60));
                        Actor ant = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_ANT);
                        ant.setTemp2(antDelay);
                        actors[idx] = ant;
                    }
                    case 31 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_WARP_PORTAL1);
                    case 32 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_WARP_PORTAL2);
                    case 33 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_WARP_PORTAL3);
                    case 34 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_WARP_PORTAL4);
                    case 35 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_WARP_PORTAL5);
                    case 36 -> {
                        int zombieDelay = nextZombieDelay(level.getFloorTile(x, y + 1), rng);
                        Actor zombie = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_ZOMBIE);
                        zombie.setTemp2(zombieDelay);
                        actors[idx] = zombie;
                    }
                    case 37 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_SKELETON);
                    case 38 -> {
                        int[] xofs = { 0, 0, -1, 1 };
                        int[] yofs = { -1, 1, 0, 0 };
                        int floorTile = 0;
                        boolean tileFound = false;
                        for (int loop = 0; loop < 4 && !tileFound; loop++) {
                            int wallTile = level.getWallTile(x + xofs[loop], y + yofs[loop]);
                            if (wallTile == 66 || wallTile == 67 || wallTile == 68 || wallTile == 69) {
                                floorTile = level.getFloorTile(x + xofs[loop], y + yofs[loop]);
                                tileFound = true;
                            }
                        }
                        if (tileFound) {
                            int delay = nextZombieDelay(floorTile, rng);
                            Actor wallSkeleton = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_WALL_SKELETON);
                            wallSkeleton.setTemp2(delay);
                            actors[idx] = wallSkeleton;
                        }
                    }
                    case 39 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_FREEZE_TIME);
                    case 40 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_GEM_RED);
                    case 41 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_GEM_GREEN);
                    case 42 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_GEM_BLUE);
                    case 43 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_GEM_YELLOW);
                    case 44 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_GEM_PURPLE);
                    case 45 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_TOMB1);
                    case 46 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_TOMB2);
                    case 47 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_TOMB3);
                    case 49 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L,
                            level.isWaterLevel() ? DecorateArmageddon.DECORATE_WATER_CHEST : DecorateArmageddon.DECORATE_CHEST);
                    case 50 -> {
                        int treeDelay = nextZombieDelay(level.getFloorTile(x, y + 1), rng);
                        Actor tree = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_TREE);
                        tree.setTemp2(treeDelay);
                        actors[idx] = tree;
                    }
                    case 51 -> {
                        int bunnyDelay = rng.nextInt(600);
                        Actor bunny = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_BUNNY);
                        bunny.setTemp2(bunnyDelay);
                        actors[idx] = bunny;
                    }
                    case 52 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_ARCH1);
                    case 53 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_WARP_ANT_HILL);
                    case 54 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_COLUMN);
                    case 55 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_SULPHUR_GAS);
                    case 56 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_FIRE_POT);
                    case 57 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_ARCH13);
                    case 58 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_FOUNTAIN);
                    case 59 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_FORCE_FIELD);
                    case 60 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_ARCH2);
                    case 61 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_ARCH3);
                    case 62 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_ARCH4);
                    case 63 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_ARCH5);
                    case 64 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_ARCH6);
                    case 65 -> {
                        int below = level.getFloorTile(x, y + 1);
                        int skelDelay = (below != 0) ? ((below >>> 8) * 30) : ((3 * 60) + rng.nextInt(4 * 60));
                        Actor skel = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_SKELETON_HANGING);
                        skel.setTemp2(skelDelay);
                        actors[idx] = skel;
                    }
                    case 66 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_ARCH12);
                    case 67 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_ARCH7);
                    case 68 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_ARCH8);
                    case 69 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_ARCH9);
                    case 70 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_ARCH10);
                    case 71 -> actors[idx] = new Actor(x + 0.5f, y + 0.5f, 0L, DecorateArmageddon.DECORATE_ARCH11);
                    case 64000 -> level.setFloorTile(x + 1, y, 0);
                    default -> {
                    }
                }
            }
        }
    }

    private int nextZombieDelay(int belowTile, ThreadLocalRandom rng) {
        if (belowTile != 0) {
            return (belowTile >>> 8) * 30;
        }
        int cur = (2 * 60) + rng.nextInt(4 * 60);
        int delay = zombieBaseDelay + cur;
        zombieBaseDelay += cur;
        if (zombieBaseDelay > 8 * 60) {
            zombieBaseDelay = 0;
        }
        return delay;
    }

    @Override
    public Decorate.DecorateActor getExplosionActor() {
        return DecorateArmageddon.DECORATE_EXPLOSION;
    }

    @Override
    public Decorate.DecorateActor getExplodingWallActor() {
        return DecorateArmageddon.DECORATE_EXPLODING_WALL;
    }

    @Override
    public Decorate.DecorateActor getPlayerActor() {
        return DecorateArmageddon.DECORATE_PLAYER;
    }

    @Override
    public GameMaps getGameMaps() {
        if (gameMaps == null) {
            gameMaps = new GameMaps(GameMapsArmageddon.GAME_MAPS_ARMAGEDDON, gamePath);
        }
        return gameMaps;
    }

    @Override
    public EgaGraph getEgaGraph() {
        if (egaGraph == null) {
            egaGraph = new EgaGraph(EgaGraphArmageddon.EGA_GRAPH_ARMAGEDDON, gamePath, renderer);
        }
        return egaGraph;
    }

    @Override
    public AudioRepository getAudioRepository() {
        if (audioRepository == null) {
            audioRepository = new AudioRepository(AudioRepositoryArmageddon.AUDIO_REPOSITORY_ARMAGEDDON, gamePath);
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
            introView = new IntroViewArmageddon(renderer, getEgaGraph(), gamePath);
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
        return DecorateArmageddon.DECORATE_ACTORS;
    }

    @Override
    public String getName() {
        return ARMAGEDDON_NAME;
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
        renderer.render2DPicture(getEgaGraph().getPicture(EgaGraphArmageddon.STATUSPIC), 0, 120);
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
        int picnum = (health > 75) ? EgaGraphArmageddon.FACE1PIC
                : (health > 50) ? EgaGraphArmageddon.FACE2PIC
                : (health > 25) ? EgaGraphArmageddon.FACE3PIC
                : (health > 0) ? EgaGraphArmageddon.FACE4PIC
                : EgaGraphArmageddon.FACE5PIC;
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
                        getEgaGraph().getPicture(EgaGraphArmageddon.RADAR_RGEMPIC + i), 256 + (i * 8), 173);
            }
        }
    }

    @Override
    public void drawScroll(int scrollIndex) {
    }

    @Override
    public void drawFinal() {
        renderer.render2DPicture(getEgaGraph().getPicture(EgaGraphArmageddon.FINALEPIC), 0, 0);
    }

    @Override
    public int getMenuCursorPic() {
        return EgaGraphArmageddon.SKULL_SHOTPIC;
    }

    @Override
    public int getNorthIconSprite() {
        return EgaGraphArmageddon.NORTHICONSPR;
    }

    @Override
    public String getSavedGamesPath() {
        return "Armageddon";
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
        audioPlayer.play(AudioRepositoryArmageddon.BODY_EXPLODESND);
    }

    @Override
    public void playSoundHitGate() {
        audioPlayer.play(AudioRepositoryArmageddon.HIT_GATESND);
    }

    @Override
    public void playSoundPlayerHurt(int playerHealth) {
        if (playerHealth > 33) {
            audioPlayer.play(AudioRepositoryArmageddon.TAKEDAMAGESND);
        } else if (playerHealth > 0) {
            audioPlayer.play(AudioRepositoryArmageddon.TAKEDMGHURTSND);
        } else {
            audioPlayer.play(AudioRepositoryArmageddon.GAMEOVERSND);
        }
    }

    @Override
    public void playSoundGetPotion() {
        audioPlayer.play(AudioRepositoryArmageddon.GETPOTIONSND);
    }

    @Override
    public void playSoundUsePotion() {
        audioPlayer.play(AudioRepositoryArmageddon.USEPOTIONSND);
    }

    @Override
    public void playSoundNoItem() {
        audioPlayer.play(AudioRepositoryArmageddon.NOITEMSND);
    }

    @Override
    public void playSoundGetBolt() {
        audioPlayer.play(AudioRepositoryArmageddon.GETBOLTSND);
    }

    @Override
    public void playSoundGetNuke() {
        audioPlayer.play(AudioRepositoryArmageddon.GETNUKESND);
    }

    @Override
    public void playSoundGetScroll() {
        audioPlayer.play(AudioRepositoryArmageddon.GETSCROLLSND);
    }

    @Override
    public void playSoundGetGem() {
        audioPlayer.play(AudioRepositoryArmageddon.GETGEMSND);
    }

    @Override
    public void playSoundGetKey() {
        audioPlayer.play(AudioRepositoryArmageddon.GETKEYSND);
    }

    @Override
    public void playSoundGetPoints() {
        audioPlayer.play(AudioRepositoryArmageddon.GETPOINTSSND);
    }

    @Override
    public void playSoundUseKey() {
        audioPlayer.play(AudioRepositoryArmageddon.USEKEYSND);
    }

    @Override
    public void playSoundUseBolt() {
        audioPlayer.play(AudioRepositoryArmageddon.USEBOLTSND);
    }

    @Override
    public void playSoundUseNuke() {
        audioPlayer.play(AudioRepositoryArmageddon.USENUKESND);
    }

    @Override
    public void playSoundFreezeTime() {
        audioPlayer.play(AudioRepositoryArmageddon.FREEZETIMESND);
    }

    @Override
    public void playSoundFreezeTimeTick(int freezeTicks) {
        if (freezeTicks == 0) {
            audioPlayer.play(AudioRepositoryArmageddon.TIMERETURNSND);
        } else if (freezeTicks < 20 && freezeTicks % 2 == 0) {
            audioPlayer.play(AudioRepositoryArmageddon.TICKSND);
        }
    }

    @Override
    public void playSoundWalk(boolean walk1) {
        audioPlayer.play(walk1 ? AudioRepositoryArmageddon.WALK1SND : AudioRepositoryArmageddon.WALK2SND);
    }

    @Override
    public void playSoundBossDeath() {
        audioPlayer.play(AudioRepositoryArmageddon.GRELM_DEADSND);
    }

    @Override
    public void playSoundShoot() {
        audioPlayer.play(AudioRepositoryArmageddon.SHOOTSND);
    }

    @Override
    public void playSoundShootWall() {
        audioPlayer.play(AudioRepositoryArmageddon.SHOOTWALLSND);
    }

    @Override
    public void playSoundBoom() {
        audioPlayer.play(AudioRepositoryArmageddon.BOOMSND);
    }

    @Override
    public void playSoundSmallMonster() {
    }

    @Override
    public void playSoundLargeMonster() {
    }

    @Override
    public void playSoundWarpUpOrDown(boolean up) {
        audioPlayer.play(up ? AudioRepositoryArmageddon.WARPUPSND : AudioRepositoryArmageddon.WARPDOWNSND);
    }

    @Override
    public void playSoundWarp() {
        audioPlayer.play(AudioRepositoryArmageddon.WARPSND);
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
        return SavedGameInDosFormatConfigArmageddon.CONFIG;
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
