package org.catajomb.abyss;

import org.catajomb.engine.Decorate;
import org.catajomb.engine.GameId;
import org.catajomb.engine.ISavedGameConverter;
import org.catajomb.engine.SavedGameInDosFormat;

/**
 * Converts DOS-format Catacomb Abyss saved game objects into CatacombGL actors and animation frames.
 */
public final class SavedGameConverterAbyss implements ISavedGameConverter {
    private static final int OBCLASS_NOTHING = 0;
    private static final int OBCLASS_PLAYER = 1;
    private static final int OBCLASS_BONUS = 2;
    private static final int OBCLASS_ORC = 3;
    private static final int OBCLASS_BAT = 4;
    private static final int OBCLASS_SKELETON = 5;
    private static final int OBCLASS_TROLL = 6;
    private static final int OBCLASS_DEMON = 7;
    private static final int OBCLASS_MAGE = 8;
    private static final int OBCLASS_PLAYER_SHOT = 9;
    private static final int OBCLASS_BIG_PLAYER_SHOT = 10;
    private static final int OBCLASS_MAGE_SHOT = 11;
    private static final int OBCLASS_INERT = 12;
    private static final int OBCLASS_BOUNCE = 13;
    private static final int OBCLASS_GRELMINAR = 14;
    private static final int OBCLASS_GATE = 15;
    private static final int OBCLASS_ZOMBIE = 16;
    private static final int OBCLASS_SPOOK = 17;
    private static final int OBCLASS_WET = 18;
    private static final int OBCLASS_EXP = 19;
    private static final int OBCLASS_EYE = 20;
    private static final int OBCLASS_WALL_SKELETON = 21;
    private static final int OBCLASS_EYE_SHOT = 22;
    private static final int OBCLASS_GRELMINAR_SHOT = 23;
    private static final int OBCLASS_RED_DEMON = 24;
    private static final int OBCLASS_FREEZE = 25;
    private static final int OBCLASS_SOLID = 26;

