package org.catajomb.apocalypse;

import org.catajomb.engine.Decorate;

import org.catajomb.engine.ISavedGameConverter;
import org.catajomb.engine.SavedGameInDosFormat;

/**
 * Converts DOS-format saved game objects into Catajomb actors and animation frames (SavedGameConverterApocalypse).
 */
public final class SavedGameConverterApocalypse implements ISavedGameConverter {
    private long farPointerOffset = 0L;

    // classtypes definitions as seen in DEF.H
    private static final int NOTHING = 0;
    private static final int PLAYEROBJ = 1;
    private static final int BONUSOBJ = 2;
    private static final int AQUAMANOBJ = 3;
    private static final int WIZARDOBJ = 4;
    private static final int TROLLOBJ = 5;
    private static final int WSHOTOBJ = 6;
    private static final int BLOBOBJ = 7;
    private static final int BSHOTOBJ = 8;
    private static final int FMAGEOBJ = 9;
    private static final int RAMBONEOBJ = 10;
    private static final int ROBOTANKOBJ = 11;
    private static final int RTSHOTOBJ = 12;
    private static final int STOMPYOBJ = 13;
    private static final int SYSHOTOBJ = 14;
    private static final int FMSHOTOBJ = 15;
    private static final int RBSHOTOBJ = 16;
    private static final int BUGOBJ = 17;
    private static final int BGSHOTOBJ = 18;
    private static final int CYBORGDEMONOBJ = 19;
    private static final int INVISDUDEOBJ = 20;
    private static final int BOUNCEOBJ = 21;
    private static final int EYEOBJ = 22;
    private static final int REYEOBJ = 23;
    private static final int RAYOBJ = 24;
    private static final int RSHOTOBJ = 25;
    private static final int HEADOBJ = 26;
    private static final int HSHOTOBJ = 27;
    private static final int DEMONOBJ = 28;
    private static final int PSHOTOBJ = 29;
    private static final int GRELMOBJ = 30;
    private static final int FREEZEOBJ = 31;
    private static final int SOLIDOBJ = 32;
    private static final int INERTOBJ = 33;
    private static final int GATEOBJ = 34;
    private static final int REALSOLIDOBJ = 35;
    private static final int EXPOBJ = 36;
    private static final int BIGPSHOTOBJ = 37;
    private static final int ESHOTOBJ = 38;
    private static final int GSHOTOBJ = 39;
    // State pointers as conveniently documented in ReflectionHLE (statetype_ptr_conversion.c).
    private static final long S_PSHOT1 = 0x1A6A0000L;
    private static final long S_PSHOT2 = 0x1A6B0000L;
    private static final long S_PSHOT_EXP1 = 0x1A6C0000L;
    private static final long S_PSHOT_EXP2 = 0x1A6D0000L;
    private static final long S_PSHOT_EXP3 = 0x1A6E0000L;
    private static final long S_PLAYER = 0x1A6F0000L;
    private static final long S_EXPLODE = 0x1A700000L;
    private static final long S_BOLTBONUS = 0x1A710000L;
    private static final long S_BOLTBONUS2 = 0x1A720000L;
    private static final long S_BOLTBONUS3 = 0x1A730000L;
    private static final long S_NUKEBONUS = 0x1A740000L;
    private static final long S_NUKEBONUS2 = 0x1A750000L;
    private static final long S_NUKEBONUS3 = 0x1A760000L;
    private static final long S_POTIONBONUS = 0x1A770000L;
    private static final long S_RKEYBONUS = 0x1A780000L;
    private static final long S_YKEYBONUS = 0x1A790000L;
    private static final long S_GKEYBONUS = 0x1A7A0000L;
    private static final long S_BKEYBONUS = 0x1A7B0000L;
    private static final long S_CHESTBONUS = 0x1A7C0000L;
    private static final long S_OLDCHESTBONUS = 0x1A7D0000L;
    private static final long S_WATERCHESTBONUS1 = 0x1A7E0000L;
    private static final long S_WATERCHESTBONUS2 = 0x1A7F0000L;
    private static final long S_WATERCHESTBONUS3 = 0x1A800000L;
    private static final long S_RGEM1BONUS = 0x1A810000L;
    private static final long S_YGEM1BONUS = 0x1A820000L;
    private static final long S_GGEM1BONUS = 0x1A830000L;
    private static final long S_BGEM1BONUS = 0x1A840000L;
    private static final long S_PGEM1BONUS = 0x1A850000L;
    private static final long S_BONUS_DIE = 0x1A860000L;
    private static final long S_FTIMEBONUS = 0x1A870000L;
    private static final long S_FTIMEBONUS2 = 0x1A880000L;
    private static final long S_WALLDIE1 = 0x1A890000L;
    private static final long S_WALLDIE2 = 0x1A8A0000L;
    private static final long S_WALLDIE3 = 0x1A8B0000L;
    private static final long S_WALLDIE4 = 0x1A8C0000L;
    private static final long S_WALLDIE5 = 0x1A8D0000L;
    private static final long S_WALLDIE6 = 0x1A8E0000L;
    private static final long S_PORTAL_WAIT = 0x1A8F0000L;
    private static final long S_PORTAL1 = 0x1A900000L;
    private static final long S_PORTAL2 = 0x1A910000L;
    private static final long S_PORTAL3 = 0x1A920000L;
    private static final long S_PORTAL4 = 0x1A930000L;
    private static final long S_PORTAL5 = 0x1A940000L;
    private static final long S_PORTAL6 = 0x1A950000L;
    private static final long S_AQUA_UNDER1 = 0x1A960000L;
    private static final long S_AQUA_UNDER2 = 0x1A970000L;
    private static final long S_AQUA_UNDER3 = 0x1A980000L;
    private static final long S_AQUA_LEFT = 0x1A990000L;
    private static final long S_AQUA_RIGHT = 0x1A9A0000L;
    private static final long S_AQUA_RISE1 = 0x1A9B0000L;
    private static final long S_AQUA_RISE2 = 0x1A9C0000L;
    private static final long S_AQUA_SINK1 = 0x1A9D0000L;
    private static final long S_AQUA_SINK2 = 0x1A9E0000L;
    private static final long S_AQUA_WALK1 = 0x1A9F0000L;
    private static final long S_AQUA_WALK2 = 0x1AA00000L;
    private static final long S_AQUA_ATTACK1 = 0x1AA10000L;
    private static final long S_AQUA_ATTACK2 = 0x1AA20000L;
    private static final long S_AQUA_DIE1 = 0x1AA30000L;
    private static final long S_AQUA_DIE2 = 0x1AA40000L;
    private static final long S_AQUA_DIE3 = 0x1AA50000L;
    private static final long S_AQUA_DIE4 = 0x1AA60000L;
    private static final long S_AQUA_DIE5 = 0x1AA70000L;
    private static final long S_AQUA_DIE6 = 0x1AA80000L;
    private static final long S_AQUA_DIE7 = 0x1AA90000L;
    private static final long S_WIZARD_WALK1 = 0x1AAA0000L;
    private static final long S_WIZARD_WALK2 = 0x1AAB0000L;
    private static final long S_WIZARD_WALK3 = 0x1AAC0000L;
    private static final long S_WIZARD_WALK4 = 0x1AAD0000L;
    private static final long S_WIZARD_ATTACK1 = 0x1AAE0000L;
    private static final long S_WIZARD_ATTACK2 = 0x1AAF0000L;
    private static final long S_WIZARD_OUCH = 0x1AB00000L;
    private static final long S_WIZARD_DIE1 = 0x1AB10000L;
    private static final long S_WIZARD_DIE2 = 0x1AB20000L;
    private static final long S_WIZARD_DIE3 = 0x1AB30000L;
    private static final long S_WIZARD_DIE4 = 0x1AB40000L;
    private static final long S_WIZARD_SHOOT1 = 0x1AB50000L;
    private static final long S_WIZARD_SHOOT2 = 0x1AB60000L;
    private static final long S_WIZARD_SHOOT3 = 0x1AB70000L;
    private static final long S_WIZARD_SHOT1 = 0x1AB80000L;
    private static final long S_WIZARD_SHOT2 = 0x1AB90000L;
    private static final long S_RAY_UNDER = 0x1ABA0000L;
    private static final long S_RAY_RISE = 0x1ABB0000L;
    private static final long S_RAY_SINK = 0x1ABC0000L;
    private static final long S_RAY_FLY1 = 0x1ABD0000L;
    private static final long S_RAY_FLY2 = 0x1ABE0000L;
    private static final long S_RAY_FLY3 = 0x1ABF0000L;
    private static final long S_RAY_FLY4 = 0x1AC00000L;
    private static final long S_RAY_ATTACK1 = 0x1AC10000L;
    private static final long S_RAY_ATTACK2 = 0x1AC20000L;
    private static final long S_RAY_ATTACK3 = 0x1AC30000L;
    private static final long S_RAY_DIE1 = 0x1AC40000L;
    private static final long S_RAY_DIE2 = 0x1AC50000L;
    private static final long S_RAY_SHOT1 = 0x1AC60000L;
    private static final long S_RAY_SHOT2 = 0x1AC70000L;
    private static final long S_BLOB_GND1 = 0x1AC80000L;
    private static final long S_BLOB_GND2 = 0x1AC90000L;
    private static final long S_BLOB_RISE1 = 0x1ACA0000L;
    private static final long S_BLOB_RISE2 = 0x1ACB0000L;
    private static final long S_BLOB_SINK1 = 0x1ACC0000L;
    private static final long S_BLOB_SINK2 = 0x1ACD0000L;
    private static final long S_BLOB_WALK1 = 0x1ACE0000L;
    private static final long S_BLOB_WALK2 = 0x1ACF0000L;
    private static final long S_BLOB_WALK3 = 0x1AD00000L;
    private static final long S_BLOB_OUCH = 0x1AD10000L;
    private static final long S_BLOB_DIE1 = 0x1AD20000L;
    private static final long S_BLOB_DIE2 = 0x1AD30000L;
    private static final long S_BLOB_DIE3 = 0x1AD40000L;
    private static final long S_BLOB_SHOT1 = 0x1AD50000L;
    private static final long S_BLOB_SHOT2 = 0x1AD60000L;
    private static final long S_SKEL_1 = 0x1AD70000L;
    private static final long S_SKEL_2 = 0x1AD80000L;
    private static final long S_SKEL_3 = 0x1AD90000L;
    private static final long S_SKEL_4 = 0x1ADA0000L;
    private static final long S_SKEL_ATTACK1 = 0x1ADB0000L;
    private static final long S_SKEL_ATTACK2 = 0x1ADC0000L;
    private static final long S_SKEL_ATTACK3 = 0x1ADD0000L;
    private static final long S_SKEL_ATTACK4 = 0x1ADE0000L;
    private static final long S_SKEL_OUCH = 0x1ADF0000L;
    private static final long S_SKEL_DIE1 = 0x1AE00000L;
    private static final long S_SKEL_DIE2 = 0x1AE10000L;
    private static final long S_SKEL_DIE3 = 0x1AE20000L;
    private static final long S_SKEL_SHOT1 = 0x1AE30000L;
    private static final long S_SKEL_SHOT2 = 0x1AE40000L;
    private static final long S_FMAGE1 = 0x1AE50000L;
    private static final long S_FMAGE2 = 0x1AE60000L;
    private static final long S_FMAGE3 = 0x1AE70000L;
    private static final long S_FMAGEATTACK1 = 0x1AE80000L;
    private static final long S_FMAGEATTACK2 = 0x1AE90000L;
    private static final long S_FMAGEATTACK3 = 0x1AEA0000L;
    private static final long S_FMAGEOUCH = 0x1AEB0000L;
    private static final long S_FMAGEDIE1 = 0x1AEC0000L;
    private static final long S_FMAGEDIE2 = 0x1AED0000L;
    private static final long S_FMAGEDIE3 = 0x1AEE0000L;
    private static final long S_FMSHOT1 = 0x1AEF0000L;
    private static final long S_FMSHOT2 = 0x1AF00000L;
    private static final long S_ROBOTANK_WALK1 = 0x1AF10000L;
    private static final long S_ROBOTANK_WALK2 = 0x1AF20000L;
    private static final long S_ROBOTANK_WALK3 = 0x1AF30000L;
    private static final long S_ROBOTANK_WALK4 = 0x1AF40000L;
    private static final long S_ROBOTANK_ATTACK1 = 0x1AF50000L;
    private static final long S_ROBOTANK_ATTACK2 = 0x1AF60000L;
    private static final long S_ROBOTANK_ATTACK3 = 0x1AF70000L;
    private static final long S_ROBOTANK_ATTACK4 = 0x1AF80000L;
    private static final long S_ROBOTANK_DEATH1 = 0x1AF90000L;
    private static final long S_ROBOTANK_DEATH2 = 0x1AFA0000L;
    private static final long S_ROBOTANK_DEATH3 = 0x1AFB0000L;
    private static final long S_ROBOTANK_DEATH4 = 0x1AFC0000L;
    private static final long S_ROBOTANK_DEATH5 = 0x1AFD0000L;
    private static final long S_ROBOTANK_SHOT1 = 0x1AFE0000L;
    private static final long S_ROBOTANK_SHOT2 = 0x1AFF0000L;
    private static final long S_STOMPY_WALK1 = 0x1B000000L;
    private static final long S_STOMPY_WALK2 = 0x1B010000L;
    private static final long S_STOMPY_WALK3 = 0x1B020000L;
    private static final long S_STOMPY_WALK4 = 0x1B030000L;
    private static final long S_STOMPY_ATTACK1 = 0x1B040000L;
    private static final long S_STOMPY_ATTACK2 = 0x1B050000L;
    private static final long S_STOMPY_ATTACK3 = 0x1B060000L;
    private static final long S_STOMPY_ATTACK4 = 0x1B070000L;
    private static final long S_STOMPY_OUCH = 0x1B080000L;
    private static final long S_STOMPY_DEATH1 = 0x1B090000L;
    private static final long S_STOMPY_DEATH2 = 0x1B0A0000L;
    private static final long S_STOMPY_DEATH3 = 0x1B0B0000L;
    private static final long S_STOMPY_DEATH4 = 0x1B0C0000L;
    private static final long S_STOMPY_SHOT1 = 0x1B0D0000L;
    private static final long S_STOMPY_SHOT2 = 0x1B0E0000L;
    private static final long S_STOMPY_SHOT3 = 0x1B0F0000L;
    private static final long S_STOMPY_SHOT4 = 0x1B100000L;
    private static final long S_STOMPY_SHOT5 = 0x1B110000L;
    private static final long S_BUG_WALK1 = 0x1B120000L;
    private static final long S_BUG_WALK2 = 0x1B130000L;
    private static final long S_BUG_WALK3 = 0x1B140000L;
    private static final long S_BUG_ATTACK1 = 0x1B150000L;
    private static final long S_BUG_ATTACK2 = 0x1B160000L;
    private static final long S_BUG_ATTACK3 = 0x1B170000L;
    private static final long S_BUG_ATTACK4 = 0x1B180000L;
    private static final long S_BUG_OUCH = 0x1B190000L;
    private static final long S_BUG_DEATH1 = 0x1B1A0000L;
    private static final long S_BUG_DEATH2 = 0x1B1B0000L;
    private static final long S_BUG_SHOT1 = 0x1B1C0000L;
    private static final long S_BUG_SHOT2 = 0x1B1D0000L;
    private static final long S_EYE_PAUSE = 0x1B1E0000L;
    private static final long S_EYE_1 = 0x1B1F0000L;
    private static final long S_EYE_2 = 0x1B200000L;
    private static final long S_EYE_3 = 0x1B210000L;
    private static final long S_EYE_4 = 0x1B220000L;
    private static final long S_EYE_SHOOTPLAYER_1 = 0x1B230000L;
    private static final long S_EYE_SHOOTPLAYER_2 = 0x1B240000L;
    private static final long S_EYE_OUCH = 0x1B250000L;
    private static final long S_EYE_OUCH2 = 0x1B260000L;
    private static final long S_EYE_DIE1 = 0x1B270000L;
    private static final long S_EYE_DIE2 = 0x1B280000L;
    private static final long S_EYE_DIE3 = 0x1B290000L;
    private static final long S_EYE_DIE4 = 0x1B2A0000L;
    private static final long S_ESHOT1 = 0x1B2B0000L;
    private static final long S_ESHOT2 = 0x1B2C0000L;
    private static final long S_REYE_1 = 0x1B2D0000L;
    private static final long S_REYE_2 = 0x1B2E0000L;
    private static final long S_REYE_3 = 0x1B2F0000L;
    private static final long S_REYE_4 = 0x1B300000L;
    private static final long S_REYE_OUCH = 0x1B310000L;
    private static final long S_REYE_OUCH2 = 0x1B320000L;
    private static final long S_REYE_DIE1 = 0x1B330000L;
    private static final long S_REYE_DIE2 = 0x1B340000L;
    private static final long S_REYE_DIE3 = 0x1B350000L;
    private static final long S_REYE_DIE4 = 0x1B360000L;
    private static final long S_HEAD = 0x1B370000L;
    private static final long S_HEAD_SHOT1 = 0x1B380000L;
    private static final long S_HEAD_SHOT2 = 0x1B390000L;
    private static final long S_DEMONPAUSE = 0x1B3A0000L;
    private static final long S_DEMON1 = 0x1B3B0000L;
    private static final long S_DEMON2 = 0x1B3C0000L;
    private static final long S_DEMON3 = 0x1B3D0000L;
    private static final long S_DEMON4 = 0x1B3E0000L;
    private static final long S_DEMONATTACK1 = 0x1B3F0000L;
    private static final long S_DEMONATTACK2 = 0x1B400000L;
    private static final long S_DEMONATTACK3 = 0x1B410000L;
    private static final long S_DEMONOUCH = 0x1B420000L;
    private static final long S_DEMONDIE1 = 0x1B430000L;
    private static final long S_DEMONDIE2 = 0x1B440000L;
    private static final long S_DEMONDIE3 = 0x1B450000L;
    private static final long S_TROLLPAUSE = 0x1B460000L;
    private static final long S_TROLL1 = 0x1B470000L;
    private static final long S_TROLL2 = 0x1B480000L;
    private static final long S_TROLL3 = 0x1B490000L;
    private static final long S_TROLL4 = 0x1B4A0000L;
    private static final long S_TROLLATTACK1 = 0x1B4B0000L;
    private static final long S_TROLLATTACK2 = 0x1B4C0000L;
    private static final long S_TROLLOUCH = 0x1B4D0000L;
    private static final long S_TROLLDIE1 = 0x1B4E0000L;
    private static final long S_TROLLDIE2 = 0x1B4F0000L;
    private static final long S_TROLLDIE3 = 0x1B500000L;
    private static final long S_CYBORG_DEMON1 = 0x1B510000L;
    private static final long S_CYBORG_DEMON2 = 0x1B520000L;
    private static final long S_CYBORG_DEMON3 = 0x1B530000L;
    private static final long S_CYBORG_DEMON4 = 0x1B540000L;
    private static final long S_CYBORG_DEMONATTACK1 = 0x1B550000L;
    private static final long S_CYBORG_DEMONATTACK2 = 0x1B560000L;
    private static final long S_CYBORG_DEMONATTACK3 = 0x1B570000L;
    private static final long S_CYBORG_DEMONOUCH = 0x1B580000L;
    private static final long S_CYBORG_DEMONDIE1 = 0x1B590000L;
    private static final long S_CYBORG_DEMONDIE2 = 0x1B5A0000L;
    private static final long S_CYBORG_DEMONDIE3 = 0x1B5B0000L;
    private static final long S_INVIS_FIZZ1 = 0x1B5C0000L;
    private static final long S_INVIS_FIZZ2 = 0x1B5D0000L;
    private static final long S_INVIS_FIZZ3 = 0x1B5E0000L;
    private static final long S_INVIS_WALK = 0x1B5F0000L;
    private static final long S_INVIS_ATTACK = 0x1B600000L;
    private static final long S_INVIS_PAUSE = 0x1B610000L;
    private static final long S_INVIS_FLASH1 = 0x1B620000L;
    private static final long S_INVIS_FLASH2 = 0x1B630000L;
    private static final long S_INVIS_FLASH3 = 0x1B640000L;
    private static final long S_INVIS_DEATH1 = 0x1B650000L;
    private static final long S_INVIS_DEATH2 = 0x1B660000L;
    private static final long S_INVIS_DEATH3 = 0x1B670000L;
    private static final long S_BOUNCE1 = 0x1B680000L;
    private static final long S_BOUNCE2 = 0x1B690000L;
    private static final long S_GRELPAUSE = 0x1B6A0000L;
    private static final long S_GREL1 = 0x1B6B0000L;
    private static final long S_GREL2 = 0x1B6C0000L;
    private static final long S_GRELATTACK3 = 0x1B6D0000L;
    private static final long S_GRELOUCH = 0x1B6E0000L;
    private static final long S_GRELDIE1 = 0x1B6F0000L;
    private static final long S_GRELDIE2 = 0x1B700000L;
    private static final long S_GRELDIE3 = 0x1B710000L;
    private static final long S_GRELDIE4 = 0x1B720000L;
    private static final long S_GRELDIE5 = 0x1B730000L;
    private static final long S_GRELDIE5A = 0x1B740000L;
    private static final long S_GRELDIE6 = 0x1B750000L;
    private static final long S_GSHOT1 = 0x1B760000L;
    private static final long S_COLUMN1 = 0x1B770000L;
    private static final long S_COLUMN2 = 0x1B780000L;
    private static final long S_COLUMN3 = 0x1B790000L;
    private static final long S_COLUMN4 = 0x1B7A0000L;
    private static final long S_COLUMN5 = 0x1B7B0000L;
    private static final long S_FFIRE_POT = 0x1B7C0000L;
    private static final long S_OFIRE_POT1 = 0x1B7D0000L;
    private static final long S_OFIRE_POT2 = 0x1B7E0000L;
    private static final long S_TOMB1 = 0x1B7F0000L;
    private static final long S_TOMB2 = 0x1B800000L;
    private static final long S_FORCE_FIELD_1 = 0x1B810000L;
    private static final long S_FORCE_FIELD_2 = 0x1B820000L;
    private static final long S_FORCE_FIELD_3 = 0x1B830000L;
    private static final long S_FORCE_FIELD_4 = 0x1B840000L;
    private static final long S_FORCE_FIELD_DIE = 0x1B850000L;
    private static final long S_FORCE_FIELD_DIE1 = 0x1B860000L;
    private static final long S_INVIS_WALL_CONTROL = 0x1B870000L;

