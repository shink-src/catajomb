package org.catajomb.engine;

import org.catajomb.input.GamepadAxis;
import org.catajomb.input.GamepadButton;
import org.catajomb.input.KeyCode;
import org.catajomb.input.MouseButton;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/**
 * Binds player actions (shoot, walk, etc.) to keyboard, mouse, and game controller controls.
 */
public class ControlsMap {
    private static final Set<KeyCode> NOT_ALLOWED_KEYS = Set.of(
            KeyCode.F1, KeyCode.F2, KeyCode.F3, KeyCode.F4, KeyCode.F5,
            KeyCode.F6, KeyCode.F7, KeyCode.F8, KeyCode.F9, KeyCode.F10,
            KeyCode.KEY_1, KeyCode.KEY_2, KeyCode.KEY_3, KeyCode.KEY_4,
            KeyCode.KEY_5, KeyCode.KEY_6, KeyCode.KEY_7, KeyCode.KEY_8,
            KeyCode.BACKSPACE, KeyCode.ESCAPE, KeyCode.GRAVE
    );

    private final Map<KeyCode, ControlAction> keyToActionMap = new EnumMap<>(KeyCode.class);
    private final Map<Integer, ControlAction> mouseButtonToActionMap = new TreeMap<>();
    private final Map<GamepadButton, ControlAction> gameControllerButtonToActionMap = new EnumMap<>(GamepadButton.class);
    private final Map<GamepadAxis, ControlAction> gameControllerAxisToActionMap = new EnumMap<>(GamepadAxis.class);

    public ControlsMap() {
        resetToDefaults();
    }

    public boolean assignActionToKey(ControlAction action, KeyCode keyCode) {
        if (keyCode == null || keyCode == KeyCode.UNKNOWN) {
            return false;
        }
        if (getActionFromKey(keyCode) == action) {
            return true;
        }
        if (NOT_ALLOWED_KEYS.contains(keyCode)) {
            return false;
        }
        if (action != ControlAction.NONE) {
            List<KeyCode> otherKeys = getKeysFromAction(action);
            List<Integer> otherButtons = getMouseButtonsFromAction(action);
            if (otherKeys.size() + otherButtons.size() > 1) {
                for (KeyCode k : otherKeys) {
                    assignActionToKey(ControlAction.NONE, k);
                }
                for (int b : otherButtons) {
                    assignActionToMouseButton(ControlAction.NONE, b);
                }
            }
        }
        keyToActionMap.put(keyCode, action);
        return true;
    }

    private void assignDefaultActionToKey(ControlAction action, KeyCode keyCode) {
        if (getActionFromKey(keyCode) == ControlAction.NONE) {
            if (getKeysFromAction(action).size() + getMouseButtonsFromAction(action).size() < 2) {
                keyToActionMap.put(keyCode, action);
            }
        }
    }

    public boolean assignActionToMouseButton(ControlAction action, int buttonCode) {
        if (!mouseButtonToActionMap.containsKey(buttonCode)) {
            return false;
        }
        ControlAction current = mouseButtonToActionMap.get(buttonCode);
        if (action != ControlAction.NONE && current != action) {
            List<KeyCode> otherKeys = getKeysFromAction(action);
            List<Integer> otherButtons = getMouseButtonsFromAction(action);
            if (otherKeys.size() + otherButtons.size() > 1) {
                for (KeyCode k : otherKeys) {
                    assignActionToKey(ControlAction.NONE, k);
                }
                for (int b : otherButtons) {
                    assignActionToMouseButton(ControlAction.NONE, b);
                }
            }
        }
        mouseButtonToActionMap.put(buttonCode, action);
        return true;
    }

    private void assignDefaultActionToMouseButton(ControlAction action, int buttonCode) {
        if (getActionFromMouseButton(buttonCode) == ControlAction.NONE) {
            if (getKeysFromAction(action).size() + getMouseButtonsFromAction(action).size() < 2) {
                mouseButtonToActionMap.put(buttonCode, action);
            }
        }
    }

