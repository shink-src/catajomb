package org.catajomb.engine;

import java.nio.charset.StandardCharsets;

/**
 * Parses a saved game stored in original DOS binary format.
 */
public class SavedGameInDosFormat {
    public static final class ObjectInDosFormat {
        public int active;
        public int ticcount;
        public int obclass;
        public int state16;
        public long state32;
        public int shootable;
        public int flags;
        public int tileObject;
        public int distance;
        public int dir;
        public int x;
        public int y;
        public int tilex;
        public int tiley;
        public int viewx;
        public int viewheight;
        public int angle;
        public int hitpoints;
        public int speed;
        public int size;
        public int xl;
        public int xh;
        public int yl;
        public int yh;
        public int temp1;
        public int temp2;
        public int next;
        public int prev;
    }

    private final FileChunk fileChunk;
    private final SavedGameInDosFormatConfig config;

    private String signature = "";
    private int oldTest;
    private boolean present;
    private String name;
    private int freezeTime;
    private int difficulty;
    private int mapOn;
    private int bolts;
    private int nukes;
    private int potions;
    private final int[] keys = new int[4];
    private final int[] scrolls = new int[8];
    private final int[] gems = new int[5];
    private int score;
    private int body;
    private int shotpower;
    private boolean easyModeOn;
    private int skycolor;
    private int groundcolor;
    private int mapWidth;
    private int mapHeight;

    private FileChunk plane0;
    private FileChunk plane2;
    private int numberOfObjects;
    private ObjectInDosFormat[] objects = new ObjectInDosFormat[0];
    private String errorMessage = "";
    private boolean dataIsValid = false;

    public SavedGameInDosFormat(FileChunk fileChunk, SavedGameInDosFormatConfig config) {
        this(fileChunk, config, "");
    }

    public SavedGameInDosFormat(FileChunk fileChunk, SavedGameInDosFormatConfig config, String name) {
        this.fileChunk = fileChunk;
        this.config = config;
        this.name = (name != null) ? name : "";
    }

