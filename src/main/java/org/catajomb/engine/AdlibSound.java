package org.catajomb.engine;

/**
 * Contains a single AdLib sound effect, as read from a chunk of the audio repository file.
 */
public class AdlibSound {
    private int length;
    private int priority;
    private final byte[] instruments = new byte[16];
    private int octave;
    private byte[] data;

    public AdlibSound() {
        this.length = 0;
        this.priority = 0;
        this.octave = 0;
        this.data = null;
    }

    public AdlibSound(FileChunk decompressedChunk) {
        this();
        final int headerSize = 4 + 2 + 16 + 1;
        if (decompressedChunk != null && decompressedChunk.getSize() > headerSize) {
            byte[] decompressedData = decompressedChunk.getChunk();
            long rawLen = BinaryUtils.readUInt32LE(decompressedData, 0);
            int maxLen = decompressedChunk.getSize() - headerSize;
            this.length = (rawLen > maxLen) ? maxLen : (int) rawLen;
            this.priority = BinaryUtils.readUInt16LE(decompressedData, 4);
            System.arraycopy(decompressedData, 6, this.instruments, 0, 16);
            this.octave = decompressedData[22] & 0xFF;
            this.data = new byte[this.length];
            System.arraycopy(decompressedData, headerSize, this.data, 0, this.length);
        }
    }

    public int getLength() {
        return length;
    }

    public int getPriority() {
        return priority;
    }

    public byte[] getInstruments() {
        return instruments;
    }

    public int getOctave() {
        return octave;
    }

    public byte[] getData() {
        return data;
    }

    public int getMChar() {
        return instruments[0] & 0xFF;
    }

    public int getCChar() {
        return instruments[1] & 0xFF;
    }

    public int getMScale() {
        return instruments[2] & 0xFF;
    }

    public int getCScale() {
        return instruments[3] & 0xFF;
    }

    public int getMAttack() {
        return instruments[4] & 0xFF;
    }

    public int getCAttack() {
        return instruments[5] & 0xFF;
    }

    public int getMSus() {
        return instruments[6] & 0xFF;
    }

    public int getCSus() {
        return instruments[7] & 0xFF;
    }

    public int getMWave() {
        return instruments[8] & 0xFF;
    }

    public int getCWave() {
        return instruments[9] & 0xFF;
    }
}
