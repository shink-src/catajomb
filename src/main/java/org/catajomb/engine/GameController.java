package org.catajomb.engine;

import org.catajomb.input.GamepadAxis;
import org.catajomb.input.GamepadButton;

/**
 * Abstracts game controller detection and live button/axis polling (supplied by System/GLFW).
 */
public class GameController {
    public interface Backend {
        boolean isDetected();

        boolean isButtonPressed(GamepadButton button);

        short getAxis(GamepadAxis axis);
    }

    private Backend backend;

    public void setBackend(Backend backend) {
        this.backend = backend;
    }

    public boolean isDetected() {
        return backend != null && backend.isDetected();
    }

    public boolean isButtonPressed(GamepadButton button) {
        return backend != null && button != null && backend.isButtonPressed(button);
    }

    public short getAxis(GamepadAxis axis) {
        return (backend != null && axis != null) ? backend.getAxis(axis) : 0;
    }
}
