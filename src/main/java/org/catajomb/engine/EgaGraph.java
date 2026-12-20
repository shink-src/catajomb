package org.catajomb.engine;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Reads pictures, masked pictures, sprites, fonts, tiles, and location names from an EGAGRAPH file.
 */
public class EgaGraph {
    public record EgaGraphStaticData(
            String filename,
            int[] offsets,
            Huffman.HuffmanNode[] table,
            int indexOfFirstPicture,
            int indexOfFirstScaledPicture,
            int indexOfFirstWallPicture,
            int indexOfFirstMaskedPicture,
            int indexOfFirstSprite,
            int indexOfTileSize8,
            int indexOfTileSize8Masked,
            int indexOfFirstTileSize16,
            int indexOfLastTileSize16,
            int indexOfFirstTileSize16Masked,
            int indexOfLastTileSize16Masked,
            int indexOfFirstWorldLocationNames,
            int indexOfLastWorldLocationNames,
            int indexOfHandPicture) {
    }

    private static final int NUM_TILES_SIZE_8 = 104;
    private static final int NUM_TILES_SIZE_8_MASKED = 12;

    private final EgaGraphStaticData staticData;
    private final IRenderer renderer;
    private final Huffman huffman;
    private final FileChunk rawData;
    private final PictureTable pictureTable;
    private final PictureTable maskedPictureTable;
    private final SpriteTable spriteTable;
    private final Picture[] pictures;
    private final Picture[] maskedPictures;
    private final Picture[] sprites;
    private final Font[] fonts;
    private final LevelLocationNames[] worldLocationNames;
    private final TextureAtlas tilesSize8TextureAtlas;
    private final TextureAtlas tilesSize8MaskedTextureAtlas;
    private final TextureAtlas tilesSize16TextureAtlas;
    private final TextureAtlas tilesSize16MaskedTextureAtlas;

    public EgaGraph(EgaGraphStaticData staticData, Path path, IRenderer renderer) {
        this.staticData = staticData;
        this.renderer = renderer;

        Logging.getInstance().addLogMessage("Loading " + staticData.filename());
        this.huffman = new Huffman(staticData.table());

        int fileSize = staticData.offsets()[staticData.offsets().length - 1];
        Path fullPath = path.resolve(staticData.filename());
        if (!Files.exists(fullPath)) {
            Logging.getInstance().fatalError("Failed to read file " + fullPath);
        }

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

        // Picture table (chunk 0)
        FileChunk pictureTableChunk = decompressChunkWithHeader(0);
        this.pictureTable = new PictureTable(pictureTableChunk);
        int expectedPics = staticData.indexOfFirstMaskedPicture() - staticData.indexOfFirstPicture();
        if (expectedPics > pictureTable.getCount()) {
            Logging.getInstance().fatalError("Picture table only contains " + pictureTable.getCount()
                    + " entries, while there are " + expectedPics + " pictures in " + staticData.filename());
        }
        this.pictures = new Picture[pictureTable.getCount()];

        // Masked picture table (chunk 1)
        FileChunk maskedPictureTableChunk = decompressChunkWithHeader(1);
        this.maskedPictureTable = new PictureTable(maskedPictureTableChunk);
        int expectedMasked = staticData.indexOfFirstSprite() - staticData.indexOfFirstMaskedPicture();
        if (expectedMasked > maskedPictureTable.getCount()) {
            Logging.getInstance().fatalError("Masked picture table only contains " + maskedPictureTable.getCount()
                    + " entries, while there are " + expectedMasked + " masked pictures in " + staticData.filename());
        }
        this.maskedPictures = new Picture[maskedPictureTable.getCount()];

        // Sprite table (chunk 2)
        FileChunk spritesTableChunk = decompressChunkWithHeader(2);
        this.spriteTable = new SpriteTable(spritesTableChunk);
        if (spriteTable.getCount() == 0) {
            Logging.getInstance().fatalError("Sprite table in " + staticData.filename() + " has no entries.");
        }
        this.sprites = new Picture[spriteTable.getCount()];

        int numFonts = Math.max(0, staticData.indexOfFirstPicture() - 3);
        this.fonts = new Font[numFonts];

        int numLocations = staticData.indexOfLastWorldLocationNames() - staticData.indexOfFirstWorldLocationNames() + 1;
        this.worldLocationNames = new LevelLocationNames[Math.max(0, numLocations)];

        FileChunk tileSize8Chunk = decompressRawChunk(staticData.indexOfTileSize8(), 32 * NUM_TILES_SIZE_8);
        this.tilesSize8TextureAtlas = createTextureAtlasForTilesSize8(tileSize8Chunk, false);

        FileChunk tileSize8MaskedChunk = decompressRawChunk(staticData.indexOfTileSize8Masked(), 40 * NUM_TILES_SIZE_8_MASKED);
        this.tilesSize8MaskedTextureAtlas = createTextureAtlasForTilesSize8(tileSize8MaskedChunk, true);

        this.tilesSize16TextureAtlas = createTextureAtlasForTilesSize16(false);
        this.tilesSize16MaskedTextureAtlas = createTextureAtlasForTilesSize16(true);
    }

