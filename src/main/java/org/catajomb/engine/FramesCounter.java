package org.catajomb.engine;

public class FramesCounter {
    private long startTimestamp = 0;
    private int frameCount = 0;
    private int framesPerSecond = 0;

    public void addFrame(long timeStamp) {
        if (timeStamp >= startTimestamp + 1000) {
            if (startTimestamp != 0) {
                long deltaTime = timeStamp - startTimestamp;
                framesPerSecond = (int) ((frameCount * 1000L) / deltaTime);
            }
            frameCount = 1;
            startTimestamp = timeStamp;
        } else {
            frameCount++;
        }
    }

    public int getFramesPerSecond() {
        return framesPerSecond;
    }
}
