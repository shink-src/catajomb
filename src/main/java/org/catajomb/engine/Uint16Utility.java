package org.catajomb.engine;

/**
 * 16-bit unsigned integer helpers matching Uint16Utility.h.
 */
public final class Uint16Utility {
    private Uint16Utility() {
    }

    public static int swap(int inputValue) {
        int val = inputValue & 0xFFFF;
        return ((val << 8) | (val >>> 8)) & 0xFFFF;
    }

    public static int nearestPowerOfTwo(int inputValue) {
        int maxPowerOfTwo = 1 << 15;
        int val = inputValue & 0xFFFF;
        int powerOfTwo = 1;
        while (powerOfTwo < val && powerOfTwo < maxPowerOfTwo) {
            powerOfTwo *= 2;
        }
        return powerOfTwo;
    }
}
