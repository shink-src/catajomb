package org.catajomb.engine;

/**
 * Contains a single PC speaker sound effect, as read from a chunk of the audio repository file.
 */
public class PCSound {
    private int length;
    private int priority;
    private byte[] inverseFrequency;

    public PCSound(FileChunk decompressedChunk) {
        this.length = 0;
        this.priority = 0;
        this.inverseFrequency = null;

        final int headerSize = 4 + 2;
        if (decompressedChunk != null && decompressedChunk.getSize() > headerSize) {
            byte[] data = decompressedChunk.getChunk();
            long rawLen = BinaryUtils.readUInt32LE(data, 0);
            this.priority = BinaryUtils.readUInt16LE(data, 4);
            int maxLen = decompressedChunk.getSize() - headerSize;
            this.length = (rawLen > maxLen) ? maxLen : (int) rawLen;
            this.inverseFrequency = new byte[this.length];
            System.arraycopy(data, headerSize, this.inverseFrequency, 0, this.length);
        }
    }

    public int getLength() {
        return length;
    }

    public int getPriority() {
        return priority;
    }

    public int getInverseFrequency(int index) {
        return (inverseFrequency != null && index >= 0 && index < length)
                ? (inverseFrequency[index] & 0xFF)
                : 0;
    }

    public byte[] getData() {
        return inverseFrequency;
    }
}
