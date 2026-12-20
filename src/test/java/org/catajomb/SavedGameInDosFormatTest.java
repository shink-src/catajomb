package org.catajomb;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import org.catajomb.abyss.SavedGameInDosFormatConfigAbyss;
import org.catajomb.engine.FileChunk;
import org.catajomb.engine.SavedGameInDosFormat;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SavedGameInDosFormatTest {
    private static byte[] loadResource(String name) throws IOException {
        try (InputStream is = SavedGameInDosFormatTest.class.getResourceAsStream("/dos_saves/" + name)) {
            if (is == null) {
                throw new IllegalStateException("Missing resource: " + name);
            }
            return is.readAllBytes();
        }
    }

    private static void checkObjectIsPlayer(SavedGameInDosFormat.ObjectInDosFormat object) {
        assertEquals(1, object.obclass);
        assertEquals(26214, object.size);
    }

    private static void checkObjectRanges(SavedGameInDosFormat.ObjectInDosFormat object) {
        assertTrue(object.active <= 3);
        assertTrue(object.obclass <= 39);
        assertTrue(object.dir <= 8);
        assertTrue(object.speed <= 10000);
        assertTrue(object.hitpoints <= 100);
        assertTrue(object.angle <= 359);
    }

    private static void checkObjectCoordinates(
            SavedGameInDosFormat.ObjectInDosFormat object, int mapWidth, int mapHeight) {
        assertTrue(object.tilex >= 1 && object.tilex <= mapWidth - 1);
        assertTrue(object.tiley >= 1 && object.tiley <= mapHeight - 1);

        int tileScaleFactor = 65536;
        assertTrue(object.x >= (object.tilex - 0.5) * tileScaleFactor);
        assertTrue(object.x <= (object.tilex + 1.5) * tileScaleFactor);
        assertTrue(object.y >= (object.tiley - 0.5) * tileScaleFactor);
        assertTrue(object.y <= (object.tiley + 1.5) * tileScaleFactor);
    }

    @Test
    void loadInvalidSavedGameNullptr() {
        SavedGameInDosFormat savedGame = new SavedGameInDosFormat(null, SavedGameInDosFormatConfigAbyss.CONFIG_ABYSS);
        assertFalse(savedGame.load());
        assertEquals("data is null", savedGame.getErrorMessage());
    }

    @Test
    void loadInvalidSavedGameTooSmallForHeader() {
        FileChunk fileChunk = new FileChunk(87);
        SavedGameInDosFormat savedGame = new SavedGameInDosFormat(fileChunk, SavedGameInDosFormatConfigAbyss.CONFIG_ABYSS);
        assertFalse(savedGame.load());
        assertEquals("too small to contain header", savedGame.getErrorMessage());
    }

    @Test
    void loadSavedGameAbyssV112() throws IOException {
        int mapWidth = 40;
        int mapHeight = 28;
        byte[] raw = loadResource("rawSavedGameDataCatacombAbyssV112.bin");
        assertEquals(6276, raw.length);

        SavedGameInDosFormat savedGame = new SavedGameInDosFormat(
                new FileChunk(raw), SavedGameInDosFormatConfigAbyss.CONFIG_ABYSS_V112);
        assertTrue(savedGame.load());

        assertEquals(0, savedGame.getFreezeTime());
        assertEquals(5, savedGame.getBolts());
        assertEquals(4, savedGame.getNukes());
        assertEquals(3, savedGame.getPotions());
        assertEquals(1, savedGame.getKeys(0));
        assertEquals(0, savedGame.getKeys(1));
        assertEquals(1, savedGame.getKeys(2));
        assertEquals(0, savedGame.getKeys(3));
        assertEquals(1, savedGame.getScrolls(0));
        assertEquals(0, savedGame.getScrolls(1));
        assertEquals(92, savedGame.getBody());

        int planeSize = mapWidth * mapHeight * 2;
        assertEquals(planeSize, savedGame.getPlane0().getSize());
        assertEquals(planeSize, savedGame.getPlane2().getSize());
        assertEquals(65, savedGame.getNumberOfObjects());

        SavedGameInDosFormat.ObjectInDosFormat firstObject = savedGame.getObject(0);
        assertEquals(0, firstObject.flags);
        assertEquals(0, firstObject.distance);
        assertEquals(0, firstObject.viewx);
        assertEquals(0, firstObject.viewheight);
        assertEquals(26214, firstObject.size);
        checkObjectIsPlayer(firstObject);

        for (int i = 0; i < savedGame.getNumberOfObjects(); i++) {
            SavedGameInDosFormat.ObjectInDosFormat object = savedGame.getObject(i);
            if (object.active != 8) {
                checkObjectRanges(object);
                checkObjectCoordinates(object, mapWidth, mapHeight);
            }
        }
    }

    @Test
    void loadSavedGameAbyss() throws IOException {
        int mapWidth = 40;
        int mapHeight = 28;
        byte[] raw = loadResource("rawSavedGameDataCatacombAbyss.bin");
        assertEquals(5504, raw.length);

        SavedGameInDosFormat savedGame = new SavedGameInDosFormat(
                new FileChunk(raw), SavedGameInDosFormatConfigAbyss.CONFIG_ABYSS);
        assertTrue(savedGame.load());

        assertEquals(0, savedGame.getFreezeTime());
        assertEquals(0, savedGame.getMapOn());
        assertEquals(4, savedGame.getBolts());
        assertEquals(3, savedGame.getNukes());
        assertEquals(2, savedGame.getPotions());
        assertEquals(1, savedGame.getKeys(0));
        assertEquals(0, savedGame.getKeys(1));
        assertEquals(1, savedGame.getKeys(2));
        assertEquals(0, savedGame.getKeys(3));
        assertEquals(1, savedGame.getScrolls(0));
        assertEquals(0, savedGame.getScrolls(1));
        assertEquals(36, savedGame.getBody());
        assertTrue(savedGame.getEasyModeOn());

        int planeSize = mapWidth * mapHeight * 2;
        assertEquals(planeSize, savedGame.getPlane0().getSize());
        assertEquals(planeSize, savedGame.getPlane2().getSize());
        assertEquals(54, savedGame.getNumberOfObjects());

        SavedGameInDosFormat.ObjectInDosFormat firstObject = savedGame.getObject(0);
        assertEquals(0, firstObject.flags);
        assertEquals(0, firstObject.distance);
        assertEquals(0, firstObject.viewx);
        assertEquals(0, firstObject.viewheight);
        assertEquals(26214, firstObject.size);
        checkObjectIsPlayer(firstObject);

        SavedGameInDosFormat.ObjectInDosFormat lastObject = savedGame.getObject(53);
        assertEquals(1, lastObject.flags);
        assertEquals(0, lastObject.distance);
        assertEquals(0, lastObject.viewx);
        assertEquals(0, lastObject.viewheight);
        assertEquals(17920, lastObject.size);

        for (int i = 0; i < savedGame.getNumberOfObjects(); i++) {
            SavedGameInDosFormat.ObjectInDosFormat object = savedGame.getObject(i);
            checkObjectRanges(object);
            checkObjectCoordinates(object, mapWidth, mapHeight);
        }
    }

    @Test
    void loadInvalidSavedGameNoObjectsFound() throws IOException {
        byte[] raw = loadResource("rawSavedGameDataCatacombAbyss.bin");
        byte[] withoutObjects = Arrays.copyOf(raw, 2000);
        SavedGameInDosFormat savedGame = new SavedGameInDosFormat(
                new FileChunk(withoutObjects), SavedGameInDosFormatConfigAbyss.CONFIG_ABYSS);
        assertFalse(savedGame.load());
    }
}