    @Override
    public int getActorId(SavedGameInDosFormat.ObjectInDosFormat dosObject) {
        int actorId = 0;
        switch (dosObject.obclass)
        {
        case NOTHING:
            actorId = DecorateApocalypse.ACTOR_ID_NONE;
            break;
        case PLAYEROBJ:
            actorId = DecorateApocalypse.ACTOR_ID_PLAYER;
            break;
        case BONUSOBJ:
            actorId = getActorIdOfBonus(dosObject.state32);
            break;
        case AQUAMANOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_MONSTER_AQUA_MAN;
            break;
        case WIZARDOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_MONSTER_WIZARD;
            break;
        case TROLLOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_MONSTER_TROLL;
            break;
        case WSHOTOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_PROJECTILE_WIZARD_SHOT;
            break;
        case BLOBOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_MONSTER_BLOB;
            break;
        case BSHOTOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_PROJECTILE_BLOB_SHOT;
            break;
        case FMAGEOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_MONSTER_ANDROID_MAGE;
            break;
        case RAMBONEOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_MONSTER_SKELETON;
            break;
        case ROBOTANKOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_MONSTER_ROBO_TANK;
            break;
        case RTSHOTOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_PROJECTILE_ROBO_TANK_SHOT;
            break;
        case STOMPYOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_MONSTER_STOMPY;
            break;
        case SYSHOTOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_PROJECTILE_STOMPY_SHOT;
            break;
        case FMSHOTOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_PROJECTILE_ANDROID_MAGE_SHOT;
            break;
        case RBSHOTOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_PROJECTILE_SKELETON_SHOT;
            break;
        case BUGOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_MONSTER_BUG;
            break;
        case BGSHOTOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_PROJECTILE_BUG_SHOT;
            break;
        case CYBORGDEMONOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_MONSTER_CYBORG_DEMON;
            break;
        case INVISDUDEOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_MONSTER_INVIS_DUDE;
            break;
        case BOUNCEOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_MONSTER_BOUNCE;
            break;
        case EYEOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_MONSTER_SHOOTER_EYE;
            break;
        case REYEOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_MONSTER_RUNNING_EYE;
            break;
        case RAYOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_MONSTER_RAY;
            break;
        case RSHOTOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_PROJECTILE_RAY_SHOT;
            break;
        case HEADOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_MONSTER_TIME_LORD;
            break;
        case HSHOTOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_PROJECTILE_TIME_LORD_SHOT;
            break;
        case DEMONOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_MONSTER_DEMON;
            break;
        case PSHOTOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_PROJECTILE_PLAYER_SHOT;
            break;
        case GRELMOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_MONSTER_NEMESIS;
            break;
        case FREEZEOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_BONUS_FREEZE_TIME;
            break;
        case SOLIDOBJ:
            actorId = getActorIdOfSolid(dosObject.state32);
            break;
        case INERTOBJ:
            actorId = getActorIdOfInert(dosObject.state32);
            break;
        case GATEOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_PORTAL;
            break;
        case REALSOLIDOBJ:
            actorId = getActorIdOfRealSolid(dosObject.state32);
            break;
        case EXPOBJ:
            actorId = getActorIdOfExplosion(dosObject.state32);
            break;
        case BIGPSHOTOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_PROJECTILE_PLAYER_BIG_SHOT;
            break;
        case ESHOTOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_PROJECTILE_EYE_SHOT;
            break;
        case GSHOTOBJ:
            actorId = DecorateApocalypse.ACTOR_ID_PROJECTILE_NEMESIS_SHOT;
            break;
        }
        return actorId;
    }

