package org.catajomb.input;

/**
 * Mouse button identifiers matching SDL3 button indices (1..5).
 */
public final class MouseButton {
    public static final int NONE = 0;
    public static final int LEFT = 1;
    public static final int MIDDLE = 2;
    public static final int RIGHT = 3;
    public static final int X1 = 4;
    public static final int X2 = 5;
    public static final int MAX_BUTTONS = 6;

    private MouseButton() {
    }
}
