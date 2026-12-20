package org.catajomb.input;

import org.lwjgl.glfw.GLFW;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/**
 * Maps GLFW keyboard, mouse, and gamepad codes to platform-independent input enums.
 */
public final class GlfwKeyMapper {
    private static final Map<Integer, KeyCode> GLFW_TO_KEY = new HashMap<>();
    private static final Map<KeyCode, Integer> KEY_TO_GLFW = new EnumMap<>(KeyCode.class);

    static {
        for (int i = 0; i < 26; i++) {
            register(GLFW.GLFW_KEY_A + i, KeyCode.values()[KeyCode.A.ordinal() + i]);
        }
        for (int i = 0; i < 10; i++) {
            register(GLFW.GLFW_KEY_0 + i, KeyCode.values()[KeyCode.KEY_0.ordinal() + i]);
        }
        for (int i = 0; i < 12; i++) {
            register(GLFW.GLFW_KEY_F1 + i, KeyCode.values()[KeyCode.F1.ordinal() + i]);
        }

        register(GLFW.GLFW_KEY_ENTER, KeyCode.RETURN);
        register(GLFW.GLFW_KEY_ESCAPE, KeyCode.ESCAPE);
        register(GLFW.GLFW_KEY_BACKSPACE, KeyCode.BACKSPACE);
        register(GLFW.GLFW_KEY_TAB, KeyCode.TAB);
        register(GLFW.GLFW_KEY_SPACE, KeyCode.SPACE);

        register(GLFW.GLFW_KEY_MINUS, KeyCode.MINUS);
        register(GLFW.GLFW_KEY_EQUAL, KeyCode.EQUALS);
        register(GLFW.GLFW_KEY_LEFT_BRACKET, KeyCode.LEFTBRACKET);
        register(GLFW.GLFW_KEY_RIGHT_BRACKET, KeyCode.RIGHTBRACKET);
        register(GLFW.GLFW_KEY_BACKSLASH, KeyCode.BACKSLASH);
        register(GLFW.GLFW_KEY_SEMICOLON, KeyCode.SEMICOLON);
        register(GLFW.GLFW_KEY_APOSTROPHE, KeyCode.APOSTROPHE);
        register(GLFW.GLFW_KEY_GRAVE_ACCENT, KeyCode.GRAVE);
        register(GLFW.GLFW_KEY_COMMA, KeyCode.COMMA);
        register(GLFW.GLFW_KEY_PERIOD, KeyCode.PERIOD);
        register(GLFW.GLFW_KEY_SLASH, KeyCode.SLASH);

        register(GLFW.GLFW_KEY_INSERT, KeyCode.INSERT);
        register(GLFW.GLFW_KEY_HOME, KeyCode.HOME);
        register(GLFW.GLFW_KEY_PAGE_UP, KeyCode.PAGEUP);
        register(GLFW.GLFW_KEY_DELETE, KeyCode.DELETE);
        register(GLFW.GLFW_KEY_END, KeyCode.END);
        register(GLFW.GLFW_KEY_PAGE_DOWN, KeyCode.PAGEDOWN);
        register(GLFW.GLFW_KEY_RIGHT, KeyCode.RIGHT);
        register(GLFW.GLFW_KEY_LEFT, KeyCode.LEFT);
        register(GLFW.GLFW_KEY_DOWN, KeyCode.DOWN);
        register(GLFW.GLFW_KEY_UP, KeyCode.UP);

        register(GLFW.GLFW_KEY_CAPS_LOCK, KeyCode.CAPSLOCK);
        register(GLFW.GLFW_KEY_LEFT_CONTROL, KeyCode.LCTRL);
        register(GLFW.GLFW_KEY_LEFT_SHIFT, KeyCode.LSHIFT);
        register(GLFW.GLFW_KEY_LEFT_ALT, KeyCode.LALT);
        register(GLFW.GLFW_KEY_LEFT_SUPER, KeyCode.LGUI);
        register(GLFW.GLFW_KEY_RIGHT_CONTROL, KeyCode.RCTRL);
        register(GLFW.GLFW_KEY_RIGHT_SHIFT, KeyCode.RSHIFT);
        register(GLFW.GLFW_KEY_RIGHT_ALT, KeyCode.RALT);
        register(GLFW.GLFW_KEY_RIGHT_SUPER, KeyCode.RGUI);

        register(GLFW.GLFW_KEY_KP_DIVIDE, KeyCode.KP_DIVIDE);
        register(GLFW.GLFW_KEY_KP_MULTIPLY, KeyCode.KP_MULTIPLY);
        register(GLFW.GLFW_KEY_KP_SUBTRACT, KeyCode.KP_MINUS);
        register(GLFW.GLFW_KEY_KP_ADD, KeyCode.KP_PLUS);
        register(GLFW.GLFW_KEY_KP_ENTER, KeyCode.KP_ENTER);
        register(GLFW.GLFW_KEY_KP_1, KeyCode.KP_1);
        register(GLFW.GLFW_KEY_KP_2, KeyCode.KP_2);
        register(GLFW.GLFW_KEY_KP_3, KeyCode.KP_3);
        register(GLFW.GLFW_KEY_KP_4, KeyCode.KP_4);
        register(GLFW.GLFW_KEY_KP_5, KeyCode.KP_5);
        register(GLFW.GLFW_KEY_KP_6, KeyCode.KP_6);
        register(GLFW.GLFW_KEY_KP_7, KeyCode.KP_7);
        register(GLFW.GLFW_KEY_KP_8, KeyCode.KP_8);
        register(GLFW.GLFW_KEY_KP_9, KeyCode.KP_9);
        register(GLFW.GLFW_KEY_KP_0, KeyCode.KP_0);
        register(GLFW.GLFW_KEY_KP_DECIMAL, KeyCode.KP_PERIOD);
    }

