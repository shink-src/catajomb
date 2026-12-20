package org.catajomb.engine;

public final class GameMath {
    public static final int TICKS_PER_SECOND = 70;
    public static final int MILLISECONDS_PER_SECOND = 1000;

    private GameMath() {
    }

    public static long ticksToMilliseconds(long ticks) {
        return (ticks * MILLISECONDS_PER_SECOND) / TICKS_PER_SECOND;
    }

    public static float millisecondsToTicks(long milliseconds) {
        return (float) (milliseconds * TICKS_PER_SECOND) / (float) MILLISECONDS_PER_SECOND;
    }

    public static float degreesToRadians(float degrees) {
        return (float) ((degrees * Math.PI) / 180.0);
    }
}
