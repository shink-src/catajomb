package org.catajomb.engine;

/**
 * Interface for in-game / main menu state and rendering.
 */
public interface IMenu {
    enum MenuCommand {
        NONE,
        START_NEW_GAME,
        START_NEW_GAME_EASY,
        START_NEW_GAME_NORMAL,
        START_NEW_GAME_HARD,
        EXIT_GAME,
        SAVE_GAME,
        LOAD_GAME,
        LOAD_DOS_GAME,
        END_GAME,
        CLOSE_MENU
    }

    boolean isActive();

    void setActive(boolean active);

    MenuCommand processInput(PlayerInput playerInput);

    void draw(IRenderer renderer, EgaGraph egaGraph, int menuCursorPic, long timeStamp);

    void setSaveGameEnabled(boolean enabled);

    String getNewSaveGameName();

    void addNewSavedGame(PlayerInput playerInput, String name);

    void openRestoreGameMenu();

    void openSaveGameMenu();

    void openSoundMenu();

    void openDemo();

    void checkHighScore(int level, long score);

    void showSavingPopup(String name, long timeStamp);
}