    private static final int[] S_PSHOT1 = { 0x2032, 0x1F0A, 0x1EC4 };
    private static final int[] S_PSHOT2 = { 0x2040, 0x1F14, 0x1ECE };
    private static final int[] S_PSHOT_EXP1 = { 0x204A, 0x1F1E, 0x1ED8 };
    private static final int[] S_PSHOT_EXP2 = { 0x2054, 0x1F28, 0x1EE2 };
    private static final int[] S_PSHOT_EXP3 = { 0x205E, 0x1F32, 0x1EEC };
    private static final int[] S_PLAYER = { 0x2074, 0x1F48, 0x1EEC };
    private static final int[] S_EXPLODE = { 0x207E, 0x1F52, 0x1F0C };
    private static final int[] S_BOLTBONUS = { 0x218C, 0x2060, 0x201A };
    private static final int[] S_BOLTBONUS2 = { 0x2196, 0x206A, 0x2024 };
    private static final int[] S_BOLTBONUS3 = { 0x21A0, 0x2074, 0x202E };
    private static final int[] S_NUKEBONUS = { 0x21AA, 0x207E, 0x2038 };
    private static final int[] S_NUKEBONUS2 = { 0x21B4, 0x2088, 0x2042 };
    private static final int[] S_NUKEBONUS3 = { 0x21BE, 0x2092, 0x204C };
    private static final int[] S_POTIONBONUS = { 0x21C8, 0x209C, 0x2056 };
    private static final int[] S_RKEY2BONUS = { 0x21D2, 0x20A6, 0x2060 };
    private static final int[] S_RKEYBONUS = { 0x21DC, 0x20B0, 0x206A };
    private static final int[] S_YKEYBONUS = { 0x21E6, 0x20BA, 0x2074 };
    private static final int[] S_GKEYBONUS = { 0x21F0, 0x20C4, 0x207E };
    private static final int[] S_BKEYBONUS = { 0x21FA, 0x20CE, 0x2088 };
    private static final int[] S_SCROLLBONUS = { 0x2204, 0x20D8, 0x2092 };
    private static final int[] S_CHESTBONUS = { 0x220E, 0x20E2, 0x209C };
    private static final int[] S_WATERCHESTBONUS1 = { 0x2218, 0x20EC, 0x20A6 };
    private static final int[] S_WATERCHESTBONUS2 = { 0x2222, 0x20F6, 0x20B0 };
    private static final int[] S_RGEM1BONUS = { 0x222C, 0x2100, 0x20BA };
    private static final int[] S_YGEM1BONUS = { 0x2236, 0x210A, 0x20C4 };
    private static final int[] S_GGEM1BONUS = { 0x2240, 0x2114, 0x20CE };
    private static final int[] S_BGEM1BONUS = { 0x224A, 0x211E, 0x20D8 };
    private static final int[] S_PGEM1BONUS = { 0x2254, 0x2128, 0x20E2 };
    private static final int[] S_RGEM2BONUS = { 0x225E, 0x2132, 0x20EC };
    private static final int[] S_YGEM2BONUS = { 0x2268, 0x213C, 0x20F6 };
    private static final int[] S_GGEM2BONUS = { 0x2272, 0x2146, 0x2100 };
    private static final int[] S_BGEM2BONUS = { 0x227C, 0x2150, 0x210A };
    private static final int[] S_PGEM2BONUS = { 0x2286, 0x215A, 0x2114 };
    private static final int[] S_BONUS_DIE = { 0x2290, 0x2164, 0x211E };
    private static final int[] S_TOMBS0 = { 0x229A, 0x216E, 0x2128 };
    private static final int[] S_TOMBS1 = { 0x22A4, 0x2178, 0x2132 };
    private static final int[] S_TOMBS2 = { 0x22AE, 0x2182, 0x213C };
    private static final int[] S_FTIMEBONUS = { 0x22B8, 0x218C, 0x2146 };
    private static final int[] S_FTIMEBONUS2 = { 0x22C2, 0x2196, 0x2150 };
    private static final int[] S_WALLDIE1 = { 0x22CC, 0x21A0, 0x215A };
    private static final int[] S_WALLDIE2 = { 0x22D6, 0x21AA, 0x2164 };
    private static final int[] S_WALLDIE3 = { 0x22E0, 0x21B4, 0x216E };
    private static final int[] S_WALLDIE4 = { 0x22EA, 0x21BE, 0x2178 };
    private static final int[] S_WALLDIE5 = { 0x22F4, 0x21C8, 0x2182 };
    private static final int[] S_WALLDIE6 = { 0x22FE, 0x21D2, 0x218C };
    private static final int[] S_OBJ_GATE1 = { 0x2308, 0x21DC, 0x2196 };
    private static final int[] S_OBJ_GATE2 = { 0x2312, 0x21E6, 0x21A0 };
    private static final int[] S_OBJ_GATE3 = { 0x231C, 0x21F0, 0x21AA };
    private static final int[] S_OBJ_GATE4 = { 0x2326, 0x21FA, 0x21B4 };
    private static final int[] S_PIT = { 0x2330, 0x2204, 0x21BE };
    private static final int[] S_TROLLPAUSE = { 0x233A, 0x220E, 0x21C8 };
    private static final int[] S_TROLL1 = { 0x2344, 0x2218, 0x21D2 };
    private static final int[] S_TROLL2 = { 0x234E, 0x2222, 0x21DC };
    private static final int[] S_TROLL3 = { 0x2358, 0x222C, 0x21E6 };
    private static final int[] S_TROLL4 = { 0x2362, 0x2236, 0x21F0 };
    private static final int[] S_TROLLATTACK1 = { 0x236C, 0x2240, 0x21FA };
    private static final int[] S_TROLLATTACK2 = { 0x2376, 0x224A, 0x2204 };
    private static final int[] S_TROLLATTACK3 = { 0x2380, 0x2254, 0x220E };
    private static final int[] S_TROLLOUCH = { 0x238A, 0x225E, 0x2218 };
    private static final int[] S_TROLLDIE1 = { 0x2394, 0x2268, 0x2222 };
    private static final int[] S_TROLLDIE2 = { 0x239E, 0x2272, 0x222C };
    private static final int[] S_TROLLDIE3 = { 0x23A8, 0x227C, 0x2236 };
    private static final int[] S_WET_BUBBLES1 = { 0x23B2, 0x2286, 0x2240 };
    private static final int[] S_WET_BUBBLES2 = { 0x23BC, 0x2290, 0x224A };
    private static final int[] S_WET_BUBBLES3 = { 0x23C6, 0x229A, 0x2254 };
    private static final int[] S_WET_PEEK = { 0x23D0, 0x22A4, 0x225E };
    private static final int[] S_WET_RISE1 = { 0x23DA, 0x22AE, 0x2268 };
    private static final int[] S_WET_RISE3 = { 0x23E4, 0x22B8, 0x2272 };
    private static final int[] S_WET_RISE4 = { 0x23EE, 0x22C2, 0x227C };
    private static final int[] S_WET_RISE5 = { 0x23F8, 0x22CC, 0x2286 };
    private static final int[] S_WET_SINK1 = { 0x2402, 0x22D6, 0x2290 };
    private static final int[] S_WET_SINK2 = { 0x240C, 0x22E0, 0x229A };
    private static final int[] S_WET_SINK3 = { 0x2416, 0x22EA, 0x22A4 };
    private static final int[] S_WET_WALK1 = { 0x2420, 0x22F4, 0x22AE };
    private static final int[] S_WET_WALK2 = { 0x242A, 0x22FE, 0x22B8 };
    private static final int[] S_WET_WALK3 = { 0x2434, 0x2308, 0x22C2 };
    private static final int[] S_WET_WALK4 = { 0x243E, 0x2312, 0x22CC };
    private static final int[] S_WET_ATTACK1 = { 0x2448, 0x231C, 0x22D6 };
    private static final int[] S_WET_ATTACK2 = { 0x2452, 0x2326, 0x22E0 };
    private static final int[] S_WET_ATTACK3 = { 0x245C, 0x2330, 0x22EA };
    private static final int[] S_WET_ATTACK4 = { 0x2466, 0x233A, 0x22F4 };
    private static final int[] S_WET_OUCH = { 0x2470, 0x2344, 0x22FE };
    private static final int[] S_WET_DIE1 = { 0x247A, 0x234E, 0x2308 };
    private static final int[] S_WET_DIE2 = { 0x2484, 0x2358, 0x2312 };
    private static final int[] S_WET_DIE3 = { 0x248E, 0x2362, 0x231C };
    private static final int[] S_WET_DIE4 = { 0x2498, 0x236C, 0x2326 };
    private static final int[] S_WET_DIE5 = { 0x24A2, 0x2376, 0x2330 };
    private static final int[] S_ZOMBIE_RISEN = { 0x24AC, 0x2380, 0x233A };
    private static final int[] S_ZOMBIE_PAUSE = { 0x24B6, 0x238A, 0x2344 };
    private static final int[] S_ZOMBIE_INGROUND = { 0x24C0, 0x2394, 0x234E };
    private static final int[] S_ZOMBIE_RISE1 = { 0x24CA, 0x239E, 0x2358 };
    private static final int[] S_ZOMBIE_RISE2 = { 0x24D4, 0x23A8, 0x2362 };
    private static final int[] S_ZOMBIE_RISE3 = { 0x24DE, 0x23B2, 0x236C };
    private static final int[] S_ZOMBIE_RISE4 = { 0x24E8, 0x23BC, 0x2376 };
    private static final int[] S_ZOMBIE_ALIVE1 = { 0x24F2, 0x23C6, 0x2380 };
    private static final int[] S_ZOMBIE_ALIVE2 = { 0x24FC, 0x23D0, 0x238A };
    private static final int[] S_ZOMBIE_ALIVE3 = { 0x2506, 0x23DA, 0x2394 };
    private static final int[] S_ZOMBIE_DEATH1 = { 0x2510, 0x23E4, 0x239E };
    private static final int[] S_ZOMBIE_DEATH2 = { 0x251A, 0x23EE, 0x23A8 };
    private static final int[] S_ZOMBIE_DEATH3 = { 0x2524, 0x23F8, 0x23B2 };
    private static final int[] S_ZOMBIE_ATTACK = { 0x242E, 0x2402, 0x23BC };
    private static final int[] S_ZOMBIE_OUCH = { 0x2438, 0x240C, 0x23C6 };
    private static final int[] S_SPOOK_WAIT = { 0x2442, 0x2416, 0x23D0 };
    private static final int[] S_SPOOK0 = { 0x244C, 0x2420, 0x23DA };
    private static final int[] S_SPOOK0_1 = { 0x2456, 0x242A, 0x23E4 };
    private static final int[] S_SPOOK0_2 = { 0x2460, 0x2434, 0x23EE };
    private static final int[] S_SPOOK1 = { 0x246A, 0x243E, 0x23F8 };
    private static final int[] S_SPOOK2 = { 0x2474, 0x2448, 0x2402 };
    private static final int[] S_SPOOK3 = { 0x247E, 0x2452, 0x240C };
    private static final int[] S_SPOOK4 = { 0x2488, 0x245C, 0x2416 };
    private static final int[] S_SPOOK5 = { 0x2492, 0x2466, 0x2420 };
    private static final int[] S_SPOOK6 = { 0x249C, 0x2470, 0x242A };
    private static final int[] S_SPOOK_ATTACK1 = { 0x24A6, 0x247A, 0x2434 };
    private static final int[] S_SPOOK_ATTACK3 = { 0x24B0, 0x2484, 0x243E };
    private static final int[] S_SPOOK_PAUSE = { 0x24BA, 0x248E, 0x2448 };
    private static final int[] S_SPOOKOUCH = { 0x24C4, 0x2498, 0x2452 };
    private static final int[] S_SPOOKDIE = { 0x24CE, 0x24A2, 0x245C };
    private static final int[] S_SPOOKDIE1 = { 0x24D8, 0x24AC, 0x2466 };
    private static final int[] S_SPOOKDIE2 = { 0x24E2, 0x24B6, 0x2470 };
    private static final int[] S_SPOOKDIE3 = { 0x24EC, 0x24C0, 0x247A };
    private static final int[] S_SPOOKDIE4 = { 0x24F6, 0x24CA, 0x2484 };
    private static final int[] S_SPOOKDIE5 = { 0x2500, 0x24D4, 0x248E };
    private static final int[] S_WALLSKEL = { 0x250A, 0x24DE, 0x2498 };
    private static final int[] S_WALLSKEL2 = { 0x2514, 0x24E8, 0x24A2 };
    private static final int[] S_SKEL_PAUSE = { 0x2626, 0x24FA, 0x24B4 };
    private static final int[] S_SKEL_1 = { 0x2630, 0x2504, 0x24BE };
    private static final int[] S_SKEL_2 = { 0x263A, 0x250E, 0x24C8 };
    private static final int[] S_SKEL_3 = { 0x2644, 0x2518, 0x24D2 };
    private static final int[] S_SKEL_4 = { 0x264E, 0x2522, 0x24DC };
    private static final int[] S_SKEL_ATTACK1 = { 0x2658, 0x252C, 0x24E6 };
    private static final int[] S_SKEL_ATTACK2 = { 0x2662, 0x2536, 0x24F0 };
    private static final int[] S_SKEL_ATTACK3 = { 0x266C, 0x2540, 0x24FA };
    private static final int[] S_SKEL_OUCH = { 0x2676, 0x254A, 0x2504 };
    private static final int[] S_SKEL_DIE1 = { 0x2680, 0x2554, 0x250E };
    private static final int[] S_SKEL_DIE2 = { 0x268A, 0x255E, 0x2518 };
    private static final int[] S_SKEL_DIE3 = { 0x2694, 0x2568, 0x2522 };
    private static final int[] S_EYE_PAUSE = { 0x269E, 0x2572, 0x252C };
    private static final int[] S_EYE_1 = { 0x26A8, 0x257C, 0x2536 };
    private static final int[] S_EYE_2 = { 0x26B2, 0x2586, 0x2540 };
    private static final int[] S_EYE_3 = { 0x26BC, 0x2590, 0x254A };
    private static final int[] S_EYE_4 = { 0x26C6, 0x259A, 0x2554 };
    private static final int[] S_EYE_OUCH = { 0x26D0, 0x25A4, 0x255E };
    private static final int[] S_EYE_OUCH2 = { 0x26DA, 0x25AE, 0x2568 };
    private static final int[] S_EYE_DIE1 = { 0x26E4, 0x25B8, 0x2572 };
    private static final int[] S_EYE_DIE2 = { 0x26EE, 0x25C2, 0x257C };
    private static final int[] S_EYE_DIE3 = { 0x26F8, 0x25CC, 0x2586 };
    private static final int[] S_ESHOT1 = { 0x2702, 0x25D6, 0x2590 };
    private static final int[] S_ESHOT2 = { 0x270C, 0x25E0, 0x259A };
    private static final int[] S_ORCPAUSE = { 0x2716, 0x25EA, 0x25A4 };
    private static final int[] S_ORC1 = { 0x2720, 0x25F4, 0x25AE };
    private static final int[] S_ORC2 = { 0x272A, 0x25FE, 0x25B8 };
    private static final int[] S_ORC3 = { 0x2734, 0x2608, 0x25C2 };
    private static final int[] S_ORC4 = { 0x273E, 0x2612, 0x25CC };
    private static final int[] S_ORCATTACK1 = { 0x2748, 0x261C, 0x25D6 };
    private static final int[] S_ORCATTACK2 = { 0x2752, 0x2626, 0x25E0 };
    private static final int[] S_ORCATTACK3 = { 0x275C, 0x2630, 0x25EA };
    private static final int[] S_ORCOUCH = { 0x2766, 0x263A, 0x25F4 };
    private static final int[] S_ORCDIE1 = { 0x2770, 0x2644, 0x25FE };
    private static final int[] S_ORCDIE2 = { 0x277A, 0x264E, 0x2608 };
    private static final int[] S_ORCDIE3 = { 0x2784, 0x2658, 0x2612 };
    private static final int[] S_DEMONPAUSE = { 0x278E, 0x2662, 0x261C };
    private static final int[] S_DEMON1 = { 0x2798, 0x266C, 0x2626 };
    private static final int[] S_DEMON2 = { 0x27A2, 0x2676, 0x2630 };
    private static final int[] S_DEMON3 = { 0x27AC, 0x2680, 0x263A };
    private static final int[] S_DEMON4 = { 0x27B6, 0x268A, 0x2644 };
    private static final int[] S_DEMONATTACK1 = { 0x27C0, 0x2694, 0x264E };
    private static final int[] S_DEMONATTACK2 = { 0x27CA, 0x269E, 0x2658 };
    private static final int[] S_DEMONATTACK3 = { 0x27D4, 0x26A8, 0x2662 };
    private static final int[] S_DEMONOUCH = { 0x27DE, 0x26B2, 0x266C };
    private static final int[] S_DEMONDIE1 = { 0x27E8, 0x26BC, 0x2676 };
    private static final int[] S_DEMONDIE2 = { 0x27F2, 0x26C6, 0x2680 };
    private static final int[] S_DEMONDIE3 = { 0x27FC, 0x26D0, 0x268A };
    private static final int[] S_MAGEPAUSE = { 0x2806, 0x26DA, 0x2694 };
    private static final int[] S_MAGE1 = { 0x2810, 0x26E4, 0x269E };
    private static final int[] S_MAGE2 = { 0x281A, 0x26EE, 0x26A8 };
    private static final int[] S_MAGEATTACK3 = { 0x2824, 0x26F8, 0x26B2 };
    private static final int[] S_MAGEOUCH = { 0x282E, 0x2702, 0x26BC };
    private static final int[] S_MAGEDIE1 = { 0x2838, 0x270C, 0x26C6 };
    private static final int[] S_MAGEDIE2 = { 0x2842, 0x2716, 0x26D0 };
    private static final int[] S_MSHOT1 = { 0x284C, 0x2720, 0x26DA };
    private static final int[] S_MSHOT2 = { 0x2856, 0x272A, 0x26E4 };
    private static final int[] S_RED_DEMONPAUSE = { 0x2860, 0x2734, 0x26EE };
    private static final int[] S_RED_DEMON1 = { 0x286A, 0x273E, 0x26F8 };
    private static final int[] S_RED_DEMON2 = { 0x2874, 0x2748, 0x2702 };
    private static final int[] S_RED_DEMON3 = { 0x287E, 0x2752, 0x270C };
    private static final int[] S_RED_DEMON4 = { 0x2888, 0x275C, 0x2716 };
    private static final int[] S_RED_DEMONATTACK1 = { 0x2892, 0x2766, 0x2720 };
    private static final int[] S_RED_DEMONATTACK2 = { 0x289C, 0x2770, 0x272A };
    private static final int[] S_RED_DEMONATTACK3 = { 0x28A6, 0x277A, 0x2734 };
    private static final int[] S_RED_DEMONOUCH = { 0x28B0, 0x2784, 0x273E };
    private static final int[] S_RED_DEMONDIE1 = { 0x28BA, 0x278E, 0x2748 };
    private static final int[] S_RED_DEMONDIE2 = { 0x28C4, 0x2798, 0x2752 };
    private static final int[] S_RED_DEMONDIE3 = { 0x28CE, 0x27A2, 0x275C };
    private static final int[] S_GRELPAUSE = { 0x28D8, 0x27AC, 0x2766 };
    private static final int[] S_GREL1 = { 0x28E2, 0x27B6, 0x2770 };
    private static final int[] S_GREL2 = { 0x28EC, 0x27C0, 0x277A };
    private static final int[] S_GRELATTACK3 = { 0x28F6, 0x27CA, 0x2784 };
    private static final int[] S_GRELOUCH = { 0x2900, 0x27D4, 0x278E };
    private static final int[] S_GRELDIE1 = { 0x290A, 0x27DE, 0x2798 };
    private static final int[] S_GRELDIE2 = { 0x2914, 0x27E8, 0x27A2 };
    private static final int[] S_GRELDIE3 = { 0x291E, 0x27F2, 0x27AC };
    private static final int[] S_GRELDIE4 = { 0x2928, 0x27FC, 0x27B6 };
    private static final int[] S_GRELDIE5 = { 0x2932, 0x2806, 0x27C0 };
    private static final int[] S_GRELDIE5A = { 0x293C, 0x2810, 0x27CA };
    private static final int[] S_GRELDIE6 = { 0x2946, 0x281A, 0x27D4 };
    private static final int[] S_GSHOT1 = { 0x2950, 0x2824, 0x27DE };
    private static final int[] S_BAT1 = { 0x295A, 0x282E, 0x27E8 };
    private static final int[] S_BAT2 = { 0x2964, 0x2838, 0x27F2 };
    private static final int[] S_BAT3 = { 0x296E, 0x2842, 0x27FC };
    private static final int[] S_BAT4 = { 0x2978, 0x284C, 0x2806 };
    private static final int[] S_BATPAST = { 0x2982, 0x2856, 0x2810 };
    private static final int[] S_BATDIE1 = { 0x298C, 0x2860, 0x281A };
    private static final int[] S_BATDIE2 = { 0x2996, 0x286A, 0x2824 };

