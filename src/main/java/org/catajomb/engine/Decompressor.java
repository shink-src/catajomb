package org.catajomb.engine;

import java.util.Arrays;

/**
 * Decompression routines (LZH, LZW, RLEW, Carmack) ported faithfully from Decompressor.cpp.
 */
public final class Decompressor {
    private static final int F = 30;
    private static final int THRESHOLD = 2;
    private static final int N_CHAR = 256 - THRESHOLD + F;
    private static final int TABLE_SIZE = N_CHAR * 2 - 1;
    private static final int ROOT_POSITION = TABLE_SIZE - 1;

    private static final int[] D_CODE = {
            0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00,
            0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00,
            0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00,
            0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00,
            0x01, 0x01, 0x01, 0x01, 0x01, 0x01, 0x01, 0x01,
            0x01, 0x01, 0x01, 0x01, 0x01, 0x01, 0x01, 0x01,
            0x02, 0x02, 0x02, 0x02, 0x02, 0x02, 0x02, 0x02,
            0x02, 0x02, 0x02, 0x02, 0x02, 0x02, 0x02, 0x02,
            0x03, 0x03, 0x03, 0x03, 0x03, 0x03, 0x03, 0x03,
            0x03, 0x03, 0x03, 0x03, 0x03, 0x03, 0x03, 0x03,
            0x04, 0x04, 0x04, 0x04, 0x04, 0x04, 0x04, 0x04,
            0x05, 0x05, 0x05, 0x05, 0x05, 0x05, 0x05, 0x05,
            0x06, 0x06, 0x06, 0x06, 0x06, 0x06, 0x06, 0x06,
            0x07, 0x07, 0x07, 0x07, 0x07, 0x07, 0x07, 0x07,
            0x08, 0x08, 0x08, 0x08, 0x08, 0x08, 0x08, 0x08,
            0x09, 0x09, 0x09, 0x09, 0x09, 0x09, 0x09, 0x09,
            0x0A, 0x0A, 0x0A, 0x0A, 0x0A, 0x0A, 0x0A, 0x0A,
            0x0B, 0x0B, 0x0B, 0x0B, 0x0B, 0x0B, 0x0B, 0x0B,
            0x0C, 0x0C, 0x0C, 0x0C, 0x0D, 0x0D, 0x0D, 0x0D,
            0x0E, 0x0E, 0x0E, 0x0E, 0x0F, 0x0F, 0x0F, 0x0F,
            0x10, 0x10, 0x10, 0x10, 0x11, 0x11, 0x11, 0x11,
            0x12, 0x12, 0x12, 0x12, 0x13, 0x13, 0x13, 0x13,
            0x14, 0x14, 0x14, 0x14, 0x15, 0x15, 0x15, 0x15,
            0x16, 0x16, 0x16, 0x16, 0x17, 0x17, 0x17, 0x17,
            0x18, 0x18, 0x19, 0x19, 0x1A, 0x1A, 0x1B, 0x1B,
            0x1C, 0x1C, 0x1D, 0x1D, 0x1E, 0x1E, 0x1F, 0x1F,
            0x20, 0x20, 0x21, 0x21, 0x22, 0x22, 0x23, 0x23,
            0x24, 0x24, 0x25, 0x25, 0x26, 0x26, 0x27, 0x27,
            0x28, 0x28, 0x29, 0x29, 0x2A, 0x2A, 0x2B, 0x2B,
            0x2C, 0x2C, 0x2D, 0x2D, 0x2E, 0x2E, 0x2F, 0x2F,
            0x30, 0x31, 0x32, 0x33, 0x34, 0x35, 0x36, 0x37,
            0x38, 0x39, 0x3A, 0x3B, 0x3C, 0x3D, 0x3E, 0x3F
    };

