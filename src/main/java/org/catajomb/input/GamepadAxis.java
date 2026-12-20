package org.catajomb.input;

/**
 * Gamepad axis identifiers matching SDL3 SDL_GamepadAxis ordering.
 */
public enum GamepadAxis {
    LEFTX,
    LEFTY,
    RIGHTX,
    RIGHTY,
    LEFT_TRIGGER,
    RIGHT_TRIGGER;

    public static final int COUNT = values().length;

    public static GamepadAxis fromIndex(int index) {
        GamepadAxis[] all = values();
        if (index < 0 || index >= all.length) {
            return null;
        }
        return all[index];
    }
}