    private final GameId gameId;

    public SavedGameConverterAbyss(GameId gameId) {
        this.gameId = gameId;
    }

    private int getActorIdOfBonus(int state16, int temp1) {
    int i = getGameIndex();
    int actorId =
        (state16 == S_BOLTBONUS[i] || state16 == S_BOLTBONUS2[i] || state16 == S_BOLTBONUS3[i]) ? DecorateAbyss.ACTOR_ID_BONUS_BOLT :
        (state16 == S_NUKEBONUS[i] || state16 == S_NUKEBONUS2[i] || state16 == S_NUKEBONUS3[i]) ? DecorateAbyss.ACTOR_ID_BONUS_NUKE :
        (state16 == S_POTIONBONUS[i]) ? DecorateAbyss.ACTOR_ID_BONUS_POTION :
        (state16 == S_RKEYBONUS[i]) ? DecorateAbyss.ACTOR_ID_BONUS_KEY_RED :
        (state16 == S_RKEY2BONUS[i]) ? DecorateAbyss.ACTOR_ID_BONUS_KEY_RED2 :
        (state16 == S_YKEYBONUS[i]) ? DecorateAbyss.ACTOR_ID_BONUS_KEY_YELLOW :
        (state16 == S_GKEYBONUS[i]) ? DecorateAbyss.ACTOR_ID_BONUS_KEY_GREEN :
        (state16 == S_BKEYBONUS[i]) ? DecorateAbyss.ACTOR_ID_BONUS_KEY_BLUE :
        (state16 == S_SCROLLBONUS[i] && temp1 == 7) ? DecorateAbyss.ACTOR_ID_BONUS_SCROLL1 :
        (state16 == S_SCROLLBONUS[i] && temp1 == 8) ? DecorateAbyss.ACTOR_ID_BONUS_SCROLL2 :
        (state16 == S_SCROLLBONUS[i] && temp1 == 9) ? DecorateAbyss.ACTOR_ID_BONUS_SCROLL3 :
        (state16 == S_SCROLLBONUS[i] && temp1 == 10) ? DecorateAbyss.ACTOR_ID_BONUS_SCROLL4 :
        (state16 == S_SCROLLBONUS[i] && temp1 == 11) ? DecorateAbyss.ACTOR_ID_BONUS_SCROLL5 :
        (state16 == S_SCROLLBONUS[i] && temp1 == 12) ? DecorateAbyss.ACTOR_ID_BONUS_SCROLL6 :
        (state16 == S_SCROLLBONUS[i] && temp1 == 13) ? DecorateAbyss.ACTOR_ID_BONUS_SCROLL7 :
        (state16 == S_SCROLLBONUS[i] && temp1 == 14) ? DecorateAbyss.ACTOR_ID_BONUS_SCROLL8 :
        (state16 == S_CHESTBONUS[i]) ? DecorateAbyss.ACTOR_ID_BONUS_CHEST :
        (state16 == S_WATERCHESTBONUS1[i] || state16 == S_WATERCHESTBONUS2[i]) ? DecorateAbyss.ACTOR_ID_BONUS_WATER_CHEST :
        (state16 == S_BONUS_DIE[i]) ? DecorateAbyss.ACTOR_ID_BONUS_EXPLOSION :
        (state16 == S_FTIMEBONUS[i] || state16 == S_FTIMEBONUS2[i]) ? DecorateAbyss.ACTOR_ID_BONUS_FREEZE_TIME :
        (state16 == S_RGEM1BONUS[i] || state16 == S_RGEM2BONUS[i]) ? DecorateAbyss.ACTOR_ID_BONUS_GEM_RED :
        (state16 == S_YGEM1BONUS[i] || state16 == S_YGEM2BONUS[i]) ? DecorateAbyss.ACTOR_ID_BONUS_GEM_YELLOW :
        (state16 == S_GGEM1BONUS[i] || state16 == S_GGEM2BONUS[i]) ? DecorateAbyss.ACTOR_ID_BONUS_GEM_GREEN :
        (state16 == S_BGEM1BONUS[i] || state16 == S_BGEM2BONUS[i]) ? DecorateAbyss.ACTOR_ID_BONUS_GEM_BLUE :
        (state16 == S_PGEM1BONUS[i] || state16 == S_PGEM2BONUS[i]) ? DecorateAbyss.ACTOR_ID_BONUS_GEM_PURPLE :
        0;
    return actorId;
    }

