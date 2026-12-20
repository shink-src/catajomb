package org.catajomb.armageddon;

import org.catajomb.engine.Decorate;

import org.catajomb.engine.ISavedGameConverter;
import org.catajomb.engine.SavedGameInDosFormat;

/**
 * Converts DOS-format saved game objects into Catajomb actors and animation frames (SavedGameConverterArmageddon).
 */
public final class SavedGameConverterArmageddon implements ISavedGameConverter {
    private long farPointerOffset = 0L;

    // classtypes definitions as seen in DEF.H
    private static final int NOTHING = 0;
    private static final int PLAYEROBJ = 1;
    private static final int BONUSOBJ = 2;
    private static final int SUCCUBUSOBJ = 3;
    private static final int BATOBJ = 4;
    private static final int SKELETONOBJ = 5;
    private static final int FATDEMONOBJ = 6;
    private static final int GODESSOBJ = 7;
    private static final int MAGEOBJ = 8;
    private static final int PSHOTOBJ = 9;
    private static final int BIGPSHOTOBJ = 10;
    private static final int MSHOTOBJ = 11;
    private static final int INERTOBJ = 12;
    private static final int BOUNCEOBJ = 13;
    private static final int GRELMOBJ = 14;
    private static final int SSHOTOBJ = 15;
    private static final int GATEOBJ = 16;
    private static final int ZOMBIEOBJ = 17;
    private static final int ANTOBJ = 18;
    private static final int WETOBJ = 19;
    private static final int EXPOBJ = 20;
    private static final int EYEOBJ = 21;
    private static final int WALLSKELOBJ = 22;
    private static final int ESHOTOBJ = 23;
    private static final int TREEOBJ = 24;
    private static final int GSHOTOBJ = 25;
    private static final int REDDEMONOBJ = 26;
    private static final int FREEZEOBJ = 27;
    private static final int SOLIDOBJ = 28;
    private static final int CLOUDOBJ = 29;
    private static final int DSHOTOBJ = 30;
    private static final int HBUNNYOBJ = 31;
    private static final int BUNNYOBJ = 32;
    private static final int REALSOLIDOBJ = 33;
    // State pointers as conveniently documented in ReflectionHLE (statetype_ptr_conversion.c).
    private static final long S_PSHOT1 = 0x1A530000L;
    private static final long S_PSHOT2 = 0x1A540000L;
    private static final long S_PSHOT_EXP1 = 0x1A550000L;
    private static final long S_PSHOT_EXP2 = 0x1A560000L;
    private static final long S_PSHOT_EXP3 = 0x1A570000L;
    private static final long S_PLAYER = 0x1A580000L;
    private static final long S_EXPLODE = 0x1A590000L;
    private static final long S_BOLTBONUS = 0x1A5A0000L;
    private static final long S_BOLTBONUS2 = 0x1A5B0000L;
    private static final long S_BOLTBONUS3 = 0x1A5C0000L;
    private static final long S_NUKEBONUS = 0x1A5D0000L;
    private static final long S_NUKEBONUS2 = 0x1A5E0000L;
    private static final long S_NUKEBONUS3 = 0x1A5F0000L;
    private static final long S_POTIONBONUS = 0x1A600000L;
    private static final long S_RKEYBONUS = 0x1A610000L;
    private static final long S_YKEYBONUS = 0x1A620000L;
    private static final long S_GKEYBONUS = 0x1A630000L;
    private static final long S_BKEYBONUS = 0x1A640000L;
    private static final long S_CHESTBONUS = 0x1A650000L;
    private static final long S_WATERCHESTBONUS1 = 0x1A660000L;
    private static final long S_WATERCHESTBONUS2 = 0x1A670000L;
    private static final long S_RGEM1BONUS = 0x1A680000L;
    private static final long S_YGEM1BONUS = 0x1A690000L;
    private static final long S_GGEM1BONUS = 0x1A6A0000L;
    private static final long S_BGEM1BONUS = 0x1A6B0000L;
    private static final long S_PGEM1BONUS = 0x1A6C0000L;
    private static final long S_RGEM2BONUS = 0x1A6D0000L;
    private static final long S_YGEM2BONUS = 0x1A6E0000L;
    private static final long S_GGEM2BONUS = 0x1A6F0000L;
    private static final long S_BGEM2BONUS = 0x1A700000L;
    private static final long S_PGEM2BONUS = 0x1A710000L;
    private static final long S_BONUS_DIE = 0x1A720000L;
    private static final long S_TOMBS0 = 0x1A730000L;
    private static final long S_TOMBS1 = 0x1A73000CL;
    private static final long S_TOMBS2 = 0x1A730018L;
    private static final long S_FTIMEBONUS = 0x1A760000L;
    private static final long S_FTIMEBONUS2 = 0x1A770000L;
    private static final long S_WALLDIE1 = 0x1A780000L;
    private static final long S_WALLDIE2 = 0x1A790000L;
    private static final long S_WALLDIE3 = 0x1A7A0000L;
    private static final long S_WALLDIE4 = 0x1A7B0000L;
    private static final long S_WALLDIE5 = 0x1A7C0000L;
    private static final long S_WALLDIE6 = 0x1A7D0000L;
    private static final long S_OBJ_GATE1 = 0x1A7E0000L;
    private static final long S_OBJ_GATE2 = 0x1A7F0000L;
    private static final long S_OBJ_GATE3 = 0x1A800000L;
    private static final long S_OBJ_GATE4 = 0x1A810000L;
    private static final long S_ANTHILL = 0x1A820000L;
    private static final long S_FATDEMON_PAUSE = 0x1A830000L;
    private static final long S_FATDEMON_WALK1 = 0x1A840000L;
    private static final long S_FATDEMON_WALK2 = 0x1A850000L;
    private static final long S_FATDEMON_WALK3 = 0x1A860000L;
    private static final long S_FATDEMON_WALK4 = 0x1A870000L;
    private static final long S_FATDEMON_ATTACK1 = 0x1A880000L;
    private static final long S_FATDEMON_ATTACK2 = 0x1A890000L;
    private static final long S_FATDEMON_OUCH = 0x1A8A0000L;
    private static final long S_FATDEMON_BLOWUP1 = 0x1A8B0000L;
    private static final long S_FATDEMON_BLOWUP2 = 0x1A8C0000L;
    private static final long S_FATDEMON_BLOWUP3 = 0x1A8D0000L;
    private static final long S_FATDEMON_BLOWUP4 = 0x1A8E0000L;
    private static final long S_FATDEMON_BLOWUP5 = 0x1A8F0000L;
    private static final long S_FATDEMON_BLOWUP6 = 0x1A900000L;
    private static final long S_FATDEMON_BLOWUP7 = 0x1A910000L;
    private static final long S_FATDEMON_EXPLODE = 0x1A920000L;
    private static final long S_FATDEMON_FEET = 0x1A930000L;
    private static final long S_WET_BUBBLES1 = 0x1A940000L;
    private static final long S_WET_BUBBLES2 = 0x1A950000L;
    private static final long S_WET_BUBBLES3 = 0x1A960000L;
    private static final long S_WET_PEEK = 0x1A970000L;
    private static final long S_WET_RISE1 = 0x1A980000L;
    private static final long S_WET_RISE3 = 0x1A990000L;
    private static final long S_WET_RISE4 = 0x1A9A0000L;
    private static final long S_WET_RISE5 = 0x1A9B0000L;
    private static final long S_WET_SINK1 = 0x1A9C0000L;
    private static final long S_WET_SINK2 = 0x1A9D0000L;
    private static final long S_WET_SINK3 = 0x1A9E0000L;
    private static final long S_WET_WALK1 = 0x1A9F0000L;
    private static final long S_WET_WALK2 = 0x1AA00000L;
    private static final long S_WET_WALK3 = 0x1AA10000L;
    private static final long S_WET_WALK4 = 0x1AA20000L;
    private static final long S_WET_ATTACK1 = 0x1AA30000L;
    private static final long S_WET_ATTACK2 = 0x1AA40000L;
    private static final long S_WET_ATTACK3 = 0x1AA50000L;
    private static final long S_WET_ATTACK4 = 0x1AA60000L;
    private static final long S_WET_OUCH = 0x1AA70000L;
    private static final long S_WET_DIE1 = 0x1AA80000L;
    private static final long S_WET_DIE2 = 0x1AA90000L;
    private static final long S_WET_DIE3 = 0x1AAA0000L;
    private static final long S_WET_DIE4 = 0x1AAB0000L;
    private static final long S_WET_DIE5 = 0x1AAC0000L;
    private static final long S_DRAGON_SHOT1 = 0x1AAD0000L;
    private static final long S_DRAGON_SHOT2 = 0x1AAE0000L;
    private static final long S_WALLSKEL = 0x1AAF0000L;
    private static final long S_WALLSKEL2 = 0x1AB00000L;
    private static final long S_SKEL_PAUSE = 0x1AB10000L;
    private static final long S_SKEL_1 = 0x1AB20000L;
    private static final long S_SKEL_2 = 0x1AB30000L;
    private static final long S_SKEL_3 = 0x1AB40000L;
    private static final long S_SKEL_4 = 0x1AB50000L;
    private static final long S_SKEL_ATTACK1 = 0x1AB60000L;
    private static final long S_SKEL_ATTACK2 = 0x1AB70000L;
    private static final long S_SKEL_ATTACK3 = 0x1AB80000L;
    private static final long S_SKEL_OUCH = 0x1AB90000L;
    private static final long S_SKEL_DIE1 = 0x1ABA0000L;
    private static final long S_SKEL_DIE2 = 0x1ABB0000L;
    private static final long S_SKEL_DIE3 = 0x1ABC0000L;
    private static final long S_EYE_PAUSE = 0x1ABD0000L;
    private static final long S_EYE_1 = 0x1ABE0000L;
    private static final long S_EYE_2 = 0x1ABF0000L;
    private static final long S_EYE_3 = 0x1AC00000L;
    private static final long S_EYE_4 = 0x1AC10000L;
    private static final long S_EYE_SHOOTPLAYER_1 = 0x1AC20000L;
    private static final long S_EYE_SHOOTPLAYER_2 = 0x1AC30000L;
    private static final long S_EYE_OUCH = 0x1AC40000L;
    private static final long S_EYE_OUCH2 = 0x1AC50000L;
    private static final long S_EYE_DIE1 = 0x1AC60000L;
    private static final long S_EYE_DIE2 = 0x1AC70000L;
    private static final long S_EYE_DIE3 = 0x1AC80000L;
    private static final long S_ESHOT1 = 0x1AC90000L;
    private static final long S_ESHOT2 = 0x1ACA0000L;
    private static final long S_SUCCUBUS_PAUSE = 0x1ACB0000L;
    private static final long S_SUCCUBUS_WALK1 = 0x1ACC0000L;
    private static final long S_SUCCUBUS_WALK2 = 0x1ACD0000L;
    private static final long S_SUCCUBUS_WALK3 = 0x1ACE0000L;
    private static final long S_SUCCUBUS_WALK4 = 0x1ACF0000L;
    private static final long S_SUCCUBUS_ATTACK1 = 0x1AD00000L;
    private static final long S_SUCCUBUS_ATTACK2 = 0x1AD10000L;
    private static final long S_SUCCUBUS_ATTACK3 = 0x1AD20000L;
    private static final long S_SUCCUBUS_OUCH = 0x1AD30000L;
    private static final long S_SUCCUBUS_DEATH1 = 0x1AD40000L;
    private static final long S_SUCCUBUS_DEATH2 = 0x1AD50000L;
    private static final long S_SUCCUBUS_SHOT1 = 0x1AD60000L;
    private static final long S_MAGEPAUSE = 0x1AD70000L;
    private static final long S_MAGE1 = 0x1AD80000L;
    private static final long S_MAGE2 = 0x1AD90000L;
    private static final long S_MAGEATTACK3 = 0x1ADA0000L;
    private static final long S_MAGEOUCH = 0x1ADB0000L;
    private static final long S_MAGEDIE1 = 0x1ADC0000L;
    private static final long S_MAGEDIE2 = 0x1ADD0000L;
    private static final long S_MSHOT1 = 0x1ADE0000L;
    private static final long S_MSHOT2 = 0x1ADF0000L;
    private static final long S_BUNNY_LEFT1 = 0x1AE00000L;
    private static final long S_BUNNY_LEFT2 = 0x1AE10000L;
    private static final long S_BUNNY_LEFT3 = 0x1AE20000L;
    private static final long S_BUNNY_RIGHT1 = 0x1AE30000L;
    private static final long S_BUNNY_RIGHT2 = 0x1AE40000L;
    private static final long S_BUNNY_RIGHT3 = 0x1AE50000L;
    private static final long S_BUNNY_META1 = 0x1AE60000L;
    private static final long S_BUNNY_META2 = 0x1AE70000L;
    private static final long S_BUNNY_WALK1 = 0x1AE80000L;
    private static final long S_BUNNY_WALK2 = 0x1AE90000L;
    private static final long S_BUNNY_ATTACK1 = 0x1AEA0000L;
    private static final long S_BUNNY_ATTACK2 = 0x1AEB0000L;
    private static final long S_BUNNY_OUCH = 0x1AEC0000L;
    private static final long S_BUNNY_PAUSE = 0x1AED0000L;
    private static final long S_BUNNY_DEATH1 = 0x1AEE0000L;
    private static final long S_BUNNY_DEATH2 = 0x1AEF0000L;
    private static final long S_BUNNY_DEATH3 = 0x1AF00000L;
    private static final long S_RED_DEMONPAUSE = 0x1AF10000L;
    private static final long S_RED_DEMON1 = 0x1AF20000L;
    private static final long S_RED_DEMON2 = 0x1AF30000L;
    private static final long S_RED_DEMON3 = 0x1AF40000L;
    private static final long S_RED_DEMON4 = 0x1AF50000L;
    private static final long S_RED_DEMONATTACK1 = 0x1AF60000L;
    private static final long S_RED_DEMONATTACK2 = 0x1AF70000L;
    private static final long S_RED_DEMONATTACK3 = 0x1AF80000L;
    private static final long S_RED_DEMONOUCH = 0x1AF90000L;
    private static final long S_RED_DEMONDIE1 = 0x1AFA0000L;
    private static final long S_RED_DEMONDIE2 = 0x1AFB0000L;
    private static final long S_RED_DEMONDIE3 = 0x1AFC0000L;
    private static final long S_RED_DEMONDIE4 = 0x1AFD0000L;
    private static final long S_GRELPAUSE = 0x1AFE0000L;
    private static final long S_GREL1 = 0x1AFF0000L;
    private static final long S_GREL2 = 0x1B000000L;
    private static final long S_GRELATTACK3 = 0x1B010000L;
    private static final long S_GRELOUCH = 0x1B020000L;
    private static final long S_GRELDIE1 = 0x1B030000L;
    private static final long S_GRELDIE2 = 0x1B040000L;
    private static final long S_GRELDIE3 = 0x1B050000L;
    private static final long S_GRELDIE4 = 0x1B060000L;
    private static final long S_GRELDIE5 = 0x1B070000L;
    private static final long S_GRELDIE5A = 0x1B080000L;
    private static final long S_GRELDIE6 = 0x1B090000L;
    private static final long S_GSHOT1 = 0x1B0A0000L;
    private static final long S_BAT1 = 0x1B0B0000L;
    private static final long S_BAT2 = 0x1B0C0000L;
    private static final long S_BAT3 = 0x1B0D0000L;
    private static final long S_BAT4 = 0x1B0E0000L;
    private static final long S_BATPAST = 0x1B0F0000L;
    private static final long S_BATDIE1 = 0x1B100000L;
    private static final long S_BATDIE2 = 0x1B110000L;
    private static final long S_GODESSPAUSE = 0x1B120000L;
    private static final long S_GODESS_STATUE1 = 0x1B130000L;
    private static final long S_GODESS_STATUE2 = 0x1B140000L;
    private static final long S_GODESS1 = 0x1B150000L;
    private static final long S_GODESS2 = 0x1B160000L;
    private static final long S_GODESS3 = 0x1B170000L;
    private static final long S_GODESSATTACK1 = 0x1B180000L;
    private static final long S_GODESSATTACK2 = 0x1B190000L;
    private static final long S_GODESSATTACK3 = 0x1B1A0000L;
    private static final long S_GODESSOUCH = 0x1B1B0000L;
    private static final long S_GODESSDIE1 = 0x1B1C0000L;
    private static final long S_GODESSDIE2 = 0x1B1D0000L;
    private static final long S_ANT_WAIT = 0x1B1E0000L;
    private static final long S_ANT_EGG = 0x1B1F0000L;
    private static final long S_ANT_WALK1 = 0x1B200000L;
    private static final long S_ANT_WALK2 = 0x1B210000L;
    private static final long S_ANT_WALK3 = 0x1B220000L;
    private static final long S_ANT_ATTACK1 = 0x1B230000L;
    private static final long S_ANT_PAUSE = 0x1B240000L;
    private static final long S_ANT_OUCH = 0x1B250000L;
    private static final long S_ANT_DIE1 = 0x1B260000L;
    private static final long S_ANT_DIE2 = 0x1B270000L;
    private static final long S_ANT_DIE3 = 0x1B280000L;
    private static final long S_ZOMBIE_RISEN = 0x1B290000L;
    private static final long S_ZOMBIE_PAUSE = 0x1B2A0000L;
    private static final long S_ZOMBIE_INGROUND = 0x1B2B0000L;
    private static final long S_ZOMBIE_RISE1 = 0x1B2C0000L;
    private static final long S_ZOMBIE_RISE2 = 0x1B2D0000L;
    private static final long S_ZOMBIE_RISE3 = 0x1B2E0000L;
    private static final long S_ZOMBIE_RISE4 = 0x1B2F0000L;
    private static final long S_ZOMBIE_ALIVE1 = 0x1B300000L;
    private static final long S_ZOMBIE_ALIVE2 = 0x1B310000L;
    private static final long S_ZOMBIE_ALIVE3 = 0x1B320000L;
    private static final long S_ZOMBIE_DEATH1 = 0x1B330000L;
    private static final long S_ZOMBIE_DEATH2 = 0x1B340000L;
    private static final long S_ZOMBIE_DEATH3 = 0x1B350000L;
    private static final long S_ZOMBIE_ATTACK = 0x1B360000L;
    private static final long S_ZOMBIE_OUCH = 0x1B370000L;
    private static final long S_TREE_PAUSE = 0x1B380000L;
    private static final long S_TREE_IDLE = 0x1B390000L;
    private static final long S_TREE_AWAKENING1 = 0x1B3A0000L;
    private static final long S_TREE_AWAKENING2 = 0x1B3B0000L;
    private static final long S_TREE_WALK1 = 0x1B3C0000L;
    private static final long S_TREE_WALK2 = 0x1B3D0000L;
    private static final long S_TREE_DEATH1 = 0x1B3E0000L;
    private static final long S_TREE_DEATH2 = 0x1B3F0000L;
    private static final long S_TREE_DEATH3 = 0x1B400000L;
    private static final long S_TREE_DEATH4 = 0x1B410000L;
    private static final long S_TREE_DEATH5 = 0x1B420000L;
    private static final long S_TREE_ATTACK1 = 0x1B430000L;
    private static final long S_TREE_ATTACK2 = 0x1B440000L;
    private static final long S_TREE_ATTACK3 = 0x1B450000L;
    private static final long S_TREE_OUCH = 0x1B460000L;
    private static final long S_ARCH_1 = 0x1B470000L;
    private static final long S_ARCH_2 = 0x1B480000L;
    private static final long S_ARCH_3 = 0x1B490000L;
    private static final long S_ARCH_4 = 0x1B4A0000L;
    private static final long S_ARCH_5 = 0x1B4B0000L;
    private static final long S_ARCH_6 = 0x1B4C0000L;
    private static final long S_ARCH_7 = 0x1B4D0000L;
    private static final long S_ARCH_8 = 0x1B4E0000L;
    private static final long S_ARCH_9 = 0x1B4F0000L;
    private static final long S_ARCH_10 = 0x1B500000L;
    private static final long S_ARCH_11 = 0x1B510000L;
    private static final long S_ARCH_12 = 0x1B520000L;
    private static final long S_ARCH_13 = 0x1B530000L;
    private static final long S_COLUMN = 0x1B540000L;
    private static final long S_SULPHUR_GAS_1 = 0x1B550000L;
    private static final long S_SULPHUR_GAS_2 = 0x1B560000L;
    private static final long S_SULPHUR_GAS_3 = 0x1B570000L;
    private static final long S_FIRE_POT_1 = 0x1B580000L;
    private static final long S_FIRE_POT_2 = 0x1B590000L;
    private static final long S_FOUNTAIN = 0x1B5A0000L;
    private static final long S_FORCE_FIELD_1 = 0x1B5B0000L;
    private static final long S_FORCE_FIELD_2 = 0x1B5C0000L;
    private static final long S_FORCE_FIELD_3 = 0x1B5D0000L;
    private static final long S_FORCE_FIELD_4 = 0x1B5E0000L;
    private static final long S_FORCE_FIELD_DIE = 0x1B5F0000L;
    private static final long S_FORCE_FIELD_DIE1 = 0x1B600000L;
    private static final long S_SKELETON_HANGING = 0x1B610000L;

