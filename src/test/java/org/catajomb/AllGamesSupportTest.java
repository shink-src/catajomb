package org.catajomb;

import java.nio.file.Path;
import org.catajomb.abyss.GameAbyss;
import org.catajomb.apocalypse.AudioRepositoryApocalypse;
import org.catajomb.apocalypse.EgaGraphApocalypse;
import org.catajomb.apocalypse.GameApocalypse;
import org.catajomb.apocalypse.GameDetectionApocalypse;
import org.catajomb.apocalypse.GameMapsApocalypse;
import org.catajomb.armageddon.AudioRepositoryArmageddon;
import org.catajomb.armageddon.EgaGraphArmageddon;
import org.catajomb.armageddon.GameArmageddon;
import org.catajomb.armageddon.GameDetectionArmageddon;
import org.catajomb.armageddon.GameMapsArmageddon;
import org.catajomb.cat3d.AudioRepositoryCatacomb3D;
import org.catajomb.cat3d.EgaGraphCatacomb3D;
import org.catajomb.cat3d.GameCatacomb3D;
import org.catajomb.cat3d.GameDetectionCatacomb3D;
import org.catajomb.cat3d.GameMapsCatacomb3D;
import org.catajomb.engine.GameId;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AllGamesSupportTest {
    @TempDir
    Path tempDir;

    @Test
    void allGamesHaveDetectionMapsAndStaticAssets() {
        assertFalse(GameDetectionArmageddon.ARMAGEDDON_FILES.isEmpty());
        assertFalse(GameDetectionApocalypse.APOCALYPSE_FILES.isEmpty());
        assertFalse(GameDetectionCatacomb3D.CATACOMB3D_FILES_V100.isEmpty());
        assertFalse(GameDetectionCatacomb3D.CATACOMB3D_FILES_V122.isEmpty());

        assertFalse(GameMapsArmageddon.GAME_MAPS_INFO_ARMAGEDDON.isEmpty());
        assertFalse(GameMapsApocalypse.GAME_MAPS_INFO_APOCALYPSE.isEmpty());
        assertFalse(GameMapsCatacomb3D.GAME_MAPS_INFO_CATACOMB3D_V100.isEmpty());
        assertFalse(GameMapsCatacomb3D.GAME_MAPS_INFO_CATACOMB3D_V122.isEmpty());

        assertNotNull(EgaGraphArmageddon.EGA_GRAPH_ARMAGEDDON);
        assertNotNull(EgaGraphApocalypse.EGA_GRAPH_APOCALYPSE);
        assertNotNull(EgaGraphCatacomb3D.EGA_GRAPH_CATACOMB3D_V100);
        assertNotNull(EgaGraphCatacomb3D.EGA_GRAPH_CATACOMB3D_V122);

        assertNotNull(AudioRepositoryArmageddon.AUDIO_REPOSITORY_ARMAGEDDON);
        assertNotNull(AudioRepositoryApocalypse.AUDIO_REPOSITORY_APOCALYPSE);
        assertNotNull(AudioRepositoryCatacomb3D.AUDIO_REPOSITORY_CATACOMB3D);
    }

    @Test
    void gameFlagsAndIdsMatchExpectedSeries() {
        RendererStub renderer = new RendererStub();

        GameAbyss abyss = new GameAbyss(GameId.CATACOMB_ABYSS_V124, tempDir, renderer);
        assertEquals(GameId.CATACOMB_ABYSS_V124, abyss.getId());
        assertFalse(abyss.isCatacomb3D());
        assertTrue(abyss.isCatacombAdventureSeries());

        GameArmageddon armageddon = new GameArmageddon(tempDir, renderer);
        assertEquals(GameId.CATACOMB_ARMAGEDDON_V102, armageddon.getId());
        assertFalse(armageddon.isCatacomb3D());
        assertTrue(armageddon.isCatacombAdventureSeries());

        GameApocalypse apocalypse = new GameApocalypse(tempDir, renderer);
        assertEquals(GameId.CATACOMB_APOCALYPSE_V101, apocalypse.getId());
        assertFalse(apocalypse.isCatacomb3D());
        assertTrue(apocalypse.isCatacombAdventureSeries());

        GameCatacomb3D cat3d100 = new GameCatacomb3D(GameId.CATACOMB_3D_V100, tempDir, tempDir, renderer);
        assertEquals(GameId.CATACOMB_3D_V100, cat3d100.getId());
        assertTrue(cat3d100.isCatacomb3D());
        assertFalse(cat3d100.isCatacombAdventureSeries());

        GameCatacomb3D cat3d122 = new GameCatacomb3D(GameId.CATACOMB_3D_V122, tempDir, tempDir, renderer);
        assertEquals(GameId.CATACOMB_3D_V122, cat3d122.getId());
        assertTrue(cat3d122.isCatacomb3D());
        assertFalse(cat3d122.isCatacombAdventureSeries());
    }
}