    private static final int[] D_LEN = {
            0x03, 0x03, 0x03, 0x03, 0x03, 0x03, 0x03, 0x03,
            0x03, 0x03, 0x03, 0x03, 0x03, 0x03, 0x03, 0x03,
            0x03, 0x03, 0x03, 0x03, 0x03, 0x03, 0x03, 0x03,
            0x03, 0x03, 0x03, 0x03, 0x03, 0x03, 0x03, 0x03,
            0x04, 0x04, 0x04, 0x04, 0x04, 0x04, 0x04, 0x04,
            0x04, 0x04, 0x04, 0x04, 0x04, 0x04, 0x04, 0x04,
            0x04, 0x04, 0x04, 0x04, 0x04, 0x04, 0x04, 0x04,
            0x04, 0x04, 0x04, 0x04, 0x04, 0x04, 0x04, 0x04,
            0x04, 0x04, 0x04, 0x04, 0x04, 0x04, 0x04, 0x04,
            0x04, 0x04, 0x04, 0x04, 0x04, 0x04, 0x04, 0x04,
            0x05, 0x05, 0x05, 0x05, 0x05, 0x05, 0x05, 0x05,
            0x05, 0x05, 0x05, 0x05, 0x05, 0x05, 0x05, 0x05,
            0x05, 0x05, 0x05, 0x05, 0x05, 0x05, 0x05, 0x05,
            0x05, 0x05, 0x05, 0x05, 0x05, 0x05, 0x05, 0x05,
            0x05, 0x05, 0x05, 0x05, 0x05, 0x05, 0x05, 0x05,
            0x05, 0x05, 0x05, 0x05, 0x05, 0x05, 0x05, 0x05,
            0x05, 0x05, 0x05, 0x05, 0x05, 0x05, 0x05, 0x05,
            0x05, 0x05, 0x05, 0x05, 0x05, 0x05, 0x05, 0x05,
            0x06, 0x06, 0x06, 0x06, 0x06, 0x06, 0x06, 0x06,
            0x06, 0x06, 0x06, 0x06, 0x06, 0x06, 0x06, 0x06,
            0x06, 0x06, 0x06, 0x06, 0x06, 0x06, 0x06, 0x06,
            0x06, 0x06, 0x06, 0x06, 0x06, 0x06, 0x06, 0x06,
            0x06, 0x06, 0x06, 0x06, 0x06, 0x06, 0x06, 0x06,
            0x06, 0x06, 0x06, 0x06, 0x06, 0x06, 0x06, 0x06,
            0x07, 0x07, 0x07, 0x07, 0x07, 0x07, 0x07, 0x07,
            0x07, 0x07, 0x07, 0x07, 0x07, 0x07, 0x07, 0x07,
            0x07, 0x07, 0x07, 0x07, 0x07, 0x07, 0x07, 0x07,
            0x07, 0x07, 0x07, 0x07, 0x07, 0x07, 0x07, 0x07,
            0x07, 0x07, 0x07, 0x07, 0x07, 0x07, 0x07, 0x07,
            0x07, 0x07, 0x07, 0x07, 0x07, 0x07, 0x07, 0x07,
            0x08, 0x08, 0x08, 0x08, 0x08, 0x08, 0x08, 0x08,
            0x08, 0x08, 0x08, 0x08, 0x08, 0x08, 0x08, 0x08
    };

    private static final class LzhState {
        final int[] child = new int[TABLE_SIZE];
        final int[] parent = new int[TABLE_SIZE + N_CHAR];
        final int[] freq = new int[TABLE_SIZE + 1];
        int getbuf = 0;
        int getlen = 0;
        final byte[] infile;
        int inPos;
        int compressLength;

        LzhState(byte[] infile, int inOffset, int compressLength) {
            this.infile = infile;
            this.inPos = inOffset;
            this.compressLength = compressLength;
        }

        void startHuff() {
            for (int i = 0; i < N_CHAR; i++) {
                freq[i] = 1;
                child[i] = i + TABLE_SIZE;
                parent[i + TABLE_SIZE] = i;
            }
            int i = 0;
            int j = N_CHAR;
            while (j <= ROOT_POSITION) {
                freq[j] = (freq[i] + freq[i + 1]) & 0xFFFF;
                child[j] = i;
                parent[i] = parent[i + 1] = j;
                i += 2;
                j++;
            }
            freq[TABLE_SIZE] = 0xFFFF;
            parent[ROOT_POSITION] = 0;
        }