    private int getActorIdOfSolid(int state16) {
    int i = getGameIndex();
    int actorId =
        (state16 == S_TOMBS0[i]) ? DecorateAbyss.ACTOR_ID_TOMB1 :
        (state16 == S_TOMBS1[i]) ? DecorateAbyss.ACTOR_ID_TOMB2 :
        (state16 == S_TOMBS2[i]) ? DecorateAbyss.ACTOR_ID_TOMB3 :
        0;
    return actorId;
    }

    private int getActorIdOfGate(int state16, int temp1) {
    int i = getGameIndex();
    int actorId = 0;
    if (state16 == S_PIT[i])
    {
        actorId = DecorateAbyss.ACTOR_ID_WARP_PIT;
    }
    else if (state16 == S_OBJ_GATE1[i] || state16 == S_OBJ_GATE2[i] || state16 == S_OBJ_GATE3[i] || state16 == S_OBJ_GATE4[i])
    {
        actorId =
            (temp1 == 1) ? DecorateAbyss.ACTOR_ID_WARP_PORTAL1 :
            (temp1 == 2) ? DecorateAbyss.ACTOR_ID_WARP_PORTAL2 :
            (temp1 == 3) ? DecorateAbyss.ACTOR_ID_WARP_PORTAL3 :
            (temp1 == 4) ? DecorateAbyss.ACTOR_ID_WARP_PORTAL4 :
            (temp1 == 5) ? DecorateAbyss.ACTOR_ID_WARP_PORTAL5 :
            0;
    }

    return actorId;
    }