    private int getActorIdOfBonus(long state32) {
        long localState32 = state32 - farPointerOffset;
        int actorId =
            (localState32 == S_BOLTBONUS || localState32 == S_BOLTBONUS2 || localState32 == S_BOLTBONUS3) ? DecorateApocalypse.ACTOR_ID_BONUS_BOLT :
            (localState32 == S_NUKEBONUS || localState32 == S_NUKEBONUS2 || localState32 == S_NUKEBONUS3) ? DecorateApocalypse.ACTOR_ID_BONUS_NUKE :
            (localState32 == S_POTIONBONUS) ? DecorateApocalypse.ACTOR_ID_BONUS_POTION :
            (localState32 == S_RKEYBONUS) ? DecorateApocalypse.ACTOR_ID_BONUS_KEY_RED :
            (localState32 == S_YKEYBONUS) ? DecorateApocalypse.ACTOR_ID_BONUS_KEY_YELLOW :
            (localState32 == S_GKEYBONUS) ? DecorateApocalypse.ACTOR_ID_BONUS_KEY_GREEN :
            (localState32 == S_BKEYBONUS) ? DecorateApocalypse.ACTOR_ID_BONUS_KEY_BLUE :
            (localState32 == S_CHESTBONUS) ? DecorateApocalypse.ACTOR_ID_BONUS_CHEST :
            (localState32 == S_OLDCHESTBONUS) ? DecorateApocalypse.ACTOR_ID_BONUS_OLD_CHEST :
            (localState32 == S_WATERCHESTBONUS1 || localState32 == S_WATERCHESTBONUS2 || localState32 == S_WATERCHESTBONUS3) ? DecorateApocalypse.ACTOR_ID_BONUS_WATER_CHEST :
            (localState32 == S_BONUS_DIE) ? DecorateApocalypse.ACTOR_ID_BONUS_EXPLOSION :
            (localState32 == S_FTIMEBONUS || localState32 == S_FTIMEBONUS2) ? DecorateApocalypse.ACTOR_ID_BONUS_FREEZE_TIME :
            (localState32 == S_RGEM1BONUS) ? DecorateApocalypse.ACTOR_ID_BONUS_GEM_RED :
            (localState32 == S_YGEM1BONUS) ? DecorateApocalypse.ACTOR_ID_BONUS_GEM_YELLOW :
            (localState32 == S_GGEM1BONUS) ? DecorateApocalypse.ACTOR_ID_BONUS_GEM_GREEN :
            (localState32 == S_BGEM1BONUS) ? DecorateApocalypse.ACTOR_ID_BONUS_GEM_BLUE :
            (localState32 == S_PGEM1BONUS) ? DecorateApocalypse.ACTOR_ID_BONUS_GEM_PURPLE :
            0;
        return actorId;
    }

