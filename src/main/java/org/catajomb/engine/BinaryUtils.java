package org.catajomb.engine;

/**
 * Little-endian binary read/write utilities preserving C++ unsigned semantics.
 */
public final class BinaryUtils {
    private BinaryUtils() {
    }

    public static int readUInt8(byte[] data, int offset) {
        return data[offset] & 0xFF;
    }

    public static int readInt16LE(byte[] data, int offset) {
        return (short) ((data[offset] & 0xFF) | ((data[offset + 1] & 0xFF) << 8));
    }

    public static int readUInt16LE(byte[] data, int offset) {
        return (data[offset] & 0xFF) | ((data[offset + 1] & 0xFF) << 8);
    }

    public static int readInt32LE(byte[] data, int offset) {
        return (data[offset] & 0xFF)
                | ((data[offset + 1] & 0xFF) << 8)
                | ((data[offset + 2] & 0xFF) << 16)
                | ((data[offset + 3] & 0xFF) << 24);
    }

    public static long readUInt32LE(byte[] data, int offset) {
        return Integer.toUnsignedLong(readInt32LE(data, offset));
    }

    public static float readFloatLE(byte[] data, int offset) {
        return Float.intBitsToFloat(readInt32LE(data, offset));
    }

    public static int readUInt16BE(byte[] data, int offset) {
        return ((data[offset] & 0xFF) << 8) | (data[offset + 1] & 0xFF);
    }

    public static int readInt32BE(byte[] data, int offset) {
        return ((data[offset] & 0xFF) << 24)
                | ((data[offset + 1] & 0xFF) << 16)
                | ((data[offset + 2] & 0xFF) << 8)
                | (data[offset + 3] & 0xFF);
    }

    public static long readUInt32BE(byte[] data, int offset) {
        return Integer.toUnsignedLong(readInt32BE(data, offset));
    }

    public static void writeUInt16LE(byte[] data, int offset, int value) {
        data[offset] = (byte) (value & 0xFF);
        data[offset + 1] = (byte) ((value >>> 8) & 0xFF);
    }

    public static void writeInt32LE(byte[] data, int offset, int value) {
        data[offset] = (byte) (value & 0xFF);
        data[offset + 1] = (byte) ((value >>> 8) & 0xFF);
        data[offset + 2] = (byte) ((value >>> 16) & 0xFF);
        data[offset + 3] = (byte) ((value >>> 24) & 0xFF);
    }

    public static void writeFloatLE(byte[] data, int offset, float value) {
        writeInt32LE(data, offset, Float.floatToRawIntBits(value));
    }
}