        void reconst() {
            int j = 0;
            for (int i = 0; i < TABLE_SIZE; i++) {
                if (child[i] >= TABLE_SIZE) {
                    freq[j] = (freq[i] + 1) / 2;
                    child[j] = child[i];
                    j++;
                }
            }
            for (int i = 0, jj = N_CHAR; jj < TABLE_SIZE; i += 2, jj++) {
                int k = i + 1;
                int f = freq[jj] = (freq[i] + freq[k]) & 0xFFFF;
                for (k = jj - 1; f < freq[k]; k--) {
                    // find insertion index
                }
                k++;
                int moveLen = jj - k;
                if (moveLen > 0) {
                    System.arraycopy(freq, k, freq, k + 1, moveLen);
                    System.arraycopy(child, k, child, k + 1, moveLen);
                }
                freq[k] = f;
                child[k] = i;
            }
            for (int i = 0; i < TABLE_SIZE; i++) {
                int k = child[i];
                if (k >= TABLE_SIZE) {
                    parent[k] = i;
                } else {
                    parent[k] = parent[k + 1] = i;
                }
            }
        }

        void update(int c) {
            final int maxFreq = 0x8000;
            if (freq[ROOT_POSITION] == maxFreq) {
                reconst();
            }
            c = parent[c + TABLE_SIZE];
            do {
                int k = (++freq[c]) & 0xFFFF;
                freq[c] = k;
                int l = c + 1;
                if (k > freq[l]) {
                    while (k > freq[++l]) {
                        // scan forward
                    }
                    l--;
                    freq[c] = freq[l];
                    freq[l] = k;

                    int i = child[c];
                    parent[i] = l;
                    if (i < TABLE_SIZE) {
                        parent[i + 1] = l;
                    }

                    int j = child[l];
                    child[l] = i;

                    parent[j] = c;
                    if (j < TABLE_SIZE) {
                        parent[j + 1] = c;
                    }

                    child[c] = j;
                    c = l;
                }
            } while ((c = parent[c]) != 0);
        }

        int getByte() {
            while (getlen <= 8) {
                int i;
                if (compressLength > 0) {
                    i = infile[inPos++] & 0xFF;
                    compressLength--;
                } else {
                    i = 0;
                }
                getbuf = (getbuf | (i << (8 - getlen))) & 0xFFFF;
                getlen += 8;
            }
            int i = getbuf;
            getbuf = (getbuf << 8) & 0xFFFF;
            getlen -= 8;
            return (i >>> 8) & 0xFF;
        }

        int getBit() {
            while (getlen <= 8) {
                int i;
                if (compressLength > 0) {
                    i = infile[inPos++] & 0xFF;
                    compressLength--;
                } else {
                    i = 0;
                }
                getbuf = (getbuf | (i << (8 - getlen))) & 0xFFFF;
                getlen += 8;
            }
            int i = getbuf;
            getbuf = (getbuf << 1) & 0xFFFF;
            getlen--;
            return ((i & 0x8000) != 0) ? 1 : 0;
        }

        int decodeChar() {
            int c = child[ROOT_POSITION];
            while (c < TABLE_SIZE) {
                c += getBit();
                c = child[c];
            }
            c -= TABLE_SIZE;
            update(c);
            return c;
        }

        int decodePosition() {
            int i = getByte();
            int c = D_CODE[i] << 6;
            int j = D_LEN[i] - 2;
            while (j-- > 0) {
                i = ((i << 1) + getBit()) & 0xFFFF;
            }
            return c | (i & 0x3F);
        }
    }

    private Decompressor() {
    }

    public static long lzhDecompress(byte[] infile, byte[] outfile, long originalLength, long compressLength) {
        return lzhDecompress(infile, 0, outfile, 0, originalLength, compressLength);
    }

