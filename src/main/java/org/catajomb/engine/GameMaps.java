package org.catajomb.engine;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Reads level map geometry and entity placements from GAMEMAPS or saved games.
 */
public class GameMaps {
    public static final int WALL_SOLID = 1;
    public static final int WALL_SPECIAL = 2;
    public static final int WALL_REQUIRES_KEY = 4;

    private static final int MAX_MAP_WIDTH = 128;
    private static final int MAX_MAP_HEIGHT = 128;
    private static final int RLEW_TAG = 0xABCD;

    public record GameMapsStaticData(
            String filename,
            int[] offsets,
            List<Level.LevelInfo> mapsInfo,
            List<Level.WallInfo> wallsInfo,
            int tileWallExplosion,
            int tileWaterExplosion) {
    }

    private final GameMapsStaticData staticData;
    private final FileChunk rawData;

    public GameMaps(GameMapsStaticData staticData, Path path) {
        this.staticData = staticData;
        Logging.getInstance().addLogMessage("Loading " + staticData.filename());

        int fileSize = staticData.offsets()[staticData.offsets().length - 1];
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
    }

    private static int[] toUInt16Array(byte[] bytes, int wordCount) {
        int[] words = new int[wordCount];
        for (int i = 0; i < wordCount; i++) {
            words[i] = BinaryUtils.readUInt16LE(bytes, i * 2);
        }
        return words;
    }

    public Level getLevelFromStart(int mapIndex) {
        byte[] raw = rawData.getChunk();
        int headerStart = staticData.offsets()[mapIndex];
        long plane0Offset = BinaryUtils.readUInt32LE(raw, headerStart);
        long plane2Offset = BinaryUtils.readUInt32LE(raw, headerStart + 8);
        int plane0Length = BinaryUtils.readUInt16LE(raw, headerStart + 12);
        int plane2Length = BinaryUtils.readUInt16LE(raw, headerStart + 16);

        if (plane0Offset + plane0Length > rawData.getSize()) {
            Logging.getInstance().fatalError("Corrupt plane 0 info for level " + mapIndex + " in " + staticData.filename()
                    + " (plane0Offset: " + plane0Offset + " ,plane0Length: " + plane0Length
                    + " ,total size: " + rawData.getSize() + ")");
        }
        if (plane2Offset + plane2Length > rawData.getSize()) {
            Logging.getInstance().fatalError("Corrupt plane 2 info for level " + mapIndex + " in " + staticData.filename()
                    + " (plane2Offset: " + plane2Offset + " ,plane2Length: " + plane2Length
                    + " ,total size: " + rawData.getSize() + ")");
        }

        int mapWidth = BinaryUtils.readUInt16LE(raw, headerStart + 18);
        int mapHeight = BinaryUtils.readUInt16LE(raw, headerStart + 20);
        if (mapWidth > MAX_MAP_WIDTH) {
            Logging.getInstance().fatalError("Map width (" + mapWidth + ") too large for level "
                    + mapIndex + " in " + staticData.filename());
        }
        if (mapHeight > MAX_MAP_HEIGHT) {
            Logging.getInstance().fatalError("Map height (" + mapHeight + ") too large for level "
                    + mapIndex + " in " + staticData.filename());
        }

        int mapSize = mapWidth * mapHeight;
        FileChunk decompressedPlane0 = decompressPlane(raw, (int) plane0Offset, mapIndex, 0, mapWidth, mapHeight);
        FileChunk decompressedPlane2 = decompressPlane(raw, (int) plane2Offset, mapIndex, 2, mapWidth, mapHeight);

        return new Level(
                mapIndex,
                mapWidth,
                mapHeight,
                toUInt16Array(decompressedPlane0.getChunk(), mapSize),
                toUInt16Array(decompressedPlane2.getChunk(), mapSize),
                staticData.mapsInfo().get(mapIndex),
                staticData.wallsInfo());
    }

