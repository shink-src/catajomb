package org.catajomb;

import org.catajomb.armageddon.SavedGameConverterArmageddon;
import org.catajomb.armageddon.DecorateArmageddon;
import org.catajomb.engine.Decorate;
import org.catajomb.engine.SavedGameInDosFormat;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SavedGameConverterArmageddonTest {
    private static final long FAR_POINTER_OFFSET = 0x1A20000L;

    private static void checkDosObjectIsConvertible(SavedGameInDosFormat.ObjectInDosFormat dosObject) {
        SavedGameConverterArmageddon converter = new SavedGameConverterArmageddon();
        converter.setFarPointerOffset(FAR_POINTER_OFFSET + 0x1A580000L);
        int actorId = converter.getActorId(dosObject);
        Decorate.DecorateActor actor = DecorateArmageddon.DECORATE_ACTORS.get(actorId);
        assertNotNull(actor, () -> "Missing actor " + actorId + " for obclass=" + dosObject.obclass + " state32=" + Long.toHexString(dosObject.state32));
        Decorate.DecorateStateId stateId = converter.getDecorateStateId(dosObject);
        Decorate.DecorateState state = actor.states.get(stateId);
        assertNotNull(state, () -> "Missing state " + stateId + " for obclass=" + dosObject.obclass + " state32=" + Long.toHexString(dosObject.state32));
        int animationFrame = converter.getAnimationFrame(dosObject);
        assertTrue(animationFrame <= state.animation().size() - 1);
    }

    @Test
    void convertBonus() {
        long[] states = { 0x1A5A0000L + FAR_POINTER_OFFSET, 0x1A5B0000L + FAR_POINTER_OFFSET, 0x1A5C0000L + FAR_POINTER_OFFSET, 0x1A5D0000L + FAR_POINTER_OFFSET, 0x1A5E0000L + FAR_POINTER_OFFSET, 0x1A5F0000L + FAR_POINTER_OFFSET, 0x1A600000L + FAR_POINTER_OFFSET, 0x1A610000L + FAR_POINTER_OFFSET, 0x1A620000L + FAR_POINTER_OFFSET, 0x1A630000L + FAR_POINTER_OFFSET, 0x1A640000L + FAR_POINTER_OFFSET, 0x1A650000L + FAR_POINTER_OFFSET, 0x1A660000L + FAR_POINTER_OFFSET, 0x1A670000L + FAR_POINTER_OFFSET, 0x1A680000L + FAR_POINTER_OFFSET, 0x1A690000L + FAR_POINTER_OFFSET, 0x1A6A0000L + FAR_POINTER_OFFSET, 0x1A6B0000L + FAR_POINTER_OFFSET, 0x1A6C0000L + FAR_POINTER_OFFSET, 0x1A6D0000L + FAR_POINTER_OFFSET, 0x1A6E0000L + FAR_POINTER_OFFSET, 0x1A6F0000L + FAR_POINTER_OFFSET, 0x1A700000L + FAR_POINTER_OFFSET, 0x1A710000L + FAR_POINTER_OFFSET, 0x1A720000L + FAR_POINTER_OFFSET, 0x1A760000L + FAR_POINTER_OFFSET, 0x1A770000L + FAR_POINTER_OFFSET };
        for (long s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 2;
            dosObject.temp1 = 0;
            dosObject.state32 = s;
            checkDosObjectIsConvertible(dosObject);
        }
    }

    @Test
    void convertSuccubus() {
        long[] states = { 0x1ACB0000L + FAR_POINTER_OFFSET, 0x1ACC0000L + FAR_POINTER_OFFSET, 0x1ACD0000L + FAR_POINTER_OFFSET, 0x1ACE0000L + FAR_POINTER_OFFSET, 0x1ACF0000L + FAR_POINTER_OFFSET, 0x1AD00000L + FAR_POINTER_OFFSET, 0x1AD10000L + FAR_POINTER_OFFSET, 0x1AD20000L + FAR_POINTER_OFFSET, 0x1AD30000L + FAR_POINTER_OFFSET, 0x1AD40000L + FAR_POINTER_OFFSET, 0x1AD50000L + FAR_POINTER_OFFSET };
        for (long s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 3;
            dosObject.temp1 = 0;
            dosObject.state32 = s;
            checkDosObjectIsConvertible(dosObject);
        }
    }

    @Test
    void convertBat() {
        long[] states = { 0x1B0B0000L + FAR_POINTER_OFFSET, 0x1B0C0000L + FAR_POINTER_OFFSET, 0x1B0D0000L + FAR_POINTER_OFFSET, 0x1B0E0000L + FAR_POINTER_OFFSET, 0x1B0F0000L + FAR_POINTER_OFFSET, 0x1B100000L + FAR_POINTER_OFFSET, 0x1B110000L + FAR_POINTER_OFFSET };
        for (long s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 4;
            dosObject.temp1 = 0;
            dosObject.state32 = s;
            checkDosObjectIsConvertible(dosObject);
        }
    }

    @Test
    void convertSkeleton() {
        long[] states = { 0x1AB10000L + FAR_POINTER_OFFSET, 0x1AB20000L + FAR_POINTER_OFFSET, 0x1AB30000L + FAR_POINTER_OFFSET, 0x1AB40000L + FAR_POINTER_OFFSET, 0x1AB50000L + FAR_POINTER_OFFSET, 0x1AB60000L + FAR_POINTER_OFFSET, 0x1AB70000L + FAR_POINTER_OFFSET, 0x1AB80000L + FAR_POINTER_OFFSET, 0x1AB90000L + FAR_POINTER_OFFSET, 0x1ABA0000L + FAR_POINTER_OFFSET, 0x1ABB0000L + FAR_POINTER_OFFSET, 0x1ABC0000L + FAR_POINTER_OFFSET };
        for (long s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 5;
            dosObject.temp1 = 0;
            dosObject.state32 = s;
            checkDosObjectIsConvertible(dosObject);
        }
    }

    @Test
    void convertFatDemon() {
        long[] states = { 0x1A830000L + FAR_POINTER_OFFSET, 0x1A840000L + FAR_POINTER_OFFSET, 0x1A850000L + FAR_POINTER_OFFSET, 0x1A860000L + FAR_POINTER_OFFSET, 0x1A870000L + FAR_POINTER_OFFSET, 0x1A880000L + FAR_POINTER_OFFSET, 0x1A890000L + FAR_POINTER_OFFSET, 0x1A8A0000L + FAR_POINTER_OFFSET, 0x1A8B0000L + FAR_POINTER_OFFSET, 0x1A8C0000L + FAR_POINTER_OFFSET, 0x1A8D0000L + FAR_POINTER_OFFSET, 0x1A8E0000L + FAR_POINTER_OFFSET, 0x1A8F0000L + FAR_POINTER_OFFSET, 0x1A900000L + FAR_POINTER_OFFSET, 0x1A910000L + FAR_POINTER_OFFSET, 0x1A920000L + FAR_POINTER_OFFSET, 0x1A930000L + FAR_POINTER_OFFSET };
        for (long s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 6;
            dosObject.temp1 = 0;
            dosObject.state32 = s;
            checkDosObjectIsConvertible(dosObject);
        }
    }

    @Test
    void convertGodess() {
        long[] states = { 0x1B120000L + FAR_POINTER_OFFSET, 0x1B130000L + FAR_POINTER_OFFSET, 0x1B140000L + FAR_POINTER_OFFSET, 0x1B150000L + FAR_POINTER_OFFSET, 0x1B160000L + FAR_POINTER_OFFSET, 0x1B170000L + FAR_POINTER_OFFSET, 0x1B180000L + FAR_POINTER_OFFSET, 0x1B190000L + FAR_POINTER_OFFSET, 0x1B1A0000L + FAR_POINTER_OFFSET, 0x1B1B0000L + FAR_POINTER_OFFSET, 0x1B1C0000L + FAR_POINTER_OFFSET, 0x1B1D0000L + FAR_POINTER_OFFSET };
        for (long s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 7;
            dosObject.temp1 = 0;
            dosObject.state32 = s;
            checkDosObjectIsConvertible(dosObject);
        }
    }

    @Test
    void convertMage() {
        long[] states = { 0x1AD70000L + FAR_POINTER_OFFSET, 0x1AD80000L + FAR_POINTER_OFFSET, 0x1AD90000L + FAR_POINTER_OFFSET, 0x1ADA0000L + FAR_POINTER_OFFSET, 0x1ADB0000L + FAR_POINTER_OFFSET, 0x1ADC0000L + FAR_POINTER_OFFSET, 0x1ADD0000L + FAR_POINTER_OFFSET };
        for (long s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 8;
            dosObject.temp1 = 0;
            dosObject.state32 = s;
            checkDosObjectIsConvertible(dosObject);
        }
    }

    @Test
    void convertPlayerShot() {
        long[] states = { 0x1A530000L + FAR_POINTER_OFFSET, 0x1A540000L + FAR_POINTER_OFFSET, 0x1A550000L + FAR_POINTER_OFFSET, 0x1A560000L + FAR_POINTER_OFFSET, 0x1A570000L + FAR_POINTER_OFFSET };
        for (long s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 9;
            dosObject.temp1 = 0;
            dosObject.state32 = s;
            checkDosObjectIsConvertible(dosObject);
        }
    }

    @Test
    void convertPlayerBigShot() {
        long[] states = { 0x1A530000L + FAR_POINTER_OFFSET, 0x1A540000L + FAR_POINTER_OFFSET, 0x1A550000L + FAR_POINTER_OFFSET, 0x1A560000L + FAR_POINTER_OFFSET, 0x1A570000L + FAR_POINTER_OFFSET };
        for (long s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 10;
            dosObject.temp1 = 0;
            dosObject.state32 = s;
            checkDosObjectIsConvertible(dosObject);
        }
    }

    @Test
    void convertMageShot() {
        long[] states = { 0x1ADE0000L + FAR_POINTER_OFFSET, 0x1ADF0000L + FAR_POINTER_OFFSET };
        for (long s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 11;
            dosObject.temp1 = 0;
            dosObject.state32 = s;
            checkDosObjectIsConvertible(dosObject);
        }
    }

    @Test
    void convertInert() {
        long[] states = { 0x1A550000L + FAR_POINTER_OFFSET, 0x1A560000L + FAR_POINTER_OFFSET, 0x1A570000L + FAR_POINTER_OFFSET, 0x1A720000L + FAR_POINTER_OFFSET, 0x1A780000L + FAR_POINTER_OFFSET, 0x1A790000L + FAR_POINTER_OFFSET, 0x1A7A0000L + FAR_POINTER_OFFSET, 0x1A7B0000L + FAR_POINTER_OFFSET, 0x1A7C0000L + FAR_POINTER_OFFSET, 0x1A7D0000L + FAR_POINTER_OFFSET, 0x1A8B0000L + FAR_POINTER_OFFSET, 0x1A8C0000L + FAR_POINTER_OFFSET, 0x1A8D0000L + FAR_POINTER_OFFSET, 0x1A8E0000L + FAR_POINTER_OFFSET, 0x1A8F0000L + FAR_POINTER_OFFSET, 0x1A900000L + FAR_POINTER_OFFSET, 0x1A910000L + FAR_POINTER_OFFSET, 0x1A920000L + FAR_POINTER_OFFSET, 0x1A930000L + FAR_POINTER_OFFSET, 0x1AA80000L + FAR_POINTER_OFFSET, 0x1AA90000L + FAR_POINTER_OFFSET, 0x1AAA0000L + FAR_POINTER_OFFSET, 0x1AAB0000L + FAR_POINTER_OFFSET, 0x1AAC0000L + FAR_POINTER_OFFSET, 0x1ABA0000L + FAR_POINTER_OFFSET, 0x1ABB0000L + FAR_POINTER_OFFSET, 0x1ABC0000L + FAR_POINTER_OFFSET, 0x1AC60000L + FAR_POINTER_OFFSET, 0x1AC70000L + FAR_POINTER_OFFSET, 0x1AC80000L + FAR_POINTER_OFFSET, 0x1AD40000L + FAR_POINTER_OFFSET, 0x1AD50000L + FAR_POINTER_OFFSET, 0x1ADC0000L + FAR_POINTER_OFFSET, 0x1ADD0000L + FAR_POINTER_OFFSET, 0x1AEE0000L + FAR_POINTER_OFFSET, 0x1AEF0000L + FAR_POINTER_OFFSET, 0x1AF00000L + FAR_POINTER_OFFSET, 0x1AFA0000L + FAR_POINTER_OFFSET, 0x1AFB0000L + FAR_POINTER_OFFSET, 0x1AFC0000L + FAR_POINTER_OFFSET, 0x1AFD0000L + FAR_POINTER_OFFSET, 0x1B030000L + FAR_POINTER_OFFSET, 0x1B040000L + FAR_POINTER_OFFSET, 0x1B050000L + FAR_POINTER_OFFSET, 0x1B060000L + FAR_POINTER_OFFSET, 0x1B070000L + FAR_POINTER_OFFSET, 0x1B080000L + FAR_POINTER_OFFSET, 0x1B090000L + FAR_POINTER_OFFSET, 0x1B100000L + FAR_POINTER_OFFSET, 0x1B110000L + FAR_POINTER_OFFSET, 0x1B1C0000L + FAR_POINTER_OFFSET, 0x1B1D0000L + FAR_POINTER_OFFSET, 0x1B260000L + FAR_POINTER_OFFSET, 0x1B270000L + FAR_POINTER_OFFSET, 0x1B280000L + FAR_POINTER_OFFSET, 0x1B330000L + FAR_POINTER_OFFSET, 0x1B340000L + FAR_POINTER_OFFSET, 0x1B350000L + FAR_POINTER_OFFSET, 0x1B3E0000L + FAR_POINTER_OFFSET, 0x1B3F0000L + FAR_POINTER_OFFSET, 0x1B400000L + FAR_POINTER_OFFSET, 0x1B410000L + FAR_POINTER_OFFSET, 0x1B420000L + FAR_POINTER_OFFSET };
        for (long s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 12;
            dosObject.temp1 = 0;
            dosObject.state32 = s;
            checkDosObjectIsConvertible(dosObject);
        }
    }

    @Test
    void convertNemesis() {
        long[] states = { 0x1AFE0000L + FAR_POINTER_OFFSET, 0x1AFF0000L + FAR_POINTER_OFFSET, 0x1B000000L + FAR_POINTER_OFFSET, 0x1B010000L + FAR_POINTER_OFFSET, 0x1B020000L + FAR_POINTER_OFFSET, 0x1B030000L + FAR_POINTER_OFFSET, 0x1B040000L + FAR_POINTER_OFFSET, 0x1B050000L + FAR_POINTER_OFFSET, 0x1B060000L + FAR_POINTER_OFFSET, 0x1B070000L + FAR_POINTER_OFFSET, 0x1B080000L + FAR_POINTER_OFFSET, 0x1B090000L + FAR_POINTER_OFFSET };
        for (long s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 14;
            dosObject.temp1 = 0;
            dosObject.state32 = s;
            checkDosObjectIsConvertible(dosObject);
        }
    }

    @Test
    void convertSuccubusShot() {
        SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
        dosObject.obclass = 15;
        dosObject.temp1 = 0;
        dosObject.state32 = 0x1AD60000L + FAR_POINTER_OFFSET;
        checkDosObjectIsConvertible(dosObject);
    }

    @Test
    void convertGate() {
        long[] states = { 0x1A7E0000L + FAR_POINTER_OFFSET, 0x1A7F0000L + FAR_POINTER_OFFSET, 0x1A800000L + FAR_POINTER_OFFSET, 0x1A810000L + FAR_POINTER_OFFSET, 0x1A820000L + FAR_POINTER_OFFSET };
        for (long s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 16;
            dosObject.temp1 = 1;
            dosObject.state32 = s;
            checkDosObjectIsConvertible(dosObject);
        }
    }

    @Test
    void convertZombie() {
        long[] states = { 0x1B290000L + FAR_POINTER_OFFSET, 0x1B2A0000L + FAR_POINTER_OFFSET, 0x1B2B0000L + FAR_POINTER_OFFSET, 0x1B2C0000L + FAR_POINTER_OFFSET, 0x1B2D0000L + FAR_POINTER_OFFSET, 0x1B2E0000L + FAR_POINTER_OFFSET, 0x1B2F0000L + FAR_POINTER_OFFSET, 0x1B300000L + FAR_POINTER_OFFSET, 0x1B310000L + FAR_POINTER_OFFSET, 0x1B320000L + FAR_POINTER_OFFSET, 0x1B330000L + FAR_POINTER_OFFSET, 0x1B340000L + FAR_POINTER_OFFSET, 0x1B350000L + FAR_POINTER_OFFSET, 0x1B360000L + FAR_POINTER_OFFSET, 0x1B370000L + FAR_POINTER_OFFSET };
        for (long s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 17;
            dosObject.temp1 = 0;
            dosObject.state32 = s;
            checkDosObjectIsConvertible(dosObject);
        }
    }

    @Test
    void convertAnt() {
        long[] states = { 0x1B1E0000L + FAR_POINTER_OFFSET, 0x1B1F0000L + FAR_POINTER_OFFSET, 0x1B200000L + FAR_POINTER_OFFSET, 0x1B210000L + FAR_POINTER_OFFSET, 0x1B220000L + FAR_POINTER_OFFSET, 0x1B230000L + FAR_POINTER_OFFSET, 0x1B240000L + FAR_POINTER_OFFSET, 0x1B250000L + FAR_POINTER_OFFSET, 0x1B260000L + FAR_POINTER_OFFSET, 0x1B270000L + FAR_POINTER_OFFSET, 0x1B280000L + FAR_POINTER_OFFSET };
        for (long s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 18;
            dosObject.temp1 = 0;
            dosObject.state32 = s;
            checkDosObjectIsConvertible(dosObject);
        }
    }

    @Test
    void convertDragon() {
        long[] states = { 0x1A940000L + FAR_POINTER_OFFSET, 0x1A950000L + FAR_POINTER_OFFSET, 0x1A960000L + FAR_POINTER_OFFSET, 0x1A970000L + FAR_POINTER_OFFSET, 0x1A980000L + FAR_POINTER_OFFSET, 0x1A990000L + FAR_POINTER_OFFSET, 0x1A9A0000L + FAR_POINTER_OFFSET, 0x1A9B0000L + FAR_POINTER_OFFSET, 0x1A9C0000L + FAR_POINTER_OFFSET, 0x1A9D0000L + FAR_POINTER_OFFSET, 0x1A9E0000L + FAR_POINTER_OFFSET, 0x1A9F0000L + FAR_POINTER_OFFSET, 0x1AA00000L + FAR_POINTER_OFFSET, 0x1AA10000L + FAR_POINTER_OFFSET, 0x1AA20000L + FAR_POINTER_OFFSET, 0x1AA30000L + FAR_POINTER_OFFSET, 0x1AA40000L + FAR_POINTER_OFFSET, 0x1AA50000L + FAR_POINTER_OFFSET, 0x1AA60000L + FAR_POINTER_OFFSET, 0x1AA70000L + FAR_POINTER_OFFSET, 0x1AA80000L + FAR_POINTER_OFFSET, 0x1AA90000L + FAR_POINTER_OFFSET, 0x1AAA0000L + FAR_POINTER_OFFSET, 0x1AAB0000L + FAR_POINTER_OFFSET, 0x1AAC0000L + FAR_POINTER_OFFSET };
        for (long s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 19;
            dosObject.temp1 = 0;
            dosObject.state32 = s;
            checkDosObjectIsConvertible(dosObject);
        }
    }

    @Test
    void convertExplosion() {
        long[] states = { 0x1A550000L + FAR_POINTER_OFFSET, 0x1A560000L + FAR_POINTER_OFFSET, 0x1A570000L + FAR_POINTER_OFFSET, 0x1A590000L + FAR_POINTER_OFFSET };
        for (long s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 20;
            dosObject.temp1 = 0;
            dosObject.state32 = s;
            checkDosObjectIsConvertible(dosObject);
        }
    }

    @Test
    void convertEye() {
        long[] states = { 0x1ABD0000L + FAR_POINTER_OFFSET, 0x1ABE0000L + FAR_POINTER_OFFSET, 0x1ABF0000L + FAR_POINTER_OFFSET, 0x1AC00000L + FAR_POINTER_OFFSET, 0x1AC10000L + FAR_POINTER_OFFSET, 0x1AC20000L + FAR_POINTER_OFFSET, 0x1AC30000L + FAR_POINTER_OFFSET, 0x1AC40000L + FAR_POINTER_OFFSET, 0x1AC50000L + FAR_POINTER_OFFSET, 0x1AC60000L + FAR_POINTER_OFFSET, 0x1AC70000L + FAR_POINTER_OFFSET, 0x1AC80000L + FAR_POINTER_OFFSET };
        for (long s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 21;
            dosObject.temp1 = 0;
            dosObject.state32 = s;
            checkDosObjectIsConvertible(dosObject);
        }
    }

    @Test
    void convertWallSkeleton() {
        long[] states = { 0x1AAF0000L + FAR_POINTER_OFFSET, 0x1AB00000L + FAR_POINTER_OFFSET };
        for (long s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 22;
            dosObject.temp1 = 0;
            dosObject.state32 = s;
            checkDosObjectIsConvertible(dosObject);
        }
    }

    @Test
    void convertEyeShot() {
        long[] states = { 0x1AC90000L + FAR_POINTER_OFFSET, 0x1ACA0000L + FAR_POINTER_OFFSET };
        for (long s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 23;
            dosObject.temp1 = 0;
            dosObject.state32 = s;
            checkDosObjectIsConvertible(dosObject);
        }
    }

    @Test
    void convertTree() {
        long[] states = { 0x1B380000L + FAR_POINTER_OFFSET, 0x1B390000L + FAR_POINTER_OFFSET, 0x1B3A0000L + FAR_POINTER_OFFSET, 0x1B3B0000L + FAR_POINTER_OFFSET, 0x1B3C0000L + FAR_POINTER_OFFSET, 0x1B3D0000L + FAR_POINTER_OFFSET, 0x1B3E0000L + FAR_POINTER_OFFSET, 0x1B3F0000L + FAR_POINTER_OFFSET, 0x1B400000L + FAR_POINTER_OFFSET, 0x1B410000L + FAR_POINTER_OFFSET, 0x1B420000L + FAR_POINTER_OFFSET, 0x1B430000L + FAR_POINTER_OFFSET, 0x1B440000L + FAR_POINTER_OFFSET, 0x1B450000L + FAR_POINTER_OFFSET, 0x1B460000L + FAR_POINTER_OFFSET };
        for (long s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 24;
            dosObject.temp1 = 0;
            dosObject.state32 = s;
            checkDosObjectIsConvertible(dosObject);
        }
    }

    @Test
    void convertNemesisShot() {
        SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
        dosObject.obclass = 25;
        dosObject.temp1 = 0;
        dosObject.state32 = 0x1B0A0000L + FAR_POINTER_OFFSET;
        checkDosObjectIsConvertible(dosObject);
    }

    @Test
    void convertRedDemon() {
        long[] states = { 0x1AF10000L + FAR_POINTER_OFFSET, 0x1AF20000L + FAR_POINTER_OFFSET, 0x1AF30000L + FAR_POINTER_OFFSET, 0x1AF40000L + FAR_POINTER_OFFSET, 0x1AF50000L + FAR_POINTER_OFFSET, 0x1AF60000L + FAR_POINTER_OFFSET, 0x1AF70000L + FAR_POINTER_OFFSET, 0x1AF80000L + FAR_POINTER_OFFSET, 0x1AF90000L + FAR_POINTER_OFFSET, 0x1AFA0000L + FAR_POINTER_OFFSET, 0x1AFB0000L + FAR_POINTER_OFFSET, 0x1AFC0000L + FAR_POINTER_OFFSET, 0x1AFD0000L + FAR_POINTER_OFFSET };
        for (long s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 26;
            dosObject.temp1 = 0;
            dosObject.state32 = s;
            checkDosObjectIsConvertible(dosObject);
        }
    }

    @Test
    void convertFreezeTime() {
        long[] states = { 0x1A760000L + FAR_POINTER_OFFSET, 0x1A770000L + FAR_POINTER_OFFSET };
        for (long s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 27;
            dosObject.temp1 = 0;
            dosObject.state32 = s;
            checkDosObjectIsConvertible(dosObject);
        }
    }

    @Test
    void convertSolid() {
        long[] states = { 0x1B5B0000L + FAR_POINTER_OFFSET, 0x1B5C0000L + FAR_POINTER_OFFSET, 0x1B5D0000L + FAR_POINTER_OFFSET, 0x1B5E0000L + FAR_POINTER_OFFSET, 0x1B5F0000L + FAR_POINTER_OFFSET, 0x1B600000L + FAR_POINTER_OFFSET, 0x1B610000L + FAR_POINTER_OFFSET };
        for (long s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 28;
            dosObject.temp1 = 0;
            dosObject.state32 = s;
            checkDosObjectIsConvertible(dosObject);
        }
    }

    @Test
    void convertDragonShot() {
        long[] states = { 0x1AAD0000L + FAR_POINTER_OFFSET, 0x1AAE0000L + FAR_POINTER_OFFSET };
        for (long s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 30;
            dosObject.temp1 = 0;
            dosObject.state32 = s;
            checkDosObjectIsConvertible(dosObject);
        }
    }

    @Test
    void convertBunny() {
        long[] states = { 0x1AE00000L + FAR_POINTER_OFFSET, 0x1AE10000L + FAR_POINTER_OFFSET, 0x1AE20000L + FAR_POINTER_OFFSET, 0x1AE30000L + FAR_POINTER_OFFSET, 0x1AE40000L + FAR_POINTER_OFFSET, 0x1AE50000L + FAR_POINTER_OFFSET, 0x1AE60000L + FAR_POINTER_OFFSET, 0x1AE70000L + FAR_POINTER_OFFSET, 0x1AE80000L + FAR_POINTER_OFFSET, 0x1AE90000L + FAR_POINTER_OFFSET, 0x1AEA0000L + FAR_POINTER_OFFSET, 0x1AEB0000L + FAR_POINTER_OFFSET, 0x1AEC0000L + FAR_POINTER_OFFSET, 0x1AED0000L + FAR_POINTER_OFFSET, 0x1AEE0000L + FAR_POINTER_OFFSET, 0x1AEF0000L + FAR_POINTER_OFFSET, 0x1AF00000L + FAR_POINTER_OFFSET };
        for (long s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 32;
            dosObject.temp1 = 0;
            dosObject.state32 = s;
            checkDosObjectIsConvertible(dosObject);
        }
    }

    @Test
    void convertRealSolid() {
        long[] states = { 0x1A730000L + FAR_POINTER_OFFSET, 0x1A73000CL + FAR_POINTER_OFFSET, 0x1A730018L + FAR_POINTER_OFFSET, 0x1B130000L + FAR_POINTER_OFFSET, 0x1B140000L + FAR_POINTER_OFFSET, 0x1B390000L + FAR_POINTER_OFFSET, 0x1B540000L + FAR_POINTER_OFFSET, 0x1B550000L + FAR_POINTER_OFFSET, 0x1B560000L + FAR_POINTER_OFFSET, 0x1B570000L + FAR_POINTER_OFFSET, 0x1B580000L + FAR_POINTER_OFFSET, 0x1B590000L + FAR_POINTER_OFFSET, 0x1B5A0000L + FAR_POINTER_OFFSET };
        for (long s : states) {
            SavedGameInDosFormat.ObjectInDosFormat dosObject = new SavedGameInDosFormat.ObjectInDosFormat();
            dosObject.obclass = 33;
            dosObject.temp1 = 0;
            dosObject.state32 = s;
            checkDosObjectIsConvertible(dosObject);
        }
    }

}
