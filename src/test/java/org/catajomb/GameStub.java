package org.catajomb;

import java.util.List;
import java.util.Map;
import org.catajomb.engine.AudioPlayer;
import org.catajomb.engine.AudioRepository;
import org.catajomb.engine.ConfigurationSettings;
import org.catajomb.engine.Decorate;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.EgaGraph;
import org.catajomb.engine.GameId;
import org.catajomb.engine.GameMaps;
import org.catajomb.engine.IGame;
import org.catajomb.engine.IIntroView;
import org.catajomb.engine.IMenu;
import org.catajomb.engine.ISavedGameConverter;
import org.catajomb.engine.Level;
import org.catajomb.engine.ManaBar;
import org.catajomb.engine.PlayerInput;
import org.catajomb.engine.PlayerInventory;
import org.catajomb.engine.SavedGameInDosFormatConfig;
import org.catajomb.engine.SavedGamesInDosFormat;
import org.catajomb.engine.ViewPorts;
import org.catajomb.input.KeyCode;

/**
 * Headless test stub implementing {@link IGame}.
 */
public class GameStub implements IGame {
    private static final Decorate.DecorateActor EMPTY_ACTOR = new Decorate.DecorateActor(
            0, 0, 0, 0, 0, 0.0f,
            Decorate.ActorRadarVisibility.NEVER,
            EgaColor.EGA_BLACK,
            Map.of(),
            Decorate.DecorateStateId.STATE_ID_HIDDEN,
            0, 0, 0, 0L, 0);

    private static final ViewPorts.ViewPortRect3D EMPTY_RECT = new ViewPorts.ViewPortRect3D(0, 0, 0, 0);
    private static final ManaBar.ManaBarConfig EMPTY_MANA =
            new ManaBar.ManaBarConfig(0, 0, EgaColor.EGA_BLACK, EgaColor.EGA_BLACK);
    private static final CatalogInfo CATALOG_INFO = new CatalogInfo("Catalog", List.of());
    private static final SavedGameInDosFormatConfig SAVE_CONFIG =
            new SavedGameInDosFormatConfig("StubGame", "0.0", List.of(), List.of());

    @Override
    public void spawnActors(Level level, DifficultyLevel difficultyLevel) {
    }

    @Override
    public Decorate.DecorateActor getExplosionActor() {
        return EMPTY_ACTOR;
    }

    @Override
    public Decorate.DecorateActor getExplodingWallActor() {
        return EMPTY_ACTOR;
    }

    @Override
    public Decorate.DecorateActor getPlayerActor() {
        return EMPTY_ACTOR;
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
    }

    @Override
    public void drawScroll(int scrollIndex) {
    }

    @Override
    public void drawFinal() {
    }

    @Override
    public GameMaps getGameMaps() {
        return null;
    }

    @Override
    public EgaGraph getEgaGraph() {
        return null;
    }

    @Override
    public AudioRepository getAudioRepository() {
        return null;
    }

    @Override
    public AudioPlayer getAudioPlayer() {
        return null;
    }

    @Override
    public IIntroView getIntroView() {
        return null;
    }

    @Override
    public IMenu createMenu(
            ConfigurationSettings configurationSettings,
            PlayerInput playerInput,
            List<String> savedGames,
            SavedGamesInDosFormat savedGamesInDosFormat) {
        return null;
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
        return Map.of();
    }

    @Override
    public String getName() {
        return "StubGame";
    }

    @Override
    public GameId getId() {
        return GameId.NOT_DETECTED;
    }

    @Override
    public int getMenuCursorPic() {
        return 0;
    }

    @Override
    public int getNorthIconSprite() {
        return 0;
    }

    @Override
    public String getSavedGamesPath() {
        return "";
    }

    @Override
    public List<List<Integer>> getWallSkeletonAnimations() {
        return List.of();
    }

    @Override
    public KeyCode getCheatsKeyCode() {
        return KeyCode.UNKNOWN;
    }

    @Override
    public void playSoundBodyExplode() {
    }

    @Override
    public void playSoundHitGate() {
    }

    @Override
    public void playSoundPlayerHurt(int playerHealth) {
    }

    @Override
    public void playSoundGetPotion() {
    }

    @Override
    public void playSoundUsePotion() {
    }

    @Override
    public void playSoundNoItem() {
    }

    @Override
    public void playSoundGetBolt() {
    }

    @Override
    public void playSoundGetNuke() {
    }

    @Override
    public void playSoundGetScroll() {
    }

    @Override
    public void playSoundGetGem() {
    }

    @Override
    public void playSoundGetKey() {
    }

    @Override
    public void playSoundGetPoints() {
    }

    @Override
    public void playSoundUseKey() {
    }

    @Override
    public void playSoundUseBolt() {
    }

    @Override
    public void playSoundUseNuke() {
    }

    @Override
    public void playSoundFreezeTime() {
    }

    @Override
    public void playSoundFreezeTimeTick(int freezeTicks) {
    }

    @Override
    public void playSoundWalk(boolean walk1) {
    }

    @Override
    public void playSoundBossDeath() {
    }

    @Override
    public void playSoundShoot() {
    }

    @Override
    public void playSoundShootWall() {
    }

    @Override
    public void playSoundBoom() {
    }

    @Override
    public void playSoundSmallMonster() {
    }

    @Override
    public void playSoundLargeMonster() {
    }

    @Override
    public void playSoundWarpUpOrDown(boolean up) {
    }

    @Override
    public void playSoundWarp() {
    }

    @Override
    public void playSoundPortal() {
    }

    @Override
    public ViewPorts.ViewPortRect3D getOriginal3DViewArea() {
        return EMPTY_RECT;
    }

    @Override
    public ManaBar.ManaBarConfig getManaBarConfig() {
        return EMPTY_MANA;
    }

    @Override
    public CatalogInfo getCatalogInfo() {
        return CATALOG_INFO;
    }

    @Override
    public SavedGameInDosFormatConfig getSavedGameInDosFormatConfig() {
        return SAVE_CONFIG;
    }

    @Override
    public ISavedGameConverter getSavedGameConverter() {
        return null;
    }

    @Override
    public boolean isCatacomb3D() {
        return false;
    }

    @Override
    public boolean isCatacombAdventureSeries() {
        return false;
    }
}
