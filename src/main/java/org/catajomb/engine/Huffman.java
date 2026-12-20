package org.catajomb.engine;

/**
 * Huffman decompression for EGA and Audio chunks.
 */
public class Huffman {
    public record HuffmanNode(int bit0, int bit1) {
    }

    private final HuffmanNode[] table;

    public Huffman(HuffmanNode[] table) {
        this.table = new HuffmanNode[256];
        for (int i = 0; i < 256; i++) {
            this.table[i] = table[i];
        }
    }

    public FileChunk decompress(byte[] compressedChunk, int compressedOffset, int compressedSize, int decompressedSize) {
        FileChunk fileChunk = new FileChunk(decompressedSize);
        byte[] decompressedChunk = fileChunk.getChunk();

        int huffIndex = 254;
        int byteIndex = 0;
        int destIndex = 0;

        while (byteIndex < compressedSize && destIndex < decompressedSize) {
            int value = compressedChunk[compressedOffset + byteIndex] & 0xFF;

            int bitIndex = 0;
            while (bitIndex < 8 && destIndex < decompressedSize) {
                int huffValue = ((value & (1 << bitIndex)) != 0)
                        ? table[huffIndex].bit1()
                        : table[huffIndex].bit0();
                if (huffValue < 256) {
                    decompressedChunk[destIndex] = (byte) huffValue;
                    destIndex++;
                    huffIndex = 254;
                } else {
                    huffIndex = huffValue - 256;
                }
                bitIndex++;
            }
            byteIndex++;
        }

        return fileChunk;
    }

    public FileChunk decompress(byte[] compressedChunk, int compressedSize, int decompressedSize) {
        return decompress(compressedChunk, 0, compressedSize, decompressedSize);
    }
}