    private int getActorIdOfGate(long state32, int temp1) {
        long localState32 = state32 - farPointerOffset;
        int actorId = 0;
        if (localState32 == S_ANTHILL)
        {
            actorId = DecorateArmageddon.ACTOR_ID_WARP_ANT_HILL;
        }
        else if (localState32 == S_OBJ_GATE1 || localState32 == S_OBJ_GATE2 || localState32 == S_OBJ_GATE3 || localState32 == S_OBJ_GATE4)
        {
            actorId =
                (temp1 == 1) ? DecorateArmageddon.ACTOR_ID_WARP_PORTAL1 :
                (temp1 == 2) ? DecorateArmageddon.ACTOR_ID_WARP_PORTAL2 :
                (temp1 == 3) ? DecorateArmageddon.ACTOR_ID_WARP_PORTAL3 :
                (temp1 == 4) ? DecorateArmageddon.ACTOR_ID_WARP_PORTAL4 :
                (temp1 == 5) ? DecorateArmageddon.ACTOR_ID_WARP_PORTAL5 :
                0;
        }

        return actorId;
    }

    @Override
    public int getActorId(SavedGameInDosFormat.ObjectInDosFormat dosObject) {
        int actorId = 0;
        switch (dosObject.obclass)
        {
        case NOTHING:
            actorId = DecorateArmageddon.ACTOR_ID_NONE;
            break;
        case PLAYEROBJ:
            actorId = DecorateArmageddon.ACTOR_ID_PLAYER;
            break;
        case BONUSOBJ:
            actorId = getActorIdOfBonus(dosObject.state32);
            break;
        case SUCCUBUSOBJ:
            actorId = DecorateArmageddon.ACTOR_ID_MONSTER_SUCCUBUS;
            break;
        case BATOBJ:
            actorId = DecorateArmageddon.ACTOR_ID_MONSTER_BAT;
            break;
        case SKELETONOBJ:
            actorId = DecorateArmageddon.ACTOR_ID_MONSTER_SKELETON;
            break;
        case FATDEMONOBJ:
            actorId = DecorateArmageddon.ACTOR_ID_MONSTER_WRETCHED_POX;
            break;
        case GODESSOBJ:
            actorId = DecorateArmageddon.ACTOR_ID_MONSTER_VIPER;
            break;
        case MAGEOBJ:
            actorId = DecorateArmageddon.ACTOR_ID_MONSTER_MAGE;
            break;
        case PSHOTOBJ:
            actorId = DecorateArmageddon.ACTOR_ID_PROJECTILE_PLAYER_SHOT;
            break;
        case BIGPSHOTOBJ:
            actorId = DecorateArmageddon.ACTOR_ID_PROJECTILE_PLAYER_BIG_SHOT;
            break;
        case MSHOTOBJ:
            actorId = DecorateArmageddon.ACTOR_ID_PROJECTILE_MAGE_SHOT;
            break;
        case INERTOBJ:
            actorId = getActorIdOfInert(dosObject.state32);
            break;
        case BOUNCEOBJ:
            // Not used in Catacomb Armageddon
            break;
        case GRELMOBJ:
            actorId = DecorateArmageddon.ACTOR_ID_MONSTER_NEMESIS;
            break;
        case SSHOTOBJ:
            actorId = DecorateArmageddon.ACTOR_ID_PROJECTILE_SUCCUBUS_SHOT;
            break;
        case GATEOBJ:
            actorId = getActorIdOfGate(dosObject.state32, dosObject.temp1);
            break;
        case ZOMBIEOBJ:
            actorId = DecorateArmageddon.ACTOR_ID_MONSTER_ZOMBIE;
            break;
        case ANTOBJ:
            actorId = DecorateArmageddon.ACTOR_ID_MONSTER_ANT;
            break;
        case WETOBJ:
            actorId = DecorateArmageddon.ACTOR_ID_MONSTER_DRAGON;
            break;
        case EXPOBJ:
            actorId = getActorIdOfExplosion(dosObject.state32);
            break;
        case EYEOBJ:
            actorId = DecorateArmageddon.ACTOR_ID_MONSTER_EYE;
            break;
        case WALLSKELOBJ:
            actorId = DecorateArmageddon.ACTOR_ID_MONSTER_WALL_SKELETON;
            break;
        case ESHOTOBJ:
            actorId = DecorateArmageddon.ACTOR_ID_PROJECTILE_EYE_SHOT;
            break;
        case TREEOBJ:
            actorId = DecorateArmageddon.ACTOR_ID_MONSTER_TREE;
            break;
        case GSHOTOBJ:
            actorId = DecorateArmageddon.ACTOR_ID_PROJECTILE_NEMESIS_SHOT;
            break;
        case REDDEMONOBJ:
            actorId = DecorateArmageddon.ACTOR_ID_MONSTER_RED_DEMON;
            break;
        case FREEZEOBJ:
            actorId = DecorateArmageddon.ACTOR_ID_BONUS_FREEZE_TIME;
            break;
        case SOLIDOBJ:
            actorId = getActorIdOfSolid(dosObject.state32);
            break;
        case CLOUDOBJ:
            // Not used in Catacomb Armageddon
            break;
        case DSHOTOBJ:
            actorId = DecorateArmageddon.ACTOR_ID_PROJECTILE_DRAGON_SHOT;
            break;
        case HBUNNYOBJ:
        case BUNNYOBJ:
            actorId = DecorateArmageddon.ACTOR_ID_MONSTER_BUNNY;
            break;
        case REALSOLIDOBJ:
            actorId = getActorIdOfRealSolid(dosObject.state32);
            break;
        }
        return actorId;
    }

