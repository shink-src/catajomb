package org.catajomb;

import org.catajomb.engine.ControlAction;
import org.catajomb.engine.ControlsMap;
import org.catajomb.input.GamepadAxis;
import org.catajomb.input.GamepadButton;
import org.catajomb.input.KeyCode;
import org.catajomb.input.MouseButton;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ControlsMapTest {
    @Test
    void checkDefaults() {
        ControlsMap map = new ControlsMap();
        assertTrue(map.getKeysFromAction(ControlAction.SHOOT).contains(KeyCode.RCTRL));
        assertTrue(map.getMouseButtonsFromAction(ControlAction.SHOOT).contains(MouseButton.LEFT));
        assertTrue(map.getGameControllerButtonsFromAction(ControlAction.SHOOT_ZAPPPER).contains(GamepadButton.RIGHT_SHOULDER));
        assertTrue(map.getGameControllerAxisFromAction(ControlAction.SHOOT).contains(GamepadAxis.RIGHT_TRIGGER));
        assertTrue(map.getKeysFromAction(ControlAction.MOVE_FORWARD).contains(KeyCode.W));
        assertTrue(map.getKeysFromAction(ControlAction.MOVE_BACKWARD).contains(KeyCode.S));
    }

    @Test
    void disallowReservedKeysAndStartButtonAndNonTriggerAxis() {
        ControlsMap map = new ControlsMap();
        assertFalse(map.assignActionToKey(ControlAction.SHOOT, KeyCode.F1));
        assertFalse(map.assignActionToKey(ControlAction.SHOOT, KeyCode.ESCAPE));
        assertFalse(map.assignActionToKey(ControlAction.SHOOT, KeyCode.KEY_1));
        assertFalse(map.assignActionToKey(ControlAction.SHOOT, KeyCode.GRAVE));
        assertFalse(map.assignActionToKey(ControlAction.SHOOT, KeyCode.UNKNOWN));

        assertFalse(map.assignActionToGameControllerButton(ControlAction.SHOOT, GamepadButton.START));
        assertFalse(map.assignActionToGameControllerAxis(ControlAction.SHOOT, GamepadAxis.LEFTX));
        assertFalse(map.assignActionToGameControllerAxis(ControlAction.SHOOT, GamepadAxis.RIGHTY));
    }

    @Test
    void reassignKeyAndResetToDefaults() {
        ControlsMap map = new ControlsMap();
        assertTrue(map.assignActionToKey(ControlAction.SHOOT, KeyCode.P));
        assertTrue(map.getKeysFromAction(ControlAction.SHOOT).contains(KeyCode.P));
        assertTrue(map.assignActionToGameControllerAxis(ControlAction.SHOOT_ZAPPPER, GamepadAxis.LEFT_TRIGGER));
        assertTrue(map.getGameControllerAxisFromAction(ControlAction.SHOOT_ZAPPPER).contains(GamepadAxis.LEFT_TRIGGER));

        map.resetToDefaults();
        assertFalse(map.getKeysFromAction(ControlAction.SHOOT).contains(KeyCode.P));
        assertTrue(map.getKeysFromAction(ControlAction.SHOOT).contains(KeyCode.RCTRL));
    }
}
