package org.catajomb.engine;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Loads an IFF ILBM shape picture from a SHP??.ABS file (COMP=LZW or CMP1=LZH).
 */
public class Shape {
    private final IRenderer renderer;
    private int offsetX = 0;
    private int offsetY = 0;
    private Picture picture = null;

    public Shape(IRenderer renderer) {
        this.renderer = renderer;
    }

    private static byte[] decompressDataFromFile(Path sourceFile) {
        byte[] raw;
        try {
            if (!Files.exists(sourceFile)) {
                return null;
            }
            raw = Files.readAllBytes(sourceFile);
        } catch (IOException e) {
            return null;
        }
        if (raw.length < 8) {
            return null;
        }

        String shapeType = new String(raw, 0, 4, StandardCharsets.US_ASCII);
        boolean isComp = "COMP".equals(shapeType);
        boolean isCmp1 = "CMP1".equals(shapeType);
        if (!isComp && !isCmp1) {
            Logging.getInstance().addLogMessage("Unrecognized shape type: " + shapeType);
            return null;
        }

        int pos = 4;
        if (isCmp1) {
            int compType = BinaryUtils.readUInt16LE(raw, pos);
            pos += 2;
            if (compType != 2) {
                Logging.getInstance().addLogMessage("Unrecognized compression type: " + compType);
                return null;
            }
        }

        int decompressedLength = (int) BinaryUtils.readUInt32LE(raw, pos);
        pos += 4;
        int compressedLength;
        if (isCmp1) {
            compressedLength = (int) BinaryUtils.readUInt32LE(raw, pos);
            pos += 4;
        } else {
            compressedLength = raw.length - 8;
        }

        byte[] compressed = new byte[Math.max(0, Math.min(compressedLength, raw.length - pos))];
        System.arraycopy(raw, pos, compressed, 0, compressed.length);
        byte[] decompressed = new byte[decompressedLength];
        if (isCmp1) {
            Decompressor.lzhDecompress(compressed, decompressed, decompressedLength, compressed.length);
        } else {
            Decompressor.lzwDecompress(compressed, decompressed, decompressedLength, compressed.length);
        }
        return decompressed;
    }

    private static boolean cmpChunk(byte[] ptr, int offset, String name) {
        return offset + 4 <= ptr.length
                && ptr[offset] == (byte) name.charAt(0)
                && ptr[offset + 1] == (byte) name.charAt(1)
                && ptr[offset + 2] == (byte) name.charAt(2)
                && ptr[offset + 3] == (byte) name.charAt(3);
    }

    public boolean loadFromFile(Path filename) {
        byte[] decompressed = decompressDataFromFile(filename);
        if (decompressed == null) {
            return false;
        }

        byte[] bodyData = null;
        int bytesPerRow = 0;
        int width = 0;
        int height = 0;
        int numberOfPlanes = 0;
        int compressed = 0;

        int pos = 0;
        if (cmpChunk(decompressed, pos, "FORM")) {
            pos += 4;
            int fileLen = BinaryUtils.readInt32BE(decompressed, pos);
            pos += 4;
            if (cmpChunk(decompressed, pos, "ILBM")) {
                pos += 4;
                while (fileLen > 0 && pos + 8 <= decompressed.length) {
                    int chunkLen = BinaryUtils.readInt32BE(decompressed, pos + 4);
                    chunkLen = (chunkLen + 1) & 0xFFFFFFFE;
                    if (cmpChunk(decompressed, pos, "BMHD")) {
                        pos += 8;
                        width = BinaryUtils.readUInt16BE(decompressed, pos);
                        height = BinaryUtils.readUInt16BE(decompressed, pos + 2);
                        offsetX = BinaryUtils.readUInt16BE(decompressed, pos + 4);
                        offsetY = BinaryUtils.readUInt16BE(decompressed, pos + 6);
                        numberOfPlanes = decompressed[pos + 8] & 0xFF;
                        if (numberOfPlanes != 4) {
                            Logging.getInstance().fatalError("Failed to read shape " + filename
                                    + ": number of planes is " + numberOfPlanes + "; expected: 4");
                        }
                        compressed = decompressed[pos + 10] & 0xFF;
                        pos += chunkLen;
                    } else if (cmpChunk(decompressed, pos, "BODY")) {
                        pos += 4;
                        int dataSize = BinaryUtils.readInt32BE(decompressed, pos);
                        pos += 4;
                        if (fileLen < dataSize) {
                            Logging.getInstance().addLogMessage("Failed to read shape " + filename
                                    + ": body reports data size of " + dataSize + " bytes, but only "
                                    + fileLen + " bytes remaining in the file");
                        }
                        bytesPerRow = (width + 7) >> 3;
                        int copyLen = Math.min(dataSize, Math.max(0, decompressed.length - pos));
                        bodyData = new byte[copyLen];
                        System.arraycopy(decompressed, pos, bodyData, 0, copyLen);
                        break;
                    } else {
                        pos += chunkLen + 8;
                    }
                    fileLen -= chunkLen + 8;
                }
            }
        }

        if (bodyData == null) {
            Logging.getInstance().addLogMessage("Failed to read shape " + filename + ": body not found");
            return true;
        }

        byte[] chunk = new byte[bytesPerRow * numberOfPlanes * height];
        boolean notWordAligned = (bytesPerRow & 1) != 0;
        int srcPos = 0;
        int planeSize = bytesPerRow * height;

        for (int currentRow = 0; currentRow < height; currentRow++) {
            for (int currentPlane = 0; currentPlane < numberOfPlanes; currentPlane++) {
                int offset = 0;
                int remainingBytesInRow = ((bytesPerRow + 1) >> 1) << 1;
                while (remainingBytesInRow > 0) {
                    int n;
                    if (compressed != 0) {
                        n = bodyData[srcPos++]; // signed byte
                    } else {
                        n = remainingBytesInRow - 1;
                    }

                    if (n < 0) {
                        if (n != -128) {
                            n = (-n) + 1;
                            remainingBytesInRow -= n;
                            byte rep = bodyData[srcPos++];
                            if (remainingBytesInRow == 0 && notWordAligned) {
                                n--;
                            }
                            while (n-- > 0) {
                                chunk[(planeSize * currentPlane) + (currentRow * bytesPerRow) + offset] = rep;
                                offset++;
                            }
                        } else {
                            remainingBytesInRow--;
                        }
                    } else {
                        n++;
                        remainingBytesInRow -= n;
                        if (remainingBytesInRow == 0 && notWordAligned) {
                            n--;
                        }
                        while (n-- > 0) {
                            chunk[(planeSize * currentPlane) + (currentRow * bytesPerRow) + offset] = bodyData[srcPos++];
                            offset++;
                        }
                        if (remainingBytesInRow == 0 && notWordAligned) {
                            srcPos++;
                        }
                    }
                }
            }
        }

        int imageWidth = bytesPerRow * numberOfPlanes * 2;
        int textureWidth = Uint16Utility.nearestPowerOfTwo(imageWidth);
        int textureHeight = Uint16Utility.nearestPowerOfTwo(height);
        int textureId = EgaImageDecoder.uploadPlanarTexture(
                renderer, chunk, imageWidth, height, textureWidth, textureHeight, false, false);
        this.picture = new Picture(textureId, imageWidth, height, textureWidth, textureHeight);
        return true;
    }

    public int getOffsetX() {
        return offsetX;
    }

    public int getOffsetY() {
        return offsetY;
    }

    public Picture getPicture() {
        return picture;
    }
}