    public boolean load() {
        dataIsValid = true;
        if (fileChunk == null) {
            errorMessage = "data is null";
            dataIsValid = false;
        }
        if (dataIsValid && fileChunk.getSize() < 88) {
            errorMessage = "too small to contain header";
            dataIsValid = false;
        }

        int[] offset = { 0 };
        if (dataIsValid) {
            if (!config.gameName().isEmpty()) {
                offset[0] += config.gameName().length() + 1;
            }
            if (!config.saveVersion().isEmpty()) {
                offset[0] += config.saveVersion().length() + 1;
            }
            for (SavedGameInDosFormatConfig.HeaderItem item : config.headerItems()) {
                readHeaderItem(item, offset);
            }
        }

        if (dataIsValid) {
            readPlane(true, offset);
        }
        if (dataIsValid) {
            readPlane(false, offset);
        }

        int offsetToFirstObject = offset[0];
        int sizeOfSingleObject = getSizeOfObject();
        if (dataIsValid) {
            numberOfObjects = (sizeOfSingleObject > 0)
                    ? Math.max(0, (fileChunk.getSize() - offsetToFirstObject) / sizeOfSingleObject)
                    : 0;
            if (numberOfObjects == 0) {
                errorMessage = "no objects found";
                dataIsValid = false;
            }
        }

        if (dataIsValid) {
            objects = new ObjectInDosFormat[numberOfObjects];
            for (int i = 0; i < numberOfObjects; i++) {
                objects[i] = new ObjectInDosFormat();
                for (SavedGameInDosFormatConfig.ObjectItem item : config.objectItems()) {
                    readObjectItem(objects[i], item, offset);
                }
            }
        }

        return dataIsValid;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public String getSignature() {
        return signature;
    }

    public boolean getPresent() {
        return present;
    }

    public String getName() {
        return name;
    }

    public int getFreezeTime() {
        return freezeTime;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public int getMapOn() {
        return mapOn;
    }

    public int getBolts() {
        return bolts;
    }

    public int getNukes() {
        return nukes;
    }

    public int getPotions() {
        return potions;
    }

    public int getKeys(int index) {
        return (index >= 0 && index < 4) ? keys[index] : 0;
    }

    public int getScrolls(int index) {
        return (index >= 0 && index < 8) ? scrolls[index] : 0;
    }

    public int getGems(int index) {
        return (index >= 0 && index < 5) ? gems[index] : 0;
    }

    public int getScore() {
        return score;
    }

    public int getBody() {
        return body;
    }

    public int getShotpower() {
        return shotpower;
    }

    public boolean getEasyModeOn() {
        return easyModeOn;
    }

    public int getSkyColor() {
        return skycolor;
    }

    public int getGroundColor() {
        return groundcolor;
    }

    public int getMapHeight() {
        return mapHeight;
    }

    public int getMapWidth() {
        return mapWidth;
    }

    public FileChunk getPlane0() {
        return plane0;
    }

    public FileChunk getPlane2() {
        return plane2;
    }

    public int getNumberOfObjects() {
        return numberOfObjects;
    }

    public ObjectInDosFormat getObject(int objectIndex) {
        return objects[objectIndex];
    }

    private int readInt(int offset) {
        return BinaryUtils.readInt16LE(fileChunk.getChunk(), offset);
    }

    private int readUInt(int offset) {
        return BinaryUtils.readUInt16LE(fileChunk.getChunk(), offset);
    }

    private int readLong(int offset) {
        return BinaryUtils.readInt32LE(fileChunk.getChunk(), offset);
    }

    private long readULong(int offset) {
        return BinaryUtils.readUInt32LE(fileChunk.getChunk(), offset);
    }

    private void readPlane(boolean isPlane0, int[] offset) {
        byte[] chunk = fileChunk.getChunk();
        int compressedSizeInBytes = readUInt(offset[0]);
        int remainingBytesInChunk = fileChunk.getSize() - offset[0] - 2;
        if (compressedSizeInBytes <= remainingBytesInChunk) {
            int compressedSizeInWords = compressedSizeInBytes / 2;
            int decompressedSizeInWords = 64 * 64;
            FileChunk result = Decompressor.rlewDecompress(
                    chunk, offset[0] + 2, compressedSizeInWords, decompressedSizeInWords, 0xABCD);
            if (isPlane0) {
                plane0 = result;
            } else {
                plane2 = result;
            }
            offset[0] += compressedSizeInBytes + 2;
        } else {
            errorMessage = isPlane0 ? "unable to decompress plane 0" : "unable to decompress plane 2";
            dataIsValid = false;
        }
    }

    private void readHeaderItem(SavedGameInDosFormatConfig.HeaderItem item, int[] offset) {
        byte[] chunk = fileChunk.getChunk();
        switch (item) {
            case HEADER_ITEM_SIGNATURE -> {
                signature = new String(chunk, offset[0], 4, StandardCharsets.ISO_8859_1);
                offset[0] += 4;
            }
            case HEADER_ITEM_OLD_TEST -> {
                oldTest = readInt(offset[0]);
                offset[0] += 2;
            }
            case HEADER_ITEM_PRESENT -> {
                int presentAsInt = readInt(offset[0]);
                present = (presentAsInt == 0);
                offset[0] += 2;
            }
            case HEADER_ITEM_NAME -> {
                if (name.isEmpty()) {
                    int len = 0;
                    while (len < 33 && chunk[offset[0] + len] != 0) {
                        len++;
                    }
                    name = new String(chunk, offset[0], len, StandardCharsets.ISO_8859_1);
                }
                offset[0] += 34;
            }
            case HEADER_ITEM_FREEZE_TIME -> {
                freezeTime = readInt(offset[0]);
                offset[0] += 2;
            }
            case HEADER_ITEM_DIFFICULTY -> {
                difficulty = readInt(offset[0]);
                offset[0] += 2;
            }
            case HEADER_ITEM_MAP_ON -> {
                mapOn = readInt(offset[0]);
                offset[0] += 2;
            }
            case HEADER_ITEM_BOLTS -> {
                bolts = readInt(offset[0]);
                offset[0] += 2;
            }
            case HEADER_ITEM_NUKES -> {
                nukes = readInt(offset[0]);
                offset[0] += 2;
            }
            case HEADER_ITEM_POTIONS -> {
                potions = readInt(offset[0]);
                offset[0] += 2;
            }
            case HEADER_ITEM_KEYS -> {
                for (int i = 0; i < 4; i++) {
                    keys[i] = readInt(offset[0]);
                    offset[0] += 2;
                }
            }
            case HEADER_ITEM_SCROLLS -> {
                for (int i = 0; i < 8; i++) {
                    scrolls[i] = readInt(offset[0]);
                    offset[0] += 2;
                }
            }
            case HEADER_ITEM_GEMS -> {
                for (int i = 0; i < 5; i++) {
                    gems[i] = readInt(offset[0]);
                    offset[0] += 2;
                }
            }
            case HEADER_ITEM_SCORE -> {
                score = readLong(offset[0]);
                offset[0] += 4;
            }
            case HEADER_ITEM_BODY -> {
                body = readInt(offset[0]);
                offset[0] += 2;
            }
            case HEADER_ITEM_SHOTPOWER -> {
                shotpower = readInt(offset[0]);
                offset[0] += 2;
            }
            case HEADER_ITEM_EASY_MODE_ON -> {
                int easyAsInt = readInt(offset[0]);
                easyModeOn = (easyAsInt == 0);
                offset[0] += 2;
            }
            case HEADER_ITEM_SKY_COLOR -> {
                skycolor = readUInt(offset[0]);
                offset[0] += 2;
            }
            case HEADER_ITEM_GROUND_COLOR -> {
                groundcolor = readUInt(offset[0]);
                offset[0] += 2;
            }
            case HEADER_ITEM_MAP_HEIGHT -> {
                mapHeight = readInt(offset[0]);
                offset[0] += 2;
            }
            case HEADER_ITEM_MAP_WIDTH -> {
                mapWidth = readInt(offset[0]);
                offset[0] += 2;
            }
        }
    }

    private void readObjectItem(ObjectInDosFormat obj, SavedGameInDosFormatConfig.ObjectItem item, int[] offset) {
        int off = offset[0];
        switch (item) {
            case OBJECT_ACTIVE -> obj.active = readUInt(off);
            case OBJECT_TICCOUNT -> obj.ticcount = readInt(off);
            case OBJECT_OBCLASS -> obj.obclass = readUInt(off);
            case OBJECT_STATE16 -> obj.state16 = readUInt(off);
            case OBJECT_STATE32 -> obj.state32 = readULong(off);
            case OBJECT_SHOOTABLE -> obj.shootable = readUInt(off);
            case OBJECT_FLAGS -> obj.flags = readUInt(off);
            case OBJECT_TILE_OBJECT -> obj.tileObject = readUInt(off);
            case OBJECT_DISTANCE -> obj.distance = readLong(off);
            case OBJECT_DIR -> obj.dir = readUInt(off);
            case OBJECT_X -> obj.x = readLong(off);
            case OBJECT_Y -> obj.y = readLong(off);
            case OBJECT_TILE_X -> obj.tilex = readUInt(off);
            case OBJECT_TILE_Y -> obj.tiley = readUInt(off);
            case OBJECT_VIEW_X -> obj.viewx = readInt(off);
            case OBJECT_VIEW_HEIGHT -> obj.viewheight = readUInt(off);
            case OBJECT_ANGLE -> obj.angle = readInt(off);
            case OBJECT_HITPOINTS -> obj.hitpoints = readInt(off);
            case OBJECT_SPEED -> obj.speed = readLong(off);
            case OBJECT_SIZE -> obj.size = readUInt(off);
            case OBJECT_XL -> obj.xl = readLong(off);
            case OBJECT_XH -> obj.xh = readLong(off);
            case OBJECT_YL -> obj.yl = readLong(off);
            case OBJECT_YH -> obj.yh = readLong(off);
            case OBJECT_TEMP1 -> obj.temp1 = readInt(off);
            case OBJECT_TEMP2 -> obj.temp2 = readInt(off);
            case OBJECT_NEXT -> obj.next = readInt(off);
            case OBJECT_PREV -> obj.prev = readInt(off);
        }
        offset[0] += getSizeOfObjectItem(item);
    }

    private static int getSizeOfObjectItem(SavedGameInDosFormatConfig.ObjectItem item) {
        return switch (item) {
            case OBJECT_STATE32, OBJECT_DISTANCE, OBJECT_X, OBJECT_Y, OBJECT_SPEED,
                    OBJECT_XL, OBJECT_XH, OBJECT_YL, OBJECT_YH -> 4;
            default -> 2;
        };
    }

    private int getSizeOfObject() {
        int objectSize = 0;
        for (SavedGameInDosFormatConfig.ObjectItem item : config.objectItems()) {
            objectSize += getSizeOfObjectItem(item);
        }
        return objectSize;
    }
}