    public static long lzhDecompress(
            byte[] infile,
            int inOffset,
            byte[] outfile,
            int outOffset,
            long originalLength,
            long compressLength) {
        if (originalLength == 0) {
            return 0;
        }

        LzhState state = new LzhState(infile, inOffset, (int) compressLength);
        state.startHuff();

        final int n = 4096;
        byte[] textBuf = new byte[n + F - 1];
        Arrays.fill(textBuf, 0, n - F, (byte) ' ');

        int r = n - F;
        int outPos = outOffset;
        long count;

        for (count = 0; count < originalLength; ) {
            int c = state.decodeChar();
            if (c < 256) {
                outfile[outPos++] = (byte) c;
                textBuf[r++] = (byte) c;
                r &= (n - 1);
                count++;
            } else {
                int position = (r - state.decodePosition() - 1) & (n - 1);
                int j = c - 255 + THRESHOLD;
                for (int k = 0; k < j; k++) {
                    byte ch = textBuf[(position + k) & (n - 1)];
                    outfile[outPos++] = ch;
                    textBuf[r++] = ch;
                    r &= (n - 1);
                    count++;
                }
            }
        }
        return count;
    }

    public static void lzwDecompress(byte[] infile, byte[] outfile, long originalLength, long compressLength) {
        lzwDecompress(infile, 0, outfile, 0, originalLength, compressLength);
    }

    public static void lzwDecompress(
            byte[] infile,
            int inOffset,
            byte[] outfile,
            int outOffset,
            long originalLength,
            long compressLength) {
        final int nLzw = 4096;
        final int fLzw = 18;
        byte[] textBuf = new byte[nLzw + fLzw - 1];
        Arrays.fill(textBuf, 0, nLzw - fLzw, (byte) ' ');

        int r = nLzw - fLzw;
        int flags = 0;
        int inPos = inOffset;
        int outPos = outOffset;
        long rem = compressLength;

        while (true) {
            flags >>>= 1;
            if ((flags & 256) == 0) {
                if (rem-- == 0) {
                    break;
                }
                int c = infile[inPos++] & 0xFF;
                flags = c | 0xFF00;
            }
            if ((flags & 1) != 0) {
                if (rem-- == 0) {
                    break;
                }
                byte c = infile[inPos++];
                outfile[outPos++] = c;
                textBuf[r++] = c;
                r &= (nLzw - 1);
            } else {
                if (rem-- == 0) {
                    break;
                }
                int i = infile[inPos++] & 0xFF;
                if (rem-- == 0) {
                    break;
                }
                int j = infile[inPos++] & 0xFF;

                i |= ((j & 0xF0) << 4);
                j = (j & 0x0F) + THRESHOLD;

                for (int k = 0; k <= j; k++) {
                    byte c = textBuf[(i + k) & (nLzw - 1)];
                    outfile[outPos++] = c;
                    textBuf[r++] = c;
                    r &= (nLzw - 1);
                }
            }
        }
    }

    public static FileChunk rlewDecompress(
            int[] compressedWords,
            int compressedSizeInWords,
            int maxDecompressedSizeInWords,
            int rlewtag) {
        int[] tempDecompressedData = new int[maxDecompressedSizeInWords];
        int destinationIndex = 0;
        int sourceIndex = 0;

        do {
            int value = compressedWords[sourceIndex] & 0xFFFF;
            sourceIndex++;
            if (value != (rlewtag & 0xFFFF)) {
                tempDecompressedData[destinationIndex] = value;
                destinationIndex++;
            } else {
                int remainingWordsAtSource = compressedSizeInWords - sourceIndex;
                if (remainingWordsAtSource < 2) {
                    sourceIndex = compressedSizeInWords;
                } else {
                    int count = compressedWords[sourceIndex] & 0xFFFF;
                    sourceIndex++;
                    value = compressedWords[sourceIndex] & 0xFFFF;
                    sourceIndex++;

                    int remainingFreeWords = maxDecompressedSizeInWords - destinationIndex;
                    int length = Math.min(count, remainingFreeWords);
                    for (int i = 0; i < length; i++) {
                        tempDecompressedData[destinationIndex] = value;
                        destinationIndex++;
                    }
                }
            }
        } while (sourceIndex < compressedSizeInWords && destinationIndex < maxDecompressedSizeInWords);

        int decompressedSizeInBytes = destinationIndex * 2;
        FileChunk decompressedChunk = new FileChunk(decompressedSizeInBytes);
        byte[] outBytes = decompressedChunk.getChunk();
        for (int i = 0; i < destinationIndex; i++) {
            BinaryUtils.writeUInt16LE(outBytes, i * 2, tempDecompressedData[i]);
        }
        return decompressedChunk;
    }