    private int getActorIdOfBonus(long state32) {
        long localState32 = state32 - farPointerOffset;
        int actorId =
            (localState32 == S_BOLTBONUS || localState32 == S_BOLTBONUS2 || localState32 == S_BOLTBONUS3) ? DecorateArmageddon.ACTOR_ID_BONUS_BOLT :
            (localState32 == S_NUKEBONUS || localState32 == S_NUKEBONUS2 || localState32 == S_NUKEBONUS3) ? DecorateArmageddon.ACTOR_ID_BONUS_NUKE :
            (localState32 == S_POTIONBONUS) ? DecorateArmageddon.ACTOR_ID_BONUS_POTION :
            (localState32 == S_RKEYBONUS) ? DecorateArmageddon.ACTOR_ID_BONUS_KEY_RED :
            (localState32 == S_YKEYBONUS) ? DecorateArmageddon.ACTOR_ID_BONUS_KEY_YELLOW :
            (localState32 == S_GKEYBONUS) ? DecorateArmageddon.ACTOR_ID_BONUS_KEY_GREEN :
            (localState32 == S_BKEYBONUS) ? DecorateArmageddon.ACTOR_ID_BONUS_KEY_BLUE :
            (localState32 == S_CHESTBONUS) ? DecorateArmageddon.ACTOR_ID_BONUS_CHEST :
            (localState32 == S_WATERCHESTBONUS1 || localState32 == S_WATERCHESTBONUS2) ? DecorateArmageddon.ACTOR_ID_BONUS_WATER_CHEST :
            (localState32 == S_BONUS_DIE) ? DecorateArmageddon.ACTOR_ID_BONUS_EXPLOSION :
            (localState32 == S_FTIMEBONUS || localState32 == S_FTIMEBONUS2) ? DecorateArmageddon.ACTOR_ID_BONUS_FREEZE_TIME :
            (localState32 == S_RGEM1BONUS || localState32 == S_RGEM2BONUS) ? DecorateArmageddon.ACTOR_ID_BONUS_GEM_RED :
            (localState32 == S_YGEM1BONUS || localState32 == S_YGEM2BONUS) ? DecorateArmageddon.ACTOR_ID_BONUS_GEM_YELLOW :
            (localState32 == S_GGEM1BONUS || localState32 == S_GGEM2BONUS) ? DecorateArmageddon.ACTOR_ID_BONUS_GEM_GREEN :
            (localState32 == S_BGEM1BONUS || localState32 == S_BGEM2BONUS) ? DecorateArmageddon.ACTOR_ID_BONUS_GEM_BLUE :
            (localState32 == S_PGEM1BONUS || localState32 == S_PGEM2BONUS) ? DecorateArmageddon.ACTOR_ID_BONUS_GEM_PURPLE :
            0;
        return actorId;
    }

