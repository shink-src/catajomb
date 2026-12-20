package org.catajomb.engine;

/**
 * Monotonic millisecond clock replacing SDL_GetTicks().
 */
public final class Clock {
    private static final long START_NANOS = System.nanoTime();

    private Clock() {
    }

    public static long getTicks() {
        return (System.nanoTime() - START_NANOS) / 1_000_000L;
    }
}
