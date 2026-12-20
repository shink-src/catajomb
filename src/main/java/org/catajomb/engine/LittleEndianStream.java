package org.catajomb.engine;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/**
 * Little-endian stream readers and writers matching C++ CatacombGL .sav binary serialization.
 */
public final class LittleEndianStream {
    private LittleEndianStream() {
    }

    public static int readUInt8(InputStream in) throws IOException {
        int b = in.read();
        if (b < 0) {
            throw new EOFException();
        }
        return b;
    }

    public static boolean readBoolean(InputStream in) throws IOException {
        return readUInt8(in) != 0;
    }

    public static int readUInt16(InputStream in) throws IOException {
        int b0 = readUInt8(in);
        int b1 = readUInt8(in);
        return b0 | (b1 << 8);
    }

    public static short readInt16(InputStream in) throws IOException {
        return (short) readUInt16(in);
    }

    public static int readInt32(InputStream in) throws IOException {
        int b0 = readUInt8(in);
        int b1 = readUInt8(in);
        int b2 = readUInt8(in);
        int b3 = readUInt8(in);
        return b0 | (b1 << 8) | (b2 << 16) | (b3 << 24);
    }

    public static long readUInt32(InputStream in) throws IOException {
        return Integer.toUnsignedLong(readInt32(in));
    }

    public static float readFloat(InputStream in) throws IOException {
        return Float.intBitsToFloat(readInt32(in));
    }

    public static void readUInt16Array(InputStream in, int[] dst, int count) throws IOException {
        for (int i = 0; i < count; i++) {
            dst[i] = readUInt16(in);
        }
    }

    public static void readBooleanArray(InputStream in, boolean[] dst, int count) throws IOException {
        for (int i = 0; i < count; i++) {
            dst[i] = readBoolean(in);
        }
    }

    public static void writeUInt8(OutputStream out, int value) throws IOException {
        out.write(value & 0xFF);
    }

    public static void writeBoolean(OutputStream out, boolean value) throws IOException {
        out.write(value ? 1 : 0);
    }

    public static void writeUInt16(OutputStream out, int value) throws IOException {
        out.write(value & 0xFF);
        out.write((value >>> 8) & 0xFF);
    }

    public static void writeInt32(OutputStream out, int value) throws IOException {
        out.write(value & 0xFF);
        out.write((value >>> 8) & 0xFF);
        out.write((value >>> 16) & 0xFF);
        out.write((value >>> 24) & 0xFF);
    }

    public static void writeUInt32(OutputStream out, long value) throws IOException {
        writeInt32(out, (int) value);
    }

    public static void writeFloat(OutputStream out, float value) throws IOException {
        writeInt32(out, Float.floatToRawIntBits(value));
    }

    public static void writeUInt16Array(OutputStream out, int[] src, int count) throws IOException {
        for (int i = 0; i < count; i++) {
            writeUInt16(out, src[i]);
        }
    }

    public static void writeBooleanArray(OutputStream out, boolean[] src, int count) throws IOException {
        for (int i = 0; i < count; i++) {
            writeBoolean(out, src[i]);
        }
    }
}