    private int getActorIdOfSolid(long state32) {
        long localState32 = state32 - farPointerOffset;
        int actorId =
            (localState32 == S_ARCH_1) ? DecorateArmageddon.ACTOR_ID_ARCH1 :
            (localState32 == S_ARCH_2) ? DecorateArmageddon.ACTOR_ID_ARCH2 :
            (localState32 == S_ARCH_3) ? DecorateArmageddon.ACTOR_ID_ARCH3 :
            (localState32 == S_ARCH_4) ? DecorateArmageddon.ACTOR_ID_ARCH4 :
            (localState32 == S_ARCH_5) ? DecorateArmageddon.ACTOR_ID_ARCH5 :
            (localState32 == S_ARCH_6) ? DecorateArmageddon.ACTOR_ID_ARCH6 :
            (localState32 == S_ARCH_7) ? DecorateArmageddon.ACTOR_ID_ARCH7 :
            (localState32 == S_ARCH_8) ? DecorateArmageddon.ACTOR_ID_ARCH8 :
            (localState32 == S_ARCH_9) ? DecorateArmageddon.ACTOR_ID_ARCH9 :
            (localState32 == S_ARCH_10) ? DecorateArmageddon.ACTOR_ID_ARCH10 :
            (localState32 == S_ARCH_11) ? DecorateArmageddon.ACTOR_ID_ARCH11 :
            (localState32 == S_ARCH_12) ? DecorateArmageddon.ACTOR_ID_ARCH12 :
            (localState32 == S_ARCH_13) ? DecorateArmageddon.ACTOR_ID_ARCH13 :
            (localState32 == S_FORCE_FIELD_1 || localState32 == S_FORCE_FIELD_2 || localState32 == S_FORCE_FIELD_3 ||
             localState32 == S_FORCE_FIELD_4 || localState32 == S_FORCE_FIELD_DIE || localState32 == S_FORCE_FIELD_DIE1) ? DecorateArmageddon.ACTOR_ID_FORCE_FIELD :
            (localState32 == S_SKELETON_HANGING) ? DecorateArmageddon.ACTOR_ID_MONSTER_SKELETON_HANGING :
            (localState32 == S_TREE_DEATH1 || localState32 == S_TREE_DEATH2 || localState32 == S_TREE_DEATH3 || 
             localState32 == S_TREE_DEATH4 || localState32 == S_TREE_DEATH5) ? DecorateArmageddon.ACTOR_ID_MONSTER_TREE :
            0;
        return actorId;
    }

