package org.catajomb.engine;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Reads Huffman-compressed PC speaker SFX, Adlib SFX, and IMF music tracks from AUDIO repository files.
 */
public class AudioRepository {
    public record AudioRepositoryStaticData(
            String filename,
            int[] offsets,
            Huffman.HuffmanNode[] table,
            int lastSound,
            boolean musicShouldNotInterfereWithFirstChannel) {
    }

    private final AudioRepositoryStaticData staticData;
    private final FileChunk rawData;
    private final PCSound[] pcSounds;
    private final AdlibSound[] adlibSounds;
    private final FileChunk[] musicTracks;
    private final Huffman huffman;

    public AudioRepository(AudioRepositoryStaticData staticData, Path path) {
        this.staticData = staticData;
        Logging.getInstance().addLogMessage("Loading " + staticData.filename());

        int[] offsets = staticData.offsets();
        if (offsets.length < (staticData.lastSound() * 2) + 1) {
            Logging.getInstance().fatalError("Insufficient entries (" + offsets.length + ") in "
                    + staticData.filename() + " for " + staticData.lastSound() + " PC and adlib sounds");
        }

        this.huffman = new Huffman(staticData.table());

        int fileSize = offsets[offsets.length - 1];
        Path fullPath = path.resolve(staticData.filename());
        byte[] fileBytes;
        try {
            fileBytes = Files.readAllBytes(fullPath);
        } catch (IOException e) {
            Logging.getInstance().fatalError("Failed to open " + fullPath);
            fileBytes = new byte[0];
        }
        if (fileBytes.length < fileSize) {
            Logging.getInstance().fatalError("Failed to read " + fileSize + " bytes from " + staticData.filename());
        }
        byte[] trimmed = new byte[fileSize];
        System.arraycopy(fileBytes, 0, trimmed, 0, fileSize);
        this.rawData = new FileChunk(trimmed);

        this.pcSounds = new PCSound[staticData.lastSound()];
        this.adlibSounds = new AdlibSound[staticData.lastSound()];
        this.musicTracks = new FileChunk[staticData.lastSound()];
    }

    private FileChunk decompressChunk(int chunkIndex) {
        byte[] raw = rawData.getChunk();
        int offset = staticData.offsets()[chunkIndex];
        int compressedSize = getChunkSize(chunkIndex) - 4;
        int uncompressedSize = (int) BinaryUtils.readUInt32LE(raw, offset);
        return huffman.decompress(raw, offset + 4, compressedSize, uncompressedSize);
    }

    public PCSound getPCSound(int index) {
        if (index < 0 || index >= staticData.lastSound()) {
            return null;
        }
        if (pcSounds[index] == null) {
            pcSounds[index] = new PCSound(decompressChunk(index));
        }
        return pcSounds[index];
    }

    public AdlibSound getAdlibSound(int index) {
        if (index < 0 || index >= staticData.lastSound()) {
            return null;
        }
        if (adlibSounds[index] == null) {
            adlibSounds[index] = new AdlibSound(decompressChunk(index + staticData.lastSound()));
        }
        return adlibSounds[index];
    }

    public FileChunk getMusicTrack(int index) {
        if (index < 0 || index >= staticData.lastSound()) {
            return null;
        }
        int chunkIndex = index + (staticData.lastSound() * 3);
        if (chunkIndex >= staticData.offsets().length) {
            return null;
        }
        if (musicTracks[index] == null) {
            FileChunk soundChunk = decompressChunk(chunkIndex);
            byte[] src = soundChunk.getChunk();
            int musicTrackLength = BinaryUtils.readUInt16LE(src, 0);
            int bytesToRemove = staticData.musicShouldNotInterfereWithFirstChannel() ? 36 : 0;
            int outLen = Math.max(0, musicTrackLength - bytesToRemove);
            byte[] track = new byte[outLen];
            System.arraycopy(src, 2 + bytesToRemove, track, 0, outLen);
            musicTracks[index] = new FileChunk(track);
        }
        return musicTracks[index];
    }

    private int getChunkSize(int index) {
        int[] offsets = staticData.offsets();
        if (index < 0 || index >= offsets.length) {
            return 0;
        }
        int pos = offsets[index];
        if (pos < 0) {
            return 0;
        }
        int next = index + 1;
        while (next < offsets.length && offsets[next] == -1) {
            next++;
        }
        if (next >= offsets.length) {
            return 0;
        }
        return offsets[next] - pos;
    }
}
