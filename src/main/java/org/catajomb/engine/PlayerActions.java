package org.catajomb.engine;

import java.util.Arrays;

/**
 * Orchestrates player movement/firing actions and hand/charge timing.
 */
public class PlayerActions {
    private static final long NUKE_DELAY = 667L;
    private static final int MAX_BOLTS = 10;
    private static final long BOLT_INTERVAL = 150L;

    private int handHeight = 0;
    private int shotFiredHandHeight = 0;
    private long shotFiredTimeStamp = 0L;
    private boolean shotFired = false;
    private boolean boltFired = false;
    private boolean nukeFired = false;
    private long lastNukeTimeStamp = 0L;
    private long lastBoltTimeStamp = 0L;
    private long autoFireTimeStamp = 0L;
    private int boltsLeft = 0;
    private int shotPower = 0;

    private final boolean[] controlActionActive = new boolean[ControlAction.values().length];
    private final boolean[] controlActionSeenInactive = new boolean[ControlAction.values().length];

    public boolean getActionActive(ControlAction action) {
        return controlActionActive[action.ordinal()];
    }

    public void setActionActive(ControlAction action, boolean active) {
        int idx = action.ordinal();
        if (!active && !controlActionSeenInactive[idx]) {
            controlActionSeenInactive[idx] = true;
        }
        if (!active || controlActionSeenInactive[idx]) {
            controlActionActive[idx] = active;
        }
    }

    public void resetForNewLevel() {
        handHeight = 0;
        shotFired = false;
        boltFired = false;
        shotFiredTimeStamp = 0L;
        nukeFired = false;
        lastNukeTimeStamp = 0L;
        lastBoltTimeStamp = 0L;
        autoFireTimeStamp = 0L;
        boltsLeft = 0;
        shotPower = 0;
        Arrays.fill(controlActionActive, false);
        Arrays.fill(controlActionSeenInactive, false);
    }

    public int getHandHeight() {
        return handHeight;
    }

    public boolean updateShoot(long timeStamp, boolean autoFire, ManaBar manaBar) {
        boolean fireShot = false;
        shotPower = 0;
        if (controlActionActive[ControlAction.SHOOT.ordinal()]) {
            if (!shotFired && manaBar.fireShot()) {
                fireShot = true;
                shotFired = true;
                shotFiredHandHeight = handHeight;
                shotFiredTimeStamp = timeStamp;
            } else if (autoFire && shotFiredTimeStamp + 250L < timeStamp) {
                shotFired = false;
            }
            int deltaTicksSinceFire = (int) GameMath.millisecondsToTicks(timeStamp - shotFiredTimeStamp) / 2;
            handHeight = Math.min(72, shotFiredHandHeight + (deltaTicksSinceFire + 2) * 6);
        } else {
            if (shotFired) {
                shotFiredTimeStamp = timeStamp;
                shotFired = false;
            }
            int deltaTicksSinceRelease = (int) GameMath.millisecondsToTicks(timeStamp - shotFiredTimeStamp) / 2;
            if (deltaTicksSinceRelease < 60) {
                shotFiredHandHeight = handHeight;
            } else if (handHeight > 0) {
                int distanceToLower = (deltaTicksSinceRelease - 60) * 2;
                handHeight = (distanceToLower < shotFiredHandHeight) ? (shotFiredHandHeight - distanceToLower) : 0;
            }
        }
        return fireShot;
    }

    public boolean updateShootWithCharge(long timeStamp, boolean autoFire, ManaBar manaBar) {
        boolean fireShot = false;
        if (controlActionActive[ControlAction.SHOOT.ordinal()]) {
            if (!shotFired) {
                shotFired = true;
                shotFiredHandHeight = handHeight;
                shotFiredTimeStamp = timeStamp;
            }
            if (autoFire && autoFireTimeStamp + 250L < timeStamp && manaBar.fireShot()) {
                fireShot = true;
                autoFireTimeStamp = timeStamp;
            }
            int deltaTicksSincePress = (int) GameMath.millisecondsToTicks(timeStamp - shotFiredTimeStamp) / 2;
            shotPower = Math.min(56, deltaTicksSincePress);
            handHeight = Math.min(72, shotFiredHandHeight + (deltaTicksSincePress + 2) * 6);
        } else {
            if (shotFired) {
                shotFired = false;
                shotFiredTimeStamp = timeStamp;
                shotFiredHandHeight = handHeight;
                if ((!autoFire || shotPower == 56) && manaBar.fireShot()) {
                    fireShot = true;
                }
            } else {
                shotPower = 0;
                int deltaTicksSinceRelease = (int) GameMath.millisecondsToTicks(timeStamp - shotFiredTimeStamp) / 2;
                if (deltaTicksSinceRelease >= 60 && handHeight > 0) {
                    int distanceToLower = (deltaTicksSinceRelease - 60) * 2;
                    handHeight = (distanceToLower < shotFiredHandHeight) ? (shotFiredHandHeight - distanceToLower) : 0;
                }
            }
        }
        return fireShot;
    }

    public boolean isReadyToShootBolt(long timeStamp) {
        boolean fireShot = false;
        if (controlActionActive[ControlAction.SHOOT_ZAPPPER.ordinal()]) {
            if (!boltFired && boltsLeft == 0) {
                boltFired = true;
                fireShot = true;
            }
        } else {
            boltFired = false;
        }
        return fireShot;
    }

    public void shootBolt(long timeStamp) {
        boltsLeft = MAX_BOLTS;
    }

    public boolean updateContinueBolt(long timeStamp) {
        if (boltsLeft > 0 && lastBoltTimeStamp + BOLT_INTERVAL < timeStamp) {
            boltsLeft--;
            lastBoltTimeStamp = timeStamp;
            return true;
        }
        return false;
    }

    public boolean updateShootNuke(long timeStamp) {
        boolean fireShot = false;
        if (controlActionActive[ControlAction.SHOOT_XTERMINATOR.ordinal()]) {
            if (!nukeFired && lastNukeTimeStamp + NUKE_DELAY < timeStamp) {
                fireShot = true;
                nukeFired = true;
                lastNukeTimeStamp = timeStamp;
            }
        } else {
            nukeFired = false;
        }
        return fireShot;
    }

    public String getStatusMessage() {
        if (shotFired) {
            return "Magick Missile";
        } else if (boltFired) {
            return "Zapper";
        } else if (nukeFired) {
            return "Xterminator";
        } else if (controlActionActive[ControlAction.MOVE_FORWARD.ordinal()]) {
            return "Advancing";
        } else if (controlActionActive[ControlAction.MOVE_BACKWARD.ordinal()]) {
            return "Retreating";
        } else if (controlActionActive[ControlAction.TURN_LEFT.ordinal()]
                || controlActionActive[ControlAction.TURN_RIGHT.ordinal()]) {
            return controlActionActive[ControlAction.QUICK_TURN.ordinal()] ? "Quick Turning" : "Turning";
        } else if (controlActionActive[ControlAction.STRAFE_LEFT.ordinal()]
                || controlActionActive[ControlAction.STRAFE_RIGHT.ordinal()]) {
            return "Sidestepping";
        } else {
            return "Viewing";
        }
    }

    public int getShotPower() {
        return shotPower;
    }
}