    private int getActorIdOfRealSolid(long state32) {
        long localState32 = state32 - farPointerOffset;
        int actorId =
            (localState32 == S_GODESS_STATUE1 || localState32 == S_GODESS_STATUE2) ? DecorateArmageddon.ACTOR_ID_MONSTER_VIPER :
            (localState32 == S_TOMBS0) ? DecorateArmageddon.ACTOR_ID_TOMB1 :
            (localState32 == S_TOMBS1) ? DecorateArmageddon.ACTOR_ID_TOMB2 :
            (localState32 == S_TOMBS2) ? DecorateArmageddon.ACTOR_ID_TOMB3 :
            (localState32 == S_TREE_IDLE) ? DecorateArmageddon.ACTOR_ID_MONSTER_TREE :
            (localState32 == S_COLUMN) ? DecorateArmageddon.ACTOR_ID_COLUMN :
            (localState32 == S_SULPHUR_GAS_1 || localState32 == S_SULPHUR_GAS_2 || localState32 == S_SULPHUR_GAS_3) ? DecorateArmageddon.ACTOR_ID_SULPHUR_GAS :
            (localState32 == S_FIRE_POT_1 || localState32 == S_FIRE_POT_2) ? DecorateArmageddon.ACTOR_ID_FIRE_POT :
            (localState32 == S_FOUNTAIN) ? DecorateArmageddon.ACTOR_ID_FOUNTAIN :
            0;
        return actorId;
    }

    private int getActorIdOfExplosion(long state32) {
        long localState32 = state32 - farPointerOffset;
        int actorId =
            (localState32 == S_PSHOT_EXP1 || localState32 == S_PSHOT_EXP2 || localState32 == S_PSHOT_EXP3) ? DecorateArmageddon.ACTOR_ID_PROJECTILE_PLAYER_SHOT :
            (localState32 == S_EXPLODE) ? DecorateArmageddon.ACTOR_ID_BONUS_EXPLOSION :
            0;
        return actorId;
    }

    private int getActorIdOfInert(long state32) {
        long localState32 = state32 - farPointerOffset;
        int actorId = 0;
        long localVal = localState32;
        if (localVal == S_PSHOT_EXP1 || localVal == S_PSHOT_EXP2 || localVal == S_PSHOT_EXP3) { actorId = DecorateArmageddon.ACTOR_ID_PROJECTILE_PLAYER_SHOT; }
        else if (localVal == S_BONUS_DIE) { actorId = DecorateArmageddon.ACTOR_ID_BONUS_BOLT; }
        else if (localVal == S_WALLDIE1 || localVal == S_WALLDIE2 || localVal == S_WALLDIE3 || localVal == S_WALLDIE4 || localVal == S_WALLDIE5 || localVal == S_WALLDIE6) { actorId = DecorateArmageddon.ACTOR_ID_EXPLODING_WALL; }
        else if (localVal == S_FATDEMON_BLOWUP1 || localVal == S_FATDEMON_BLOWUP2 || localVal == S_FATDEMON_BLOWUP3 || localVal == S_FATDEMON_BLOWUP4 || localVal == S_FATDEMON_BLOWUP5 || localVal == S_FATDEMON_BLOWUP6 || localVal == S_FATDEMON_BLOWUP7 || localVal == S_FATDEMON_EXPLODE || localVal == S_FATDEMON_FEET) { actorId = DecorateArmageddon.ACTOR_ID_MONSTER_WRETCHED_POX; }
        else if (localVal == S_WET_DIE1 || localVal == S_WET_DIE2 || localVal == S_WET_DIE3 || localVal == S_WET_DIE4 || localVal == S_WET_DIE5) { actorId = DecorateArmageddon.ACTOR_ID_MONSTER_DRAGON; }
        else if (localVal == S_SKEL_DIE1 || localVal == S_SKEL_DIE2 || localVal == S_SKEL_DIE3) { actorId = DecorateArmageddon.ACTOR_ID_MONSTER_SKELETON; }
        else if (localVal == S_EYE_DIE1 || localVal == S_EYE_DIE2 || localVal == S_EYE_DIE3) { actorId = DecorateArmageddon.ACTOR_ID_MONSTER_EYE; }
        else if (localVal == S_SUCCUBUS_DEATH1 || localVal == S_SUCCUBUS_DEATH2) { actorId = DecorateArmageddon.ACTOR_ID_MONSTER_SUCCUBUS; }
        else if (localVal == S_MAGEDIE1 || localVal == S_MAGEDIE2) { actorId = DecorateArmageddon.ACTOR_ID_MONSTER_MAGE; }
        else if (localVal == S_BUNNY_DEATH1 || localVal == S_BUNNY_DEATH2 || localVal == S_BUNNY_DEATH3) { actorId = DecorateArmageddon.ACTOR_ID_MONSTER_BUNNY; }
        else if (localVal == S_RED_DEMONDIE1 || localVal == S_RED_DEMONDIE2 || localVal == S_RED_DEMONDIE3 || localVal == S_RED_DEMONDIE4) { actorId = DecorateArmageddon.ACTOR_ID_MONSTER_RED_DEMON; }
        else if (localVal == S_GRELDIE1 || localVal == S_GRELDIE2 || localVal == S_GRELDIE3 || localVal == S_GRELDIE4 || localVal == S_GRELDIE5 || localVal == S_GRELDIE5A || localVal == S_GRELDIE6) { actorId = DecorateArmageddon.ACTOR_ID_MONSTER_NEMESIS; }
        else if (localVal == S_BATDIE1 || localVal == S_BATDIE2) { actorId = DecorateArmageddon.ACTOR_ID_MONSTER_BAT; }
        else if (localVal == S_GODESSDIE1 || localVal == S_GODESSDIE2) { actorId = DecorateArmageddon.ACTOR_ID_MONSTER_VIPER; }
        else if (localVal == S_ANT_DIE1 || localVal == S_ANT_DIE2 || localVal == S_ANT_DIE3) { actorId = DecorateArmageddon.ACTOR_ID_MONSTER_ANT; }
        else if (localVal == S_ZOMBIE_DEATH1 || localVal == S_ZOMBIE_DEATH2 || localVal == S_ZOMBIE_DEATH3) { actorId = DecorateArmageddon.ACTOR_ID_MONSTER_ZOMBIE; }
        else if (localVal == S_TREE_DEATH1 || localVal == S_TREE_DEATH2 || localVal == S_TREE_DEATH3 || localVal == S_TREE_DEATH4 || localVal == S_TREE_DEATH5) { actorId = DecorateArmageddon.ACTOR_ID_MONSTER_TREE; }
        return actorId;
    }

