package org.catajomb.engine;

/**
 * Combines multiple RGBA images of the same size into a single power-of-two texture.
 */
public class TextureAtlas {
    private static final int BYTES_PER_PIXEL = 4;

    private final int textureId;
    private final int imageWidth;
    private final int imageHeight;
    private final int numberOfColumns;
    private final int numberOfRows;
    private final int imageSpacingX;
    private final int imageSpacingY;
    private final int textureWidth;
    private final int textureHeight;
    private final float imageRelativeWidth;
    private final float imageRelativeHeight;
    private final byte[] texturePixelData;

    public TextureAtlas(
            int textureId,
            int imageWidth,
            int imageHeight,
            int numberOfColumns,
            int numberOfRows,
            int imageSpacingX,
            int imageSpacingY) {
        this.textureId = textureId;
        this.imageWidth = imageWidth;
        this.imageHeight = imageHeight;
        this.numberOfColumns = numberOfColumns;
        this.numberOfRows = numberOfRows;
        this.imageSpacingX = imageSpacingX;
        this.imageSpacingY = imageSpacingY;
        this.textureWidth = calculateTextureWidth(imageWidth, numberOfColumns, imageSpacingX);
        this.textureHeight = calculateTextureHeight(imageHeight, numberOfRows, imageSpacingY);
        this.imageRelativeWidth = (float) imageWidth / (float) this.textureWidth;
        this.imageRelativeHeight = (float) imageHeight / (float) this.textureHeight;
        this.texturePixelData = new byte[this.textureWidth * this.textureHeight * BYTES_PER_PIXEL];
    }

    private static int calculateTextureWidth(int imageWidth, int numberOfColumns, int imageSpacingX) {
        int totalRequiredWidth = (imageWidth * numberOfColumns) + (imageSpacingX * (numberOfColumns - 1));
        return Uint16Utility.nearestPowerOfTwo(totalRequiredWidth);
    }

    private static int calculateTextureHeight(int imageHeight, int numberOfRows, int imageSpacingY) {
        int totalRequiredHeight = (imageHeight * numberOfRows) + (imageSpacingY * (numberOfRows - 1));
        return Uint16Utility.nearestPowerOfTwo(totalRequiredHeight);
    }

    private int calculateOffsetInPixelsX(int imageIndex) {
        int column = imageIndex % numberOfColumns;
        return column * (imageWidth + imageSpacingX);
    }

    private int calculateOffsetInPixelsY(int imageIndex) {
        int row = imageIndex / numberOfColumns;
        return row * (imageHeight + imageSpacingY);
    }

    public int getTextureId() {
        return textureId;
    }

    public void storeImage(int imageIndex, byte[] pixelData) {
        int offsetInPixelsX = calculateOffsetInPixelsX(imageIndex);
        int offsetInPixelsY = calculateOffsetInPixelsY(imageIndex);
        int rowBytes = imageWidth * BYTES_PER_PIXEL;
        int strideBytes = textureWidth * BYTES_PER_PIXEL;

        for (int rowIndex = 0; rowIndex < imageHeight; rowIndex++) {
            int srcPos = rowIndex * rowBytes;
            int dstPos = ((offsetInPixelsY + rowIndex) * textureWidth + offsetInPixelsX) * BYTES_PER_PIXEL;
            System.arraycopy(pixelData, srcPos, texturePixelData, dstPos, rowBytes);
        }

        if (offsetInPixelsX > 0 && imageSpacingX > 1) {
            for (int rowIndex = 0; rowIndex < imageHeight; rowIndex++) {
                int dst = ((offsetInPixelsY + rowIndex) * textureWidth + offsetInPixelsX - 1) * BYTES_PER_PIXEL;
                System.arraycopy(texturePixelData, dst + BYTES_PER_PIXEL, texturePixelData, dst, BYTES_PER_PIXEL);
            }
        }

        if (offsetInPixelsX + imageWidth < textureWidth && imageSpacingX > 1) {
            for (int rowIndex = 0; rowIndex < imageHeight; rowIndex++) {
                int base = ((offsetInPixelsY + rowIndex) * textureWidth + offsetInPixelsX) * BYTES_PER_PIXEL;
                System.arraycopy(texturePixelData, base + (imageWidth - 1) * BYTES_PER_PIXEL,
                        texturePixelData, base + rowBytes, BYTES_PER_PIXEL);
            }
        }

        if (offsetInPixelsY > 0 && imageSpacingY > 1) {
            for (int columnIndex = 0; columnIndex < imageWidth; columnIndex++) {
                int dst = ((offsetInPixelsY - 1) * textureWidth + offsetInPixelsX + columnIndex) * BYTES_PER_PIXEL;
                System.arraycopy(texturePixelData, dst + strideBytes, texturePixelData, dst, BYTES_PER_PIXEL);
            }
        }

        if (offsetInPixelsY + imageHeight < textureHeight && imageSpacingY > 1) {
            for (int columnIndex = 0; columnIndex < imageWidth; columnIndex++) {
                int src = ((offsetInPixelsY + imageHeight - 1) * textureWidth + offsetInPixelsX + columnIndex) * BYTES_PER_PIXEL;
                System.arraycopy(texturePixelData, src, texturePixelData, src + strideBytes, BYTES_PER_PIXEL);
            }
        }
    }

    public int getImageWidth() {
        return imageWidth;
    }

    public int getImageHeight() {
        return imageHeight;
    }

    public float getImageRelativeOffsetX(int imageIndex) {
        return (float) calculateOffsetInPixelsX(imageIndex) / (float) textureWidth;
    }

    public float getImageRelativeOffsetY(int imageIndex) {
        return (float) calculateOffsetInPixelsY(imageIndex) / (float) textureHeight;
    }

    public float getImageRelativeWidth() {
        return imageRelativeWidth;
    }

    public float getImageRelativeHeight() {
        return imageRelativeHeight;
    }

    public int getTextureWidth() {
        return textureWidth;
    }

    public int getTextureHeight() {
        return textureHeight;
    }

    public byte[] getTexturePixelData() {
        return texturePixelData;
    }
}
