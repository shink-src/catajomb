package org.catajomb;

import org.catajomb.cat3d.SavedGameConverterCatacomb3D;
import org.catajomb.cat3d.DecorateCatacomb3D;
import org.catajomb.engine.Decorate;
import org.catajomb.engine.GameId;
import org.catajomb.engine.SavedGameInDosFormat;
import org.catajomb.engine.StringUtility;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SavedGameConverterCatacomb3DTest {
    private static void checkDosObjectIsConvertible(GameId gameId, SavedGameInDosFormat.ObjectInDosFormat dosObject) {
        SavedGameConverterCatacomb3D converter = new SavedGameConverterCatacomb3D(gameId);
        int actorId = converter.getActorId(dosObject);
        Decorate.DecorateActor actor = DecorateCatacomb3D.DECORATE_ACTORS.get(actorId);
        assertNotNull(actor, () -> "Missing actor " + actorId + " for state16=" + StringUtility.intToHexadecimal(dosObject.state16));
        Decorate.DecorateStateId stateId = converter.getDecorateStateId(dosObject);
        Decorate.DecorateState state = actor.states.get(stateId);
        assertNotNull(state, () -> "Missing state " + stateId + " for state16=" + StringUtility.intToHexadecimal(dosObject.state16));
        int animationFrame = converter.getAnimationFrame(dosObject);
        assertTrue(animationFrame <= state.animation().size() - 1);
    }

    @Test
    void convertBonus() {
        int[] states = { 0x17C4, 0x17CE, 0x17D8, 0x17E2, 0x17EC, 0x17F6, 0x1800, 0x180A, 0x1814, 0x181E, 0x1828, 0x1832 };
        for (int s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 2;
            dosObject.temp1 = 7;
            dosObject.state16 = s;
            checkDosObjectIsConvertible(GameId.CATACOMB_3D_V100, dosObject);
            checkDosObjectIsConvertible(GameId.CATACOMB_3D_V122, dosObject);
        }
    }

    @Test
    void convertOrc() {
        int[][] states = {
                { 0x1664, 0x1940 },
                { 0x166E, 0x194A },
                { 0x1678, 0x1954 },
                { 0x1682, 0x195E },
                { 0x168C, 0x1968 },
                { 0x1696, 0x1972 },
                { 0x16A0, 0x197C },
                { 0x16AA, 0x1986 },
                { 0x16B4, 0x1990 },
                { 0x16BE, 0x199A },
                { 0x16C8, 0x19A4 },
                { 0x19AE, 0x19AE },
        };
        for (int[] s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 3;
            dosObject.temp1 = 0;
            dosObject.state16 = s[0];
            checkDosObjectIsConvertible(GameId.CATACOMB_3D_V100, dosObject);
            dosObject.state16 = s[1];
            checkDosObjectIsConvertible(GameId.CATACOMB_3D_V122, dosObject);
        }
    }

    @Test
    void convertBat() {
        int[][] states = {
                { 0x1844, 0x1B20 },
                { 0x184E, 0x1B2A },
                { 0x1858, 0x1B34 },
                { 0x1862, 0x1B3E },
                { 0x186C, 0x1B48 },
                { 0x1876, 0x1B52 },
                { 0x1880, 0x1B5C },
        };
        for (int[] s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 4;
            dosObject.temp1 = 0;
            dosObject.state16 = s[0];
            checkDosObjectIsConvertible(GameId.CATACOMB_3D_V100, dosObject);
            dosObject.state16 = s[1];
            checkDosObjectIsConvertible(GameId.CATACOMB_3D_V122, dosObject);
        }
    }

    @Test
    void convertTroll() {
        int[][] states = {
                { 0x15EC, 0x18C8 },
                { 0x15F6, 0x18D2 },
                { 0x1600, 0x18DC },
                { 0x160A, 0x18E6 },
                { 0x1614, 0x18F0 },
                { 0x161E, 0x18FA },
                { 0x1628, 0x1904 },
                { 0x1632, 0x190E },
                { 0x163C, 0x1918 },
                { 0x1646, 0x1922 },
                { 0x1650, 0x192C },
                { 0x1936, 0x1936 },
        };
        for (int[] s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 6;
            dosObject.temp1 = 0;
            dosObject.state16 = s[0];
            checkDosObjectIsConvertible(GameId.CATACOMB_3D_V100, dosObject);
            dosObject.state16 = s[1];
            checkDosObjectIsConvertible(GameId.CATACOMB_3D_V122, dosObject);
        }
    }

    @Test
    void convertDemon() {
        int[][] states = {
                { 0x16DC, 0x19B8 },
                { 0x16E6, 0x19C2 },
                { 0x16F0, 0x19CC },
                { 0x16FA, 0x19D6 },
                { 0x1704, 0x19E0 },
                { 0x170E, 0x19EA },
                { 0x1718, 0x19F4 },
                { 0x1722, 0x19FE },
                { 0x172C, 0x1A08 },
                { 0x1736, 0x1A12 },
                { 0x1740, 0x1A1C },
                { 0x1A26, 0x1A26 },
        };
        for (int[] s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 7;
            dosObject.temp1 = 0;
            dosObject.state16 = s[0];
            checkDosObjectIsConvertible(GameId.CATACOMB_3D_V100, dosObject);
            dosObject.state16 = s[1];
            checkDosObjectIsConvertible(GameId.CATACOMB_3D_V122, dosObject);
        }
    }

    @Test
    void convertMage() {
        int[][] states = {
                { 0x1768, 0x1A44 },
                { 0x1772, 0x1A4E },
                { 0x177C, 0x1A58 },
                { 0x1786, 0x1A62 },
                { 0x1790, 0x1A6C },
                { 0x179A, 0x1A76 },
                { 0x17A4, 0x1A80 },
                { 0x17AE, 0x1A8A },
                { 0x1A94, 0x1A94 },
        };
        for (int[] s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 8;
            dosObject.temp1 = 0;
            dosObject.state16 = s[0];
            checkDosObjectIsConvertible(GameId.CATACOMB_3D_V100, dosObject);
            dosObject.state16 = s[1];
            checkDosObjectIsConvertible(GameId.CATACOMB_3D_V122, dosObject);
        }
    }

    @Test
    void convertPlayerShot() {
        int[][] states = {
                { 0x149A, 0x1776 },
                { 0x14A4, 0x1780 },
        };
        for (int[] s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 9;
            dosObject.temp1 = 0;
            dosObject.state16 = s[0];
            checkDosObjectIsConvertible(GameId.CATACOMB_3D_V100, dosObject);
            dosObject.state16 = s[1];
            checkDosObjectIsConvertible(GameId.CATACOMB_3D_V122, dosObject);
        }
    }

    @Test
    void convertPlayerBigShot() {
        int[][] states = {
                { 0x14B8, 0x1794 },
                { 0x14C2, 0x179E },
        };
        for (int[] s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 10;
            dosObject.temp1 = 0;
            dosObject.state16 = s[0];
            checkDosObjectIsConvertible(GameId.CATACOMB_3D_V100, dosObject);
            dosObject.state16 = s[1];
            checkDosObjectIsConvertible(GameId.CATACOMB_3D_V122, dosObject);
        }
    }

    @Test
    void convertMageShot() {
        int[][] states = {
                { 0x1754, 0x1A30 },
                { 0x175E, 0x1A3A },
        };
        for (int[] s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 11;
            dosObject.temp1 = 0;
            dosObject.state16 = s[0];
            checkDosObjectIsConvertible(GameId.CATACOMB_3D_V100, dosObject);
            dosObject.state16 = s[1];
            checkDosObjectIsConvertible(GameId.CATACOMB_3D_V122, dosObject);
        }
    }

    @Test
    void convertInert() {
        int[][] states = {
                { 0x183C, 0x183C },
                { 0x1846, 0x1846 },
                { 0x1850, 0x1850 },
                { 0x185A, 0x185A },
                { 0x1864, 0x1864 },
                { 0x186E, 0x186E },
                { 0x1646, 0x1922 },
                { 0x1650, 0x192C },
                { 0x1936, 0x1936 },
                { 0x16BE, 0x199A },
                { 0x16C8, 0x19A4 },
                { 0x19AE, 0x19AE },
                { 0x1736, 0x1A12 },
                { 0x1740, 0x1A1C },
                { 0x1A26, 0x1A26 },
                { 0x17AE, 0x1A8A },
                { 0x1A94, 0x1A94 },
                { 0x1808, 0x1AE4 },
                { 0x1812, 0x1AEE },
                { 0x181C, 0x1AF8 },
                { 0x1826, 0x1B02 },
                { 0x1830, 0x1B0C },
                { 0x1B16, 0x1B16 },
                { 0x1876, 0x1B52 },
                { 0x1880, 0x1B5C },
        };
        for (int[] s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 12;
            dosObject.temp1 = 0;
            dosObject.state16 = s[0];
            checkDosObjectIsConvertible(GameId.CATACOMB_3D_V100, dosObject);
            dosObject.state16 = s[1];
            checkDosObjectIsConvertible(GameId.CATACOMB_3D_V122, dosObject);
        }
    }

    @Test
    void convertBounce() {
        int[][] states = {
                { 0x188A, 0x1B66 },
                { 0x1894, 0x1B70 },
        };
        for (int[] s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 13;
            dosObject.temp1 = 0;
            dosObject.state16 = s[0];
            checkDosObjectIsConvertible(GameId.CATACOMB_3D_V100, dosObject);
            dosObject.state16 = s[1];
            checkDosObjectIsConvertible(GameId.CATACOMB_3D_V122, dosObject);
        }
    }

    @Test
    void convertNemesis() {
        int[][] states = {
                { 0x17C2, 0x1A9E },
                { 0x17CC, 0x1AA8 },
                { 0x17D6, 0x1AB2 },
                { 0x17E0, 0x1ABC },
                { 0x17EA, 0x1AC6 },
                { 0x17F4, 0x1AD0 },
                { 0x17FE, 0x1ADA },
                { 0x1808, 0x1AE4 },
                { 0x1812, 0x1AEE },
                { 0x181C, 0x1AF8 },
                { 0x1826, 0x1B02 },
                { 0x1830, 0x1B0C },
                { 0x1B16, 0x1B16 },
        };
        for (int[] s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 14;
            dosObject.temp1 = 0;
            dosObject.state16 = s[0];
            checkDosObjectIsConvertible(GameId.CATACOMB_3D_V100, dosObject);
            dosObject.state16 = s[1];
            checkDosObjectIsConvertible(GameId.CATACOMB_3D_V122, dosObject);
        }
    }

    @Test
    void convertGate() {
        int[][] states = {
                { 0x159C, 0x1878 },
                { 0x15A6, 0x1882 },
                { 0x15B0, 0x188C },
                { 0x15BA, 0x1896 },
                { 0x15C4, 0x18A0 },
                { 0x15CE, 0x18AA },
                { 0x15D8, 0x18B4 },
                { 0x15E2, 0x18BE },
        };
        for (int[] s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 15;
            dosObject.temp1 = 0;
            dosObject.state16 = s[0];
            checkDosObjectIsConvertible(GameId.CATACOMB_3D_V100, dosObject);
            dosObject.state16 = s[1];
            checkDosObjectIsConvertible(GameId.CATACOMB_3D_V122, dosObject);
        }
    }

}
