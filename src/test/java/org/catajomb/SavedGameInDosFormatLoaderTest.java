package org.catajomb;

import java.io.IOException;
import java.io.InputStream;
import org.catajomb.abyss.DecorateAbyss;
import org.catajomb.abyss.SavedGameConverterAbyss;
import org.catajomb.abyss.SavedGameInDosFormatConfigAbyss;
import org.catajomb.engine.Actor;
import org.catajomb.engine.FileChunk;
import org.catajomb.engine.GameId;
import org.catajomb.engine.SavedGameInDosFormat;
import org.catajomb.engine.SavedGameInDosFormatLoader;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SavedGameInDosFormatLoaderTest {
    @Test
    void loadPlayerActorFromAbyssDosSave() throws IOException {
        byte[] raw;
        try (InputStream is = SavedGameInDosFormatLoaderTest.class.getResourceAsStream(
                "/dos_saves/rawSavedGameDataCatacombAbyss.bin")) {
            assertNotNull(is);
            raw = is.readAllBytes();
        }
        SavedGameInDosFormat savedGame = new SavedGameInDosFormat(
                new FileChunk(raw), SavedGameInDosFormatConfigAbyss.CONFIG_ABYSS);
        assertTrue(savedGame.load());

        SavedGameConverterAbyss converter = new SavedGameConverterAbyss(GameId.CATACOMB_ABYSS_V124);
        SavedGameInDosFormatLoader loader = new SavedGameInDosFormatLoader(
                savedGame, converter, DecorateAbyss.DECORATE_ABYSS_ALL);

        Actor playerActor = loader.loadPlayerActor();
        assertNotNull(playerActor);

        SavedGameInDosFormat.ObjectInDosFormat firstObject = savedGame.getObject(0);
        float expectedAngle = (float) (((360 + 90 - firstObject.angle) % 360 + 360) % 360);
        assertEquals(expectedAngle, playerActor.getAngle(), 1e-4f);
        assertEquals(savedGame.getBody(), playerActor.getHealth());
        assertEquals(DecorateAbyss.ACTOR_ID_PLAYER, playerActor.getDecorateActor().id);
        assertEquals((float) firstObject.x / 65536.0f, playerActor.getX(), 1e-4f);
        assertEquals((float) firstObject.y / 65536.0f, playerActor.getY(), 1e-4f);
        assertEquals(firstObject.tilex, playerActor.getTileX());
        assertEquals(firstObject.tiley, playerActor.getTileY());
    }
}
