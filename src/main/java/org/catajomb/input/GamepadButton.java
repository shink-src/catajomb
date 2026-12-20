package org.catajomb.input;

/**
 * Gamepad button identifiers matching SDL3 SDL_GamepadButton ordering.
 */
public enum GamepadButton {
    SOUTH,
    EAST,
    WEST,
    NORTH,
    BACK,
    GUIDE,
    START,
    LEFT_STICK,
    RIGHT_STICK,
    LEFT_SHOULDER,
    RIGHT_SHOULDER,
    DPAD_UP,
    DPAD_DOWN,
    DPAD_LEFT,
    DPAD_RIGHT,
    MISC1,
    RIGHT_PADDLE1,
    LEFT_PADDLE1,
    RIGHT_PADDLE2,
    LEFT_PADDLE2,
    TOUCHPAD,
    MISC2,
    MISC3,
    MISC4,
    MISC5,
    MISC6;

    public static final int COUNT = values().length;

    public static GamepadButton fromIndex(int index) {
        GamepadButton[] all = values();
        if (index < 0 || index >= all.length) {
            return null;
        }
        return all[index];
    }
}
