package org.catajomb.engine;

import org.catajomb.input.KeyCode;

import java.util.List;
import java.util.Map;

/**
 * Interface abstracting game-specific assets, behaviors, audio cues, and DOS save conversion.
 */
public interface IGame {
    enum DifficultyLevel {
        EASY,
        NORMAL,
        HARD
    }

    record CatalogInfo(String label, List<String> filenames) {
    }

    void spawnActors(Level level, DifficultyLevel difficultyLevel);

    Decorate.DecorateActor getExplosionActor();

    Decorate.DecorateActor getExplodingWallActor();

    Decorate.DecorateActor getPlayerActor();

    void drawStatusBar(
            int health,
            String locationMessage,
            PlayerInventory playerInventory,
            int wideScreenMargin,
            float playerAngle,
            int levelIndex,
            int shotPower,
            long points);

    void drawScroll(int scrollIndex);

    void drawFinal();

    GameMaps getGameMaps();

    EgaGraph getEgaGraph();

    AudioRepository getAudioRepository();

    AudioPlayer getAudioPlayer();

    IIntroView getIntroView();

    IMenu createMenu(
            ConfigurationSettings configurationSettings,
            PlayerInput playerInput,
            List<String> savedGames,
            SavedGamesInDosFormat savedGamesInDosFormat);

    void drawHelpPage();

    boolean processInputOnHelpPage(PlayerInput playerInput);

    Map<Integer, Decorate.DecorateActor> getDecorateActors();

    String getName();

    GameId getId();

    int getMenuCursorPic();

    int getNorthIconSprite();

    String getSavedGamesPath();

    List<List<Integer>> getWallSkeletonAnimations();

    KeyCode getCheatsKeyCode();

    void playSoundBodyExplode();

    void playSoundHitGate();

    void playSoundPlayerHurt(int playerHealth);

    void playSoundGetPotion();

    void playSoundUsePotion();

    void playSoundNoItem();

    void playSoundGetBolt();

    void playSoundGetNuke();

    void playSoundGetScroll();

    void playSoundGetGem();

    void playSoundGetKey();

    void playSoundGetPoints();

    void playSoundUseKey();

    void playSoundUseBolt();

    void playSoundUseNuke();

    void playSoundFreezeTime();

    void playSoundFreezeTimeTick(int freezeTicks);

    void playSoundWalk(boolean walk1);

    void playSoundBossDeath();

    void playSoundShoot();

    void playSoundShootWall();

    void playSoundBoom();

    void playSoundSmallMonster();

    void playSoundLargeMonster();

    void playSoundWarpUpOrDown(boolean up);

    void playSoundWarp();

    void playSoundPortal();

    ViewPorts.ViewPortRect3D getOriginal3DViewArea();

    ManaBar.ManaBarConfig getManaBarConfig();

    CatalogInfo getCatalogInfo();

    SavedGameInDosFormatConfig getSavedGameInDosFormatConfig();

    ISavedGameConverter getSavedGameConverter();

    boolean isCatacomb3D();

    boolean isCatacombAdventureSeries();

    default void close() {
    }
}
