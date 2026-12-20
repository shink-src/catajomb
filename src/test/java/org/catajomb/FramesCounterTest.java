package org.catajomb;

import org.catajomb.engine.FramesCounter;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FramesCounterTest {
    @Test
    void zeroFpsWhenNoFramesAdded() {
        FramesCounter framesCounter = new FramesCounter();
        assertEquals(0, framesCounter.getFramesPerSecond());
    }

    @Test
    void zeroFpsWhenNotASingleSecondHasPassed() {
        FramesCounter framesCounter = new FramesCounter();
        framesCounter.addFrame(1000L);
        framesCounter.addFrame(1999L);
        assertEquals(0, framesCounter.getFramesPerSecond());
    }

    @Test
    void twoFpsWhenTwoFramesAddedInPastSecond() {
        FramesCounter framesCounter = new FramesCounter();
        framesCounter.addFrame(2000L);
        framesCounter.addFrame(2500L);
        framesCounter.addFrame(3000L);
        assertEquals(2, framesCounter.getFramesPerSecond());
    }
}