    private FileChunk decompressPlane(byte[] raw, int planeOffset, int mapIndex, int planeNum, int w, int h) {
        FileChunk carmackExpanded = Decompressor.carmackExpand(raw, planeOffset);
        byte[] cBytes = carmackExpanded.getChunk();
        int compressedSizeInWords = carmackExpanded.getSize() / 2;
        int decompressedSizeInBytes = BinaryUtils.readUInt16LE(cBytes, 0);
        int decompressedSizeInWords = decompressedSizeInBytes / 2;
        FileChunk decompressedPlane = Decompressor.rlewDecompress(
                cBytes, 2, compressedSizeInWords, decompressedSizeInWords, RLEW_TAG);
        if ((decompressedPlane.getSize() / 2) < w * h) {
            Logging.getInstance().fatalError("Plane " + planeNum + " of level " + mapIndex + " in "
                    + staticData.filename() + " is " + decompressedPlane.getSize()
                    + " bytes in size, which is too small for a level with a width of "
                    + w + " and a height of " + h);
        }
        return decompressedPlane;
    }

    public Level getLevelFromSavedGame(InputStream in) throws IOException {
        int mapIndex = LittleEndianStream.readUInt8(in);
        int numberOfLevels = getNumberOfLevels();
        if (mapIndex >= numberOfLevels) {
            Logging.getInstance().fatalError("Read level index " + mapIndex + " from saved game, but "
                    + staticData.filename() + " contains only " + numberOfLevels + " levels");
        }

        Logging.getInstance().addLogMessage("Loading map " + mapIndex + " from saved game");
        int mapWidth = LittleEndianStream.readUInt16(in);
        int mapHeight = LittleEndianStream.readUInt16(in);
        if (mapWidth > MAX_MAP_WIDTH) {
            Logging.getInstance().fatalError("Map width (" + mapWidth + ") too large for saved game");
        }
        if (mapHeight > MAX_MAP_HEIGHT) {
            Logging.getInstance().fatalError("Map height (" + mapHeight + ") too large for saved game");
        }

        int mapSize = mapWidth * mapHeight;
        int[] plane0 = new int[mapSize];
        int[] plane2 = new int[mapSize];
        LittleEndianStream.readUInt16Array(in, plane0, mapSize);
        LittleEndianStream.readUInt16Array(in, plane2, mapSize);
        LittleEndianStream.readUInt32(in); // lightningStartTimestamp (read matching C++ format)

        return new Level(
                mapIndex, mapWidth, mapHeight, plane0, plane2,
                staticData.mapsInfo().get(mapIndex), staticData.wallsInfo());
    }

    public Level getLevelFromDosSavedGame(SavedGameInDosFormat savedGameInDosFormat) {
        int mapIndex = savedGameInDosFormat.getMapOn() & 0xFF;
        Logging.getInstance().addLogMessage(
                "Loading map " + mapIndex + " from DOS saved game " + savedGameInDosFormat.getName());

        int headerStart = staticData.offsets()[mapIndex];
        byte[] raw = rawData.getChunk();
        int mapWidth = BinaryUtils.readUInt16LE(raw, headerStart + 18);
        int mapHeight = BinaryUtils.readUInt16LE(raw, headerStart + 20);
        int mapSize = mapWidth * mapHeight;

        int[] plane0 = toUInt16Array(savedGameInDosFormat.getPlane0().getChunk(), mapSize);
        int[] plane2 = toUInt16Array(savedGameInDosFormat.getPlane2().getChunk(), mapSize);

        return new Level(
                mapIndex, mapWidth, mapHeight, plane0, plane2,
                staticData.mapsInfo().get(mapIndex), staticData.wallsInfo());
    }

    public int getNumberOfLevels() {
        return staticData.mapsInfo().size();
    }

    public int getTileWallExplosion(boolean isWaterLevel) {
        return isWaterLevel ? staticData.tileWaterExplosion() : staticData.tileWallExplosion();
    }
}
