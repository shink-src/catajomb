package org.catajomb.engine;

import org.catajomb.input.GamepadAxis;
import org.catajomb.input.GamepadButton;
import org.catajomb.input.KeyCode;
import org.catajomb.input.MouseButton;

import java.util.EnumMap;
import java.util.Map;

/**
 * Holds the actual state of keyboard, mouse, and game controller input.
 */
public class PlayerInput {
    private static final int MIN_GAME_CONTROLLER_AXIS_DEFLECTION = 15000;

    private final Map<KeyCode, Boolean> keyPressed = new EnumMap<>(KeyCode.class);
    private final Map<KeyCode, Boolean> keyJustPressed = new EnumMap<>(KeyCode.class);
    private final Map<GamepadButton, Boolean> gameControllerButtonPressed = new EnumMap<>(GamepadButton.class);
    private final Map<GamepadButton, Boolean> gameControllerButtonJustPressed = new EnumMap<>(GamepadButton.class);
    private final Map<GamepadAxis, Short> gameControllerAxisPressed = new EnumMap<>(GamepadAxis.class);
    private final Map<GamepadAxis, Boolean> gameControllerAxisJustPressedNegative = new EnumMap<>(GamepadAxis.class);
    private final Map<GamepadAxis, Boolean> gameControllerAxisJustPressedPositive = new EnumMap<>(GamepadAxis.class);

    private final boolean[] buttonPressed = new boolean[MouseButton.MAX_BUTTONS];
    private final boolean[] buttonJustPressed = new boolean[MouseButton.MAX_BUTTONS];
    private long mouseUpdateTick = 0;
    private int mouseXPos = 0;
    private int mouseYPos = 0;
    private float relativeMouseXPos = 0.0f;
    private float relativeMouseYPos = 0.0f;
    private boolean hasFocus = true;
    private boolean gameControllerDetected = false;

    public PlayerInput() {
        for (GamepadAxis axis : GamepadAxis.values()) {
            gameControllerAxisPressed.put(axis, (short) 0);
            gameControllerAxisJustPressedNegative.put(axis, false);
            gameControllerAxisJustPressedPositive.put(axis, false);
        }
    }

    public void setKeyPressed(KeyCode keyCode, boolean pressed) {
        if (keyCode == null || keyCode == KeyCode.UNKNOWN) {
            return;
        }
        boolean wasPressed = Boolean.TRUE.equals(keyPressed.get(keyCode));
        if (pressed && !wasPressed) {
            keyJustPressed.put(keyCode, true);
        }
        keyPressed.put(keyCode, pressed);
    }

    public boolean isKeyJustPressed(KeyCode keyCode) {
        return Boolean.TRUE.equals(keyJustPressed.get(keyCode));
    }

    public boolean isKeyPressed(KeyCode keyCode) {
        return Boolean.TRUE.equals(keyPressed.get(keyCode));
    }

    public boolean isAnyKeyPressed() {
        for (boolean v : keyJustPressed.values()) {
            if (v) {
                return true;
            }
        }
        for (boolean v : gameControllerButtonJustPressed.values()) {
            if (v) {
                return true;
            }
        }
        return false;
    }

    public void clearJustPressed() {
        for (Map.Entry<KeyCode, Boolean> e : keyJustPressed.entrySet()) {
            e.setValue(false);
        }
        for (int i = 0; i < buttonJustPressed.length; i++) {
            buttonJustPressed[i] = false;
        }
        for (Map.Entry<GamepadButton, Boolean> e : gameControllerButtonJustPressed.entrySet()) {
            e.setValue(false);
        }
        for (GamepadAxis axis : GamepadAxis.values()) {
            gameControllerAxisJustPressedNegative.put(axis, false);
            gameControllerAxisJustPressedPositive.put(axis, false);
        }
    }

    public void setMouseButtonPressed(int buttonCode, boolean pressed) {
        if (buttonCode < 0 || buttonCode >= buttonPressed.length) {
            return;
        }
        if (pressed && !buttonPressed[buttonCode]) {
            buttonJustPressed[buttonCode] = true;
        }
        buttonPressed[buttonCode] = pressed;
    }

    public boolean isMouseButtonPressed(int buttonCode) {
        return buttonCode >= 0 && buttonCode < buttonPressed.length && buttonPressed[buttonCode];
    }

    public boolean isMouseButtonJustPressed(int buttonCode) {
        return buttonCode >= 0 && buttonCode < buttonJustPressed.length && buttonJustPressed[buttonCode];
    }

    public long getMouseUpdateTick() {
        return mouseUpdateTick;
    }

    public void setMouseUpdateTick(long ticks) {
        this.mouseUpdateTick = ticks;
    }

    public int getMouseXPos() {
        return mouseXPos;
    }

    public void setMouseXPos(int pos) {
        this.mouseXPos = pos;
    }

    public int getMouseYPos() {
        return mouseYPos;
    }