    private int getActorIdOfInert(int state16) {
    int i = getGameIndex();
    int actorId = 0;
    if (state16 == S_WALLDIE1[i] ||
        state16 == S_WALLDIE2[i] ||
        state16 == S_WALLDIE3[i] ||
        state16 == S_WALLDIE4[i] ||
        state16 == S_WALLDIE5[i] ||
        state16 == S_WALLDIE6[i])
    {
        actorId = DecorateAbyss.ACTOR_ID_EXPLODING_WALL;
    }
    else if (
        state16 == S_TROLLDIE1[i] ||
        state16 == S_TROLLDIE2[i] ||
        state16 == S_TROLLDIE3[i])
    {
        actorId = DecorateAbyss.ACTOR_ID_MONSTER_TROLL;
    }
    else if (
        state16 == S_WET_DIE1[i] ||
        state16 == S_WET_DIE2[i] ||
        state16 == S_WET_DIE3[i] ||
        state16 == S_WET_DIE4[i] ||
        state16 == S_WET_DIE5[i])
    {
        actorId = DecorateAbyss.ACTOR_ID_MONSTER_WET_MAN;
    }
    else if (
        state16 == S_ZOMBIE_DEATH1[i] ||
        state16 == S_ZOMBIE_DEATH2[i] ||
        state16 == S_ZOMBIE_DEATH3[i]
        )
    {
        actorId = DecorateAbyss.ACTOR_ID_MONSTER_ZOMBIE;
    }
    else if (
        state16 == S_SPOOKDIE[i] ||
        state16 == S_SPOOKDIE1[i] ||
        state16 == S_SPOOKDIE2[i] ||
        state16 == S_SPOOKDIE3[i] ||
        state16 == S_SPOOKDIE4[i] ||
        state16 == S_SPOOKDIE5[i]
        )
    {
        actorId = DecorateAbyss.ACTOR_ID_MONSTER_SPOOK;
    }
    else if (
        state16 == S_SKEL_DIE1[i] ||
        state16 == S_SKEL_DIE2[i] ||
        state16 == S_SKEL_DIE3[i]
        )
    {
        actorId = DecorateAbyss.ACTOR_ID_MONSTER_SKELETON;
    }
    else if (
        state16 == S_EYE_DIE1[i] ||
        state16 == S_EYE_DIE2[i] ||
        state16 == S_EYE_DIE3[i]
        )
    {
        actorId = DecorateAbyss.ACTOR_ID_MONSTER_EYE;
    }
    else if (
        state16 == S_ORCDIE1[i] ||
        state16 == S_ORCDIE2[i] ||
        state16 == S_ORCDIE3[i]
        )
    {
        actorId = DecorateAbyss.ACTOR_ID_MONSTER_ORC;
    }
    else if (
        state16 == S_DEMONDIE1[i] ||
        state16 == S_DEMONDIE2[i] ||
        state16 == S_DEMONDIE3[i]
        )
    {
        actorId = DecorateAbyss.ACTOR_ID_MONSTER_DEMON;
    }
    else if (
        state16 == S_MAGEDIE1[i] ||
        state16 == S_MAGEDIE2[i]
        )
    {
        actorId = DecorateAbyss.ACTOR_ID_MONSTER_MAGE;
    }
    else if (
        state16 == S_RED_DEMONDIE1[i] ||
        state16 == S_RED_DEMONDIE2[i] ||
        state16 == S_RED_DEMONDIE3[i]
        )
    {
        actorId = DecorateAbyss.ACTOR_ID_MONSTER_RED_DEMON;
    }
    else if (
        state16 == S_GRELDIE1[i] ||
        state16 == S_GRELDIE2[i] ||
        state16 == S_GRELDIE3[i] ||
        state16 == S_GRELDIE4[i] ||
        state16 == S_GRELDIE5[i] ||
        state16 == S_GRELDIE5A[i] ||
        state16 == S_GRELDIE6[i]
        )
    {
        actorId = DecorateAbyss.ACTOR_ID_MONSTER_NEMESIS;
    }
    else if (
        state16 == S_BATDIE1[i] ||
        state16 == S_BATDIE2[i]
        )
    {
        actorId = DecorateAbyss.ACTOR_ID_MONSTER_BAT;
    }
    return actorId;
    }

    @Override
    public int getActorId(SavedGameInDosFormat.ObjectInDosFormat dosObject) {
    int actorId = 0;
    switch (dosObject.obclass)
    {
    case OBCLASS_PLAYER:
        actorId = DecorateAbyss.ACTOR_ID_PLAYER;
        break;
    case OBCLASS_BONUS:
        actorId = getActorIdOfBonus(dosObject.state16, dosObject.temp1);
        break;
    case OBCLASS_ORC:
        actorId = DecorateAbyss.ACTOR_ID_MONSTER_ORC;
        break;
    case OBCLASS_BAT:
        actorId = DecorateAbyss.ACTOR_ID_MONSTER_BAT;
        break;
    case OBCLASS_SKELETON:
        actorId = DecorateAbyss.ACTOR_ID_MONSTER_SKELETON;
        break;
    case OBCLASS_TROLL:
        actorId = DecorateAbyss.ACTOR_ID_MONSTER_TROLL;
        break;
    case OBCLASS_DEMON:
        actorId = DecorateAbyss.ACTOR_ID_MONSTER_DEMON;
        break;
    case OBCLASS_MAGE:
        actorId = DecorateAbyss.ACTOR_ID_MONSTER_MAGE;
        break;
    case OBCLASS_PLAYER_SHOT:
        actorId = DecorateAbyss.ACTOR_ID_PROJECTILE_PLAYER_SHOT;
        break;
    case OBCLASS_BIG_PLAYER_SHOT:
        actorId = DecorateAbyss.ACTOR_ID_PROJECTILE_PLAYER_BIG_SHOT;
        break;
    case OBCLASS_MAGE_SHOT:
        actorId = DecorateAbyss.ACTOR_ID_PROJECTILE_MAGE_SHOT;
        break;
    case OBCLASS_INERT:
        actorId = getActorIdOfInert(dosObject.state16);
        break;
    case OBCLASS_BOUNCE:
        // Not used in Catacomb Abyss
        break;
    case OBCLASS_GRELMINAR:
        actorId = DecorateAbyss.ACTOR_ID_MONSTER_NEMESIS;
        break;
    case OBCLASS_GATE:
        actorId = getActorIdOfGate(dosObject.state16, dosObject.temp1);
        break;
    case OBCLASS_ZOMBIE:
        actorId = DecorateAbyss.ACTOR_ID_MONSTER_ZOMBIE;
        break;
    case OBCLASS_SPOOK:
        actorId = DecorateAbyss.ACTOR_ID_MONSTER_SPOOK;
        break;
    case OBCLASS_WET:
        actorId = DecorateAbyss.ACTOR_ID_MONSTER_WET_MAN;
        break;
    case OBCLASS_EXP:
        actorId = DecorateAbyss.ACTOR_ID_BONUS_EXPLOSION;
        break;
    case OBCLASS_EYE:
        actorId = DecorateAbyss.ACTOR_ID_MONSTER_EYE;
        break;
    case OBCLASS_WALL_SKELETON:
        actorId = DecorateAbyss.ACTOR_ID_MONSTER_WALL_SKELETON;
        break;
    case OBCLASS_EYE_SHOT:
        actorId = DecorateAbyss.ACTOR_ID_PROJECTILE_EYE_SHOT;
        break;
    case OBCLASS_GRELMINAR_SHOT:
        actorId = DecorateAbyss.ACTOR_ID_PROJECTILE_NEMESIS_SHOT;
        break;
    case OBCLASS_RED_DEMON:
        actorId = DecorateAbyss.ACTOR_ID_MONSTER_RED_DEMON;
        break;
    case OBCLASS_FREEZE:
        actorId = DecorateAbyss.ACTOR_ID_BONUS_FREEZE_TIME;
        break;
    case OBCLASS_SOLID:
        actorId = getActorIdOfSolid(dosObject.state16);
        break;
    }
    return actorId;
    }

