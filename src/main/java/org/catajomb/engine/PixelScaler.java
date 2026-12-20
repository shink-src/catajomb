package org.catajomb.engine;

/**
 * Pure-Java pixel-art upscaler implementing the EPX / AdvMAME Scale2x algorithm
 * (and Scale4x as two consecutive Scale2x passes) on 32-bit RGBA pixel buffers.
 */
public final class PixelScaler {
    private PixelScaler() {
    }

    public static byte[] scale2x(byte[] rgba, int width, int height) {
        int[] src = unpackRgba(rgba, width, height);
        int[] dst = scale2xPixels(src, width, height);
        return packRgba(dst);
    }

    public static byte[] scale4x(byte[] rgba, int width, int height) {
        int[] src = unpackRgba(rgba, width, height);
        int[] pass1 = scale2xPixels(src, width, height);
        int[] pass2 = scale2xPixels(pass1, width * 2, height * 2);
        return packRgba(pass2);
    }

    public static byte[] upscale(byte[] rgba, int width, int height, int scaleFactor) {
        validateInput(rgba, width, height);
        return switch (scaleFactor) {
            case 1 -> rgba;
            case 2 -> scale2x(rgba, width, height);
            case 4 -> scale4x(rgba, width, height);
            default -> throw new IllegalArgumentException("Unsupported scale factor: " + scaleFactor);
        };
    }

    private static void validateInput(byte[] rgba, int width, int height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Invalid image dimensions: " + width + "x" + height);
        }
        long requiredBytes = (long) width * height * 4L;
        if (rgba == null || rgba.length < requiredBytes) {
            throw new IllegalArgumentException(
                    "RGBA buffer too small: expected at least " + requiredBytes + " bytes");
        }
    }

    private static int[] unpackRgba(byte[] rgba, int width, int height) {
        validateInput(rgba, width, height);
        int count = width * height;
        int[] pixels = new int[count];
        for (int i = 0, offset = 0; i < count; i++, offset += 4) {
            int r = rgba[offset] & 0xFF;
            int g = rgba[offset + 1] & 0xFF;
            int b = rgba[offset + 2] & 0xFF;
            int a = rgba[offset + 3] & 0xFF;
            pixels[i] = (r << 24) | (g << 16) | (b << 8) | a;
        }
        return pixels;
    }

    private static byte[] packRgba(int[] pixels) {
        byte[] rgba = new byte[pixels.length * 4];
        for (int i = 0, offset = 0; i < pixels.length; i++, offset += 4) {
            int p = pixels[i];
            rgba[offset] = (byte) ((p >>> 24) & 0xFF);
            rgba[offset + 1] = (byte) ((p >>> 16) & 0xFF);
            rgba[offset + 2] = (byte) ((p >>> 8) & 0xFF);
            rgba[offset + 3] = (byte) (p & 0xFF);
        }
        return rgba;
    }

    private static int[] scale2xPixels(int[] src, int width, int height) {
        int outWidth = width * 2;
        int[] dst = new int[outWidth * height * 2];

        for (int y = 0; y < height; y++) {
            int yUp = (y > 0) ? y - 1 : 0;
            int yDown = (y + 1 < height) ? y + 1 : height - 1;
            int row = y * width;
            int rowUp = yUp * width;
            int rowDown = yDown * width;
            int dstRowTop = (y * 2) * outWidth;
            int dstRowBottom = dstRowTop + outWidth;

            for (int x = 0; x < width; x++) {
                int xLeft = (x > 0) ? x - 1 : 0;
                int xRight = (x + 1 < width) ? x + 1 : width - 1;

                int b = src[rowUp + x];
                int d = src[row + xLeft];
                int e = src[row + x];
                int f = src[row + xRight];
                int h = src[rowDown + x];

                int e0;
                int e1;
                int e2;
                int e3;
                if (b != h && d != f) {
                    e0 = (d == b) ? d : e;
                    e1 = (b == f) ? f : e;
                    e2 = (d == h) ? d : e;
                    e3 = (h == f) ? f : e;
                } else {
                    e0 = e;
                    e1 = e;
                    e2 = e;
                    e3 = e;
                }

                int dstX = x * 2;
                dst[dstRowTop + dstX] = e0;
                dst[dstRowTop + dstX + 1] = e1;
                dst[dstRowBottom + dstX] = e2;
                dst[dstRowBottom + dstX + 1] = e3;
            }
        }
        return dst;
    }
}