    private FileChunk decompressChunkWithHeader(int index) {
        byte[] raw = rawData.getChunk();
        int offset = staticData.offsets()[index];
        int compressedSize = getChunkSize(index) - 4;
        int uncompressedSize = (int) BinaryUtils.readUInt32LE(raw, offset);
        return huffman.decompress(raw, offset + 4, compressedSize, uncompressedSize);
    }

    private FileChunk decompressRawChunk(int index, int uncompressedSize) {
        byte[] raw = rawData.getChunk();
        int offset = staticData.offsets()[index];
        int compressedSize = getChunkSize(index);
        return huffman.decompress(raw, offset, compressedSize, uncompressedSize);
    }

    public Picture getPicture(int index) {
        int pictureIndex = index - staticData.indexOfFirstPicture();
        if (pictureIndex < 0 || pictureIndex >= pictureTable.getCount()) {
            return null;
        }
        if (pictures[pictureIndex] == null) {
            boolean transparent = (index > staticData.indexOfFirstScaledPicture())
                    && (index < staticData.indexOfFirstWallPicture());
            FileChunk pictureChunk = decompressChunkWithHeader(index);
            int imageWidth = pictureTable.getWidth(pictureIndex);
            int imageHeight = pictureTable.getHeight(pictureIndex);
            int textureWidth = Uint16Utility.nearestPowerOfTwo(imageWidth);
            int textureHeight = Uint16Utility.nearestPowerOfTwo(imageHeight);
            int textureId = EgaImageDecoder.uploadPlanarTexture(
                    renderer, pictureChunk.getChunk(), imageWidth, imageHeight,
                    textureWidth, textureHeight, false, transparent);
            pictures[pictureIndex] = new Picture(textureId, imageWidth, imageHeight, textureWidth, textureHeight);
        }
        return pictures[pictureIndex];
    }

    public Picture getMaskedPicture(int index) {
        int pictureIndex = index - staticData.indexOfFirstMaskedPicture();
        if (pictureIndex < 0 || pictureIndex >= maskedPictureTable.getCount()) {
            return null;
        }
        if (maskedPictures[pictureIndex] == null) {
            FileChunk pictureChunk = decompressChunkWithHeader(index);
            int imageWidth = maskedPictureTable.getWidth(pictureIndex);
            int imageHeight = maskedPictureTable.getHeight(pictureIndex);
            int textureWidth = Uint16Utility.nearestPowerOfTwo(imageWidth);
            int textureHeight = Uint16Utility.nearestPowerOfTwo(imageHeight);
            int textureId = EgaImageDecoder.uploadPlanarTexture(
                    renderer, pictureChunk.getChunk(), imageWidth, imageHeight,
                    textureWidth, textureHeight, true, false);
            maskedPictures[pictureIndex] = new Picture(textureId, imageWidth, imageHeight, textureWidth, textureHeight);
        }
        return maskedPictures[pictureIndex];
    }

