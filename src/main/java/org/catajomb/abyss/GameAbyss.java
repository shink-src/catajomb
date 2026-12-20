package org.catajomb.abyss;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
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
import org.catajomb.engine.HelpPages;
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
import org.catajomb.engine.Shape;
import org.catajomb.engine.ViewPorts;
import org.catajomb.input.KeyCode;

/**
 * {@link IGame} implementation for Catacomb Abyss (v1.12, v1.13 shareware, and v1.24 registered).
 */
public class GameAbyss implements IGame {
    private static final String ABYSS_V112_NAME = "Catacomb Abyss v1.12 Shareware";
    private static final String ABYSS_V113_NAME = "Catacomb Abyss v1.13 Shareware";
    private static final String ABYSS_V124_NAME = "Catacomb Abyss v1.24 Registered";

    private static final List<List<Integer>> WALL_SKELETON_ANIMATIONS = List.of(
            List.of(6, 7, 8, 6),
            List.of(41, 43, 41),
            List.of(42, 44, 42));

    private static final ViewPorts.ViewPortRect3D ORIGINAL_3D_VIEW_AREA =
            new ViewPorts.ViewPortRect3D(0, 120, 320, 120);

    private static final ManaBar.ManaBarConfig MANA_BAR_CONFIG =
            new ManaBar.ManaBarConfig(ORIGINAL_3D_VIEW_AREA.width / 2, 114, EgaColor.EGA_BRIGHT_CYAN, EgaColor.EGA_CYAN);

    private static final CatalogInfo CATALOG_INFO_V112 = new CatalogInfo("Demo", List.of());

    private static final CatalogInfo CATALOG_INFO_V113 = new CatalogInfo("Demo", List.of(
            "OPEN.CAT",
            "TRILOGY.CAT",
            "QUEST.CAT",
            "INVITED.CAT",
            "GROUPIC.CAT",
            "LEGEND.CAT",
            "FOLLOW.CAT",
            "CEMETRY.CAT",
            "ORCMINE.CAT",
            "GRATE.CAT",
            "INFERNO.CAT",
            "COOKIE.CAT",
            "DRAGONS.CAT",
            "FLAME.CAT",
            "CRYSTAL.CAT",
            "ALTAR.CAT",
            "REDHALL.CAT",
            "EGYPT.CAT",
            "APC.CAT",
            "VAULT.CAT",
            "LOUNGE.CAT",
            "HOMEBBS.CAT",
            "VICTORY.CAT"));

    private static final CatalogInfo CATALOG_INFO_V124 = new CatalogInfo("Hints & Solutions", List.of(
            "HINTGO1.HNT",
            "HINTGO2.HNT",
            "CEMETRY.HNT",
            "GARDEN.HNT",
            "MAUSGND.HNT",
            "MAUSOL.HNT",
            "CRYPT.HNT",
            "DEN.HNT",
            "SUBVALT.HNT",
            "AQUDUCT.HNT",
            "ORCMINE.HNT",
            "TROLLS.HNT",
            "INFERNO.HNT",
            "TITANS.HNT",
            "COVEN.HNT",
            "SANCTUM.HNT",
            "HAUNT.HNT",
            "PASSAGE.HNT",
            "VICTORY.HNT",
            "HINTGO3.HNT"));

    private int zombieBaseDelay = 0;
    private GameMaps gameMaps = null;
    private EgaGraph egaGraph = null;
    private AudioRepository audioRepository = null;
    private AudioPlayer audioPlayer = null;
    private IIntroView introView = null;
    private final GameId gameId;
    private final Path gamePath;
    private final IRenderer renderer;
    private HelpPages helpPages = null;
    private int helpPageIndex = 0;
    private final SavedGameConverterAbyss savedGameConverter;
    private final GameMapsAbyssV112 gameMapsAbyssV112 = new GameMapsAbyssV112();
    private final DecorateV112 decorateV112 = new DecorateV112();
    private Shape shapeFinale = null;

    public GameAbyss(GameId gameId, Path gamePath, IRenderer renderer) {
        this.gameId = gameId;
        this.gamePath = gamePath;
        this.renderer = renderer;
        this.savedGameConverter = new SavedGameConverterAbyss(gameId);

        if (this.gameId == GameId.CATACOMB_ABYSS_V112) {
            this.shapeFinale = new Shape(renderer);
            this.shapeFinale.loadFromFile(gamePath.resolve("FINALE.ABS"));
        }
    }

