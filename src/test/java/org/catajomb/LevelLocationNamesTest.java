package org.catajomb;

import java.nio.charset.StandardCharsets;
import org.catajomb.engine.FileChunk;
import org.catajomb.engine.LevelLocationNames;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LevelLocationNamesTest {
    @Test
    void emptyChunk() {
        FileChunk fileChunk = new FileChunk(0);
        LevelLocationNames levelLocationNames = new LevelLocationNames(fileChunk);
        assertEquals("", levelLocationNames.getLocationName(0));
    }

    @Test
    void multipleLines() {
        byte[] names = "\r\nCemetery\r\n\r\nGarden\r\n".getBytes(StandardCharsets.US_ASCII);
        FileChunk fileChunk = new FileChunk(names);
        LevelLocationNames levelLocationNames = new LevelLocationNames(fileChunk);
        assertEquals("", levelLocationNames.getLocationName(0));
        assertEquals("Cemetery", levelLocationNames.getLocationName(1));
        assertEquals("", levelLocationNames.getLocationName(2));
        assertEquals("Garden", levelLocationNames.getLocationName(3));
        assertEquals("", levelLocationNames.getLocationName(4));
    }
}