    @Override
    public Decorate.DecorateStateId getDecorateStateId(SavedGameInDosFormat.ObjectInDosFormat dosObject) {
    Decorate.DecorateStateId stateId = Decorate.DecorateStateId.STATE_ID_WALK;
    int state16 = dosObject.state16;
    int i = getGameIndex();

    if (
        state16 == S_PSHOT1[i] ||
        state16 == S_PSHOT2[i] ||
        state16 == S_ESHOT1[i] ||
        state16 == S_ESHOT2[i] ||
        state16 == S_MSHOT1[i] ||
        state16 == S_MSHOT2[i] ||
        state16 == S_GSHOT1[i]
        )
    {
        stateId = Decorate.DecorateStateId.STATE_ID_PROJECTILE_FLY;
    }
    else if (
        state16 == S_PSHOT_EXP1[i] ||
        state16 == S_PSHOT_EXP2[i] ||
        state16 == S_PSHOT_EXP3[i] ||
        state16 == S_EXPLODE[i] ||
        state16 == S_BONUS_DIE[i] ||
        state16 == S_TROLLDIE1[i] ||
        state16 == S_TROLLDIE2[i] ||
        state16 == S_WET_DIE1[i] ||
        state16 == S_WET_DIE2[i] ||
        state16 == S_WET_DIE3[i] ||
        state16 == S_WET_DIE4[i] ||
        state16 == S_WET_DIE5[i] ||
        state16 == S_ZOMBIE_DEATH1[i] ||
        state16 == S_ZOMBIE_DEATH2[i] ||
        state16 == S_SPOOKDIE[i] ||
        state16 == S_SPOOKDIE1[i] ||
        state16 == S_SPOOKDIE2[i] ||
        state16 == S_SPOOKDIE3[i] ||
        state16 == S_SPOOKDIE4[i] ||
        state16 == S_SPOOKDIE5[i] ||
        state16 == S_SKEL_DIE1[i] ||
        state16 == S_SKEL_DIE2[i] ||
        state16 == S_EYE_DIE1[i] ||
        state16 == S_EYE_DIE2[i] ||
        state16 == S_EYE_DIE3[i] ||
        state16 == S_ORCDIE1[i] ||
        state16 == S_ORCDIE2[i] ||
        state16 == S_DEMONDIE1[i] ||
        state16 == S_DEMONDIE2[i] ||
        state16 == S_MAGEDIE1[i] ||
        state16 == S_RED_DEMONDIE1[i] ||
        state16 == S_RED_DEMONDIE2[i] ||
        state16 == S_GRELDIE1[i] ||
        state16 == S_GRELDIE2[i] ||
        state16 == S_GRELDIE3[i] ||
        state16 == S_GRELDIE4[i] ||
        state16 == S_GRELDIE5[i] ||
        state16 == S_GRELDIE5A[i] ||
        state16 == S_BATDIE1[i] ||
        state16 == S_BATDIE2[i]
        )
    {
        stateId = Decorate.DecorateStateId.STATE_ID_DYING;
    }
    else if (
        state16 == S_PLAYER[i] ||
        state16 == S_TROLL1[i] ||
        state16 == S_TROLL2[i] ||
        state16 == S_TROLL3[i] ||
        state16 == S_TROLL4[i] ||
        state16 == S_WET_WALK1[i] ||
        state16 == S_WET_WALK2[i] ||
        state16 == S_WET_WALK3[i] ||
        state16 == S_WET_WALK4[i] ||
        state16 == S_ZOMBIE_ALIVE1[i] ||
        state16 == S_ZOMBIE_ALIVE2[i] ||
        state16 == S_ZOMBIE_ALIVE3[i] ||
        state16 == S_SPOOK1[i] ||
        state16 == S_SPOOK2[i] ||
        state16 == S_SPOOK3[i] ||
        state16 == S_SPOOK4[i] ||
        state16 == S_SPOOK5[i] ||
        state16 == S_SPOOK6[i] ||
        state16 == S_SKEL_1[i] ||
        state16 == S_SKEL_2[i] ||
        state16 == S_SKEL_3[i] ||
        state16 == S_SKEL_4[i] ||
        state16 == S_EYE_1[i] ||
        state16 == S_EYE_2[i] ||
        state16 == S_EYE_3[i] ||
        state16 == S_EYE_4[i] ||
        state16 == S_ORC1[i] ||
        state16 == S_ORC2[i] ||
        state16 == S_ORC3[i] ||
        state16 == S_ORC4[i] ||
        state16 == S_DEMON1[i] ||
        state16 == S_DEMON2[i] ||
        state16 == S_DEMON3[i] ||
        state16 == S_DEMON4[i] ||
        state16 == S_MAGE1[i] ||
        state16 == S_MAGE2[i] ||
        state16 == S_RED_DEMON1[i] ||
        state16 == S_RED_DEMON2[i] ||
        state16 == S_RED_DEMON3[i] ||
        state16 == S_RED_DEMON4[i] ||
        state16 == S_GREL1[i] ||
        state16 == S_GREL2[i] ||
        state16 == S_BAT1[i] ||
        state16 == S_BAT2[i]
        )
    {
        stateId = Decorate.DecorateStateId.STATE_ID_WALK;
    }
    else if (
        state16 == S_BOLTBONUS[i] ||
        state16 == S_BOLTBONUS2[i] ||
        state16 == S_BOLTBONUS3[i] ||
        state16 == S_NUKEBONUS[i] ||
        state16 == S_NUKEBONUS2[i] ||
        state16 == S_NUKEBONUS3[i] ||
        state16 == S_POTIONBONUS[i] ||
        state16 == S_RKEY2BONUS[i] ||
        state16 == S_RKEYBONUS[i] ||
        state16 == S_YKEYBONUS[i] ||
        state16 == S_GKEYBONUS[i] ||
        state16 == S_BKEYBONUS[i] ||
        state16 == S_SCROLLBONUS[i] ||
        state16 == S_CHESTBONUS[i] ||
        state16 == S_WATERCHESTBONUS1[i] ||
        state16 == S_WATERCHESTBONUS2[i] ||
        state16 == S_RGEM1BONUS[i] ||
        state16 == S_YGEM1BONUS[i] ||
        state16 == S_GGEM1BONUS[i] ||
        state16 == S_BGEM1BONUS[i] ||
        state16 == S_PGEM1BONUS[i] ||
        state16 == S_RGEM2BONUS[i] ||
        state16 == S_YGEM2BONUS[i] ||
        state16 == S_GGEM2BONUS[i] ||
        state16 == S_BGEM2BONUS[i] ||
        state16 == S_PGEM2BONUS[i] ||
        state16 == S_FTIMEBONUS[i] ||
        state16 == S_FTIMEBONUS2[i] ||
        state16 == S_OBJ_GATE1[i] ||
        state16 == S_OBJ_GATE2[i] ||
        state16 == S_OBJ_GATE3[i] ||
        state16 == S_OBJ_GATE4[i] ||
        state16 == S_PIT[i])
    {
        stateId = Decorate.DecorateStateId.STATE_ID_WAIT_FOR_PICKUP;
    }
    else if (
        state16 == S_TOMBS0[i] ||
        state16 == S_TOMBS1[i] ||
        state16 == S_TOMBS2[i])
    {
        stateId = Decorate.DecorateStateId.STATE_ID_DECORATION;
    }
    else if (
        state16 == S_WALLDIE1[i] ||
        state16 == S_WALLDIE2[i] ||
        state16 == S_WALLDIE3[i] ||
        state16 == S_WALLDIE4[i] ||
        state16 == S_WALLDIE5[i] ||
        state16 == S_WALLDIE6[i] ||
        state16 == S_ZOMBIE_DEATH3[i] ||
        state16 == S_SKEL_DIE3[i] ||
        state16 == S_TROLLDIE3[i] ||
        state16 == S_ORCDIE3[i] ||
        state16 == S_DEMONDIE3[i] ||
        state16 == S_MAGEDIE2[i] ||
        state16 == S_RED_DEMONDIE3[i] ||
        state16 == S_GRELDIE6[i]
        )
    {
        stateId = Decorate.DecorateStateId.STATE_ID_DEAD;
    }
    else if (
        state16 == S_TROLLPAUSE[i] ||
        state16 == S_TROLLATTACK1[i] ||
        state16 == S_TROLLATTACK2[i] ||
        state16 == S_TROLLATTACK3[i] ||
        state16 == S_WET_ATTACK1[i] ||
        state16 == S_WET_ATTACK2[i] ||
        state16 == S_WET_ATTACK3[i] ||
        state16 == S_WET_ATTACK4[i] ||
        state16 == S_ZOMBIE_PAUSE[i] ||
        state16 == S_ZOMBIE_ATTACK[i] ||
        state16 == S_SPOOK_ATTACK1[i] ||
        state16 == S_SPOOK_ATTACK3[i] ||
        state16 == S_SPOOK_PAUSE[i] ||
        state16 == S_SKEL_PAUSE[i] ||
        state16 == S_SKEL_ATTACK1[i] ||
        state16 == S_SKEL_ATTACK2[i] ||
        state16 == S_SKEL_ATTACK3[i] ||
        state16 == S_EYE_PAUSE[i] ||
        state16 == S_ORCPAUSE[i] ||
        state16 == S_ORCATTACK1[i] ||
        state16 == S_ORCATTACK2[i] ||
        state16 == S_ORCATTACK3[i] ||
        state16 == S_DEMONPAUSE[i] ||
        state16 == S_DEMONATTACK1[i] ||
        state16 == S_DEMONATTACK2[i] ||
        state16 == S_DEMONATTACK3[i] ||
        state16 == S_MAGEPAUSE[i] ||
        state16 == S_MAGEATTACK3[i] ||
        state16 == S_RED_DEMONPAUSE[i] ||
        state16 == S_RED_DEMONATTACK1[i] ||
        state16 == S_RED_DEMONATTACK2[i] ||
        state16 == S_RED_DEMONATTACK3[i] ||
        state16 == S_GRELPAUSE[i] ||
        state16 == S_GRELATTACK3[i] ||
        state16 == S_BATPAST[i]
        )
    {
        stateId = Decorate.DecorateStateId.STATE_ID_ATTACK;
    }
    else if (
        state16 == S_TROLLOUCH[i] ||
        state16 == S_WET_OUCH[i] ||
        state16 == S_ZOMBIE_OUCH[i] ||
        state16 == S_SPOOKOUCH[i] ||
        state16 == S_SKEL_OUCH[i] ||
        state16 == S_EYE_OUCH[i] ||
        state16 == S_EYE_OUCH2[i] ||
        state16 == S_ORCOUCH[i] ||
        state16 == S_DEMONOUCH[i] ||
        state16 == S_MAGEOUCH[i] ||
        state16 == S_RED_DEMONOUCH[i] ||
        state16 == S_GRELOUCH[i]
        )
    {
        stateId = Decorate.DecorateStateId.STATE_ID_PAIN;
    }
    else if (
        state16 == S_WET_BUBBLES1[i] ||
        state16 == S_WET_BUBBLES2[i] ||
        state16 == S_WET_BUBBLES3[i] ||
        state16 == S_ZOMBIE_INGROUND[i] ||
        state16 == S_SPOOK_WAIT[i] ||
        state16 == S_WALLSKEL[i]
        )
    {
        stateId = Decorate.DecorateStateId.STATE_ID_HIDDEN;
    }
    else if (
        state16 == S_WET_PEEK[i]
        )
    {
        stateId = Decorate.DecorateStateId.STATE_ID_PEEK;
    }
    else if (
        state16 == S_WET_RISE1[i] ||
        state16 == S_WET_RISE3[i] ||
        state16 == S_WET_RISE4[i] ||
        state16 == S_WET_RISE5[i] ||
        state16 == S_ZOMBIE_RISE1[i] ||
        state16 == S_ZOMBIE_RISE2[i] ||
        state16 == S_ZOMBIE_RISE3[i] ||
        state16 == S_ZOMBIE_RISE4[i] ||
        state16 == S_ZOMBIE_RISEN[i] ||
        state16 == S_SPOOK0[i] ||
        state16 == S_SPOOK0_1[i] ||
        state16 == S_SPOOK0_2[i] ||
        state16 == S_WALLSKEL2[i]

        )
    {
        stateId = Decorate.DecorateStateId.STATE_ID_RISE;
    }
    else if (
        state16 == S_WET_SINK1[i] ||
        state16 == S_WET_SINK2[i] ||
        state16 == S_WET_SINK3[i]
        )
    {
        stateId = Decorate.DecorateStateId.STATE_ID_SINK;
    }

    return stateId;
    }

