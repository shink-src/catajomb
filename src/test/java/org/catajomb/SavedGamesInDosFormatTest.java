package org.catajomb;

import java.io.IOException;
import java.io.InputStream;
import org.catajomb.abyss.SavedGameInDosFormatConfigAbyss;
import org.catajomb.engine.FileChunk;
import org.catajomb.engine.SavedGameInDosFormat;
import org.catajomb.engine.SavedGamesInDosFormat;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

class SavedGamesInDosFormatTest {
    @Test
    void loadSavedGames() throws IOException {
        SavedGamesInDosFormat savedGames = new SavedGamesInDosFormat(SavedGameInDosFormatConfigAbyss.CONFIG_ABYSS);
        assertEquals(0, savedGames.getSavedGameInDosFormat().size());

        savedGames.addSavedGame(null);
        assertEquals(0, savedGames.getSavedGameInDosFormat().size());

        byte[] raw;
        try (InputStream is = SavedGamesInDosFormatTest.class.getResourceAsStream(
                "/dos_saves/rawSavedGameDataCatacombAbyss.bin")) {
            assertNotNull(is);
            raw = is.readAllBytes();
        }
        FileChunk fileChunk = new FileChunk(raw);
        savedGames.addSavedGame(fileChunk, "abyss1");
        assertEquals(1, savedGames.getSavedGameInDosFormat().size());
        assertEquals("abyss1", savedGames.getSavedGameInDosFormat().get(0).getName());

        savedGames.addSavedGame(fileChunk, "abyss2");
        assertEquals(2, savedGames.getSavedGameInDosFormat().size());

        SavedGameInDosFormat firstSavedGame = savedGames.getSavedGameInDosFormat().get(0);
        assertNotNull(firstSavedGame);
        assertSame(firstSavedGame, savedGames.getSavedGameInDosFormat("abyss1"));
        assertNull(savedGames.getSavedGameInDosFormat("WrongName"));
    }
}
