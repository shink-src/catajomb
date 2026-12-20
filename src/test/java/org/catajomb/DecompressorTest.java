package org.catajomb;

import org.catajomb.engine.BinaryUtils;
import org.catajomb.engine.Decompressor;
import org.catajomb.engine.FileChunk;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DecompressorTest {
    private static void checkChunkContainsExpectedData(FileChunk fileChunk, int[] expectedData) {
        assertEquals(expectedData.length * 2, fileChunk.getSize());
        byte[] chunkBytes = fileChunk.getChunk();
        for (int i = 0; i < expectedData.length; i++) {
            assertEquals(expectedData[i] & 0xFFFF, BinaryUtils.readUInt16LE(chunkBytes, i * 2));
        }
    }

    @Test
    void whenDecompressingAndRLEWDataIsUncompressedThenDataIsUnchanged() {
        int[] compressedData = { 0x1234, 0x5678, 0x90ab };
        FileChunk fileChunk = Decompressor.rlewDecompress(compressedData, compressedData.length, compressedData.length, 0xabcd);
        checkChunkContainsExpectedData(fileChunk, new int[] { 0x1234, 0x5678, 0x90ab });
    }

    @Test
    void whenDecompressingAndRLEWDataIsCompressedThenDataIsDecompressed() {
        int[] compressedData = { 0xabcd, 0x0004, 0x1234, 0xabcd, 0x0003, 0x5678 };
        FileChunk fileChunk = Decompressor.rlewDecompress(compressedData, compressedData.length, 7, 0xabcd);
        checkChunkContainsExpectedData(fileChunk, new int[] { 0x1234, 0x1234, 0x1234, 0x1234, 0x5678, 0x5678, 0x5678 });
    }

    @Test
    void whenDecompressingAndRLEWDataIsSpecialTagThenDataIsSpecialTag() {
        int[] compressedData = { 0xabcd, 0x0001, 0xabcd };
        FileChunk fileChunk = Decompressor.rlewDecompress(compressedData, compressedData.length, 1, 0xabcd);
        checkChunkContainsExpectedData(fileChunk, new int[] { 0xabcd });
    }

    @Test
    void whenDecompressingAndRLEWDataDoesNotFillUpDecompressedSizeThenDataIsFitted() {
        int[] compressedData = { 0x5678, 0xabcd, 0x0002, 0x1234 };
        FileChunk fileChunk = Decompressor.rlewDecompress(compressedData, compressedData.length, 10, 0xabcd);
        checkChunkContainsExpectedData(fileChunk, new int[] { 0x5678, 0x1234, 0x1234 });
    }

    @Test
    void whenDecompressingAndRLEWDataIsUncompressedAndDoesNotFitDecompressedSizeThenDataIsTruncated() {
        int[] compressedData = { 0x1234, 0x5678, 0x90ab, 0xcdef };
        FileChunk fileChunk = Decompressor.rlewDecompress(compressedData, compressedData.length, 2, 0xabcd);
        checkChunkContainsExpectedData(fileChunk, new int[] { 0x1234, 0x5678 });
    }

    @Test
    void whenDecompressingAndRLEWDataIsCompressedAndDoesNotFitDecompressedSizeThenDataIsTruncated() {
        int[] compressedData = { 0xabcd, 0x0002, 0x1234, 0xabcd, 0x0003, 0x5678, 0xabcd, 0x0004, 0x90ab };
        FileChunk fileChunk = Decompressor.rlewDecompress(compressedData, compressedData.length, 5, 0xabcd);
        checkChunkContainsExpectedData(fileChunk, new int[] { 0x1234, 0x1234, 0x5678, 0x5678, 0x5678 });
    }

    @Test
    void whenDecompressingAndRLEWDataEndsWithASpecialTagThenSpecialTagIsIgnored() {
        int[] compressedData = { 0xabcd, 0x0003, 0x1234, 0xabcd };
        FileChunk fileChunk = Decompressor.rlewDecompress(compressedData, compressedData.length, 10, 0xabcd);
        checkChunkContainsExpectedData(fileChunk, new int[] { 0x1234, 0x1234, 0x1234 });
    }

    @Test
    void whenDecompressingAndRLEWDataEndsWithRunLengthThenRunLengthIsIgnored() {
        int[] compressedData = { 0xabcd, 0x0004, 0x5678, 0xabcd, 0x0002 };
        FileChunk fileChunk = Decompressor.rlewDecompress(compressedData, compressedData.length, 10, 0xabcd);
        checkChunkContainsExpectedData(fileChunk, new int[] { 0x5678, 0x5678, 0x5678, 0x5678 });
    }

    @Test
    void whenDecompressingAndRLEWDataEndsWithTooLongStringThenStringIsTruncated() {
        int[] compressedData = { 0xabcd, 0x0003, 0x1234, 0xabcd, 0x00FF, 0x5678 };
        FileChunk fileChunk = Decompressor.rlewDecompress(compressedData, compressedData.length, 8, 0xabcd);
        checkChunkContainsExpectedData(fileChunk, new int[] { 0x1234, 0x1234, 0x1234, 0x5678, 0x5678, 0x5678, 0x5678, 0x5678 });
    }
}