    public Picture getSprite(int index) {
        int pictureIndex = index - staticData.indexOfFirstSprite();
        if (pictureIndex < 0 || pictureIndex >= spriteTable.getCount()) {
            return null;
        }
        if (sprites[pictureIndex] == null) {
            FileChunk pictureChunk = decompressChunkWithHeader(index);
            int imageWidth = spriteTable.getWidth(pictureIndex);
            int imageHeight = spriteTable.getHeight(pictureIndex);
            int textureWidth = Uint16Utility.nearestPowerOfTwo(imageWidth);
            int textureHeight = Uint16Utility.nearestPowerOfTwo(imageHeight);
            int textureId = EgaImageDecoder.uploadPlanarTexture(
                    renderer, pictureChunk.getChunk(), imageWidth, imageHeight,
                    textureWidth, textureHeight, true, false);
            sprites[pictureIndex] = new Picture(textureId, imageWidth, imageHeight, textureWidth, textureHeight);
        }
        return sprites[pictureIndex];
    }

    public Font getFont(int index) {
        if (index < 3 || index >= staticData.indexOfFirstPicture()) {
            Logging.getInstance().fatalError("No font found at index " + index + " in " + staticData.filename());
        }
        int indexInFontArray = index - 3;
        if (fonts[indexInFontArray] != null) {
            return fonts[indexInFontArray];
        }

        FileChunk fontChunk = decompressChunkWithHeader(index);
        byte[] chunkBytes = fontChunk.getChunk();

        int lineHeight = BinaryUtils.readUInt16LE(chunkBytes, 0);
        int[] characterOffset = new int[Font.NUM_CHAR];
        for (int i = 0; i < Font.NUM_CHAR; i++) {
            characterOffset[i] = BinaryUtils.readUInt16LE(chunkBytes, 2 + (i * 2));
        }
        byte[] width = new byte[Font.NUM_CHAR];
        System.arraycopy(chunkBytes, 514, width, 0, Font.NUM_CHAR);

        boolean[] fontPicture = new boolean[16 * 256 * lineHeight];
        for (int i = 0; i < 256; i++) {
            if (characterOffset[i] == 0) {
                continue;
            }
            int charWidth = width[i] & 0xFF;
            int sourceLength = (charWidth < 9) ? 1 : 2;
            for (int y = 0; y < lineHeight; y++) {
                for (int x = 0; x < sourceLength; x++) {
                    int sourceByte = chunkBytes[characterOffset[i] + (y * sourceLength) + x] & 0xFF;
                    int destinationY = (i * lineHeight) + y;
                    int destinationX = x * 8;
                    for (int b = 0; b < 8; b++) {
                        fontPicture[destinationX + (destinationY * 16) + 7 - b] = (sourceByte & (1 << b)) != 0;
                    }
                }
            }
        }

        TextureAtlas textureAtlas = createTextureAtlasForFont(fontPicture, lineHeight);
        fonts[indexInFontArray] = new Font(width, textureAtlas);
        return fonts[indexInFontArray];
    }

    public Font getDefaultFont(int lineHeight) {
        return DefaultFont.get(renderer, lineHeight);
    }

    public LevelLocationNames getWorldLocationNames(int index) {
        if (worldLocationNames[index] == null) {
            FileChunk locationNamesChunk = decompressChunkWithHeader(staticData.indexOfFirstWorldLocationNames() + index);
            worldLocationNames[index] = new LevelLocationNames(locationNamesChunk);
        }
        return worldLocationNames[index];
    }