    @Override
    public Decorate.DecorateStateId getDecorateStateId(SavedGameInDosFormat.ObjectInDosFormat dosObject) {
        Decorate.DecorateStateId stateId = Decorate.DecorateStateId.STATE_ID_WALK;
        long localVal = dosObject.state32 - farPointerOffset;
        if (localVal == S_PLAYER || localVal == S_FATDEMON_WALK1 || localVal == S_FATDEMON_WALK2 || localVal == S_FATDEMON_WALK3 || localVal == S_FATDEMON_WALK4 || localVal == S_WET_WALK1 || localVal == S_WET_WALK2 || localVal == S_WET_WALK3 || localVal == S_WET_WALK4 || localVal == S_SKEL_1 || localVal == S_SKEL_2 || localVal == S_SKEL_3 || localVal == S_SKEL_4 || localVal == S_EYE_1 || localVal == S_EYE_2 || localVal == S_EYE_3 || localVal == S_EYE_4 || localVal == S_SUCCUBUS_WALK1 || localVal == S_SUCCUBUS_WALK2 || localVal == S_SUCCUBUS_WALK3 || localVal == S_SUCCUBUS_WALK4 || localVal == S_MAGE1 || localVal == S_MAGE2 || localVal == S_BUNNY_WALK1 || localVal == S_BUNNY_WALK2 || localVal == S_RED_DEMON1 || localVal == S_RED_DEMON2 || localVal == S_RED_DEMON3 || localVal == S_RED_DEMON4 || localVal == S_GREL1 || localVal == S_GREL2 || localVal == S_BAT1 || localVal == S_BAT2 || localVal == S_BAT3 || localVal == S_BAT4 || localVal == S_GODESS1 || localVal == S_GODESS2 || localVal == S_GODESS3 || localVal == S_ANT_WALK1 || localVal == S_ANT_WALK2 || localVal == S_ANT_WALK3 || localVal == S_ZOMBIE_ALIVE1 || localVal == S_ZOMBIE_ALIVE2 || localVal == S_ZOMBIE_ALIVE3 || localVal == S_TREE_WALK1 || localVal == S_TREE_WALK2) { stateId = Decorate.DecorateStateId.STATE_ID_WALK; }
        else if (localVal == S_FATDEMON_PAUSE || localVal == S_FATDEMON_ATTACK1 || localVal == S_FATDEMON_ATTACK2 || localVal == S_WET_ATTACK1 || localVal == S_WET_ATTACK2 || localVal == S_WET_ATTACK3 || localVal == S_WET_ATTACK4 || localVal == S_SKEL_PAUSE || localVal == S_SKEL_ATTACK1 || localVal == S_SKEL_ATTACK2 || localVal == S_SKEL_ATTACK3 || localVal == S_EYE_PAUSE || localVal == S_EYE_SHOOTPLAYER_1 || localVal == S_EYE_SHOOTPLAYER_2 || localVal == S_SUCCUBUS_PAUSE || localVal == S_SUCCUBUS_ATTACK1 || localVal == S_SUCCUBUS_ATTACK2 || localVal == S_SUCCUBUS_ATTACK3 || localVal == S_MAGEPAUSE || localVal == S_MAGEATTACK3 || localVal == S_BUNNY_ATTACK1 || localVal == S_BUNNY_ATTACK2 || localVal == S_BUNNY_PAUSE || localVal == S_RED_DEMONPAUSE || localVal == S_RED_DEMONATTACK1 || localVal == S_RED_DEMONATTACK2 || localVal == S_RED_DEMONATTACK3 || localVal == S_GRELPAUSE || localVal == S_GRELATTACK3 || localVal == S_BATPAST || localVal == S_GODESSPAUSE || localVal == S_GODESSATTACK1 || localVal == S_GODESSATTACK2 || localVal == S_GODESSATTACK3 || localVal == S_ANT_ATTACK1 || localVal == S_ANT_PAUSE || localVal == S_ZOMBIE_PAUSE || localVal == S_ZOMBIE_ATTACK || localVal == S_TREE_PAUSE || localVal == S_TREE_ATTACK1 || localVal == S_TREE_ATTACK2 || localVal == S_TREE_ATTACK3) { stateId = Decorate.DecorateStateId.STATE_ID_ATTACK; }
        else if (localVal == S_FATDEMON_OUCH || localVal == S_WET_OUCH || localVal == S_SKEL_OUCH || localVal == S_EYE_OUCH || localVal == S_EYE_OUCH2 || localVal == S_SUCCUBUS_OUCH || localVal == S_MAGEOUCH || localVal == S_BUNNY_OUCH || localVal == S_RED_DEMONOUCH || localVal == S_GRELOUCH || localVal == S_GODESSOUCH || localVal == S_ANT_OUCH || localVal == S_ZOMBIE_OUCH || localVal == S_TREE_OUCH) { stateId = Decorate.DecorateStateId.STATE_ID_PAIN; }
        else if (localVal == S_EXPLODE || localVal == S_BONUS_DIE || localVal == S_PSHOT_EXP1 || localVal == S_PSHOT_EXP2 || localVal == S_PSHOT_EXP3 || localVal == S_FATDEMON_BLOWUP1 || localVal == S_FATDEMON_BLOWUP2 || localVal == S_FATDEMON_BLOWUP3 || localVal == S_FATDEMON_BLOWUP4 || localVal == S_FATDEMON_BLOWUP5 || localVal == S_FATDEMON_BLOWUP6 || localVal == S_FATDEMON_BLOWUP7 || localVal == S_FATDEMON_EXPLODE || localVal == S_WET_DIE1 || localVal == S_WET_DIE2 || localVal == S_WET_DIE3 || localVal == S_WET_DIE4 || localVal == S_WET_DIE5 || localVal == S_SKEL_DIE1 || localVal == S_SKEL_DIE2 || localVal == S_EYE_DIE1 || localVal == S_EYE_DIE2 || localVal == S_EYE_DIE3 || localVal == S_SUCCUBUS_DEATH1 || localVal == S_MAGEDIE1 || localVal == S_BUNNY_DEATH1 || localVal == S_BUNNY_DEATH2 || localVal == S_RED_DEMONDIE1 || localVal == S_RED_DEMONDIE2 || localVal == S_RED_DEMONDIE3 || localVal == S_GRELDIE1 || localVal == S_GRELDIE2 || localVal == S_GRELDIE3 || localVal == S_GRELDIE4 || localVal == S_GRELDIE5 || localVal == S_GRELDIE5A || localVal == S_BATDIE1 || localVal == S_BATDIE2 || localVal == S_GODESSDIE1 || localVal == S_ANT_DIE1 || localVal == S_ZOMBIE_DEATH1 || localVal == S_ZOMBIE_DEATH2 || localVal == S_TREE_DEATH1 || localVal == S_TREE_DEATH2 || localVal == S_FORCE_FIELD_DIE || localVal == S_FORCE_FIELD_DIE1) { stateId = Decorate.DecorateStateId.STATE_ID_DYING; }
        else if (localVal == S_WALLDIE1 || localVal == S_WALLDIE2 || localVal == S_WALLDIE3 || localVal == S_WALLDIE4 || localVal == S_WALLDIE5 || localVal == S_WALLDIE6 || localVal == S_FATDEMON_FEET || localVal == S_SKEL_DIE3 || localVal == S_SUCCUBUS_DEATH2 || localVal == S_MAGEDIE2 || localVal == S_BUNNY_DEATH3 || localVal == S_RED_DEMONDIE4 || localVal == S_GRELDIE6 || localVal == S_GODESSDIE2 || localVal == S_ANT_DIE2 || localVal == S_ANT_DIE3 || localVal == S_ZOMBIE_DEATH3 || localVal == S_TREE_DEATH3 || localVal == S_TREE_DEATH4 || localVal == S_TREE_DEATH5) { stateId = Decorate.DecorateStateId.STATE_ID_DEAD; }
        else if (localVal == S_WET_BUBBLES1 || localVal == S_WET_BUBBLES2 || localVal == S_WET_BUBBLES3 || localVal == S_WALLSKEL || localVal == S_GODESS_STATUE1 || localVal == S_ANT_WAIT || localVal == S_ZOMBIE_INGROUND || localVal == S_TREE_IDLE || localVal == S_SKELETON_HANGING || localVal == S_SULPHUR_GAS_1 || localVal == S_SULPHUR_GAS_2 || localVal == S_SULPHUR_GAS_3) { stateId = Decorate.DecorateStateId.STATE_ID_HIDDEN; }
        else if (localVal == S_WET_RISE1 || localVal == S_WET_RISE3 || localVal == S_WET_RISE4 || localVal == S_WET_RISE5 || localVal == S_WALLSKEL2 || localVal == S_BUNNY_META1 || localVal == S_BUNNY_META2 || localVal == S_GODESS_STATUE2 || localVal == S_ANT_EGG || localVal == S_ZOMBIE_RISEN || localVal == S_ZOMBIE_RISE1 || localVal == S_ZOMBIE_RISE2 || localVal == S_ZOMBIE_RISE3 || localVal == S_ZOMBIE_RISE4 || localVal == S_TREE_AWAKENING1 || localVal == S_TREE_AWAKENING2) { stateId = Decorate.DecorateStateId.STATE_ID_RISE; }
        else if (localVal == S_WET_SINK1 || localVal == S_WET_SINK2 || localVal == S_WET_SINK3) { stateId = Decorate.DecorateStateId.STATE_ID_SINK; }
        else if (localVal == S_WET_PEEK || localVal == S_BUNNY_RIGHT1 || localVal == S_BUNNY_RIGHT2 || localVal == S_BUNNY_RIGHT3) { stateId = Decorate.DecorateStateId.STATE_ID_PEEK; }
        else if (localVal == S_PSHOT1 || localVal == S_PSHOT2 || localVal == S_DRAGON_SHOT1 || localVal == S_DRAGON_SHOT2 || localVal == S_ESHOT1 || localVal == S_ESHOT2 || localVal == S_SUCCUBUS_SHOT1 || localVal == S_MSHOT1 || localVal == S_MSHOT2 || localVal == S_GSHOT1) { stateId = Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY; }
        else if (localVal == S_OBJ_GATE1 || localVal == S_OBJ_GATE2 || localVal == S_OBJ_GATE3 || localVal == S_OBJ_GATE4 || localVal == S_ANTHILL || localVal == S_BOLTBONUS || localVal == S_BOLTBONUS2 || localVal == S_BOLTBONUS3 || localVal == S_NUKEBONUS || localVal == S_NUKEBONUS2 || localVal == S_NUKEBONUS3 || localVal == S_POTIONBONUS || localVal == S_RKEYBONUS || localVal == S_YKEYBONUS || localVal == S_GKEYBONUS || localVal == S_BKEYBONUS || localVal == S_CHESTBONUS || localVal == S_WATERCHESTBONUS1 || localVal == S_WATERCHESTBONUS2 || localVal == S_RGEM1BONUS || localVal == S_YGEM1BONUS || localVal == S_GGEM1BONUS || localVal == S_BGEM1BONUS || localVal == S_PGEM1BONUS || localVal == S_RGEM2BONUS || localVal == S_YGEM2BONUS || localVal == S_GGEM2BONUS || localVal == S_BGEM2BONUS || localVal == S_PGEM2BONUS || localVal == S_FTIMEBONUS || localVal == S_FTIMEBONUS2) { stateId = Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP; }
        else if (localVal == S_TOMBS0 || localVal == S_TOMBS1 || localVal == S_TOMBS2 || localVal == S_COLUMN || localVal == S_FIRE_POT_1 || localVal == S_FIRE_POT_2 || localVal == S_FOUNTAIN) { stateId = Decorate.DecorateStateId.STATE_ID_DECORATION; }
        else if (localVal == S_ARCH_1 || localVal == S_ARCH_2 || localVal == S_ARCH_3 || localVal == S_ARCH_4 || localVal == S_ARCH_5 || localVal == S_ARCH_6 || localVal == S_ARCH_7 || localVal == S_ARCH_8 || localVal == S_ARCH_9 || localVal == S_ARCH_10 || localVal == S_ARCH_11 || localVal == S_ARCH_12 || localVal == S_ARCH_13 || localVal == S_FORCE_FIELD_1 || localVal == S_FORCE_FIELD_2 || localVal == S_FORCE_FIELD_3 || localVal == S_FORCE_FIELD_4) { stateId = Decorate.DecorateStateId.STATE_ID_ARCH; }
        else if (localVal == S_BUNNY_LEFT1 || localVal == S_BUNNY_LEFT2 || localVal == S_BUNNY_LEFT3) { stateId = Decorate.DecorateStateId.STATE_ID_PEEK_ALTERNATIVE; }
        return stateId;
    }

