package org.catajomb.engine;

/**
 * Table with widths and heights of pictures parsed from an EGAGRAPH chunk.
 */
public class PictureTable {
    private final int count;
    private final int[] width;
    private final int[] height;

    public PictureTable(FileChunk decompressedChunk) {
        this.count = (decompressedChunk != null) ? (decompressedChunk.getSize() / 4) : 0;
        if (this.count > 0) {
            this.width = new int[this.count];
            this.height = new int[this.count];
            byte[] chunk = decompressedChunk.getChunk();
            for (int i = 0; i < this.count; i++) {
                this.width[i] = BinaryUtils.readUInt16LE(chunk, i * 4) * 8;
                this.height[i] = BinaryUtils.readUInt16LE(chunk, (i * 4) + 2);
            }
        } else {
            this.width = new int[0];
            this.height = new int[0];
        }
    }

    public int getWidth(int index) {
        return (index >= 0 && index < count) ? width[index] : 0;
    }

    public int getHeight(int index) {
        return (index >= 0 && index < count) ? height[index] : 0;
    }

    public int getCount() {
        return count;
    }
}