    public void setMouseYPos(int pos) {
        this.mouseYPos = pos;
    }

    public float getRelativeMouseXPos() {
        return relativeMouseXPos;
    }

    public void setRelativeMouseXPos(float pos) {
        this.relativeMouseXPos = pos;
    }

    public float getRelativeMouseYPos() {
        return relativeMouseYPos;
    }

    public void setRelativeMouseYPos(float pos) {
        this.relativeMouseYPos = pos;
    }

    public KeyCode getFirstKeyPressed() {
        for (Map.Entry<KeyCode, Boolean> e : keyJustPressed.entrySet()) {
            if (Boolean.TRUE.equals(e.getValue())) {
                return e.getKey();
            }
        }
        return KeyCode.UNKNOWN;
    }

    public int getFirstMouseButtonPressed() {
        for (int i = 0; i < buttonJustPressed.length; i++) {
            if (buttonJustPressed[i]) {
                return i;
            }
        }
        return MouseButton.NONE;
    }

    public GamepadButton getFirstGameControllerButtonPressed() {
        for (Map.Entry<GamepadButton, Boolean> e : gameControllerButtonJustPressed.entrySet()) {
            if (Boolean.TRUE.equals(e.getValue())) {
                return e.getKey();
            }
        }
        return null;
    }

    public GamepadAxis getFirstGameControllerAxisPressed() {
        for (Map.Entry<GamepadAxis, Boolean> e : gameControllerAxisJustPressedNegative.entrySet()) {
            if (Boolean.TRUE.equals(e.getValue())) {
                return e.getKey();
            }
        }
        for (Map.Entry<GamepadAxis, Boolean> e : gameControllerAxisJustPressedPositive.entrySet()) {
            if (Boolean.TRUE.equals(e.getValue())) {
                return e.getKey();
            }
        }
        return null;
    }

    public void setHasFocus(boolean focus) {
        this.hasFocus = focus;
    }

    public boolean hasFocus() {
        return hasFocus;
    }

    public void clearAll() {
        clearJustPressed();
        for (Map.Entry<KeyCode, Boolean> e : keyPressed.entrySet()) {
            e.setValue(false);
        }
        for (int i = 0; i < buttonPressed.length; i++) {
            buttonPressed[i] = false;
        }
        for (Map.Entry<GamepadButton, Boolean> e : gameControllerButtonPressed.entrySet()) {
            e.setValue(false);
        }
        for (GamepadAxis axis : GamepadAxis.values()) {
            gameControllerAxisPressed.put(axis, (short) 0);
        }
    }

    public void setGameControllerButtonPressed(GamepadButton button, boolean pressed) {
        if (button == null) {
            return;
        }
        boolean wasPressed = Boolean.TRUE.equals(gameControllerButtonPressed.get(button));
        if (pressed && !wasPressed) {
            gameControllerButtonJustPressed.put(button, true);
        }
        gameControllerButtonPressed.put(button, pressed);
    }

    public boolean isGameControllerButtonJustPressed(GamepadButton button) {
        return button != null && Boolean.TRUE.equals(gameControllerButtonJustPressed.get(button));
    }

    public boolean isGameControllerButtonPressed(GamepadButton button) {
        return button != null && Boolean.TRUE.equals(gameControllerButtonPressed.get(button));
    }

    public short getGameControllerAxisPressed(GamepadAxis axis) {
        return axis != null ? gameControllerAxisPressed.getOrDefault(axis, (short) 0) : 0;
    }

    public void setGameControllerAxisPressed(GamepadAxis axis, short value) {
        if (axis == null) {
            return;
        }
        short previousValue = gameControllerAxisPressed.getOrDefault(axis, (short) 0);
        gameControllerAxisPressed.put(axis, value);

        boolean justNegative = (previousValue >= -MIN_GAME_CONTROLLER_AXIS_DEFLECTION) && (value < -MIN_GAME_CONTROLLER_AXIS_DEFLECTION);
        boolean justPositive = (previousValue <= MIN_GAME_CONTROLLER_AXIS_DEFLECTION) && (value > MIN_GAME_CONTROLLER_AXIS_DEFLECTION);
        if (justNegative) {
            gameControllerAxisJustPressedNegative.put(axis, true);
        }
        if (justPositive) {
            gameControllerAxisJustPressedPositive.put(axis, true);
        }
    }

    public boolean getGameControllerAxisJustPressedTowardsNegative(GamepadAxis axis) {
        return axis != null && Boolean.TRUE.equals(gameControllerAxisJustPressedNegative.get(axis));
    }

    public boolean getGameControllerAxisJustPressedTowardsPositive(GamepadAxis axis) {
        return axis != null && Boolean.TRUE.equals(gameControllerAxisJustPressedPositive.get(axis));
    }

    public void setGameControllerDetected(boolean detected) {
        this.gameControllerDetected = detected;
    }

    public boolean isGameControllerDetected() {
        return gameControllerDetected;
    }
}