    @Override
    public int getAnimationFrame(SavedGameInDosFormat.ObjectInDosFormat dosObject) {
        int animationFrame = 0;
        long localVal = dosObject.state32 - farPointerOffset;
        if (localVal == S_PSHOT1 || localVal == S_PSHOT_EXP1 || localVal == S_PLAYER || localVal == S_EXPLODE || localVal == S_BOLTBONUS || localVal == S_NUKEBONUS || localVal == S_POTIONBONUS || localVal == S_RKEYBONUS || localVal == S_YKEYBONUS || localVal == S_GKEYBONUS || localVal == S_BKEYBONUS || localVal == S_CHESTBONUS || localVal == S_WATERCHESTBONUS1 || localVal == S_RGEM1BONUS || localVal == S_YGEM1BONUS || localVal == S_GGEM1BONUS || localVal == S_BGEM1BONUS || localVal == S_PGEM1BONUS || localVal == S_BONUS_DIE || localVal == S_TOMBS0 || localVal == S_TOMBS1 || localVal == S_TOMBS2 || localVal == S_FTIMEBONUS || localVal == S_WALLDIE1 || localVal == S_WALLDIE2 || localVal == S_OBJ_GATE1 || localVal == S_ANTHILL || localVal == S_FATDEMON_WALK1 || localVal == S_FATDEMON_ATTACK1 || localVal == S_FATDEMON_OUCH || localVal == S_FATDEMON_BLOWUP1 || localVal == S_FATDEMON_FEET || localVal == S_WET_BUBBLES1 || localVal == S_WET_PEEK || localVal == S_WET_RISE1 || localVal == S_WET_SINK1 || localVal == S_WET_WALK1 || localVal == S_WET_ATTACK1 || localVal == S_WET_OUCH || localVal == S_WET_DIE1 || localVal == S_DRAGON_SHOT1 || localVal == S_WALLSKEL || localVal == S_WALLSKEL2 || localVal == S_SKEL_1 || localVal == S_SKEL_ATTACK1 || localVal == S_SKEL_OUCH || localVal == S_SKEL_DIE1 || localVal == S_SKEL_DIE3 || localVal == S_EYE_1 || localVal == S_EYE_SHOOTPLAYER_1 || localVal == S_EYE_SHOOTPLAYER_2 || localVal == S_EYE_OUCH || localVal == S_EYE_PAUSE || localVal == S_EYE_DIE1 || localVal == S_ESHOT1 || localVal == S_SUCCUBUS_WALK1 || localVal == S_SUCCUBUS_ATTACK1 || localVal == S_SUCCUBUS_OUCH || localVal == S_SUCCUBUS_DEATH1 || localVal == S_SUCCUBUS_DEATH2 || localVal == S_SUCCUBUS_SHOT1 || localVal == S_MAGE1 || localVal == S_MAGEATTACK3 || localVal == S_MAGEOUCH || localVal == S_MAGEDIE1 || localVal == S_MAGEDIE2 || localVal == S_MSHOT1 || localVal == S_BUNNY_LEFT1 || localVal == S_BUNNY_RIGHT1 || localVal == S_BUNNY_META1 || localVal == S_BUNNY_WALK1 || localVal == S_BUNNY_ATTACK1 || localVal == S_BUNNY_OUCH || localVal == S_BUNNY_DEATH1 || localVal == S_BUNNY_DEATH3 || localVal == S_RED_DEMON1 || localVal == S_RED_DEMONATTACK1 || localVal == S_RED_DEMONOUCH || localVal == S_RED_DEMONDIE1 || localVal == S_RED_DEMONDIE4 || localVal == S_GREL1 || localVal == S_GRELATTACK3 || localVal == S_GRELOUCH || localVal == S_GRELDIE1 || localVal == S_GRELDIE6 || localVal == S_GSHOT1 || localVal == S_BAT1 || localVal == S_BATPAST || localVal == S_BATDIE1 || localVal == S_GODESS_STATUE1 || localVal == S_GODESS_STATUE2 || localVal == S_GODESS1 || localVal == S_GODESSATTACK1 || localVal == S_GODESSOUCH || localVal == S_GODESSDIE1 || localVal == S_GODESSDIE2 || localVal == S_ANT_WAIT || localVal == S_ANT_EGG || localVal == S_ANT_WALK1 || localVal == S_ANT_ATTACK1 || localVal == S_ANT_OUCH || localVal == S_ANT_DIE1 || localVal == S_ANT_DIE2 || localVal == S_ZOMBIE_RISEN || localVal == S_ZOMBIE_INGROUND || localVal == S_ZOMBIE_RISE1 || localVal == S_ZOMBIE_ALIVE1 || localVal == S_ZOMBIE_DEATH1 || localVal == S_ZOMBIE_DEATH3 || localVal == S_ZOMBIE_ATTACK || localVal == S_ZOMBIE_OUCH || localVal == S_TREE_IDLE || localVal == S_TREE_AWAKENING1 || localVal == S_TREE_AWAKENING2 || localVal == S_TREE_WALK1 || localVal == S_TREE_DEATH1 || localVal == S_TREE_ATTACK1 || localVal == S_TREE_OUCH || localVal == S_ARCH_1 || localVal == S_ARCH_2 || localVal == S_ARCH_3 || localVal == S_ARCH_4 || localVal == S_ARCH_5 || localVal == S_ARCH_6 || localVal == S_ARCH_7 || localVal == S_ARCH_8 || localVal == S_ARCH_9 || localVal == S_ARCH_10 || localVal == S_ARCH_11 || localVal == S_ARCH_12 || localVal == S_ARCH_13 || localVal == S_COLUMN || localVal == S_SULPHUR_GAS_1 || localVal == S_FIRE_POT_1 || localVal == S_FOUNTAIN || localVal == S_FORCE_FIELD_1 || localVal == S_FORCE_FIELD_DIE || localVal == S_FORCE_FIELD_DIE1 || localVal == S_SKELETON_HANGING) { animationFrame = 0; }
        else if (localVal == S_PSHOT2 || localVal == S_PSHOT_EXP2 || localVal == S_BOLTBONUS2 || localVal == S_NUKEBONUS2 || localVal == S_WATERCHESTBONUS2 || localVal == S_RGEM2BONUS || localVal == S_YGEM2BONUS || localVal == S_GGEM2BONUS || localVal == S_BGEM2BONUS || localVal == S_PGEM2BONUS || localVal == S_FTIMEBONUS2 || localVal == S_WALLDIE3 || localVal == S_WALLDIE4 || localVal == S_OBJ_GATE2 || localVal == S_FATDEMON_WALK2 || localVal == S_FATDEMON_ATTACK2 || localVal == S_FATDEMON_BLOWUP2 || localVal == S_WET_BUBBLES2 || localVal == S_WET_RISE3 || localVal == S_WET_SINK2 || localVal == S_WET_WALK2 || localVal == S_WET_ATTACK2 || localVal == S_WET_DIE2 || localVal == S_DRAGON_SHOT2 || localVal == S_SKEL_2 || localVal == S_SKEL_ATTACK2 || localVal == S_SKEL_DIE2 || localVal == S_EYE_2 || localVal == S_EYE_OUCH2 || localVal == S_EYE_DIE2 || localVal == S_ESHOT2 || localVal == S_SUCCUBUS_PAUSE || localVal == S_SUCCUBUS_WALK2 || localVal == S_SUCCUBUS_ATTACK2 || localVal == S_MAGEPAUSE || localVal == S_MAGE2 || localVal == S_MSHOT2 || localVal == S_BUNNY_LEFT2 || localVal == S_BUNNY_RIGHT2 || localVal == S_BUNNY_META2 || localVal == S_BUNNY_WALK2 || localVal == S_BUNNY_ATTACK2 || localVal == S_BUNNY_PAUSE || localVal == S_BUNNY_DEATH2 || localVal == S_RED_DEMON2 || localVal == S_RED_DEMONATTACK2 || localVal == S_RED_DEMONDIE2 || localVal == S_GRELPAUSE || localVal == S_GREL2 || localVal == S_GRELDIE2 || localVal == S_BAT2 || localVal == S_BATDIE2 || localVal == S_GODESS2 || localVal == S_GODESSATTACK2 || localVal == S_ANT_WALK2 || localVal == S_ANT_PAUSE || localVal == S_ANT_DIE3 || localVal == S_ZOMBIE_PAUSE || localVal == S_ZOMBIE_RISE2 || localVal == S_ZOMBIE_ALIVE2 || localVal == S_ZOMBIE_DEATH2 || localVal == S_TREE_WALK2 || localVal == S_TREE_DEATH2 || localVal == S_TREE_DEATH4 || localVal == S_TREE_ATTACK2 || localVal == S_SULPHUR_GAS_2 || localVal == S_FIRE_POT_2 || localVal == S_FORCE_FIELD_2) { animationFrame = 1; }
        else if (localVal == S_PSHOT_EXP3 || localVal == S_BOLTBONUS3 || localVal == S_NUKEBONUS3 || localVal == S_WALLDIE5 || localVal == S_WALLDIE6 || localVal == S_OBJ_GATE3 || localVal == S_FATDEMON_PAUSE || localVal == S_FATDEMON_WALK3 || localVal == S_FATDEMON_BLOWUP3 || localVal == S_WET_BUBBLES3 || localVal == S_WET_RISE4 || localVal == S_WET_SINK3 || localVal == S_WET_WALK3 || localVal == S_WET_ATTACK3 || localVal == S_WET_ATTACK4 || localVal == S_WET_DIE3 || localVal == S_SKEL_3 || localVal == S_SKEL_ATTACK3 || localVal == S_EYE_3 || localVal == S_EYE_DIE3 || localVal == S_SUCCUBUS_WALK3 || localVal == S_SUCCUBUS_ATTACK3 || localVal == S_BUNNY_LEFT3 || localVal == S_BUNNY_RIGHT3 || localVal == S_RED_DEMON3 || localVal == S_RED_DEMONATTACK3 || localVal == S_RED_DEMONPAUSE || localVal == S_RED_DEMONDIE3 || localVal == S_GRELDIE3 || localVal == S_BAT3 || localVal == S_GODESS3 || localVal == S_GODESSATTACK3 || localVal == S_ANT_WALK3 || localVal == S_ZOMBIE_RISE3 || localVal == S_ZOMBIE_ALIVE3 || localVal == S_TREE_DEATH3 || localVal == S_TREE_DEATH5 || localVal == S_TREE_ATTACK3 || localVal == S_TREE_PAUSE || localVal == S_SULPHUR_GAS_3 || localVal == S_FORCE_FIELD_3) { animationFrame = 2; }
        else if (localVal == S_OBJ_GATE4 || localVal == S_FATDEMON_WALK4 || localVal == S_FATDEMON_BLOWUP4 || localVal == S_WET_RISE5 || localVal == S_WET_WALK4 || localVal == S_WET_DIE4 || localVal == S_SKEL_PAUSE || localVal == S_SKEL_4 || localVal == S_EYE_4 || localVal == S_SUCCUBUS_WALK4 || localVal == S_RED_DEMON4 || localVal == S_GRELDIE4 || localVal == S_BAT4 || localVal == S_GODESSPAUSE || localVal == S_ZOMBIE_RISE4 || localVal == S_FORCE_FIELD_4) { animationFrame = 3; }
        else if (localVal == S_FATDEMON_BLOWUP5 || localVal == S_WET_DIE5 || localVal == S_GRELDIE5) { animationFrame = 4; }
        else if (localVal == S_FATDEMON_BLOWUP6 || localVal == S_GRELDIE5A) { animationFrame = 5; }
        else if (localVal == S_FATDEMON_BLOWUP7) { animationFrame = 6; }
        else if (localVal == S_FATDEMON_EXPLODE) { animationFrame = 7; }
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
