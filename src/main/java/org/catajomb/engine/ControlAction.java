package org.catajomb.engine;

public enum ControlAction {
    NONE("None"),
    MOVE_FORWARD("MoveForward"),
    MOVE_BACKWARD("MoveBackward"),
    TURN_LEFT("TurnLeft"),
    TURN_RIGHT("TurnRight"),
    QUICK_TURN("QuickTurn"),
    STRAFE("Strafe"),
    STRAFE_LEFT("StrafeLeft"),
    STRAFE_RIGHT("StrafeRight"),
    SHOOT("Shoot"),
    SHOOT_ZAPPPER("ShootZappper"),
    SHOOT_XTERMINATOR("ShootXterm"),
    USE_POTION("UsePotion"),
    RUN("Run"),
    SHOW_AUTO_MAP("Automap");

    private final String label;

    ControlAction(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public static ControlAction fromString(String str) {
        if (str == null) {
            return NONE;
        }
        for (ControlAction action : values()) {
            if (action.label.equals(str)) {
                return action;
            }
        }
        return NONE;
    }
}