    public boolean assignActionToGameControllerButton(ControlAction action, GamepadButton button) {
        if (button == null) {
            return false;
        }
        if (getActionFromGameControllerButton(button) == action) {
            return true;
        }
        if (button == GamepadButton.START) {
            return false;
        }
        if (action != ControlAction.NONE) {
            List<GamepadButton> otherButtons = getGameControllerButtonsFromAction(action);
            List<GamepadAxis> otherAxes = getGameControllerAxisFromAction(action);
            if (otherButtons.size() + otherAxes.size() > 1) {
                for (GamepadButton b : otherButtons) {
                    assignActionToGameControllerButton(ControlAction.NONE, b);
                }
                for (GamepadAxis a : otherAxes) {
                    assignActionToGameControllerAxis(ControlAction.NONE, a);
                }
            }
        }
        gameControllerButtonToActionMap.put(button, action);
        return true;
    }

    private void assignDefaultActionToGameControllerButton(ControlAction action, GamepadButton button) {
        if (getActionFromGameControllerButton(button) == ControlAction.NONE) {
            if (getGameControllerButtonsFromAction(action).size() + getGameControllerAxisFromAction(action).size() < 2) {
                gameControllerButtonToActionMap.put(button, action);
            }
        }
    }

    public boolean assignActionToGameControllerAxis(ControlAction action, GamepadAxis axis) {
        if (axis == null) {
            return false;
        }
        if (getActionFromGameControllerAxis(axis) == action) {
            return true;
        }
        if (axis != GamepadAxis.LEFT_TRIGGER && axis != GamepadAxis.RIGHT_TRIGGER) {
            return false;
        }
        if (action != ControlAction.NONE) {
            List<GamepadButton> otherButtons = getGameControllerButtonsFromAction(action);
            List<GamepadAxis> otherAxes = getGameControllerAxisFromAction(action);
            if (otherButtons.size() + otherAxes.size() > 1) {
                for (GamepadButton b : otherButtons) {
                    assignActionToGameControllerButton(ControlAction.NONE, b);
                }
                for (GamepadAxis a : otherAxes) {
                    assignActionToGameControllerAxis(ControlAction.NONE, a);
                }
            }
        }
        gameControllerAxisToActionMap.put(axis, action);
        return true;
    }

    private void assignDefaultActionToGameControllerAxis(ControlAction action, GamepadAxis axis) {
        if (getActionFromGameControllerAxis(axis) == ControlAction.NONE) {
            if (getGameControllerButtonsFromAction(action).size() + getGameControllerAxisFromAction(action).size() < 2) {
                gameControllerAxisToActionMap.put(axis, action);
            }
        }
    }

    public String getKeyStringFromAction(ControlAction action) {
        StringBuilder keyString = new StringBuilder();
        for (Map.Entry<KeyCode, ControlAction> entry : keyToActionMap.entrySet()) {
            if (action == entry.getValue()) {
                if (!keyString.isEmpty()) {
                    keyString.append(" or ");
                }
                keyString.append(entry.getKey().getKeyName());
            }
        }
        for (Map.Entry<Integer, ControlAction> entry : mouseButtonToActionMap.entrySet()) {
            if (action == entry.getValue()) {
                if (!keyString.isEmpty()) {
                    keyString.append(" or ");
                }
                keyString.append(getMouseButtonName(entry.getKey()));
            }
        }
        return keyString.toString();
    }

    public static String getMouseButtonName(int buttonCode) {
        return switch (buttonCode) {
            case MouseButton.LEFT -> "Left Mouse";
            case MouseButton.MIDDLE -> "Middle Mouse";
            case MouseButton.RIGHT -> "Right Mouse";
            case MouseButton.X1 -> "X1 Mouse";
            case MouseButton.X2 -> "X2 Mouse";
            default -> "";
        };
    }

