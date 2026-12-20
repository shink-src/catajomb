package org.catajomb;

import org.catajomb.engine.CommandLineParser;
import org.catajomb.engine.GameId;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CommandLineParserTest {
    @Test
    void defaultsWhenNoArgs() {
        CommandLineParser parser = new CommandLineParser();
        parser.parse(new String[0]);
        assertEquals("", parser.getFilenameIni());
        assertEquals("", parser.getFilenameLog());
        assertEquals("", parser.getSaveDir());
        assertEquals(GameId.NOT_DETECTED, parser.gameIdToStart());
        assertFalse(parser.useOpenGL());
    }

    @Test
    void parseGameFlagsCaseInsensitive() {
        CommandLineParser parser = new CommandLineParser();
        parser.parse(new String[] { "--abyss" });
        assertEquals(GameId.CATACOMB_ABYSS_V124, parser.gameIdToStart());

        parser = new CommandLineParser();
        parser.parse(new String[] { "--ABYSS_SW12" });
        assertEquals(GameId.CATACOMB_ABYSS_V112, parser.gameIdToStart());

        parser = new CommandLineParser();
        parser.parse(new String[] { "--abyss_sw13" });
        assertEquals(GameId.CATACOMB_ABYSS_V113, parser.gameIdToStart());

        parser = new CommandLineParser();
        parser.parse(new String[] { "--descent" });
        assertEquals(GameId.CATACOMB_3D_V122, parser.gameIdToStart());

        parser = new CommandLineParser();
        parser.parse(new String[] { "--cat3d_100" });
        assertEquals(GameId.CATACOMB_3D_V100, parser.gameIdToStart());

        parser = new CommandLineParser();
        parser.parse(new String[] { "--armageddon" });
        assertEquals(GameId.CATACOMB_ARMAGEDDON_V102, parser.gameIdToStart());

        parser = new CommandLineParser();
        parser.parse(new String[] { "--apocalypse" });
        assertEquals(GameId.CATACOMB_APOCALYPSE_V101, parser.gameIdToStart());
    }

    @Test
    void parsePaths() {
        CommandLineParser parser = new CommandLineParser();
        parser.parse(new String[] { "--ini", "custom.ini", "--log", "custom.log", "--savedir", "/tmp/saves", "--abyss", "--opengl" });
        assertEquals("custom.ini", parser.getFilenameIni());
        assertEquals("custom.log", parser.getFilenameLog());
        assertEquals("/tmp/saves", parser.getSaveDir());
        assertEquals(GameId.CATACOMB_ABYSS_V124, parser.gameIdToStart());
        assertTrue(parser.useOpenGL());
    }
}