    private GlfwKeyMapper() {
    }

    private static void register(int glfwKey, KeyCode keyCode) {
        GLFW_TO_KEY.put(glfwKey, keyCode);
        KEY_TO_GLFW.put(keyCode, glfwKey);
    }

    public static KeyCode toKeyCode(int glfwKey) {
        return GLFW_TO_KEY.getOrDefault(glfwKey, KeyCode.UNKNOWN);
    }

    public static int toGlfwKey(KeyCode keyCode) {
        return KEY_TO_GLFW.getOrDefault(keyCode, GLFW.GLFW_KEY_UNKNOWN);
    }

    public static int toMouseButton(int glfwButton) {
        return switch (glfwButton) {
            case GLFW.GLFW_MOUSE_BUTTON_LEFT -> MouseButton.LEFT;
            case GLFW.GLFW_MOUSE_BUTTON_MIDDLE -> MouseButton.MIDDLE;
            case GLFW.GLFW_MOUSE_BUTTON_RIGHT -> MouseButton.RIGHT;
            case GLFW.GLFW_MOUSE_BUTTON_4 -> MouseButton.X1;
            case GLFW.GLFW_MOUSE_BUTTON_5 -> MouseButton.X2;
            default -> MouseButton.NONE;
        };
    }

    public static GamepadButton toGamepadButton(int glfwButton) {
        return switch (glfwButton) {
            case GLFW.GLFW_GAMEPAD_BUTTON_A -> GamepadButton.SOUTH;
            case GLFW.GLFW_GAMEPAD_BUTTON_B -> GamepadButton.EAST;
            case GLFW.GLFW_GAMEPAD_BUTTON_X -> GamepadButton.WEST;
            case GLFW.GLFW_GAMEPAD_BUTTON_Y -> GamepadButton.NORTH;
            case GLFW.GLFW_GAMEPAD_BUTTON_LEFT_BUMPER -> GamepadButton.LEFT_SHOULDER;
            case GLFW.GLFW_GAMEPAD_BUTTON_RIGHT_BUMPER -> GamepadButton.RIGHT_SHOULDER;
            case GLFW.GLFW_GAMEPAD_BUTTON_BACK -> GamepadButton.BACK;
            case GLFW.GLFW_GAMEPAD_BUTTON_START -> GamepadButton.START;
            case GLFW.GLFW_GAMEPAD_BUTTON_GUIDE -> GamepadButton.GUIDE;
            case GLFW.GLFW_GAMEPAD_BUTTON_LEFT_THUMB -> GamepadButton.LEFT_STICK;
            case GLFW.GLFW_GAMEPAD_BUTTON_RIGHT_THUMB -> GamepadButton.RIGHT_STICK;
            case GLFW.GLFW_GAMEPAD_BUTTON_DPAD_UP -> GamepadButton.DPAD_UP;
            case GLFW.GLFW_GAMEPAD_BUTTON_DPAD_RIGHT -> GamepadButton.DPAD_RIGHT;
            case GLFW.GLFW_GAMEPAD_BUTTON_DPAD_DOWN -> GamepadButton.DPAD_DOWN;
            case GLFW.GLFW_GAMEPAD_BUTTON_DPAD_LEFT -> GamepadButton.DPAD_LEFT;
            default -> null;
        };
    }

    public static GamepadAxis toGamepadAxis(int glfwAxis) {
        return switch (glfwAxis) {
            case GLFW.GLFW_GAMEPAD_AXIS_LEFT_X -> GamepadAxis.LEFTX;
            case GLFW.GLFW_GAMEPAD_AXIS_LEFT_Y -> GamepadAxis.LEFTY;
            case GLFW.GLFW_GAMEPAD_AXIS_RIGHT_X -> GamepadAxis.RIGHTX;
            case GLFW.GLFW_GAMEPAD_AXIS_RIGHT_Y -> GamepadAxis.RIGHTY;
            case GLFW.GLFW_GAMEPAD_AXIS_LEFT_TRIGGER -> GamepadAxis.LEFT_TRIGGER;
            case GLFW.GLFW_GAMEPAD_AXIS_RIGHT_TRIGGER -> GamepadAxis.RIGHT_TRIGGER;
            default -> null;
        };
    }
}