    public String getGameControllerStringFromAction(ControlAction action) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<GamepadButton, ControlAction> entry : gameControllerButtonToActionMap.entrySet()) {
            if (action == entry.getValue()) {
                if (!sb.isEmpty()) {
                    sb.append(" or ");
                }
                sb.append(getGameControllerButtonName(entry.getKey()));
            }
        }
        for (Map.Entry<GamepadAxis, ControlAction> entry : gameControllerAxisToActionMap.entrySet()) {
            if (action == entry.getValue()) {
                if (!sb.isEmpty()) {
                    sb.append(" or ");
                }
                sb.append(getGameControllerAxisName(entry.getKey()));
            }
        }
        return sb.toString();
    }

    public static String getGameControllerButtonName(GamepadButton button) {
        if (button == null) {
            return "";
        }
        return switch (button) {
            case SOUTH -> "Button A";
            case EAST -> "Button B";
            case WEST -> "Button X";
            case NORTH -> "Button Y";
            case BACK -> "Back";
            case GUIDE -> "Guide";
            case START -> "Start";
            case LEFT_STICK -> "Left Stick";
            case RIGHT_STICK -> "Right Stick";
            case LEFT_SHOULDER -> "Left Shoulder";
            case RIGHT_SHOULDER -> "Right Shoulder";
            case DPAD_UP -> "DPAD Up";
            case DPAD_DOWN -> "DPAD Down";
            case DPAD_LEFT -> "DPAD Left";
            case DPAD_RIGHT -> "DPAD Right";
            case MISC1 -> "Misc 1";
            case RIGHT_PADDLE1 -> "Right Paddle 1";
            case LEFT_PADDLE1 -> "Left Paddle 1";
            case RIGHT_PADDLE2 -> "Right Paddle 2";
            case LEFT_PADDLE2 -> "Left Paddle 2";
            case TOUCHPAD -> "Touchpad";
            case MISC2 -> "Misc 2";
            case MISC3 -> "Misc 3";
            case MISC4 -> "Misc 4";
            case MISC5 -> "Misc 5";
            case MISC6 -> "Misc 6";
        };
    }

    public static String getGameControllerAxisName(GamepadAxis axis) {
        if (axis == null) {
            return "";
        }
        return switch (axis) {
            case LEFT_TRIGGER -> "Trigger Left";
            case RIGHT_TRIGGER -> "Trigger Right";
            default -> "";
        };
    }

    private ControlAction getActionFromKey(KeyCode keyCode) {
        return keyToActionMap.getOrDefault(keyCode, ControlAction.NONE);
    }

    private ControlAction getActionFromMouseButton(int buttonCode) {
        return mouseButtonToActionMap.getOrDefault(buttonCode, ControlAction.NONE);
    }

    private ControlAction getActionFromGameControllerButton(GamepadButton button) {
        return gameControllerButtonToActionMap.getOrDefault(button, ControlAction.NONE);
    }

    private ControlAction getActionFromGameControllerAxis(GamepadAxis axis) {
        return gameControllerAxisToActionMap.getOrDefault(axis, ControlAction.NONE);
    }

    public List<KeyCode> getKeysFromAction(ControlAction action) {
        List<KeyCode> result = new ArrayList<>();
        for (Map.Entry<KeyCode, ControlAction> entry : keyToActionMap.entrySet()) {
            if (action == entry.getValue()) {
                result.add(entry.getKey());
            }
        }
        return result;
    }

    public List<Integer> getMouseButtonsFromAction(ControlAction action) {
        List<Integer> result = new ArrayList<>();
        for (Map.Entry<Integer, ControlAction> entry : mouseButtonToActionMap.entrySet()) {
            if (action == entry.getValue()) {
                result.add(entry.getKey());
            }
        }
        return result;
    }

    public List<GamepadButton> getGameControllerButtonsFromAction(ControlAction action) {
        List<GamepadButton> result = new ArrayList<>();
        for (Map.Entry<GamepadButton, ControlAction> entry : gameControllerButtonToActionMap.entrySet()) {
            if (action == entry.getValue()) {
                result.add(entry.getKey());
            }
        }
        return result;
    }

    public List<GamepadAxis> getGameControllerAxisFromAction(ControlAction action) {
        List<GamepadAxis> result = new ArrayList<>();
        for (Map.Entry<GamepadAxis, ControlAction> entry : gameControllerAxisToActionMap.entrySet()) {
            if (action == entry.getValue()) {
                result.add(entry.getKey());
            }
        }
        return result;
    }

    public static ControlAction stringToAction(String str) {
        return ControlAction.fromString(str);
    }

    public void resetToDefaults() {
        clear();
        assignUnusedKeysToDefaults();
    }

    public void clear() {
        mouseButtonToActionMap.clear();
        keyToActionMap.clear();
        gameControllerButtonToActionMap.clear();
        gameControllerAxisToActionMap.clear();

        mouseButtonToActionMap.put(MouseButton.LEFT, ControlAction.NONE);
        mouseButtonToActionMap.put(MouseButton.MIDDLE, ControlAction.NONE);
        mouseButtonToActionMap.put(MouseButton.RIGHT, ControlAction.NONE);
        mouseButtonToActionMap.put(MouseButton.X1, ControlAction.NONE);
        mouseButtonToActionMap.put(MouseButton.X2, ControlAction.NONE);
    }

    public void assignUnusedKeysToDefaults() {
        assignDefaultActionToKey(ControlAction.MOVE_FORWARD, KeyCode.UP);
        assignDefaultActionToKey(ControlAction.MOVE_BACKWARD, KeyCode.DOWN);
        assignDefaultActionToKey(ControlAction.TURN_LEFT, KeyCode.LEFT);
        assignDefaultActionToKey(ControlAction.TURN_RIGHT, KeyCode.RIGHT);
        assignDefaultActionToKey(ControlAction.STRAFE, KeyCode.RALT);
        assignDefaultActionToKey(ControlAction.STRAFE_LEFT, KeyCode.A);
        assignDefaultActionToKey(ControlAction.STRAFE_RIGHT, KeyCode.D);
        assignDefaultActionToKey(ControlAction.MOVE_FORWARD, KeyCode.W);
        assignDefaultActionToKey(ControlAction.MOVE_BACKWARD, KeyCode.S);
        assignDefaultActionToKey(ControlAction.QUICK_TURN, KeyCode.V);
        assignDefaultActionToKey(ControlAction.QUICK_TURN, KeyCode.TAB);
        assignDefaultActionToKey(ControlAction.SHOOT, KeyCode.RCTRL);
        assignDefaultActionToKey(ControlAction.SHOOT_ZAPPPER, KeyCode.Z);
        assignDefaultActionToKey(ControlAction.SHOOT_XTERMINATOR, KeyCode.X);
        assignDefaultActionToKey(ControlAction.USE_POTION, KeyCode.C);
        assignDefaultActionToKey(ControlAction.USE_POTION, KeyCode.SPACE);
        assignDefaultActionToKey(ControlAction.RUN, KeyCode.RSHIFT);
        assignDefaultActionToKey(ControlAction.SHOW_AUTO_MAP, KeyCode.O);

        assignDefaultActionToMouseButton(ControlAction.SHOOT, MouseButton.LEFT);
        assignDefaultActionToMouseButton(ControlAction.SHOOT_ZAPPPER, MouseButton.MIDDLE);
        assignDefaultActionToMouseButton(ControlAction.SHOOT_XTERMINATOR, MouseButton.RIGHT);

        assignDefaultActionToGameControllerButton(ControlAction.MOVE_FORWARD, GamepadButton.DPAD_UP);
        assignDefaultActionToGameControllerButton(ControlAction.MOVE_BACKWARD, GamepadButton.DPAD_DOWN);
        assignDefaultActionToGameControllerButton(ControlAction.TURN_LEFT, GamepadButton.DPAD_LEFT);
        assignDefaultActionToGameControllerButton(ControlAction.TURN_RIGHT, GamepadButton.DPAD_RIGHT);
        assignDefaultActionToGameControllerButton(ControlAction.SHOOT_ZAPPPER, GamepadButton.RIGHT_SHOULDER);
        assignDefaultActionToGameControllerButton(ControlAction.SHOOT_XTERMINATOR, GamepadButton.LEFT_SHOULDER);
        assignDefaultActionToGameControllerButton(ControlAction.USE_POTION, GamepadButton.NORTH);
        assignDefaultActionToGameControllerButton(ControlAction.SHOW_AUTO_MAP, GamepadButton.WEST);

        assignDefaultActionToGameControllerAxis(ControlAction.SHOOT, GamepadAxis.RIGHT_TRIGGER);
    }
}