    @Override
    @SuppressWarnings("fallthrough")
    public void spawnActors(Level level, DifficultyLevel difficultyLevel) {
        Actor[] actors = level.getBlockingActors();
        Actor playerState = new Actor(0, 0, 0, DecorateAbyss.DECORATE_PLAYER);
        level.setPlayerActor(playerState);

        int levelHeight = level.getLevelHeight();
        int levelWidth = level.getLevelWidth();
        ThreadLocalRandom rng = ThreadLocalRandom.current();

        for (int y = 0; y < levelHeight; y++) {
            for (int x = 0; x < levelWidth; x++) {
                int tile = level.getFloorTile(x, y);
                switch (tile) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                        playerState.setX(x + 0.5f);
                        playerState.setY(y + 0.5f);
                        playerState.setAngle((tile - 1) * 90.0f);
                        break;
                    case 5:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_BONUS_BOLT));
                        break;
                    case 6:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_BONUS_NUKE));
                        break;
                    case 7:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_BONUS_POTION));
                        break;
                    case 8:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_BONUS_KEY_RED));
                        break;
                    case 9:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_BONUS_KEY_YELLOW));
                        break;
                    case 10:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_BONUS_KEY_GREEN));
                        break;
                    case 11:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_BONUS_KEY_BLUE));
                        break;
                    case 12:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_BONUS_SCROLL1));
                        break;
                    case 13:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_BONUS_SCROLL2));
                        break;
                    case 14:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_BONUS_SCROLL3));
                        break;
                    case 15:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_BONUS_SCROLL4));
                        break;
                    case 16:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_BONUS_SCROLL5));
                        break;
                    case 17:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_BONUS_SCROLL6));
                        break;
                    case 18:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_BONUS_SCROLL7));
                        break;
                    case 19:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_BONUS_SCROLL8));
                        break;
                    case 29:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_BONUS_KEY_RED2));
                        break;
                    case 21: {
                        int actorId = level.isWaterLevel() ? DecorateAbyss.ACTOR_ID_BONUS_WATER_CHEST : DecorateAbyss.ACTOR_ID_BONUS_CHEST;
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(actorId));
                        break;
                    }
                    case 20:
                    case 24:
                    case 30:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_MONSTER_RED_DEMON));
                        break;
                    case 43:
                        if (difficultyLevel.ordinal() < DifficultyLevel.HARD.ordinal()) {
                            break;
                        }
                    case 38:
                        if (difficultyLevel.ordinal() < DifficultyLevel.NORMAL.ordinal()) {
                            break;
                        }
                    case 25:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_MONSTER_BAT));
                        break;
                    case 44:
                        if (difficultyLevel.ordinal() < DifficultyLevel.HARD.ordinal()) {
                            break;
                        }
                    case 39:
                        if (difficultyLevel.ordinal() < DifficultyLevel.NORMAL.ordinal()) {
                            break;
                        }
                    case 26:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_MONSTER_DEMON));
                        break;
                    case 41:
                        if (difficultyLevel.ordinal() < DifficultyLevel.HARD.ordinal()) {
                            break;
                        }
                    case 36:
                        if (difficultyLevel.ordinal() < DifficultyLevel.NORMAL.ordinal()) {
                            break;
                        }
                    case 22:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_MONSTER_TROLL));
                        break;
                    case 42:
                        if (difficultyLevel.ordinal() < DifficultyLevel.HARD.ordinal()) {
                            break;
                        }
                    case 37:
                        if (difficultyLevel.ordinal() < DifficultyLevel.NORMAL.ordinal()) {
                            break;
                        }
                    case 23:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_MONSTER_ORC));
                        break;
                    case 65:
                        if (difficultyLevel.ordinal() < DifficultyLevel.HARD.ordinal()) {
                            break;
                        }
                    case 64:
                        if (difficultyLevel.ordinal() < DifficultyLevel.NORMAL.ordinal()) {
                            break;
                        }
                    case 63: {
                        int wetManDelay = (5 * 60) + rng.nextInt(5 * 60);
                        Actor wetManActor = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_MONSTER_WET_MAN));
                        wetManActor.setTemp2(wetManDelay);
                        actors[(y * levelWidth) + x] = wetManActor;
                        break;
                    }
                    case 68:
                        if (difficultyLevel.ordinal() < DifficultyLevel.HARD.ordinal()) {
                            break;
                        }
                    case 67:
                        if (difficultyLevel.ordinal() < DifficultyLevel.NORMAL.ordinal()) {
                            break;
                        }
                    case 66:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_MONSTER_EYE));
                        break;
                    case 45:
                        if (difficultyLevel.ordinal() < DifficultyLevel.HARD.ordinal()) {
                            break;
                        }
                    case 40:
                        if (difficultyLevel.ordinal() < DifficultyLevel.NORMAL.ordinal()) {
                            break;
                        }
                    case 27:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_MONSTER_MAGE));
                        break;
                    case 28: {
                        Actor nemesisActor = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_MONSTER_NEMESIS));
                        nemesisActor.setTemp1(DecorateAbyss.ACTOR_ID_BONUS_KEY_RED);
                        actors[(y * levelWidth) + x] = nemesisActor;
                        break;
                    }
                    case 31:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_WARP_PORTAL1));
                        break;
                    case 32:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_WARP_PORTAL2));
                        break;
                    case 33:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_WARP_PORTAL3));
                        break;
                    case 34:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_WARP_PORTAL4));
                        break;
                    case 35:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_WARP_PORTAL5));
                        break;
                    case 54:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_WARP_PIT));
                        break;
                    case 46:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_TOMB1));
                        break;
                    case 47:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_TOMB2));
                        break;
                    case 48:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_TOMB3));
                        break;
                    case 51:
                        if (difficultyLevel.ordinal() < DifficultyLevel.HARD.ordinal()) {
                            break;
                        }
                    case 50:
                        if (difficultyLevel.ordinal() < DifficultyLevel.NORMAL.ordinal()) {
                            break;
                        }
                    case 49: {
                        int spookDelay;
                        int nextTile = level.getFloorTile(x, y + 1);
                        if (nextTile != 0) {
                            spookDelay = (nextTile >>> 8) * 30;
                        } else {
                            spookDelay = (2 * 60) + rng.nextInt(5 * 60);
                        }
                        Actor spookActor = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_MONSTER_SPOOK));
                        spookActor.setTemp2(spookDelay);
                        actors[(y * levelWidth) + x] = spookActor;
                        break;
                    }
                    case 53:
                        if (difficultyLevel.ordinal() < DifficultyLevel.NORMAL.ordinal()) {
                            break;
                        }
                    case 52: {
                        int zombieDelay;
                        int nextTile = level.getFloorTile(x, y + 1);
                        if (nextTile != 0) {
                            zombieDelay = (nextTile >>> 8) * 30;
                        } else {
                            int currentZombieDelay = (2 * 60) + rng.nextInt(4 * 60);
                            zombieDelay = zombieBaseDelay + currentZombieDelay;
                            zombieBaseDelay += currentZombieDelay;
                            if (zombieBaseDelay > 8 * 60) {
                                zombieBaseDelay = 0;
                            }
                        }
                        Actor zombieActor = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_MONSTER_ZOMBIE));
                        zombieActor.setTemp2(zombieDelay);
                        actors[(y * levelWidth) + x] = zombieActor;
                        break;
                    }
                    case 56:
                        if (difficultyLevel.ordinal() < DifficultyLevel.NORMAL.ordinal()) {
                            break;
                        }
                    case 55:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_MONSTER_SKELETON));
                        break;
                    case 57:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_BONUS_FREEZE_TIME));
                        break;
                    case 58:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_BONUS_GEM_RED));
                        break;
                    case 59:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_BONUS_GEM_GREEN));
                        break;
                    case 60:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_BONUS_GEM_BLUE));
                        break;
                    case 61:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_BONUS_GEM_YELLOW));
                        break;
                    case 62:
                        actors[(y * levelWidth) + x] = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_BONUS_GEM_PURPLE));
                        break;
                    case 71:
                        if (difficultyLevel.ordinal() < DifficultyLevel.HARD.ordinal()) {
                            break;
                        }
                    case 70:
                        if (difficultyLevel.ordinal() < DifficultyLevel.NORMAL.ordinal()) {
                            break;
                        }
                    case 69: {
                        int[] xofs = { 0, 0, -1, 1 };
                        int[] yofs = { -1, 1, 0, 0 };
                        int floorTile = 0;
                        int loop = 0;
                        boolean tileFound = false;
                        while (loop < 4 && !tileFound) {
                            int wallTile = level.getWallTile(x + xofs[loop], y + yofs[loop]);
                            if (wallTile == 6 || wallTile == 7 || wallTile == 8
                                    || wallTile == 41 || wallTile == 42 || wallTile == 43 || wallTile == 44) {
                                floorTile = level.getFloorTile(x + xofs[loop], y + yofs[loop]);
                                tileFound = true;
                            }
                            loop++;
                        }
                        if (tileFound) {
                            int zombieDelay;
                            if (floorTile > 0) {
                                zombieDelay = (floorTile >>> 8) * 30;
                            } else {
                                int currentZombieDelay = (2 * 60) + rng.nextInt(4 * 60);
                                zombieDelay = zombieBaseDelay + currentZombieDelay;
                                zombieBaseDelay += currentZombieDelay;
                                if (zombieBaseDelay > 8 * 60) {
                                    zombieBaseDelay = 0;
                                }
                            }
                            Actor wallSkeletonActor = new Actor(x + 0.5f, y + 0.5f, 0, getDecorateActor(DecorateAbyss.ACTOR_ID_MONSTER_WALL_SKELETON));
                            wallSkeletonActor.setTemp2(zombieDelay);
                            actors[(y * levelWidth) + x] = wallSkeletonActor;
                        }
                        break;
                    }
                    default:
                        break;
                }
            }
        }
    }

    @Override
    public Decorate.DecorateActor getExplosionActor() {
        return getDecorateActor(DecorateAbyss.ACTOR_ID_BONUS_EXPLOSION);
    }

    @Override
    public Decorate.DecorateActor getExplodingWallActor() {
        return getDecorateActor(DecorateAbyss.ACTOR_ID_EXPLODING_WALL);
    }

    @Override
    public Decorate.DecorateActor getPlayerActor() {
        return getDecorateActor(DecorateAbyss.ACTOR_ID_PLAYER);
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
        int statusPic = getPictureIndexForCurrentGame(EgaGraphAbyss.STATUSPIC);
        renderer.render2DPicture(getEgaGraph().getPicture(statusPic), 0, 120);

        Font font = getEgaGraph().getFont(3);
        RenderableText renderableText = new RenderableText(font);
        RenderableTiles tiles = new RenderableTiles(getEgaGraph().getTilesSize8());
        drawHealth(tiles, health);
        drawScrolls(renderableText, playerInventory);
        drawKeys(tiles, playerInventory);
        drawBonus(tiles, playerInventory);
        drawGems(playerInventory);

        renderableText.centered(locationMessage, EgaColor.EGA_BRIGHT_YELLOW, 160, 121);
        renderer.renderText(renderableText);
        renderer.renderTiles(tiles);
    }

    private void drawHealth(RenderableTiles renderableTiles, int health) {
        int percentage = health & 0xFFFF;
        renderableTiles.drawNumberRightAligned(96, 177, health);

        int picnum;
        if (percentage > 75) {
            picnum = EgaGraphAbyss.FACE1PIC;
        } else if (percentage > 50) {
            picnum = EgaGraphAbyss.FACE2PIC;
        } else if (percentage > 25) {
            picnum = EgaGraphAbyss.FACE3PIC;
        } else if (percentage != 0) {
            picnum = EgaGraphAbyss.FACE4PIC;
        } else {
            picnum = EgaGraphAbyss.FACE5PIC;
        }

        picnum = getPictureIndexForCurrentGame(picnum);
        renderer.render2DPicture(getEgaGraph().getPicture(picnum), 64, 134);
    }

    private void drawScrolls(RenderableText renderableText, PlayerInventory playerInventory) {
        for (int loop = 0; loop < 8; loop++) {
            if (playerInventory.getScroll(loop)) {
                int y = 150 + ((loop > 3) ? 10 : 0);
                int x = 209 + (loop % 4) * 8;
                renderableText.number(loop + 1, 1, EgaColor.EGA_BLACK, x, y);
            }
        }
    }

    private void drawKeys(RenderableTiles renderableTiles, PlayerInventory playerInventory) {
        renderableTiles.drawNumberRightAligned(176, 150, playerInventory.getKeys(KeyId.RED_KEY.ordinal()));
        renderableTiles.drawNumberRightAligned(200, 177, playerInventory.getKeys(KeyId.YELLOW_KEY.ordinal()));
        renderableTiles.drawNumberRightAligned(200, 150, playerInventory.getKeys(KeyId.GREEN_KEY.ordinal()));
        renderableTiles.drawNumberRightAligned(176, 177, playerInventory.getKeys(KeyId.BLUE_KEY.ordinal()));
    }

    private void drawBonus(RenderableTiles renderableTiles, PlayerInventory playerInventory) {
        renderableTiles.drawNumberRightAligned(152, 138, playerInventory.getBolts());
        renderableTiles.drawNumberRightAligned(152, 156, playerInventory.getNukes());
        renderableTiles.drawNumberRightAligned(152, 174, playerInventory.getPotions());
    }

    private void drawGems(PlayerInventory playerInventory) {
        for (int i = 0; i < 5; i++) {
            if (playerInventory.getGem(i)) {
                int picNum = getPictureIndexForCurrentGame(EgaGraphAbyss.RADAR_RGEMPIC + i);
                renderer.render2DPicture(getEgaGraph().getPicture(picNum), 256 + (i * 8), 173);
            }
        }
    }

    @Override
    public void drawScroll(int scrollIndex) {
        int scrollTopPicture = getPictureIndexForCurrentGame(EgaGraphAbyss.SCROLLTOPPIC);
        int scrollMiddlePicture = getPictureIndexForCurrentGame(EgaGraphAbyss.SCROLL1PIC + scrollIndex);
        int scrollBottomPicture = getPictureIndexForCurrentGame(EgaGraphAbyss.SCROLLBOTTOMPIC);
        renderer.render2DBar(0, 0, 320, 120, EgaColor.EGA_BLACK);
        renderer.render2DPicture(getEgaGraph().getPicture(scrollTopPicture), 80, 0);
        renderer.render2DPicture(getEgaGraph().getPicture(scrollMiddlePicture), 80, 32);
        renderer.render2DPicture(getEgaGraph().getPicture(scrollBottomPicture), 80, 88);
    }

    @Override
    public void drawFinal() {
        if (gameId == GameId.CATACOMB_ABYSS_V112) {
            renderer.render2DPicture(shapeFinale.getPicture(), 0, 0);
        } else {
            renderer.render2DPicture(getEgaGraph().getPicture(EgaGraphAbyss.FINALEPIC), 0, 0);
        }
    }

    @Override
    public GameMaps getGameMaps() {
        if (gameMaps == null) {
            if (gameId == GameId.CATACOMB_ABYSS_V112) {
                gameMaps = new GameMaps(gameMapsAbyssV112.get(), gamePath);
            } else {
                gameMaps = new GameMaps(GameMapsAbyss.GAME_MAPS_ABYSS, gamePath);
            }
        }
        return gameMaps;
    }

    @Override
    public EgaGraph getEgaGraph() {
        if (egaGraph == null) {
            EgaGraph.EgaGraphStaticData staticData =
                    (gameId == GameId.CATACOMB_ABYSS_V112) ? EgaGraphAbyss.EGA_GRAPH_ABYSS_V112
                    : (gameId == GameId.CATACOMB_ABYSS_V113) ? EgaGraphAbyss.EGA_GRAPH_ABYSS_V113
                    : EgaGraphAbyss.EGA_GRAPH_ABYSS_V124;
            egaGraph = new EgaGraph(staticData, gamePath, renderer);
        }
        return egaGraph;
    }

    @Override
    public AudioRepository getAudioRepository() {
        if (audioRepository == null) {
            audioRepository = new AudioRepository(AudioRepositoryAbyss.AUDIO_REPOSITORY_ABYSS, gamePath);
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
            introView = new IntroViewAbyss(gameId, renderer, getEgaGraph(), gamePath);
        }
        return introView;
    }

    @Override
    public IMenu createMenu(
            ConfigurationSettings configurationSettings,
            PlayerInput playerInput,
            List<String> savedGames,
            SavedGamesInDosFormat savedGamesInDosFormat) {
        return new ExtraMenu(
                configurationSettings,
                getAudioPlayer(),
                playerInput,
                getEgaGraph(),
                getMenuCursorPic(),
                savedGames,
                renderer,
                getCatalogInfo(),
                gamePath,
                savedGamesInDosFormat);
    }

    @Override
    public void drawHelpPage() {
        HelpPages pages = getHelpPages();
        List<HelpPages.HelpLine> helpPage = pages.getPage(helpPageIndex);
        Font font = getEgaGraph().getFont(3);
        RenderableText renderableText = new RenderableText(font);
        int yOffset = 8;
        for (HelpPages.HelpLine helpLine : helpPage) {
            if (helpLine.centered()) {
                renderableText.centered(helpLine.line(), EgaColor.EGA_DARK_GRAY, 320, yOffset);
                yOffset += 9;
            } else {
                int numberOfLines = renderableText.leftAlignedMultiLine(helpLine.line(), EgaColor.EGA_DARK_GRAY, 16, yOffset);
                yOffset += numberOfLines * 9;
            }
        }
        renderer.renderText(renderableText);
    }

    @Override
    public boolean processInputOnHelpPage(PlayerInput playerInput) {
        if (playerInput.isKeyJustPressed(KeyCode.ESCAPE)) {
            helpPageIndex = 0;
            return true;
        } else if (playerInput.isKeyJustPressed(KeyCode.LEFT) || playerInput.isKeyJustPressed(KeyCode.UP)) {
            if (helpPageIndex > 0) {
                helpPageIndex--;
            }
        } else if (playerInput.isKeyJustPressed(KeyCode.RIGHT) || playerInput.isKeyJustPressed(KeyCode.DOWN)) {
            if (helpPageIndex < getHelpPages().getNumberOfPages() - 1) {
                helpPageIndex++;
            }
        }
        return false;
    }

    private HelpPages getHelpPages() {
        if (helpPages == null) {
            Path fullPath = gamePath.resolve("HELP.TXT");
            if (Files.exists(fullPath)) {
                try {
                    String content = Files.readString(fullPath, StandardCharsets.ISO_8859_1);
                    helpPages = new HelpPages(content);
                } catch (IOException e) {
                    helpPages = new HelpPages();
                }
            } else {
                helpPages = new HelpPages();
            }
        }
        return helpPages;
    }

    @Override
    public Map<Integer, Decorate.DecorateActor> getDecorateActors() {
        if (gameId == GameId.CATACOMB_ABYSS_V112) {
            return decorateV112.get();
        }
        return DecorateAbyss.DECORATE_ABYSS_ALL;
    }

    @Override
    public String getName() {
        return (gameId == GameId.CATACOMB_ABYSS_V112) ? ABYSS_V112_NAME
                : (gameId == GameId.CATACOMB_ABYSS_V113) ? ABYSS_V113_NAME
                : ABYSS_V124_NAME;
    }

    @Override
    public GameId getId() {
        return gameId;
    }

    @Override
    public int getMenuCursorPic() {
        return getPictureIndexForCurrentGame(EgaGraphAbyss.SKULL_SHOTPIC);
    }

    @Override
    public int getNorthIconSprite() {
        return getPictureIndexForCurrentGame(EgaGraphAbyss.NORTHICONSPR);
    }

    @Override
    public String getSavedGamesPath() {
        return "Abyss";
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
        // Not applicable
    }

    @Override
    public void playSoundHitGate() {
        audioPlayer.play(AudioRepositoryAbyss.HIT_GATESND);
    }

    @Override
    public void playSoundPlayerHurt(int playerHealth) {
        if (playerHealth > 33) {
            audioPlayer.play(AudioRepositoryAbyss.TAKEDAMAGESND);
        } else if (playerHealth > 0) {
            audioPlayer.play(AudioRepositoryAbyss.TAKEDMGHURTSND);
        } else {
            audioPlayer.play(AudioRepositoryAbyss.GAMEOVERSND);
        }
    }

    @Override
    public void playSoundGetPotion() {
        audioPlayer.play(AudioRepositoryAbyss.GETPOTIONSND);
    }

    @Override
    public void playSoundUsePotion() {
        audioPlayer.play(AudioRepositoryAbyss.USEPOTIONSND);
    }

    @Override
    public void playSoundNoItem() {
        audioPlayer.play(AudioRepositoryAbyss.NOITEMSND);
    }

    @Override
    public void playSoundGetBolt() {
        audioPlayer.play(AudioRepositoryAbyss.GETBOLTSND);
    }

    @Override
    public void playSoundGetNuke() {
        audioPlayer.play(AudioRepositoryAbyss.GETNUKESND);
    }

    @Override
    public void playSoundGetScroll() {
        audioPlayer.play(AudioRepositoryAbyss.GETSCROLLSND);
    }

    @Override
    public void playSoundGetGem() {
        audioPlayer.play(AudioRepositoryAbyss.GETGEMSND);
    }

    @Override
    public void playSoundGetKey() {
        audioPlayer.play(AudioRepositoryAbyss.GETKEYSND);
    }

    @Override
    public void playSoundGetPoints() {
        audioPlayer.play(AudioRepositoryAbyss.GETPOINTSSND);
    }

    @Override
    public void playSoundUseKey() {
        audioPlayer.play(AudioRepositoryAbyss.USEKEYSND);
    }

    @Override
    public void playSoundUseBolt() {
        audioPlayer.play(AudioRepositoryAbyss.USEBOLTSND);
    }

    @Override
    public void playSoundUseNuke() {
        audioPlayer.play(AudioRepositoryAbyss.USENUKESND);
    }

    @Override
    public void playSoundFreezeTime() {
        audioPlayer.play(AudioRepositoryAbyss.FREEZETIMESND);
    }

    @Override
    public void playSoundFreezeTimeTick(int freezeTicks) {
        if (freezeTicks == 0) {
            audioPlayer.play(AudioRepositoryAbyss.TIMERETURNSND);
        } else if (freezeTicks < 20 && freezeTicks % 2 == 0) {
            audioPlayer.play(AudioRepositoryAbyss.TICKSND);
        }
    }

    @Override
    public void playSoundWalk(boolean walk1) {
        audioPlayer.play(walk1 ? AudioRepositoryAbyss.WALK1SND : AudioRepositoryAbyss.WALK2SND);
    }

    @Override
    public void playSoundBossDeath() {
        audioPlayer.play(AudioRepositoryAbyss.GRELM_DEADSND);
    }

    @Override
    public void playSoundShoot() {
        audioPlayer.play(AudioRepositoryAbyss.SHOOTSND);
    }

    @Override
    public void playSoundShootWall() {
        audioPlayer.play(AudioRepositoryAbyss.SHOOTWALLSND);
    }

    @Override
    public void playSoundBoom() {
        audioPlayer.play(AudioRepositoryAbyss.BOOMSND);
    }

    @Override
    public void playSoundSmallMonster() {
        // Not applicable
    }

    @Override
    public void playSoundLargeMonster() {
        // Not applicable
    }

    @Override
    public void playSoundWarpUpOrDown(boolean up) {
        audioPlayer.play(up ? AudioRepositoryAbyss.WARPUPSND : AudioRepositoryAbyss.WARPDOWNSND);
    }

    @Override
    public void playSoundWarp() {
        audioPlayer.play(AudioRepositoryAbyss.WARPSND);
    }

    @Override
    public void playSoundPortal() {
        // Not applicable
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
        return (gameId == GameId.CATACOMB_ABYSS_V112) ? CATALOG_INFO_V112
                : (gameId == GameId.CATACOMB_ABYSS_V113) ? CATALOG_INFO_V113
                : CATALOG_INFO_V124;
    }

    @Override
    public SavedGameInDosFormatConfig getSavedGameInDosFormatConfig() {
        return (gameId == GameId.CATACOMB_ABYSS_V112) ? SavedGameInDosFormatConfigAbyss.CONFIG_ABYSS_V112
                : (gameId == GameId.CATACOMB_ABYSS_V113) ? SavedGameInDosFormatConfigAbyss.CONFIG_ABYSS_V113
                : SavedGameInDosFormatConfigAbyss.CONFIG_ABYSS;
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

    private Decorate.DecorateActor getDecorateActor(int actorId) {
        return getDecorateActors().getOrDefault(actorId, DecorateAbyss.DECORATE_POTION);
    }

    private int getPictureIndexForCurrentGame(int pictureIndexForV124) {
        return (gameId == GameId.CATACOMB_ABYSS_V112) ? ((pictureIndexForV124 - 1) & 0xFFFF) : pictureIndexForV124;
    }
}
