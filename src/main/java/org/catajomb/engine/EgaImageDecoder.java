package org.catajomb.engine;

/**
 * Shared EGA planar (4-plane and 5-plane masked) image decoding and texture edge padding.
 */
final class EgaImageDecoder {
    private static final int BYTES_PER_PIXEL = 4;

    private EgaImageDecoder() {
    }

    static int uploadPlanarTexture(
            IRenderer renderer,
            byte[] chunk,
            int imageWidth,
            int imageHeight,
            int textureWidth,
            int textureHeight,
            boolean masked,
            boolean color5Transparent) {
        int numberOfPlanes = masked ? 5 : 4;
        int planeSize = chunk.length / numberOfPlanes;
        int textureImageSize = textureWidth * textureHeight * BYTES_PER_PIXEL;
        if (textureImageSize < imageWidth * imageHeight * BYTES_PER_PIXEL) {
            Logging.getInstance().fatalError(
                    "Texture image of size " + textureImageSize
                            + " is too small to contain image of dimensions ("
                            + imageWidth + " x " + imageHeight + "4)");
        }

        byte[] textureImage = new byte[textureImageSize];
        decodePlanarTile(
                chunk, 0, planeSize, imageWidth, textureWidth,
                masked, color5Transparent, textureImage);
        padTextureEdges(textureImage, imageWidth, imageHeight, textureWidth, textureHeight);

        int textureId = renderer.generateTextureId();
        renderer.loadPixelDataIntoTexture(textureWidth, textureHeight, textureImage, textureId);
        return textureId;
    }

    static void decodePlanarTile(
            byte[] chunk,
            int baseOffset,
            int planeSize,
            int imageWidth,
            int textureWidth,
            boolean masked,
            boolean color5Transparent,
            byte[] outRgba) {
        for (int i = 0; i < planeSize; i++) {
            for (int j = 0; j < 8; j++) {
                int bitValue = 1 << j;
                int offset = baseOffset + i;
                boolean transparencyPlane = false;
                int planeIdx = 0;
                if (masked) {
                    transparencyPlane = ((chunk[offset] & 0xFF) & bitValue) != 0;
                    planeIdx = 1;
                }
                boolean blue = ((chunk[offset + (planeIdx * planeSize)] & 0xFF) & bitValue) != 0;
                boolean green = ((chunk[offset + ((planeIdx + 1) * planeSize)] & 0xFF) & bitValue) != 0;
                boolean red = ((chunk[offset + ((planeIdx + 2) * planeSize)] & 0xFF) & bitValue) != 0;
                boolean intensity = ((chunk[offset + ((planeIdx + 3) * planeSize)] & 0xFF) & bitValue) != 0;

                int colorIndex = (intensity ? EgaColor.EGA_DARK_GRAY : EgaColor.EGA_BLACK)
                        + (red ? EgaColor.EGA_RED : EgaColor.EGA_BLACK)
                        + (green ? EgaColor.EGA_GREEN : EgaColor.EGA_BLACK)
                        + (blue ? EgaColor.EGA_BLUE : EgaColor.EGA_BLACK);

                boolean isTransparent = masked ? transparencyPlane : (color5Transparent && colorIndex == 5);
                EgaColor.RgbColor rgb = EgaColor.egaToRgb(isTransparent ? EgaColor.EGA_BLACK : colorIndex);

                int pixelOffset = (i * 8) + 7 - j;
                int px = pixelOffset % imageWidth;
                int py = pixelOffset / imageWidth;
                int outOffset = ((py * textureWidth) + px) * BYTES_PER_PIXEL;
                outRgba[outOffset] = (byte) rgb.red();
                outRgba[outOffset + 1] = (byte) rgb.green();
                outRgba[outOffset + 2] = (byte) rgb.blue();
                outRgba[outOffset + 3] = (byte) (isTransparent ? 0 : 255);
            }
        }
    }

    private static void padTextureEdges(
            byte[] textureImage,
            int imageWidth,
            int imageHeight,
            int textureWidth,
            int textureHeight) {
        if (textureWidth > imageWidth && imageWidth > 0) {
            for (int y = 0; y < imageHeight; y++) {
                int src = ((y * textureWidth) + imageWidth - 1) * BYTES_PER_PIXEL;
                System.arraycopy(textureImage, src, textureImage, src + BYTES_PER_PIXEL, BYTES_PER_PIXEL);
            }
        }
        if (textureHeight > imageHeight && imageHeight > 0) {
            int rowStride = BYTES_PER_PIXEL * textureWidth;
            for (int x = 0; x < imageWidth; x++) {
                int src = (((imageHeight - 1) * textureWidth) + x) * BYTES_PER_PIXEL;
                System.arraycopy(textureImage, src, textureImage, src + rowStride, BYTES_PER_PIXEL);
            }
        }
    }
}
