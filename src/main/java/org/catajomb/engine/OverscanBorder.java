package org.catajomb.engine;

/**
 * Tracks the active EGA CRT overscan border color and its expiration timestamp.
 */
public class OverscanBorder {
    private int color = EgaColor.EGA_BLACK;
    private long timeStampWhenColorIsExpired = 0L;

    public void setColor(long timeStamp, int egaSignal, long durationInMs) {
        this.color = convertEgaSignalToEgaColor(egaSignal);
        this.timeStampWhenColorIsExpired = timeStamp + durationInMs;
    }

    public int getActiveColor(long timeStamp) {
        return (timeStamp > timeStampWhenColorIsExpired) ? EgaColor.EGA_BLACK : color;
    }

    public static int getBorderWidth() {
        return 4;
    }

    public static int getBorderHeight() {
        return 3;
    }

    /**
     * Converts a 6-bit EGA signal to 4-bit Blue/Green/Red/Intensity format.
     */
    private static int convertEgaSignalToEgaColor(int egaSignal) {
        return (egaSignal & 7) | ((egaSignal & 16) >> 1);
    }
}