    public int getNumberOfWorldLocationNames() {
        return staticData.indexOfLastWorldLocationNames() - staticData.indexOfFirstWorldLocationNames() + 1;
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

    public int getHandPictureIndex() {
        return staticData.indexOfHandPicture();
    }

    public TextureAtlas getTilesSize8() {
        return tilesSize8TextureAtlas;
    }

    public TextureAtlas getTilesSize8Masked() {
        return tilesSize8MaskedTextureAtlas;
    }

    public TextureAtlas getTilesSize16() {
        return tilesSize16TextureAtlas;
    }

    public TextureAtlas getTilesSize16Masked() {
        return tilesSize16MaskedTextureAtlas;
    }

    public int getNumberOfTilesSize16(boolean masked) {
        return masked
                ? staticData.indexOfLastTileSize16Masked() - staticData.indexOfFirstTileSize16Masked() + 1
                : staticData.indexOfLastTileSize16() - staticData.indexOfFirstTileSize16() + 1;
    }

    private TextureAtlas createTextureAtlasForTilesSize8(FileChunk decompressedChunk, boolean masked) {
        int numberOfColumns = masked ? 3 : 8;
        int numberOfRows = masked ? 4 : 13;
        int textureId = renderer.generateTextureId();
        TextureAtlas textureAtlas = new TextureAtlas(textureId, 8, 8, numberOfColumns, numberOfRows, 2, 2);
        int inputSizeOfTileInBytes = masked ? 40 : 32;
        byte[] textureImage = new byte[64 * 4];
        byte[] chunk = decompressedChunk.getChunk();
        int numberOfTiles = numberOfColumns * numberOfRows;

        for (int tile = 0; tile < numberOfTiles; tile++) {
            EgaImageDecoder.decodePlanarTile(
                    chunk, tile * inputSizeOfTileInBytes, 8, 8, 8, masked, false, textureImage);
            textureAtlas.storeImage(tile, textureImage);
        }

        renderer.loadPixelDataIntoTexture(
                textureAtlas.getTextureWidth(),
                textureAtlas.getTextureHeight(),
                textureAtlas.getTexturePixelData(),
                textureAtlas.getTextureId());
        return textureAtlas;
    }

    private TextureAtlas createTextureAtlasForTilesSize16(boolean masked) {
        int numberOfTiles = getNumberOfTilesSize16(masked);
        int numberOfColumns = 512 / 18;
        int numberOfRows = 512 / 18;
        int textureId = renderer.generateTextureId();
        TextureAtlas textureAtlas = new TextureAtlas(textureId, 16, 16, numberOfColumns, numberOfRows, 2, 2);
        int inputSizeOfTileInBytes = masked ? 160 : 128;
        byte[] textureImage = new byte[256 * 4];

        for (int tile = 0; tile < numberOfTiles; tile++) {
            int pictureIndexTileSize16 = (masked
                    ? staticData.indexOfFirstTileSize16Masked()
                    : staticData.indexOfFirstTileSize16()) + tile;
            FileChunk chunkTileSize16 = decompressRawChunk(pictureIndexTileSize16, inputSizeOfTileInBytes);
            EgaImageDecoder.decodePlanarTile(
                    chunkTileSize16.getChunk(), 0, 32, 16, 16, masked, false, textureImage);
            textureAtlas.storeImage(tile, textureImage);
        }

        renderer.loadPixelDataIntoTexture(
                textureAtlas.getTextureWidth(),
                textureAtlas.getTextureHeight(),
                textureAtlas.getTexturePixelData(),
                textureAtlas.getTextureId());
        return textureAtlas;
    }

    private TextureAtlas createTextureAtlasForFont(boolean[] fontPicture, int lineHeight) {
        int textureId = renderer.generateTextureId();
        TextureAtlas textureAtlas = new TextureAtlas(textureId, 16, lineHeight, 16, 16, 0, 16 - lineHeight);
        byte[] textureImage = new byte[16 * lineHeight * 4];

        for (int i = 0; i < 256; i++) {
            for (int h = 0; h < lineHeight; h++) {
                int outputPixelOffset = (h * 16) * 4;
                for (int w = 0; w < 16; w++) {
                    boolean fontBit = fontPicture[(16 * lineHeight * i) + (16 * h) + w];
                    textureImage[outputPixelOffset] = (byte) 255;
                    textureImage[outputPixelOffset + 1] = (byte) 255;
                    textureImage[outputPixelOffset + 2] = (byte) 255;
                    textureImage[outputPixelOffset + 3] = (byte) (fontBit ? 255 : 0);
                    outputPixelOffset += 4;
                }
            }
            textureAtlas.storeImage(i, textureImage);
        }

        renderer.loadPixelDataIntoTexture(
                textureAtlas.getTextureWidth(),
                textureAtlas.getTextureHeight(),
                textureAtlas.getTexturePixelData(),
                textureAtlas.getTextureId());
        return textureAtlas;
    }
}
