package org.catajomb.engine;

/**
 * Table with properties of sprites read from an EGAGRAPH chunk.
 */
public class SpriteTable {
    private final int count;
    private final int[] width;
    private final int[] height;
    private final int[] offsetX;
    private final int[] offsetY;
    private final int[] clippingLeft;
    private final int[] clippingTop;
    private final int[] clippingRight;
    private final int[] clippingBottom;

    public SpriteTable(FileChunk decompressedChunk) {
        this.count = (decompressedChunk != null) ? (decompressedChunk.getSize() / 16) : 0;
        this.width = new int[count];
        this.height = new int[count];
        this.offsetX = new int[count];
        this.offsetY = new int[count];
        this.clippingLeft = new int[count];
        this.clippingTop = new int[count];
        this.clippingRight = new int[count];
        this.clippingBottom = new int[count];

        if (decompressedChunk != null) {
            byte[] chunk = decompressedChunk.getChunk();
            for (int i = 0; i < count; i++) {
                int base = i * 16;
                this.width[i] = BinaryUtils.readUInt16LE(chunk, base) * 8;
                this.height[i] = BinaryUtils.readUInt16LE(chunk, base + 2);
                this.offsetX[i] = BinaryUtils.readUInt16LE(chunk, base + 4);
                this.offsetY[i] = BinaryUtils.readUInt16LE(chunk, base + 6);
                this.clippingLeft[i] = BinaryUtils.readUInt16LE(chunk, base + 8);
                this.clippingTop[i] = BinaryUtils.readUInt16LE(chunk, base + 10);
                this.clippingRight[i] = BinaryUtils.readUInt16LE(chunk, base + 12);
                this.clippingBottom[i] = BinaryUtils.readUInt16LE(chunk, base + 14);
            }
        }

        if (this.count == 3) {
            // HACK: preserved from C++ for Catacomb 3D sprites
            this.width[1] = 8;
            this.height[1] = 5;
            this.width[2] = 8;
            this.height[2] = 5;
        }
    }

    public int getWidth(int index) {
        return (index >= 0 && index < count) ? width[index] : 0;
    }

    public int getHeight(int index) {
        return (index >= 0 && index < count) ? height[index] : 0;
    }

    public int getOffsetX(int index) {
        return (index >= 0 && index < count) ? offsetX[index] : 0;
    }

    public int getOffsetY(int index) {
        return (index >= 0 && index < count) ? offsetY[index] : 0;
    }

    public int getClippingLeft(int index) {
        return (index >= 0 && index < count) ? clippingLeft[index] : 0;
    }

    public int getClippingTop(int index) {
        return (index >= 0 && index < count) ? clippingTop[index] : 0;
    }

    public int getClippingRight(int index) {
        return (index >= 0 && index < count) ? clippingRight[index] : 0;
    }

    public int getClippingBottom(int index) {
        return (index >= 0 && index < count) ? clippingBottom[index] : 0;
    }

    public int getCount() {
        return count;
    }
}
