package org.catajomb;

import org.catajomb.engine.ControlAction;
import org.catajomb.engine.PlayerActions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PlayerActionsTest {
    @Test
    void whenEnteringLevelAndActionActiveThenActionIsIgnored() {
        PlayerActions playerActions = new PlayerActions();
        playerActions.resetForNewLevel();
        playerActions.setActionActive(ControlAction.MOVE_FORWARD, true);
        assertFalse(playerActions.getActionActive(ControlAction.MOVE_FORWARD));
    }

    @Test
    void whenEnteringLevelAndActionInactiveThenActionCanBeSet() {
        PlayerActions playerActions = new PlayerActions();
        playerActions.resetForNewLevel();
        playerActions.setActionActive(ControlAction.TURN_LEFT, false);
        playerActions.setActionActive(ControlAction.TURN_LEFT, true);
        assertTrue(playerActions.getActionActive(ControlAction.TURN_LEFT));
    }
}
