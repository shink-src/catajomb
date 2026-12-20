package org.catajomb.input;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Platform-independent key codes matching SDL3 key names for INI compatibility.
 */
public enum KeyCode {
    UNKNOWN(""),

    // Control & whitespace (ASCII order matching SDL keycodes)
    TAB("Tab"),
    RETURN("Return"),
    ESCAPE("Escape"),
    BACKSPACE("Backspace"),
    SPACE("Space"),

    // Digits (contiguous 0-9)
    KEY_0("0"), KEY_1("1"), KEY_2("2"), KEY_3("3"), KEY_4("4"),
    KEY_5("5"), KEY_6("6"), KEY_7("7"), KEY_8("8"), KEY_9("9"),

    // Letters (contiguous A-Z)
    A("A"), B("B"), C("C"), D("D"), E("E"), F("F"), G("G"), H("H"), I("I"), J("J"),
    K("K"), L("L"), M("M"), N("N"), O("O"), P("P"), Q("Q"), R("R"), S("S"), T("T"),
    U("U"), V("V"), W("W"), X("X"), Y("Y"), Z("Z"),

    // Punctuation / symbols
    MINUS("-"),
    EQUALS("="),
    LEFTBRACKET("["),
    RIGHTBRACKET("]"),
    BACKSLASH("\\"),
    SEMICOLON(";"),
    APOSTROPHE("'"),
    GRAVE("`"),
    COMMA(","),
    PERIOD("."),
    SLASH("/"),

    // Function keys
    F1("F1"), F2("F2"), F3("F3"), F4("F4"), F5("F5"), F6("F6"),
    F7("F7"), F8("F8"), F9("F9"), F10("F10"), F11("F11"), F12("F12"),

    // Navigation
    INSERT("Insert"),
    HOME("Home"),
    PAGEUP("PageUp"),
    DELETE("Delete"),
    END("End"),
    PAGEDOWN("PageDown"),
    RIGHT("Right"),
    LEFT("Left"),
    DOWN("Down"),
    UP("Up"),

    // Modifiers & locks
    CAPSLOCK("CapsLock"),
    LCTRL("Left Ctrl"),
    LSHIFT("Left Shift"),
    LALT("Left Alt"),
    LGUI("Left GUI"),
    RCTRL("Right Ctrl"),
    RSHIFT("Right Shift"),
    RALT("Right Alt"),
    RGUI("Right GUI"),

    // Keypad
    KP_DIVIDE("Keypad /"),
    KP_MULTIPLY("Keypad *"),
    KP_MINUS("Keypad -"),
    KP_PLUS("Keypad +"),
    KP_ENTER("Keypad Enter"),
    KP_1("Keypad 1"), KP_2("Keypad 2"), KP_3("Keypad 3"),
    KP_4("Keypad 4"), KP_5("Keypad 5"), KP_6("Keypad 6"),
    KP_7("Keypad 7"), KP_8("Keypad 8"), KP_9("Keypad 9"),
    KP_0("Keypad 0"),
    KP_PERIOD("Keypad .");

    private static final Map<String, KeyCode> NAME_MAP = new HashMap<>();

    static {
        for (KeyCode key : values()) {
            if (!key.sdlName.isEmpty()) {
                NAME_MAP.put(key.sdlName.toLowerCase(Locale.ROOT), key);
            }
        }
        // Helpful aliases that may appear in older configs
        NAME_MAP.put("enter", RETURN);
        NAME_MAP.put("esc", ESCAPE);
    }

    private final String sdlName;

    KeyCode(String sdlName) {
        this.sdlName = sdlName;
    }

    public String getKeyName() {
        return sdlName;
    }

    public static KeyCode fromName(String name) {
        if (name == null || name.isEmpty()) {
            return UNKNOWN;
        }
        return NAME_MAP.getOrDefault(name.trim().toLowerCase(Locale.ROOT), UNKNOWN);
    }

    public boolean isLetter() {
        return ordinal() >= A.ordinal() && ordinal() <= Z.ordinal();
    }

    public boolean isDigit() {
        return ordinal() >= KEY_0.ordinal() && ordinal() <= KEY_9.ordinal();
    }

    public boolean isSuitableForText() {
        return isLetter() || isDigit();
    }
}
