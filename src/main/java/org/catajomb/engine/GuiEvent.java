package org.catajomb.engine;

/**
 * Actions and parameters emitted by GUI elements.
 */
public final class GuiEvent {
    public static final int GUI_ACTION_NONE = 0;
    public static final int GUI_ACTION_KEY_BINDING = 1;
    public static final int GUI_ACTION_LOAD_GAME = 2;
    public static final int GUI_ACTION_BUSY = 3;
    public static final int GUI_ACTION_SAVE_GAME = 4;
    public static final int GUI_ACTION_NAVIGATE_TO = 5;
    public static final int GUI_ACTION_NEW_GAME = 6;
    public static final int GUI_ACTION_NEW_GAME_EASY = 7;
    public static final int GUI_ACTION_NEW_GAME_NORMAL = 8;
    public static final int GUI_ACTION_NEW_GAME_HARD = 9;
    public static final int GUI_ACTION_CLOSE = 10;
    public static final int GUI_ACTION_QUIT = 11;
    public static final int GUI_ACTION_PLAY_SOUND = 12;
    public static final int GUI_ACTION_END_GAME = 13;
    public static final int GUI_ACTION_HIGH_SCORE_FINISHED = 14;
    public static final int GUI_ACTION_RESET_TO_DEFAULTS = 15;
    public static final int GUI_ACTION_RESET_TO_CLASSIC = 16;
    public static final int GUI_ACTION_LOAD_DOS_GAME = 17;

    public int guiAction;
    public int guiParameter;

    public GuiEvent(int guiAction, int guiParameter) {
        this.guiAction = guiAction;
        this.guiParameter = guiParameter;
    }
}
