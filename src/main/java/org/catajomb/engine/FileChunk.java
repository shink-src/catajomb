package org.catajomb.engine;

/**
 * Stores a fixed amount of bytes in memory.
 */
public class FileChunk {
    private final byte[] chunk;

    public FileChunk(int size) {
        this.chunk = new byte[size];
    }

    public FileChunk(byte[] data) {
        this.chunk = data != null ? data : new byte[0];
    }

    public int getSize() {
        return chunk.length;
    }

    public byte[] getChunk() {
        return chunk;
    }
}