    public static FileChunk rlewDecompress(
            byte[] compressedBytes,
            int compressedSizeInWords,
            int maxDecompressedSizeInWords,
            int rlewtag) {
        return rlewDecompress(compressedBytes, 0, compressedSizeInWords, maxDecompressedSizeInWords, rlewtag);
    }

    public static FileChunk rlewDecompress(
            byte[] compressedBytes,
            int byteOffset,
            int compressedSizeInWords,
            int maxDecompressedSizeInWords,
            int rlewtag) {
        int availableWords = Math.max(0, (compressedBytes.length - byteOffset) / 2);
        int wordCount = Math.min(compressedSizeInWords, availableWords);
        int[] words = new int[wordCount];
        for (int i = 0; i < wordCount; i++) {
            words[i] = BinaryUtils.readUInt16LE(compressedBytes, byteOffset + (i * 2));
        }
        return rlewDecompress(words, wordCount, maxDecompressedSizeInWords, rlewtag);
    }

    public static FileChunk carmackExpand(byte[] compressedChunk) {
        return carmackExpand(compressedChunk, 0);
    }

    public static FileChunk carmackExpand(byte[] compressedChunk, int startOffset) {
        final int nearTag = 0xA7;
        final int farTag = 0xA8;

        int inPtr = startOffset;
        int lengthInBytes = BinaryUtils.readUInt16LE(compressedChunk, inPtr);
        inPtr += 2;

        FileChunk decompressedChunk = new FileChunk(lengthInBytes);
        byte[] outBytes = decompressedChunk.getChunk();
        int outWordIndex = 0;
        int remainingLengthInWords = lengthInBytes / 2;

        while (remainingLengthInWords > 0) {
            int ch = BinaryUtils.readUInt16LE(compressedChunk, inPtr);
            inPtr += 2;
            int chHigh = (ch >>> 8) & 0xFF;
            int count = ch & 0xFF;
            if (chHigh == nearTag) {
                if (count == 0) {
                    ch |= compressedChunk[inPtr++] & 0xFF;
                    BinaryUtils.writeUInt16LE(outBytes, outWordIndex * 2, ch);
                    outWordIndex++;
                    remainingLengthInWords--;
                } else {
                    int offset = compressedChunk[inPtr++] & 0xFF;
                    int copyWordIndex = outWordIndex - offset;
                    remainingLengthInWords -= count;
                    while (count-- > 0) {
                        int w = BinaryUtils.readUInt16LE(outBytes, copyWordIndex * 2);
                        copyWordIndex++;
                        BinaryUtils.writeUInt16LE(outBytes, outWordIndex * 2, w);
                        outWordIndex++;
                    }
                }
            } else if (chHigh == farTag) {
                if (count == 0) {
                    ch |= compressedChunk[inPtr++] & 0xFF;
                    BinaryUtils.writeUInt16LE(outBytes, outWordIndex * 2, ch);
                    outWordIndex++;
                    remainingLengthInWords--;
                } else {
                    int offset = BinaryUtils.readUInt16LE(compressedChunk, inPtr);
                    inPtr += 2;
                    int copyWordIndex = offset;
                    remainingLengthInWords -= count;
                    while (count-- > 0) {
                        int w = BinaryUtils.readUInt16LE(outBytes, copyWordIndex * 2);
                        copyWordIndex++;
                        BinaryUtils.writeUInt16LE(outBytes, outWordIndex * 2, w);
                        outWordIndex++;
                    }
                }
            } else {
                BinaryUtils.writeUInt16LE(outBytes, outWordIndex * 2, ch);
                outWordIndex++;
                remainingLengthInWords--;
            }
        }

        return decompressedChunk;
    }
}