    private int getActorIdOfSolid(long state32) {
        long localState32 = state32 - farPointerOffset;
        int actorId =
            (localState32 == S_FORCE_FIELD_1 || localState32 == S_FORCE_FIELD_2 || localState32 == S_FORCE_FIELD_3 || localState32 == S_FORCE_FIELD_4 || localState32 == S_FORCE_FIELD_DIE || localState32 == S_FORCE_FIELD_DIE1) ? DecorateApocalypse.ACTOR_ID_FORCE_FIELD :
            (localState32 == S_INVIS_WALL_CONTROL) ? DecorateApocalypse.ACTOR_ID_FAKE_WALL :
            0;
        return actorId;
    }

    private int getActorIdOfExplosion(long state32) {
        long localState32 = state32 - farPointerOffset;
        int actorId =
            (localState32 == S_PSHOT_EXP1 || localState32 == S_PSHOT_EXP2 || localState32 == S_PSHOT_EXP3) ? DecorateApocalypse.ACTOR_ID_PROJECTILE_PLAYER_SHOT :
            (localState32 == S_EXPLODE) ? DecorateApocalypse.ACTOR_ID_BONUS_EXPLOSION :
            0;
        return actorId;
    }

    private int getActorIdOfInert(long state32) {
        int actorId = 0;
        long localVal = state32 - farPointerOffset;
        if (localVal == S_PSHOT_EXP1 || localVal == S_PSHOT_EXP2 || localVal == S_PSHOT_EXP3) { actorId = DecorateApocalypse.ACTOR_ID_PROJECTILE_PLAYER_SHOT; }
        else if (localVal == S_BONUS_DIE) { actorId = DecorateApocalypse.ACTOR_ID_BONUS_BOLT; }
        else if (localVal == S_WALLDIE1 || localVal == S_WALLDIE2 || localVal == S_WALLDIE3 || localVal == S_WALLDIE4 || localVal == S_WALLDIE5 || localVal == S_WALLDIE6) { actorId = DecorateApocalypse.ACTOR_ID_EXPLODING_WALL; }
        else if (localVal == S_SKEL_DIE1 || localVal == S_SKEL_DIE2 || localVal == S_SKEL_DIE3) { actorId = DecorateApocalypse.ACTOR_ID_MONSTER_SKELETON; }
        else if (localVal == S_EYE_DIE1 || localVal == S_EYE_DIE2 || localVal == S_EYE_DIE3 || localVal == S_EYE_DIE4) { actorId = DecorateApocalypse.ACTOR_ID_MONSTER_SHOOTER_EYE; }
        else if (localVal == S_GRELDIE1 || localVal == S_GRELDIE2 || localVal == S_GRELDIE3 || localVal == S_GRELDIE4 || localVal == S_GRELDIE5 || localVal == S_GRELDIE5A || localVal == S_GRELDIE6) { actorId = DecorateApocalypse.ACTOR_ID_MONSTER_NEMESIS; }
        else if (localVal == S_AQUA_DIE1 || localVal == S_AQUA_DIE2 || localVal == S_AQUA_DIE3 || localVal == S_AQUA_DIE4 || localVal == S_AQUA_DIE5 || localVal == S_AQUA_DIE6 || localVal == S_AQUA_DIE7) { actorId = DecorateApocalypse.ACTOR_ID_MONSTER_AQUA_MAN; }
        else if (localVal == S_WIZARD_DIE1 || localVal == S_WIZARD_DIE2 || localVal == S_WIZARD_DIE3 || localVal == S_WIZARD_DIE4) { actorId = DecorateApocalypse.ACTOR_ID_MONSTER_WIZARD; }
        else if (localVal == S_RAY_DIE1 || localVal == S_RAY_DIE2) { actorId = DecorateApocalypse.ACTOR_ID_MONSTER_RAY; }
        else if (localVal == S_BLOB_DIE1 || localVal == S_BLOB_DIE2 || localVal == S_BLOB_DIE3) { actorId = DecorateApocalypse.ACTOR_ID_MONSTER_BLOB; }
        else if (localVal == S_FMAGEDIE1 || localVal == S_FMAGEDIE2 || localVal == S_FMAGEDIE3) { actorId = DecorateApocalypse.ACTOR_ID_MONSTER_ANDROID_MAGE; }
        else if (localVal == S_ROBOTANK_DEATH1 || localVal == S_ROBOTANK_DEATH2 || localVal == S_ROBOTANK_DEATH3 || localVal == S_ROBOTANK_DEATH4 || localVal == S_ROBOTANK_DEATH5) { actorId = DecorateApocalypse.ACTOR_ID_MONSTER_ROBO_TANK; }
        else if (localVal == S_STOMPY_DEATH1 || localVal == S_STOMPY_DEATH2 || localVal == S_STOMPY_DEATH3 || localVal == S_STOMPY_DEATH4) { actorId = DecorateApocalypse.ACTOR_ID_MONSTER_STOMPY; }
        else if (localVal == S_BUG_DEATH1 || localVal == S_BUG_DEATH2) { actorId = DecorateApocalypse.ACTOR_ID_MONSTER_BUG; }
        else if (localVal == S_REYE_DIE1 || localVal == S_REYE_DIE2 || localVal == S_REYE_DIE3 || localVal == S_REYE_DIE4) { actorId = DecorateApocalypse.ACTOR_ID_MONSTER_RUNNING_EYE; }
        else if (localVal == S_DEMONDIE1 || localVal == S_DEMONDIE2 || localVal == S_DEMONDIE3) { actorId = DecorateApocalypse.ACTOR_ID_MONSTER_DEMON; }
        else if (localVal == S_TROLLDIE1 || localVal == S_TROLLDIE2 || localVal == S_TROLLDIE3) { actorId = DecorateApocalypse.ACTOR_ID_MONSTER_TROLL; }
        else if (localVal == S_CYBORG_DEMONOUCH || localVal == S_CYBORG_DEMONDIE1 || localVal == S_CYBORG_DEMONDIE2 || localVal == S_CYBORG_DEMONDIE3) { actorId = DecorateApocalypse.ACTOR_ID_MONSTER_CYBORG_DEMON; }
        else if (localVal == S_INVIS_DEATH1 || localVal == S_INVIS_DEATH2 || localVal == S_INVIS_DEATH3) { actorId = DecorateApocalypse.ACTOR_ID_MONSTER_INVIS_DUDE; }
        else if (localVal == S_FORCE_FIELD_DIE || localVal == S_FORCE_FIELD_DIE1) { actorId = DecorateApocalypse.ACTOR_ID_FORCE_FIELD; }
        return actorId;
    }