    @Override
    public int getAnimationFrame(SavedGameInDosFormat.ObjectInDosFormat dosObject) {
    int state16 = dosObject.state16;
    int i = getGameIndex();

    int animationFrame = 0;
    if (
        state16 == S_PSHOT1[i] ||
        state16 == S_PSHOT_EXP1[i] ||
        state16 == S_PLAYER[i] ||
        state16 == S_EXPLODE[i] ||
        state16 == S_BOLTBONUS[i] ||
        state16 == S_NUKEBONUS[i] ||
        state16 == S_POTIONBONUS[i] ||
        state16 == S_RKEY2BONUS[i] ||
        state16 == S_RKEYBONUS[i] ||
        state16 == S_YKEYBONUS[i] ||
        state16 == S_GKEYBONUS[i] ||
        state16 == S_BKEYBONUS[i] ||
        state16 == S_SCROLLBONUS[i] ||
        state16 == S_CHESTBONUS[i] ||
        state16 == S_WATERCHESTBONUS1[i] ||
        state16 == S_RGEM1BONUS[i] ||
        state16 == S_YGEM1BONUS[i] ||
        state16 == S_GGEM1BONUS[i] ||
        state16 == S_BGEM1BONUS[i] ||
        state16 == S_PGEM1BONUS[i] ||
        state16 == S_BONUS_DIE[i] ||
        state16 == S_TOMBS0[i] ||
        state16 == S_TOMBS1[i] ||
        state16 == S_TOMBS2[i] ||
        state16 == S_FTIMEBONUS[i] ||
        state16 == S_WALLDIE1[i] ||
        state16 == S_WALLDIE2[i] ||
        state16 == S_OBJ_GATE1[i] ||
        state16 == S_PIT[i] ||
        state16 == S_TROLL1[i] ||
        state16 == S_TROLLATTACK1[i] ||
        state16 == S_TROLLOUCH[i] ||
        state16 == S_TROLLDIE1[i] ||
        state16 == S_TROLLDIE3[i] ||
        state16 == S_WET_BUBBLES1[i] ||
        state16 == S_WET_PEEK[i] ||
        state16 == S_WET_RISE1[i] ||
        state16 == S_WET_SINK1[i] ||
        state16 == S_WET_WALK1[i] ||
        state16 == S_WET_ATTACK1[i] ||
        state16 == S_WET_OUCH[i] ||
        state16 == S_WET_DIE1[i] ||
        state16 == S_ZOMBIE_RISEN[i] ||
        state16 == S_ZOMBIE_INGROUND[i] ||
        state16 == S_ZOMBIE_RISE1[i] ||
        state16 == S_ZOMBIE_ALIVE1[i] ||
        state16 == S_ZOMBIE_DEATH1[i] ||
        state16 == S_ZOMBIE_DEATH3[i] ||
        state16 == S_ZOMBIE_ATTACK[i] ||
        state16 == S_ZOMBIE_OUCH[i] ||
        state16 == S_SPOOK_WAIT[i] ||
        state16 == S_SPOOK0[i] ||
        state16 == S_SPOOK1[i] ||
        state16 == S_SPOOK_ATTACK1[i] ||
        state16 == S_SPOOKOUCH[i] ||
        state16 == S_SPOOKDIE[i] ||
        state16 == S_WALLSKEL[i] ||
        state16 == S_SKEL_1[i] ||
        state16 == S_SKEL_ATTACK1[i] ||
        state16 == S_SKEL_OUCH[i] ||
        state16 == S_SKEL_DIE1[i] ||
        state16 == S_SKEL_DIE3[i] ||
        state16 == S_EYE_PAUSE[i] ||
        state16 == S_EYE_1[i] ||
        state16 == S_EYE_OUCH[i] ||
        state16 == S_EYE_DIE1[i] ||
        state16 == S_ESHOT1[i] ||
        state16 == S_ORC1[i] ||
        state16 == S_ORCATTACK1[i] ||
        state16 == S_ORCOUCH[i] ||
        state16 == S_ORCDIE1[i] ||
        state16 == S_ORCDIE3[i] ||
        state16 == S_DEMON1[i] ||
        state16 == S_DEMONATTACK1[i] ||
        state16 == S_DEMONOUCH[i] ||
        state16 == S_DEMONDIE1[i] ||
        state16 == S_DEMONDIE3[i] ||
        state16 == S_MAGE1[i] ||
        state16 == S_MAGEATTACK3[i] ||
        state16 == S_MAGEOUCH[i] ||
        state16 == S_MAGEDIE1[i] ||
        state16 == S_MAGEDIE2[i] ||
        state16 == S_MSHOT1[i] ||
        state16 == S_RED_DEMON1[i] ||
        state16 == S_RED_DEMONATTACK1[i] ||
        state16 == S_RED_DEMONOUCH[i] ||
        state16 == S_RED_DEMONDIE1[i] ||
        state16 == S_RED_DEMONDIE3[i] ||
        state16 == S_GREL1[i] ||
        state16 == S_GRELATTACK3[i] ||
        state16 == S_GRELOUCH[i] ||
        state16 == S_GRELDIE1[i] ||
        state16 == S_GRELDIE6[i] ||
        state16 == S_GSHOT1[i] ||
        state16 == S_BAT1[i] ||
        state16 == S_BATPAST[i] ||
        state16 == S_BATDIE1[i]
    )
    {
        animationFrame = 0;
    }
    else if (
        state16 == S_PSHOT2[i] ||
        state16 == S_PSHOT_EXP2[i] ||
        state16 == S_BOLTBONUS2[i] ||
        state16 == S_NUKEBONUS2[i] ||
        state16 == S_WATERCHESTBONUS2[i] ||
        state16 == S_RGEM2BONUS[i] ||
        state16 == S_YGEM2BONUS[i] ||
        state16 == S_GGEM2BONUS[i] ||
        state16 == S_BGEM2BONUS[i] ||
        state16 == S_PGEM2BONUS[i] ||
        state16 == S_FTIMEBONUS2[i] ||
        state16 == S_WALLDIE3[i] ||
        state16 == S_WALLDIE4[i] ||
        state16 == S_OBJ_GATE2[i] ||
        state16 == S_TROLL2[i] ||
        state16 == S_TROLLATTACK2[i] ||
        state16 == S_TROLLDIE2[i] ||
        state16 == S_WET_BUBBLES2[i] ||
        state16 == S_WET_RISE3[i] ||
        state16 == S_WET_SINK2[i] ||
        state16 == S_WET_WALK2[i] ||
        state16 == S_WET_ATTACK2[i] ||
        state16 == S_WET_DIE2[i] ||
        state16 == S_ZOMBIE_DEATH2[i] ||
        state16 == S_ZOMBIE_ALIVE2[i] ||
        state16 == S_ZOMBIE_RISE2[i] ||
        state16 == S_ZOMBIE_PAUSE[i] ||
        state16 == S_SPOOK0_1[i] ||
        state16 == S_SPOOK2[i] ||
        state16 == S_SPOOK_ATTACK3[i] ||
        state16 == S_SPOOK_PAUSE[i] ||
        state16 == S_SPOOKDIE1[i] ||
        state16 == S_WALLSKEL2[i] ||
        state16 == S_SKEL_2[i] ||
        state16 == S_SKEL_ATTACK2[i] ||
        state16 == S_SKEL_DIE2[i] ||
        state16 == S_EYE_2[i] ||
        state16 == S_EYE_OUCH2[i] ||
        state16 == S_EYE_DIE2[i] ||
        state16 == S_ESHOT2[i] ||
        state16 == S_ORC2[i] ||
        state16 == S_ORCATTACK2[i] ||
        state16 == S_ORCDIE2[i] ||
        state16 == S_DEMON2[i] ||
        state16 == S_DEMONATTACK2[i] ||
        state16 == S_DEMONDIE2[i] ||
        state16 == S_MAGEPAUSE[i] ||
        state16 == S_MAGE2[i] ||
        state16 == S_MSHOT2[i] ||
        state16 == S_RED_DEMON2[i] ||
        state16 == S_RED_DEMONATTACK2[i] ||
        state16 == S_RED_DEMONDIE2[i] ||
        state16 == S_GRELPAUSE[i] ||
        state16 == S_GREL2[i] ||
        state16 == S_GRELDIE2[i] ||
        state16 == S_BAT2[i] ||
        state16 == S_BATDIE2[i]
    )
    {
        animationFrame = 1;
    }
    else if (
        state16 == S_PSHOT_EXP3[i] ||
        state16 == S_BOLTBONUS3[i] ||
        state16 == S_NUKEBONUS3[i] ||
        state16 == S_WALLDIE5[i] ||
        state16 == S_WALLDIE6[i] ||
        state16 == S_OBJ_GATE3[i] ||
        state16 == S_TROLL3[i] ||
        state16 == S_TROLLATTACK3[i] ||
        state16 == S_WET_BUBBLES3[i] ||
        state16 == S_WET_RISE4[i] ||
        state16 == S_WET_SINK3[i] ||
        state16 == S_WET_WALK3[i] ||
        state16 == S_WET_ATTACK3[i] ||
        state16 == S_WET_ATTACK4[i] ||
        state16 == S_WET_DIE3[i] ||
        state16 == S_ZOMBIE_ALIVE3[i] ||
        state16 == S_ZOMBIE_RISE3[i] ||
        state16 == S_SPOOK0_2[i] ||
        state16 == S_SPOOK3[i] ||
        state16 == S_SPOOKDIE2[i] ||
        state16 == S_SKEL_3[i] ||
        state16 == S_SKEL_ATTACK3[i] ||
        state16 == S_EYE_3[i] ||
        state16 == S_EYE_DIE3[i] ||
        state16 == S_ORC3[i] ||
        state16 == S_ORCATTACK3[i] ||
        state16 == S_DEMON3[i] ||
        state16 == S_DEMONATTACK3[i] ||
        state16 == S_RED_DEMON3[i] ||
        state16 == S_RED_DEMONATTACK3[i] ||
        state16 == S_GRELDIE3[i] ||
        state16 == S_BAT3[i]
    )
    {
        animationFrame = 2;
    }
    else if (
        state16 == S_OBJ_GATE4[i] ||
        state16 == S_TROLL4[i] ||
        state16 == S_TROLLPAUSE[i] ||
        state16 == S_WET_RISE5[i] ||
        state16 == S_WET_WALK4[i] ||
        state16 == S_WET_DIE4[i] ||
        state16 == S_ZOMBIE_RISE4[i] ||
        state16 == S_SPOOK4[i] ||
        state16 == S_SPOOKDIE3[i] ||
        state16 == S_SKEL_4[i] ||
        state16 == S_SKEL_PAUSE[i] ||
        state16 == S_EYE_4[i] ||
        state16 == S_ORC4[i] ||
        state16 == S_ORCPAUSE[i] ||
        state16 == S_DEMON4[i] ||
        state16 == S_DEMONPAUSE[i] ||
        state16 == S_RED_DEMON4[i] ||
        state16 == S_RED_DEMONPAUSE[i] ||
        state16 == S_GRELDIE4[i] ||
        state16 == S_BAT4[i]
    )
    {
        animationFrame = 3;
    }
    else if (
        state16 == S_WET_DIE5[i] ||
        state16 == S_SPOOK5[i] ||
        state16 == S_SPOOKDIE4[i] ||
        state16 == S_GRELDIE5[i]
        )
    {
        animationFrame = 4;
    }
    else if (
        state16 == S_SPOOK6[i] ||
        state16 == S_SPOOKDIE5[i] ||
        state16 == S_GRELDIE5A[i]
    )
    {
        animationFrame = 5;
    }

    return animationFrame;
    }

    @Override
    public boolean isInertObject(int obclass) {
        return obclass == OBCLASS_INERT;
    }

    @Override
    public boolean isActive(int dosObjectActive) {
        return dosObjectActive == 2 || dosObjectActive == 3;
    }

    private int getGameIndex() {
        return (gameId == GameId.CATACOMB_ABYSS_V112) ? 0
                : (gameId == GameId.CATACOMB_ABYSS_V113) ? 1
                : 2;
    }

    @Override
    public void setFarPointerOffset(long playerState32) {
        // No far pointer offset used.
    }

    @Override
    public boolean shouldAlwaysDropItem() {
        return true;
    }
}