    private int getActorIdOfRealSolid(long state32) {
        int actorId = DecorateApocalypse.ACTOR_ID_NONE;
        long localVal = state32 - farPointerOffset;
        if (localVal == S_HEAD) { actorId = DecorateApocalypse.ACTOR_ID_MONSTER_TIME_LORD; }
        else if (localVal == S_COLUMN1) { actorId = DecorateApocalypse.ACTOR_ID_COLUMN1; }
        else if (localVal == S_COLUMN2) { actorId = DecorateApocalypse.ACTOR_ID_COLUMN2; }
        else if (localVal == S_COLUMN3) { actorId = DecorateApocalypse.ACTOR_ID_COLUMN3; }
        else if (localVal == S_COLUMN4) { actorId = DecorateApocalypse.ACTOR_ID_COLUMN4; }
        else if (localVal == S_COLUMN5) { actorId = DecorateApocalypse.ACTOR_ID_COLUMN5; }
        else if (localVal == S_FFIRE_POT) { actorId = DecorateApocalypse.ACTOR_ID_FUTURE_FIRE_POT; }
        else if (localVal == S_OFIRE_POT1 || localVal == S_OFIRE_POT2) { actorId = DecorateApocalypse.ACTOR_ID_OLD_FIRE_POT; }
        else if (localVal == S_TOMB1) { actorId = DecorateApocalypse.ACTOR_ID_TOMB1; }
        else if (localVal == S_TOMB2) { actorId = DecorateApocalypse.ACTOR_ID_TOMB2; }
        return actorId;
    }

    @Override
    public Decorate.DecorateStateId getDecorateStateId(SavedGameInDosFormat.ObjectInDosFormat dosObject) {
        Decorate.DecorateStateId stateId = Decorate.DecorateStateId.STATE_ID_WALK;
        long localVal = dosObject.state32 - farPointerOffset;
        if (localVal == S_PLAYER || localVal == S_AQUA_WALK1 || localVal == S_AQUA_WALK2 || localVal == S_WIZARD_WALK1 || localVal == S_WIZARD_WALK2 || localVal == S_WIZARD_WALK3 || localVal == S_WIZARD_WALK4 || localVal == S_RAY_FLY1 || localVal == S_RAY_FLY2 || localVal == S_RAY_FLY3 || localVal == S_RAY_FLY4 || localVal == S_BLOB_WALK1 || localVal == S_BLOB_WALK2 || localVal == S_BLOB_WALK3 || localVal == S_SKEL_1 || localVal == S_SKEL_2 || localVal == S_SKEL_3 || localVal == S_SKEL_4 || localVal == S_FMAGE1 || localVal == S_FMAGE2 || localVal == S_FMAGE3 || localVal == S_ROBOTANK_WALK1 || localVal == S_ROBOTANK_WALK2 || localVal == S_ROBOTANK_WALK3 || localVal == S_ROBOTANK_WALK4 || localVal == S_STOMPY_WALK1 || localVal == S_STOMPY_WALK2 || localVal == S_STOMPY_WALK3 || localVal == S_STOMPY_WALK4 || localVal == S_BUG_WALK1 || localVal == S_BUG_WALK2 || localVal == S_BUG_WALK3 || localVal == S_EYE_1 || localVal == S_EYE_2 || localVal == S_EYE_3 || localVal == S_EYE_4 || localVal == S_REYE_1 || localVal == S_REYE_2 || localVal == S_REYE_3 || localVal == S_REYE_4 || localVal == S_HEAD || localVal == S_DEMON1 || localVal == S_DEMON2 || localVal == S_DEMON3 || localVal == S_DEMON4 || localVal == S_TROLL1 || localVal == S_TROLL2 || localVal == S_TROLL3 || localVal == S_TROLL4 || localVal == S_CYBORG_DEMON1 || localVal == S_CYBORG_DEMON2 || localVal == S_CYBORG_DEMON3 || localVal == S_CYBORG_DEMON4 || localVal == S_INVIS_WALK || localVal == S_GREL1 || localVal == S_GREL2 || localVal == S_BOUNCE1 || localVal == S_BOUNCE2) { stateId = Decorate.DecorateStateId.STATE_ID_WALK; }
        else if (localVal == S_AQUA_ATTACK1 || localVal == S_AQUA_ATTACK2 || localVal == S_WIZARD_ATTACK1 || localVal == S_WIZARD_ATTACK2 || localVal == S_WIZARD_SHOOT1 || localVal == S_WIZARD_SHOOT2 || localVal == S_WIZARD_SHOOT3 || localVal == S_RAY_ATTACK1 || localVal == S_RAY_ATTACK2 || localVal == S_RAY_ATTACK3 || localVal == S_SKEL_ATTACK1 || localVal == S_SKEL_ATTACK2 || localVal == S_SKEL_ATTACK3 || localVal == S_SKEL_ATTACK4 || localVal == S_FMAGEATTACK1 || localVal == S_FMAGEATTACK2 || localVal == S_FMAGEATTACK3 || localVal == S_ROBOTANK_ATTACK1 || localVal == S_ROBOTANK_ATTACK2 || localVal == S_ROBOTANK_ATTACK3 || localVal == S_ROBOTANK_ATTACK4 || localVal == S_STOMPY_ATTACK1 || localVal == S_STOMPY_ATTACK2 || localVal == S_STOMPY_ATTACK3 || localVal == S_STOMPY_ATTACK4 || localVal == S_BUG_ATTACK1 || localVal == S_BUG_ATTACK2 || localVal == S_BUG_ATTACK3 || localVal == S_BUG_ATTACK4 || localVal == S_EYE_PAUSE || localVal == S_EYE_SHOOTPLAYER_1 || localVal == S_EYE_SHOOTPLAYER_2 || localVal == S_DEMONPAUSE || localVal == S_DEMONATTACK1 || localVal == S_DEMONATTACK2 || localVal == S_DEMONATTACK3 || localVal == S_TROLLPAUSE || localVal == S_TROLLATTACK1 || localVal == S_TROLLATTACK2 || localVal == S_CYBORG_DEMONATTACK1 || localVal == S_CYBORG_DEMONATTACK2 || localVal == S_CYBORG_DEMONATTACK3 || localVal == S_INVIS_ATTACK || localVal == S_INVIS_PAUSE || localVal == S_GRELPAUSE || localVal == S_GRELATTACK3) { stateId = Decorate.DecorateStateId.STATE_ID_ATTACK; }
        else if (localVal == S_WIZARD_OUCH || localVal == S_BLOB_OUCH || localVal == S_SKEL_OUCH || localVal == S_FMAGEOUCH || localVal == S_STOMPY_OUCH || localVal == S_BUG_OUCH || localVal == S_EYE_OUCH || localVal == S_EYE_OUCH2 || localVal == S_REYE_OUCH || localVal == S_REYE_OUCH2 || localVal == S_DEMONOUCH || localVal == S_TROLLOUCH || localVal == S_INVIS_FIZZ1 || localVal == S_INVIS_FIZZ2 || localVal == S_INVIS_FIZZ3 || localVal == S_GRELOUCH) { stateId = Decorate.DecorateStateId.STATE_ID_PAIN; }
        else if (localVal == S_PSHOT_EXP1 || localVal == S_PSHOT_EXP2 || localVal == S_PSHOT_EXP3 || localVal == S_EXPLODE || localVal == S_BONUS_DIE || localVal == S_AQUA_DIE1 || localVal == S_AQUA_DIE2 || localVal == S_AQUA_DIE3 || localVal == S_AQUA_DIE4 || localVal == S_AQUA_DIE5 || localVal == S_AQUA_DIE6 || localVal == S_AQUA_DIE7 || localVal == S_WIZARD_DIE1 || localVal == S_WIZARD_DIE2 || localVal == S_WIZARD_DIE3 || localVal == S_RAY_DIE1 || localVal == S_RAY_DIE2 || localVal == S_BLOB_DIE1 || localVal == S_BLOB_DIE2 || localVal == S_BLOB_DIE3 || localVal == S_SKEL_DIE1 || localVal == S_SKEL_DIE2 || localVal == S_SKEL_DIE3 || localVal == S_FMAGEDIE1 || localVal == S_FMAGEDIE2 || localVal == S_ROBOTANK_DEATH1 || localVal == S_ROBOTANK_DEATH2 || localVal == S_ROBOTANK_DEATH3 || localVal == S_ROBOTANK_DEATH4 || localVal == S_STOMPY_DEATH1 || localVal == S_STOMPY_DEATH2 || localVal == S_STOMPY_DEATH3 || localVal == S_STOMPY_DEATH4 || localVal == S_BUG_DEATH1 || localVal == S_EYE_DIE1 || localVal == S_EYE_DIE2 || localVal == S_EYE_DIE3 || localVal == S_REYE_DIE1 || localVal == S_REYE_DIE2 || localVal == S_REYE_DIE3 || localVal == S_DEMONDIE1 || localVal == S_DEMONDIE2 || localVal == S_TROLLDIE1 || localVal == S_TROLLDIE2 || localVal == S_CYBORG_DEMONOUCH || localVal == S_CYBORG_DEMONDIE1 || localVal == S_CYBORG_DEMONDIE2 || localVal == S_INVIS_DEATH1 || localVal == S_INVIS_DEATH2 || localVal == S_GRELDIE1 || localVal == S_GRELDIE2 || localVal == S_GRELDIE3 || localVal == S_GRELDIE4 || localVal == S_GRELDIE5 || localVal == S_GRELDIE5A || localVal == S_FORCE_FIELD_DIE || localVal == S_FORCE_FIELD_DIE1) { stateId = Decorate.DecorateStateId.STATE_ID_DYING; }
        else if (localVal == S_WALLDIE1 || localVal == S_WALLDIE2 || localVal == S_WALLDIE3 || localVal == S_WALLDIE4 || localVal == S_WALLDIE5 || localVal == S_WALLDIE6 || localVal == S_WIZARD_DIE4 || localVal == S_FMAGEDIE3 || localVal == S_ROBOTANK_DEATH5 || localVal == S_BUG_DEATH2 || localVal == S_EYE_DIE4 || localVal == S_REYE_DIE4 || localVal == S_DEMONDIE3 || localVal == S_TROLLDIE3 || localVal == S_CYBORG_DEMONDIE3 || localVal == S_INVIS_DEATH3 || localVal == S_GRELDIE6) { stateId = Decorate.DecorateStateId.STATE_ID_DEAD; }
        else if (localVal == S_PORTAL_WAIT || localVal == S_AQUA_UNDER1 || localVal == S_AQUA_UNDER2 || localVal == S_AQUA_UNDER3 || localVal == S_RAY_UNDER || localVal == S_BLOB_GND1 || localVal == S_BLOB_GND2 || localVal == S_INVIS_WALL_CONTROL) { stateId = Decorate.DecorateStateId.STATE_ID_HIDDEN; }
        else if (localVal == S_AQUA_RISE1 || localVal == S_AQUA_RISE2 || localVal == S_RAY_RISE || localVal == S_BLOB_RISE1 || localVal == S_BLOB_RISE2 || localVal == S_STOMPY_SHOT1 || localVal == S_STOMPY_SHOT2 || localVal == S_STOMPY_SHOT3) { stateId = Decorate.DecorateStateId.STATE_ID_RISE; }
        else if (localVal == S_AQUA_SINK1 || localVal == S_AQUA_SINK2 || localVal == S_RAY_SINK || localVal == S_BLOB_SINK1 || localVal == S_BLOB_SINK2) { stateId = Decorate.DecorateStateId.STATE_ID_SINK; }
        else if (localVal == S_AQUA_LEFT || localVal == S_INVIS_FLASH1 || localVal == S_INVIS_FLASH2 || localVal == S_INVIS_FLASH3) { stateId = Decorate.DecorateStateId.STATE_ID_PEEK; }
        else if (localVal == S_WIZARD_SHOT1 || localVal == S_WIZARD_SHOT2 || localVal == S_RAY_SHOT1 || localVal == S_RAY_SHOT2 || localVal == S_BLOB_SHOT1 || localVal == S_BLOB_SHOT2 || localVal == S_SKEL_SHOT1 || localVal == S_SKEL_SHOT2 || localVal == S_FMSHOT1 || localVal == S_FMSHOT2 || localVal == S_ROBOTANK_SHOT1 || localVal == S_ROBOTANK_SHOT2 || localVal == S_STOMPY_SHOT4 || localVal == S_STOMPY_SHOT5 || localVal == S_BUG_SHOT1 || localVal == S_BUG_SHOT2 || localVal == S_ESHOT1 || localVal == S_ESHOT2 || localVal == S_HEAD_SHOT1 || localVal == S_HEAD_SHOT2 || localVal == S_PSHOT1 || localVal == S_PSHOT2 || localVal == S_GSHOT1) { stateId = Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY; }
        else if (localVal == S_BOLTBONUS || localVal == S_BOLTBONUS2 || localVal == S_BOLTBONUS3 || localVal == S_NUKEBONUS || localVal == S_NUKEBONUS2 || localVal == S_NUKEBONUS3 || localVal == S_POTIONBONUS || localVal == S_RKEYBONUS || localVal == S_YKEYBONUS || localVal == S_GKEYBONUS || localVal == S_BKEYBONUS || localVal == S_CHESTBONUS || localVal == S_OLDCHESTBONUS || localVal == S_WATERCHESTBONUS1 || localVal == S_WATERCHESTBONUS2 || localVal == S_WATERCHESTBONUS3 || localVal == S_RGEM1BONUS || localVal == S_YGEM1BONUS || localVal == S_GGEM1BONUS || localVal == S_BGEM1BONUS || localVal == S_PGEM1BONUS || localVal == S_FTIMEBONUS || localVal == S_FTIMEBONUS2 || localVal == S_PORTAL1 || localVal == S_PORTAL2 || localVal == S_PORTAL3 || localVal == S_PORTAL4 || localVal == S_PORTAL5 || localVal == S_PORTAL6) { stateId = Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP; }
        else if (localVal == S_COLUMN1 || localVal == S_COLUMN2 || localVal == S_COLUMN3 || localVal == S_COLUMN4 || localVal == S_COLUMN5 || localVal == S_FFIRE_POT || localVal == S_OFIRE_POT1 || localVal == S_OFIRE_POT2 || localVal == S_TOMB1 || localVal == S_TOMB2) { stateId = Decorate.DecorateStateId.STATE_ID_DECORATION; }
        else if (localVal == S_FORCE_FIELD_1 || localVal == S_FORCE_FIELD_2 || localVal == S_FORCE_FIELD_3 || localVal == S_FORCE_FIELD_4) { stateId = Decorate.DecorateStateId.STATE_ID_ARCH; }
        else if (localVal == S_AQUA_RIGHT) { stateId = Decorate.DecorateStateId.STATE_ID_PEEK_ALTERNATIVE; }
        return stateId;
    }

    @Override
    public int getAnimationFrame(SavedGameInDosFormat.ObjectInDosFormat dosObject) {
        int animationFrame = 0;
        long localVal = dosObject.state32 - farPointerOffset;
        if (localVal == S_PSHOT1 || localVal == S_PSHOT_EXP1 || localVal == S_PLAYER || localVal == S_EXPLODE || localVal == S_BOLTBONUS || localVal == S_NUKEBONUS || localVal == S_POTIONBONUS || localVal == S_RKEYBONUS || localVal == S_YKEYBONUS || localVal == S_GKEYBONUS || localVal == S_BKEYBONUS || localVal == S_CHESTBONUS || localVal == S_OLDCHESTBONUS || localVal == S_WATERCHESTBONUS1 || localVal == S_RGEM1BONUS || localVal == S_YGEM1BONUS || localVal == S_GGEM1BONUS || localVal == S_BGEM1BONUS || localVal == S_PGEM1BONUS || localVal == S_BONUS_DIE || localVal == S_FTIMEBONUS || localVal == S_WALLDIE1 || localVal == S_WALLDIE2 || localVal == S_PORTAL_WAIT || localVal == S_PORTAL1 || localVal == S_AQUA_UNDER1 || localVal == S_AQUA_LEFT || localVal == S_AQUA_RIGHT || localVal == S_AQUA_RISE1 || localVal == S_AQUA_SINK1 || localVal == S_AQUA_WALK1 || localVal == S_AQUA_ATTACK1 || localVal == S_AQUA_DIE1 || localVal == S_WIZARD_WALK1 || localVal == S_WIZARD_ATTACK1 || localVal == S_WIZARD_OUCH || localVal == S_WIZARD_DIE1 || localVal == S_WIZARD_DIE4 || localVal == S_WIZARD_SHOOT1 || localVal == S_WIZARD_SHOT1 || localVal == S_RAY_UNDER || localVal == S_RAY_RISE || localVal == S_RAY_SINK || localVal == S_RAY_FLY1 || localVal == S_RAY_ATTACK1 || localVal == S_RAY_DIE1 || localVal == S_RAY_SHOT1 || localVal == S_BLOB_GND1 || localVal == S_BLOB_RISE1 || localVal == S_BLOB_SINK1 || localVal == S_BLOB_WALK1 || localVal == S_BLOB_OUCH || localVal == S_BLOB_DIE1 || localVal == S_BLOB_SHOT1 || localVal == S_SKEL_1 || localVal == S_SKEL_ATTACK1 || localVal == S_SKEL_OUCH || localVal == S_SKEL_DIE1 || localVal == S_SKEL_SHOT1 || localVal == S_FMAGE1 || localVal == S_FMAGEATTACK1 || localVal == S_FMAGEOUCH || localVal == S_FMAGEDIE1 || localVal == S_FMAGEDIE3 || localVal == S_FMSHOT1 || localVal == S_ROBOTANK_WALK1 || localVal == S_ROBOTANK_ATTACK1 || localVal == S_ROBOTANK_DEATH1 || localVal == S_ROBOTANK_DEATH5 || localVal == S_ROBOTANK_SHOT1 || localVal == S_STOMPY_WALK1 || localVal == S_STOMPY_ATTACK1 || localVal == S_STOMPY_OUCH || localVal == S_STOMPY_DEATH1 || localVal == S_STOMPY_DEATH4 || localVal == S_STOMPY_SHOT1 || localVal == S_STOMPY_SHOT4 || localVal == S_BUG_WALK1 || localVal == S_BUG_ATTACK1 || localVal == S_BUG_OUCH || localVal == S_BUG_DEATH1 || localVal == S_BUG_DEATH2 || localVal == S_BUG_SHOT1 || localVal == S_EYE_1 || localVal == S_EYE_SHOOTPLAYER_1 || localVal == S_EYE_OUCH || localVal == S_EYE_DIE1 || localVal == S_EYE_DIE4 || localVal == S_ESHOT1 || localVal == S_REYE_1 || localVal == S_REYE_OUCH || localVal == S_REYE_DIE1 || localVal == S_REYE_DIE4 || localVal == S_HEAD || localVal == S_HEAD_SHOT1 || localVal == S_DEMON1 || localVal == S_DEMONATTACK1 || localVal == S_DEMONOUCH || localVal == S_DEMONDIE1 || localVal == S_DEMONDIE3 || localVal == S_TROLL1 || localVal == S_TROLLATTACK1 || localVal == S_TROLLOUCH || localVal == S_TROLLDIE1 || localVal == S_TROLLDIE3 || localVal == S_CYBORG_DEMON1 || localVal == S_CYBORG_DEMONATTACK1 || localVal == S_CYBORG_DEMONOUCH || localVal == S_CYBORG_DEMONDIE1 || localVal == S_CYBORG_DEMONDIE3 || localVal == S_INVIS_FIZZ1 || localVal == S_INVIS_WALK || localVal == S_INVIS_ATTACK || localVal == S_INVIS_FLASH1 || localVal == S_INVIS_DEATH1 || localVal == S_INVIS_DEATH3 || localVal == S_BOUNCE1 || localVal == S_GREL1 || localVal == S_GRELATTACK3 || localVal == S_GRELOUCH || localVal == S_GRELDIE1 || localVal == S_GRELDIE6 || localVal == S_GSHOT1 || localVal == S_COLUMN1 || localVal == S_COLUMN2 || localVal == S_COLUMN3 || localVal == S_COLUMN4 || localVal == S_COLUMN5 || localVal == S_FFIRE_POT || localVal == S_OFIRE_POT1 || localVal == S_TOMB1 || localVal == S_TOMB2 || localVal == S_FORCE_FIELD_1 || localVal == S_FORCE_FIELD_DIE || localVal == S_FORCE_FIELD_DIE1 || localVal == S_INVIS_WALL_CONTROL) { animationFrame = 0; }
        else if (localVal == S_PSHOT2 || localVal == S_PSHOT_EXP2 || localVal == S_BOLTBONUS2 || localVal == S_NUKEBONUS2 || localVal == S_WATERCHESTBONUS2 || localVal == S_FTIMEBONUS2 || localVal == S_PORTAL2 || localVal == S_AQUA_UNDER2 || localVal == S_AQUA_RISE2 || localVal == S_AQUA_SINK2 || localVal == S_AQUA_WALK2 || localVal == S_AQUA_ATTACK2 || localVal == S_AQUA_DIE2 || localVal == S_WIZARD_WALK2 || localVal == S_WIZARD_ATTACK2 || localVal == S_WIZARD_DIE2 || localVal == S_WIZARD_SHOOT2 || localVal == S_WIZARD_SHOOT3 || localVal == S_WIZARD_SHOT2 || localVal == S_RAY_FLY2 || localVal == S_RAY_ATTACK2 || localVal == S_RAY_DIE2 || localVal == S_RAY_SHOT2 || localVal == S_BLOB_GND2 || localVal == S_BLOB_RISE2 || localVal == S_BLOB_SINK2 || localVal == S_BLOB_WALK2 || localVal == S_BLOB_DIE2 || localVal == S_BLOB_SHOT2 || localVal == S_SKEL_2 || localVal == S_SKEL_ATTACK2 || localVal == S_SKEL_DIE2 || localVal == S_SKEL_SHOT2 || localVal == S_FMAGE2 || localVal == S_FMAGEATTACK2 || localVal == S_FMAGEDIE2 || localVal == S_FMSHOT2 || localVal == S_ROBOTANK_WALK2 || localVal == S_ROBOTANK_ATTACK2 || localVal == S_ROBOTANK_DEATH2 || localVal == S_ROBOTANK_SHOT2 || localVal == S_STOMPY_WALK2 || localVal == S_STOMPY_ATTACK2 || localVal == S_STOMPY_DEATH2 || localVal == S_STOMPY_SHOT2 || localVal == S_STOMPY_SHOT5 || localVal == S_BUG_WALK2 || localVal == S_BUG_ATTACK2 || localVal == S_BUG_SHOT2 || localVal == S_EYE_2 || localVal == S_EYE_SHOOTPLAYER_2 || localVal == S_EYE_PAUSE || localVal == S_EYE_OUCH2 || localVal == S_EYE_DIE2 || localVal == S_ESHOT2 || localVal == S_REYE_2 || localVal == S_REYE_OUCH2 || localVal == S_REYE_DIE2 || localVal == S_HEAD_SHOT2 || localVal == S_DEMON2 || localVal == S_DEMONATTACK2 || localVal == S_DEMONDIE2 || localVal == S_TROLL2 || localVal == S_TROLLATTACK2 || localVal == S_TROLLPAUSE || localVal == S_TROLLDIE2 || localVal == S_CYBORG_DEMON2 || localVal == S_CYBORG_DEMONATTACK2 || localVal == S_CYBORG_DEMONDIE2 || localVal == S_INVIS_FIZZ2 || localVal == S_INVIS_PAUSE || localVal == S_INVIS_FLASH2 || localVal == S_INVIS_DEATH2 || localVal == S_BOUNCE2 || localVal == S_GRELPAUSE || localVal == S_GREL2 || localVal == S_GRELDIE2 || localVal == S_OFIRE_POT2 || localVal == S_FORCE_FIELD_2 || localVal == S_WALLDIE3 || localVal == S_WALLDIE4) { animationFrame = 1; }
        else if (localVal == S_PSHOT_EXP3 || localVal == S_BOLTBONUS3 || localVal == S_NUKEBONUS3 || localVal == S_WATERCHESTBONUS3 || localVal == S_PORTAL3 || localVal == S_AQUA_UNDER3 || localVal == S_AQUA_DIE3 || localVal == S_WIZARD_WALK3 || localVal == S_WIZARD_DIE3 || localVal == S_RAY_FLY3 || localVal == S_RAY_ATTACK3 || localVal == S_BLOB_WALK3 || localVal == S_BLOB_DIE3 || localVal == S_SKEL_DIE3 || localVal == S_SKEL_3 || localVal == S_SKEL_ATTACK3 || localVal == S_FMAGE3 || localVal == S_FMAGEATTACK3 || localVal == S_ROBOTANK_WALK3 || localVal == S_ROBOTANK_ATTACK3 || localVal == S_ROBOTANK_DEATH3 || localVal == S_STOMPY_WALK3 || localVal == S_STOMPY_ATTACK3 || localVal == S_STOMPY_DEATH3 || localVal == S_STOMPY_SHOT3 || localVal == S_BUG_WALK3 || localVal == S_BUG_ATTACK3 || localVal == S_EYE_3 || localVal == S_EYE_DIE3 || localVal == S_REYE_3 || localVal == S_REYE_DIE3 || localVal == S_DEMON3 || localVal == S_DEMONATTACK3 || localVal == S_DEMONPAUSE || localVal == S_TROLL3 || localVal == S_CYBORG_DEMON3 || localVal == S_CYBORG_DEMONATTACK3 || localVal == S_INVIS_FIZZ3 || localVal == S_INVIS_FLASH3 || localVal == S_GRELDIE3 || localVal == S_FORCE_FIELD_3 || localVal == S_WALLDIE5 || localVal == S_WALLDIE6) { animationFrame = 2; }
        else if (localVal == S_PORTAL4 || localVal == S_AQUA_DIE4 || localVal == S_WIZARD_WALK4 || localVal == S_RAY_FLY4 || localVal == S_SKEL_4 || localVal == S_SKEL_ATTACK4 || localVal == S_ROBOTANK_WALK4 || localVal == S_ROBOTANK_ATTACK4 || localVal == S_ROBOTANK_DEATH4 || localVal == S_STOMPY_WALK4 || localVal == S_STOMPY_ATTACK4 || localVal == S_BUG_ATTACK4 || localVal == S_EYE_4 || localVal == S_REYE_4 || localVal == S_DEMON4 || localVal == S_TROLL4 || localVal == S_CYBORG_DEMON4 || localVal == S_GRELDIE4 || localVal == S_FORCE_FIELD_4) { animationFrame = 3; }
        else if (localVal == S_PORTAL5 || localVal == S_AQUA_DIE5 || localVal == S_GRELDIE5) { animationFrame = 4; }
        else if (localVal == S_PORTAL6 || localVal == S_AQUA_DIE6 || localVal == S_GRELDIE5A) { animationFrame = 5; }
        else if (localVal == S_AQUA_DIE7) { animationFrame = 6; }
        return animationFrame;
    }

    @Override
    public boolean isInertObject(int obclass) {
        return obclass == INERTOBJ;
    }

    @Override
    public boolean isActive(int dosObjectActive) {
        return dosObjectActive == 2 || dosObjectActive == 3;
    }

    @Override
    public void setFarPointerOffset(long playerState32) {
        farPointerOffset = playerState32 - S_PLAYER;
    }

    @Override
    public boolean shouldAlwaysDropItem() {
        return false;
    }

}
