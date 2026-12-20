package org.catajomb.armageddon;

import org.catajomb.engine.EgaGraph;
import org.catajomb.engine.Huffman;

/**
 * Static EGA graphics dictionary and offset tables for EgaGraphArmageddon.
 */
public final class EgaGraphArmageddon {
    public static final int FINALEPIC = 4;
    public static final int STATUSPIC = 5;
    public static final int FACE5PIC = 6;
    public static final int FIRSTLATCHPIC = 7;
    public static final int FACE1PIC = 8;
    public static final int FACE2PIC = 9;
    public static final int FACE3PIC = 10;
    public static final int FACE4PIC = 11;
    public static final int RADAR_TOPPIC = 12;
    public static final int RADAR_BOTTOMPIC = 13;
    public static final int RADAR_RGEMPIC = 14;
    public static final int RADAR_GGEMPIC = 15;
    public static final int RADAR_BGEMPIC = 16;
    public static final int RADAR_YGEMPIC = 17;
    public static final int RADAR_PGEMPIC = 18;
    public static final int FIRSTGROUNDPIC = 19;
    public static final int FIRSTSTRIPPIC = 20;
    public static final int FIRSTSCALEPIC = 21;
    public static final int SKELETON_1PIC = 22;
    public static final int SKELETON_2PIC = 23;
    public static final int SKELETON_3PIC = 24;
    public static final int SKELETON_4PIC = 25;
    public static final int SKELETON_ATTACK_1PIC = 26;
    public static final int SKELETON_ATTACK_2PIC = 27;
    public static final int SKELETON_ATTACK_3PIC = 28;
    public static final int SKELETON_OUCHPIC = 29;
    public static final int SKELETON_DEATH_1PIC = 30;
    public static final int SKELETON_DEATH_2PIC = 31;
    public static final int TOMB1PIC = 32;
    public static final int TOMB2PIC = 33;
    public static final int TOMB3PIC = 34;
    public static final int OBJ_WARP1PIC = 35;
    public static final int OBJ_WARP2PIC = 36;
    public static final int OBJ_WARP3PIC = 37;
    public static final int OBJ_WARP4PIC = 38;
    public static final int EYE_WALK1PIC = 39;
    public static final int EYE_WALK2PIC = 40;
    public static final int EYE_WALK3PIC = 41;
    public static final int EYE_OUCH1PIC = 42;
    public static final int EYE_OUCH2PIC = 43;
    public static final int EYE_DEATH1PIC = 44;
    public static final int EYE_DEATH2PIC = 45;
    public static final int EYE_DEATH3PIC = 46;
    public static final int EYE_SCOWLPIC = 47;
    public static final int EYE_SHOT1PIC = 48;
    public static final int EYE_SHOT2PIC = 49;
    public static final int ZOMB_APPEAR1PIC = 50;
    public static final int ZOMB_APPEAR2PIC = 51;
    public static final int ZOMB_APPEAR3PIC = 52;
    public static final int ZOMB_APPEAR4PIC = 53;
    public static final int ZOMB_WALK1PIC = 54;
    public static final int ZOMB_WALK2PIC = 55;
    public static final int ZOMB_WALK3PIC = 56;
    public static final int ZOMB_OUCHPIC = 57;
    public static final int ZOMB_ATTACKPIC = 58;
    public static final int ZOMB_DIE1PIC = 59;
    public static final int ZOMB_DIE2PIC = 60;
    public static final int ZOMB_DIE3PIC = 61;
    public static final int BOLTOBJPIC = 62;
    public static final int BOLT2OBJPIC = 63;
    public static final int BOLT3OBJPIC = 64;
    public static final int NUKEOBJPIC = 65;
    public static final int NUKE2OBJPIC = 66;
    public static final int NUKE3OBJPIC = 67;
    public static final int TIMEOBJ1PIC = 68;
    public static final int TIMEOBJ2PIC = 69;
    public static final int O_WATER_CHEST1PIC = 70;
    public static final int O_WATER_CHEST2PIC = 71;
    public static final int POTIONOBJPIC = 72;
    public static final int RKEYOBJPIC = 73;
    public static final int YKEYOBJPIC = 74;
    public static final int GKEYOBJPIC = 75;
    public static final int BKEYOBJPIC = 76;
    public static final int RGEM1PIC = 77;
    public static final int RGEM2PIC = 78;
    public static final int GGEM1PIC = 79;
    public static final int GGEM2PIC = 80;
    public static final int BGEM1PIC = 81;
    public static final int BGEM2PIC = 82;
    public static final int YGEM1PIC = 83;
    public static final int YGEM2PIC = 84;
    public static final int PGEM1PIC = 85;
    public static final int PGEM2PIC = 86;
    public static final int CHESTOBJPIC = 87;
    public static final int PSHOT1PIC = 88;
    public static final int PSHOT2PIC = 89;
    public static final int PSHOT_EXP1PIC = 90;
    public static final int PSHOT_EXP2PIC = 91;
    public static final int PSHOT_EXP3PIC = 92;
    public static final int RED_DEMON1PIC = 93;
    public static final int RED_DEMON2PIC = 94;
    public static final int RED_DEMON3PIC = 95;
    public static final int RED_DEMON4PIC = 96;
    public static final int RED_DEMONATTACK1PIC = 97;
    public static final int RED_DEMONATTACK2PIC = 98;
    public static final int RED_DEMONATTACK3PIC = 99;
    public static final int RED_DEMONOUCHPIC = 100;
    public static final int RED_DEMONDIE1PIC = 101;
    public static final int RED_DEMONDIE2PIC = 102;
    public static final int RED_DEMONDIE3PIC = 103;
    public static final int MAGE1PIC = 104;
    public static final int MAGE2PIC = 105;
    public static final int MAGEOUCHPIC = 106;
    public static final int MAGEATTACKPIC = 107;
    public static final int MAGEDIE1PIC = 108;
    public static final int MAGEDIE2PIC = 109;
    public static final int BAT1PIC = 110;
    public static final int BAT2PIC = 111;
    public static final int BAT3PIC = 112;
    public static final int BAT4PIC = 113;
    public static final int BATDIE1PIC = 114;
    public static final int BATDIE2PIC = 115;
    public static final int GREL1PIC = 116;
    public static final int GREL2PIC = 117;
    public static final int GRELATTACKPIC = 118;
    public static final int GRELHITPIC = 119;
    public static final int GRELDIE1PIC = 120;
    public static final int GRELDIE2PIC = 121;
    public static final int GRELDIE3PIC = 122;
    public static final int GRELDIE4PIC = 123;
    public static final int GRELDIE5PIC = 124;
    public static final int GRELDIE6PIC = 125;
    public static final int SKULL_SHOTPIC = 126;
    public static final int GODESS_WALK1PIC = 127;
    public static final int GODESS_WALK2PIC = 128;
    public static final int GODESS_WALK3PIC = 129;
    public static final int GODESS_ATTACK1PIC = 130;
    public static final int GODESS_ATTACK2PIC = 131;
    public static final int GODESS_ATTACK3PIC = 132;
    public static final int GODESS_STATUEPIC = 133;
    public static final int GODESS_OUCHPIC = 134;
    public static final int GODESS_DEATH1PIC = 135;
    public static final int GODESS_DEATH2PIC = 136;
    public static final int ANT_EGG1PIC = 137;
    public static final int ANT_EGG2PIC = 138;
    public static final int ANT_WALK1PIC = 139;
    public static final int ANT_WALK2PIC = 140;
    public static final int ANT_WALK3PIC = 141;
    public static final int ANT_ATTACKPIC = 142;
    public static final int ANT_DEATH1PIC = 143;
    public static final int ANT_DEATH2PIC = 144;
    public static final int ANT_DEATH3PIC = 145;
    public static final int FATDEMON_WALK1PIC = 146;
    public static final int FATDEMON_WALK2PIC = 147;
    public static final int FATDEMON_WALK3PIC = 148;
    public static final int FATDEMON_WALK4PIC = 149;
    public static final int FATDEMON_ATTACK1PIC = 150;
    public static final int FATDEMON_ATTACK2PIC = 151;
    public static final int FATDEMON_OUCHPIC = 152;
    public static final int FATDEMON_BLOWUP1PIC = 153;
    public static final int FATDEMON_BLOWUP2PIC = 154;
    public static final int FATDEMON_BLOWUP3PIC = 155;
    public static final int FATDEMON_EXPLODEPIC = 156;
    public static final int FATDEMON_FEETPIC = 157;
    public static final int SUCCUBUS_WALK1PIC = 158;
    public static final int SUCCUBUS_WALK2PIC = 159;
    public static final int SUCCUBUS_WALK3PIC = 160;
    public static final int SUCCUBUS_WALK4PIC = 161;
    public static final int SUCCUBUS_ATTACK1PIC = 162;
    public static final int SUCCUBUS_ATTACK2PIC = 163;
    public static final int SUCCUBUS_OUCHPIC = 164;
    public static final int SUCCUBUS_DEATH1PIC = 165;
    public static final int SUCCUBUS_DEATH2PIC = 166;
    public static final int SUCCUBUS_SHOT1PIC = 167;
    public static final int TREE_IDLEPIC = 168;
    public static final int TREE_AWAKENINGPIC = 169;
    public static final int TREE_WALK1PIC = 170;
    public static final int TREE_WALK2PIC = 171;
    public static final int TREE_ATTACK1PIC = 172;
    public static final int TREE_ATTACK2PIC = 173;
    public static final int TREE_ATTACK3PIC = 174;
    public static final int TREE_DEATH1PIC = 175;
    public static final int TREE_DEATH2PIC = 176;
    public static final int TREE_DEATH3PIC = 177;
    public static final int DRAGON_BUBBLES1PIC = 178;
    public static final int DRAGON_BUBBLES2PIC = 179;
    public static final int DRAGON_EYESPIC = 180;
    public static final int DRAGON_RISE1PIC = 181;
    public static final int DRAGON_RISE2PIC = 182;
    public static final int DRAGON_WALK1PIC = 183;
    public static final int DRAGON_WALK2PIC = 184;
    public static final int DRAGON_WALK3PIC = 185;
    public static final int DRAGON_WALK4PIC = 186;
    public static final int DRAGON_ATTACK1PIC = 187;
    public static final int DRAGON_ATTACK2PIC = 188;
    public static final int DRAGON_ATTACK3PIC = 189;
    public static final int DRAGON_OUCHPIC = 190;
    public static final int DRAGON_DEATH1PIC = 191;
    public static final int DRAGON_DEATH2PIC = 192;
    public static final int DRAGON_DEATH3PIC = 193;
    public static final int BUNNY_LEFT1PIC = 194;
    public static final int BUNNY_LEFT2PIC = 195;
    public static final int BUNNY_RIGHT1PIC = 196;
    public static final int BUNNY_RIGHT2PIC = 197;
    public static final int BUNNY_META1PIC = 198;
    public static final int BUNNY_META2PIC = 199;
    public static final int BUNNY_WALK1PIC = 200;
    public static final int BUNNY_WALK2PIC = 201;
    public static final int BUNNY_OUCHPIC = 202;
    public static final int BUNNY_DEATH1PIC = 203;
    public static final int BUNNY_DEATH2PIC = 204;
    public static final int ARCH1PIC = 205;
    public static final int ARCH2PIC = 206;
    public static final int ARCH3PIC = 207;
    public static final int ARCH4PIC = 208;
    public static final int ARCH5PIC = 209;
    public static final int ARCH6PIC = 210;
    public static final int ARCH7PIC = 211;
    public static final int ARCH8PIC = 212;
    public static final int ARCH9PIC = 213;
    public static final int ARCH10PIC = 214;
    public static final int ARCH11PIC = 215;
    public static final int ARCH12PIC = 216;
    public static final int ARCH13PIC = 217;
    public static final int ANT_HILLPIC = 218;
    public static final int COLUMNPIC = 219;
    public static final int SULPHUR_GAS_1PIC = 220;
    public static final int SULPHUR_GAS_2PIC = 221;
    public static final int SULPHUR_GAS_3PIC = 222;
    public static final int FIRE_POT_1PIC = 223;
    public static final int FIRE_POT_2PIC = 224;
    public static final int SKEL_HANGPIC = 225;
    public static final int FORCE_FIELD_1PIC = 226;
    public static final int FORCE_FIELD_2PIC = 227;
    public static final int FORCE_FIELD_3PIC = 228;
    public static final int FORCE_FIELD_4PIC = 229;
    public static final int WFOUNTAINPIC = 230;
    public static final int FIRSTWALLPIC = 231;
    public static final int CRYSTAL_LIGHT_1PIC = 232;
    public static final int CRYSTAL_LIGHT_2PIC = 233;
    public static final int CRYSTAL_LIGHT_3PIC = 234;
    public static final int CRYSTAL_LIGHT_4PIC = 235;
    public static final int CRYSTAL_DARK_1PIC = 236;
    public static final int CRYSTAL_DARK_2PIC = 237;
    public static final int CRYSTAL_DARK_3PIC = 238;
    public static final int CRYSTAL_DARK_4PIC = 239;
    public static final int FIRE_WALL_1PIC = 240;
    public static final int FIRE_WALL_2PIC = 241;
    public static final int FIRE_WALL_3PIC = 242;
    public static final int FIRE_WALL_4PIC = 243;
    public static final int BRN_STONE_GATEPIC = 244;
    public static final int BRN_STONE_WALL_1PIC = 245;
    public static final int BRN_STONE_WALL_2PIC = 246;
    public static final int KUDZU_LIGHT_WALLPIC = 247;
    public static final int KUDZU_DARK_WALLPIC = 248;
    public static final int HEDGE_WALLPIC = 249;
    public static final int HEDGE_EYESPIC = 250;
    public static final int BRN_WINDOW_LIGHTPIC = 251;
    public static final int ALTAR_LEFTPIC = 252;
    public static final int ALTAR_RIGHTPIC = 253;
    public static final int GRAY_LIGHT_WALLPIC = 254;
    public static final int GRAY_DARK_WALLPIC = 255;
    public static final int GRAY_LIGHT_SIGNPIC = 256;
    public static final int GRAY_DARK_SIGNPIC = 257;
    public static final int MANICLE_LIGHT_BLOODYPIC = 258;
    public static final int MANICLE_DARK_BLOODYPIC = 259;
    public static final int LIGHT_CURTAIN_WINDOWPIC = 260;
    public static final int LIGHT_CURTAIN_WALLPIC = 261;
    public static final int DARK_CURTAIN_WINDOWPIC = 262;
    public static final int DARK_CURTAIN_WALLPIC = 263;
    public static final int BRN_LIGHT_SIGNPIC = 264;
    public static final int BRN_DARK_SIGNPIC = 265;
    public static final int LIGHT_STONE_WALLPIC = 266;
    public static final int DARK_STONE_WALLPIC = 267;
    public static final int BRN_FLAGSTONE_LIGHT_2PIC = 268;
    public static final int BRN_FLAGSTONE_DARK_2PIC = 269;
    public static final int RUST_METAL_LIGHTPIC = 270;
    public static final int RUST_METAL_DARKPIC = 271;
    public static final int GRAY_METAL_LIGHTPIC = 272;
    public static final int GRAY_METAL_DARKPIC = 273;
    public static final int WEAK_STONE_LIGHTPIC = 274;
    public static final int WEAK_STONE_DARKPIC = 275;
    public static final int WEAK_GRAY_RFGSTN_LIGHTPIC = 276;
    public static final int WEAK_GRAY_RFGSTN_DARKPIC = 277;
    public static final int WEAK_CRYSTAL_LIGHTPIC = 278;
    public static final int WEAK_CRYSTAL_DARKPIC = 279;
    public static final int RED_MUD_LIGHTPIC = 280;
    public static final int BRN_MUD_DARKPIC = 281;
    public static final int RED_MUD_WEAK_LIGHTPIC = 282;
    public static final int BRN_MUD_WEAK_DARKPIC = 283;
    public static final int HORN_DOORPIC = 284;
    public static final int CLOSED_DOOR_1PIC = 285;
    public static final int DOOR_2PIC = 286;
    public static final int WATER_LIGHT_WEAK_1PIC = 287;
    public static final int WATER_LIGHT_WEAK_2PIC = 288;
    public static final int WATER_LIGHT_WEAK_3PIC = 289;
    public static final int WATER_DARK_WEAK_1PIC = 290;
    public static final int WATER_DARK_WEAK_2PIC = 291;
    public static final int WATER_DARK_WEAK_3PIC = 292;
    public static final int WATER_LIGHT_1PIC = 293;
    public static final int WATER_LIGHT_2PIC = 294;
    public static final int WATER_LIGHT_3PIC = 295;
    public static final int WATER_DARK_1PIC = 296;
    public static final int WATER_DARK_2PIC = 297;
    public static final int WATER_DARK_3PIC = 298;
    public static final int TROLL_LIGHT_STONEPIC = 299;
    public static final int TROLL_DARK_STONEPIC = 300;
    public static final int TROLL_BLOODY_LT_STONEPIC = 301;
    public static final int TROLL_BLOODY_DK_STONEPIC = 302;
    public static final int LIGHT_BREATH_1PIC = 303;
    public static final int LIGHT_BREATH_2PIC = 304;
    public static final int LIGHT_BREATH_3PIC = 305;
    public static final int DARK_BREATH_1PIC = 306;
    public static final int DARK_BREATH_2PIC = 307;
    public static final int DARK_BREATH_3PIC = 308;
    public static final int EXP_WALL_1PIC = 309;
    public static final int EXP_WALL_2PIC = 310;
    public static final int EXP_WALL_3PIC = 311;
    public static final int WATER_EXP_WALL_1PIC = 312;
    public static final int WATER_EXP_WALL_2PIC = 313;
    public static final int WATER_EXP_WALL_3PIC = 314;
    public static final int W_GEN_DOOR1PIC = 315;
    public static final int W_GEN_DOOR2PIC = 316;
    public static final int W_CRYSTAL_DOORPIC = 317;
    public static final int DMG_BRN_FSTN_LTPIC = 318;
    public static final int DMG_BRN_FSTN_DKPIC = 319;
    public static final int DMG_FIN_FSTN_LTPIC = 320;
    public static final int DMG_FIN_FSTN_DKPIC = 321;
    public static final int STEEL_DOOR1PIC = 322;
    public static final int STEEL_DOOR2PIC = 323;
    public static final int BRN_WINDOW_DARKPIC = 324;
    public static final int GRY_DOOR_LTPIC = 325;
    public static final int GRY_DOOR_DKPIC = 326;
    public static final int BRN_DOOR_LTPIC = 327;
    public static final int BRN_DOOR_DKPIC = 328;
    public static final int GRY_FGSTN_LTPIC = 329;
    public static final int GRY_FGSTN_DKPIC = 330;
    public static final int KUDZU_WEAK_LIGHTPIC = 331;
    public static final int KUDZU_WEAK_DARKPIC = 332;
    public static final int LT_SKEL1PIC = 333;
    public static final int DK_SKEL1PIC = 334;
    public static final int LT_SKEL2PIC = 335;
    public static final int DK_SKEL2PIC = 336;
    public static final int MANICLE_LIGHT_WALLPIC = 337;
    public static final int MANICLE_DARK_WALLPIC = 338;
    public static final int TAP_1PIC = 339;
    public static final int TAP_2PIC = 340;
    public static final int TAP_3PIC = 341;
    public static final int TAP_4PIC = 342;
    public static final int TAP_5PIC = 343;
    public static final int FINALWALLPIC = 344;
    public static final int WATER_DOOR1_PIC = 345;
    public static final int WATER_DOOR2_PIC = 346;
    public static final int LASTWALLPIC = 347;
    public static final int HAND1PICM = 348;
    public static final int NORTHICONSPR = 349;
    public static final int FIRSTTILESIZE8 = 350;
    public static final int FIRSTTILESIZE8MASKED = 351;
    public static final int FIRSTTILESIZE16 = 352;
    public static final int LASTTILESIZE16 = 566;
    public static final int FIRSTTILESIZE16MASKED = 569;
    public static final int LASTTILESIZE16MASKED = 639;
    public static final int LEVEL1TEXT = 640;
    public static final int LEVEL2TEXT = 641;
    public static final int LEVEL3TEXT = 642;
    public static final int LEVEL4TEXT = 643;
    public static final int LEVEL5TEXT = 644;
    public static final int LEVEL6TEXT = 645;
    public static final int LEVEL7TEXT = 646;
    public static final int LEVEL8TEXT = 647;
    public static final int LEVEL9TEXT = 648;
    public static final int LEVEL10TEXT = 649;
    public static final int LEVEL11TEXT = 650;
    public static final int LEVEL12TEXT = 651;
    public static final int LEVEL13TEXT = 652;
    public static final int LEVEL14TEXT = 653;
    public static final int LEVEL15TEXT = 654;
    public static final int LEVEL16TEXT = 655;
    public static final int LEVEL17TEXT = 656;
    public static final int PIRACY = 657;
    public static final int ENUMEND = 658;

    public static final Huffman.HuffmanNode[] DICTIONARY_EGA_GRAPH_ARMAGEDDON = createDict_EGA_GRAPH_ARMAGEDDON();
    public static final int[] OFFSETS_EGA_GRAPH_ARMAGEDDON = {
            0, 709, 716, 732, 1913, 13792, 20084, 20767, 20776, 21382, 21986, 22648,
            23337, 23957, 24382, 24445, 24504, 24559, 24615, 24671, 24682, 24693, 24704, 25664,
            26607, 27552, 28531, 29456, 30315, 31234, 32319, 33395, 34094, 34811, 35556, 36301,
            37488, 38732, 39927, 41133, 42026, 42920, 43823, 44619, 45253, 46048, 46690, 47218,
            48023, 48323, 48605, 49144, 49783, 50516, 51333, 52127, 52920, 53718, 54511, 55229,
            55983, 56926, 57654, 57948, 58241, 58531, 58823, 59122, 59412, 59841, 60270, 60889,
            61568, 61941, 62195, 62463, 62718, 62985, 63211, 63438, 63663, 63889, 64117, 64346,
            64585, 64822, 65057, 65291, 66019, 66319, 66601, 67110, 67667, 68126, 69224, 70236,
            71334, 72373, 73569, 74782, 75924, 77053, 78404, 79435, 80208, 80981, 81748, 82227,
            82859, 83266, 83672, 84100, 84564, 84991, 85417, 85820, 86173, 87318, 88457, 89252,
            90083, 90814, 91367, 91945, 92546, 93113, 93589, 93930, 95074, 96202, 97324, 98546,
            99727, 100847, 102239, 103295, 104328, 105066, 105684, 106568, 107383, 108209, 109046, 109837,
            110705, 111306, 111906, 112975, 114052, 115071, 116094, 117109, 118083, 119034, 120161, 121307,
            122444, 124019, 124930, 125808, 126735, 127597, 128524, 129478, 130414, 131298, 132254, 132896,
            133289, 134358, 135470, 136572, 137676, 138744, 139837, 140928, 142067, 143159, 144198, 144515,
            145010, 145478, 146218, 147342, 148196, 149065, 149845, 150709, 151768, 152912, 154094, 155062,
            155836, 156571, 157216, 157636, 158100, 158521, 158982, 159660, 160477, 161313, 162134, 163097,
            163964, 164557, 165365, 166303, 166967, 167667, 168735, 169594, 171150, 172399, 173036, 174264,
            175251, 176212, 177281, 178022, 178599, 179131, 179667, 180197, 181006, 181820, 182728, 184075,
            185399, 186689, 188063, 188856, 188870, 190764, 192664, 194564, 196462, 197874, 199291, 200705,
            202119, 203146, 204104, 205077, 206075, 207626, 208432, 209110, 210416, 211384, 212663, 213950,
            214713, 216249, 217828, 218988, 219908, 221228, 222293, 223445, 224379, 225647, 226498, 227468,
            228106, 229220, 230065, 231593, 232719, 233617, 234383, 235615, 236540, 237715, 238544, 240142,
            241395, 242712, 243658, 245660, 247273, 248371, 249932, 251202, 252770, 254402, 255956, 257263,
            258459, 259682, 260929, 261892, 262870, 263871, 264882, 265910, 266958, 267823, 268700, 269594,
            270760, 271753, 273185, 274328, 275278, 276221, 277171, 277878, 278579, 279284, 280124, 281041,
            281919, 282903, 283928, 284813, 286252, 287624, 288768, 289704, 290469, 291459, 292286, 293835,
            295179, 295821, 297019, 298120, 299429, 300607, 301941, 302974, 304204, 305116, 306519, 307752,
            309161, 310403, 311380, 312210, 313465, 314628, 316275, 317688, 319319, 320314, 321589, 322909,
            322925, 324435, 324467, 325759, 326070, 326087, 326227, 326364, 326502, 326641, 326716, 326790,
            326864, 326940, 327064, 327129, 327239, 327348, 327426, 327502, 327616, 327688, 327819, 327928,
            328034, 328148, 328235, 328332, 328444, 328526, 328634, 328749, 328854, 328957, 329037, 329129,
            329206, 329298, 329389, 329508, 329591, 329701, 329786, 329935, 330011, 330136, 330223, 330321,
            330455, 330576, 330685, 330803, 330919, 331037, 331143, 331240, 331336, 331432, 331522, 331614,
            331706, 331799, 331891, 331985, 332075, 332166, 332259, 332364, 332469, 332576, 332677, 332801,
            332908, 333024, 333116, 333245, 333355, 333456, 333566, 333684, 333812, 333912, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, 334012, 334058, 334139, 334222, 334291, 334379, 334452, 334522,
            334598, 334686, 334764, 334835, 334921, 334988, 335077, 335166, 335253, 335330, 335416, 335497,
            335569, 335633, 335720, 335802, 335892, 335979, 336054, 336124, 336170, 336216, 336262, 336308,
            336354, 336400, 336446, -1, -1, 336496, 336638, 336763, 336904, 337038, 337150, 337262,
            337376, 337474, 337577, 337671, 337773, 337802, 337831, 337860, 337889, 337918, 337947, 338083,
            338229, 338346, 338480, 338581, 338719, 338829, 338877, 338997, 339078, 339201, 339230, 339321,
            339461, 339600, 339734, 339873, 340007, 340112, 340227, 340349, 340445, 340570, 340688, 340812,
            340949, 341084, 341207, 341344, 341470, 341499, 341600, 341680, 341837, 341953, 342004, 342129,
            342229, 342380, 342500, 342595, 342761, 342841, 342912, 342981, 343109, 343216, 343300, 343409,
            343538, 343642, 343724, 343831, 343924, 344389, 344807, 345415, 345903, 346563, 346928, 347267,
            347670, 348106, 348660, 349065, 349400, 349761, 350165, 350715, 351200, 351629, 355832
    };
    public static final EgaGraph.EgaGraphStaticData EGA_GRAPH_ARMAGEDDON =
            new EgaGraph.EgaGraphStaticData("EGAGRAPH.ARM", OFFSETS_EGA_GRAPH_ARMAGEDDON, DICTIONARY_EGA_GRAPH_ARMAGEDDON, FINALEPIC, FIRSTSCALEPIC, FIRSTWALLPIC, HAND1PICM, NORTHICONSPR, FIRSTTILESIZE8, FIRSTTILESIZE8MASKED, FIRSTTILESIZE16, LASTTILESIZE16, FIRSTTILESIZE16MASKED, LASTTILESIZE16MASKED, LEVEL1TEXT, LEVEL17TEXT, HAND1PICM);

    private static Huffman.HuffmanNode[] createDict_EGA_GRAPH_ARMAGEDDON() {
        return new Huffman.HuffmanNode[] {
                new Huffman.HuffmanNode(173, 182), new Huffman.HuffmanNode(150, 77), new Huffman.HuffmanNode(154, 165), new Huffman.HuffmanNode(169, 178),
                new Huffman.HuffmanNode(210, 218), new Huffman.HuffmanNode(86, 172), new Huffman.HuffmanNode(139, 45), new Huffman.HuffmanNode(73, 90),
                new Huffman.HuffmanNode(89, 186), new Huffman.HuffmanNode(202, 157), new Huffman.HuffmanNode(256, 177), new Huffman.HuffmanNode(181, 106),
                new Huffman.HuffmanNode(137, 147), new Huffman.HuffmanNode(69, 53), new Huffman.HuffmanNode(138, 82), new Huffman.HuffmanNode(91, 180),
                new Huffman.HuffmanNode(146, 107), new Huffman.HuffmanNode(54, 185), new Huffman.HuffmanNode(213, 141), new Huffman.HuffmanNode(43, 257),
                new Huffman.HuffmanNode(212, 205), new Huffman.HuffmanNode(41, 148), new Huffman.HuffmanNode(171, 75), new Huffman.HuffmanNode(83, 153),
                new Huffman.HuffmanNode(201, 81), new Huffman.HuffmanNode(162, 155), new Huffman.HuffmanNode(203, 149), new Huffman.HuffmanNode(37, 109),
                new Huffman.HuffmanNode(58, 258), new Huffman.HuffmanNode(209, 217), new Huffman.HuffmanNode(166, 259), new Huffman.HuffmanNode(164, 211),
                new Huffman.HuffmanNode(163, 189), new Huffman.HuffmanNode(133, 38), new Huffman.HuffmanNode(197, 174), new Huffman.HuffmanNode(233, 260),
                new Huffman.HuffmanNode(117, 78), new Huffman.HuffmanNode(70, 158), new Huffman.HuffmanNode(145, 161), new Huffman.HuffmanNode(93, 50),
                new Huffman.HuffmanNode(261, 74), new Huffman.HuffmanNode(179, 234), new Huffman.HuffmanNode(52, 118), new Huffman.HuffmanNode(262, 44),
                new Huffman.HuffmanNode(98, 263), new Huffman.HuffmanNode(57, 183), new Huffman.HuffmanNode(167, 264), new Huffman.HuffmanNode(26, 87),
                new Huffman.HuffmanNode(94, 265), new Huffman.HuffmanNode(46, 221), new Huffman.HuffmanNode(237, 266), new Huffman.HuffmanNode(229, 84),
                new Huffman.HuffmanNode(267, 268), new Huffman.HuffmanNode(156, 269), new Huffman.HuffmanNode(61, 142), new Huffman.HuffmanNode(151, 206),
                new Huffman.HuffmanNode(66, 49), new Huffman.HuffmanNode(59, 270), new Huffman.HuffmanNode(105, 113), new Huffman.HuffmanNode(271, 76),
                new Huffman.HuffmanNode(272, 68), new Huffman.HuffmanNode(273, 274), new Huffman.HuffmanNode(275, 187), new Huffman.HuffmanNode(276, 215),
                new Huffman.HuffmanNode(100, 196), new Huffman.HuffmanNode(222, 277), new Huffman.HuffmanNode(278, 236), new Huffman.HuffmanNode(235, 42),
                new Huffman.HuffmanNode(198, 35), new Huffman.HuffmanNode(194, 29), new Huffman.HuffmanNode(279, 280), new Huffman.HuffmanNode(34, 121),
                new Huffman.HuffmanNode(281, 282), new Huffman.HuffmanNode(226, 283), new Huffman.HuffmanNode(39, 140), new Huffman.HuffmanNode(125, 170),
                new Huffman.HuffmanNode(102, 230), new Huffman.HuffmanNode(284, 99), new Huffman.HuffmanNode(27, 285), new Huffman.HuffmanNode(219, 33),
                new Huffman.HuffmanNode(51, 228), new Huffman.HuffmanNode(286, 287), new Huffman.HuffmanNode(92, 55), new Huffman.HuffmanNode(18, 288),
                new Huffman.HuffmanNode(190, 36), new Huffman.HuffmanNode(214, 289), new Huffman.HuffmanNode(290, 291), new Huffman.HuffmanNode(152, 292),
                new Huffman.HuffmanNode(216, 67), new Huffman.HuffmanNode(293, 294), new Huffman.HuffmanNode(110, 242), new Huffman.HuffmanNode(119, 134),
                new Huffman.HuffmanNode(295, 184), new Huffman.HuffmanNode(88, 296), new Huffman.HuffmanNode(114, 297), new Huffman.HuffmanNode(22, 71),
                new Huffman.HuffmanNode(72, 19), new Huffman.HuffmanNode(298, 299), new Huffman.HuffmanNode(238, 25), new Huffman.HuffmanNode(116, 246),
                new Huffman.HuffmanNode(104, 300), new Huffman.HuffmanNode(200, 204), new Huffman.HuffmanNode(65, 108), new Huffman.HuffmanNode(130, 132),
                new Huffman.HuffmanNode(123, 175), new Huffman.HuffmanNode(301, 220), new Huffman.HuffmanNode(168, 302), new Huffman.HuffmanNode(245, 303),
                new Huffman.HuffmanNode(188, 304), new Huffman.HuffmanNode(305, 306), new Huffman.HuffmanNode(307, 85), new Huffman.HuffmanNode(21, 308),
                new Huffman.HuffmanNode(232, 309), new Huffman.HuffmanNode(17, 176), new Huffman.HuffmanNode(79, 310), new Huffman.HuffmanNode(101, 40),
                new Huffman.HuffmanNode(136, 311), new Huffman.HuffmanNode(244, 312), new Huffman.HuffmanNode(313, 314), new Huffman.HuffmanNode(315, 208),
                new Huffman.HuffmanNode(316, 47), new Huffman.HuffmanNode(144, 317), new Huffman.HuffmanNode(103, 115), new Huffman.HuffmanNode(23, 318),
                new Huffman.HuffmanNode(319, 320), new Huffman.HuffmanNode(321, 20), new Huffman.HuffmanNode(322, 97), new Huffman.HuffmanNode(95, 323),
                new Huffman.HuffmanNode(324, 325), new Huffman.HuffmanNode(250, 326), new Huffman.HuffmanNode(327, 328), new Huffman.HuffmanNode(225, 329),
                new Huffman.HuffmanNode(9, 330), new Huffman.HuffmanNode(331, 332), new Huffman.HuffmanNode(333, 334), new Huffman.HuffmanNode(80, 335),
                new Huffman.HuffmanNode(336, 337), new Huffman.HuffmanNode(30, 11), new Huffman.HuffmanNode(338, 339), new Huffman.HuffmanNode(340, 341),
                new Huffman.HuffmanNode(135, 342), new Huffman.HuffmanNode(343, 344), new Huffman.HuffmanNode(13, 345), new Huffman.HuffmanNode(346, 347),
                new Huffman.HuffmanNode(348, 62), new Huffman.HuffmanNode(349, 60), new Huffman.HuffmanNode(126, 350), new Huffman.HuffmanNode(227, 199),
                new Huffman.HuffmanNode(351, 352), new Huffman.HuffmanNode(353, 195), new Huffman.HuffmanNode(124, 354), new Huffman.HuffmanNode(355, 356),
                new Huffman.HuffmanNode(357, 358), new Huffman.HuffmanNode(160, 359), new Huffman.HuffmanNode(360, 361), new Huffman.HuffmanNode(120, 122),
                new Huffman.HuffmanNode(362, 363), new Huffman.HuffmanNode(364, 111), new Huffman.HuffmanNode(365, 193), new Huffman.HuffmanNode(241, 10),
                new Huffman.HuffmanNode(28, 366), new Huffman.HuffmanNode(143, 367), new Huffman.HuffmanNode(368, 369), new Huffman.HuffmanNode(56, 370),
                new Huffman.HuffmanNode(371, 372), new Huffman.HuffmanNode(373, 14), new Huffman.HuffmanNode(374, 375), new Huffman.HuffmanNode(376, 129),
                new Huffman.HuffmanNode(377, 378), new Huffman.HuffmanNode(5, 379), new Huffman.HuffmanNode(380, 131), new Huffman.HuffmanNode(231, 381),
                new Huffman.HuffmanNode(382, 383), new Huffman.HuffmanNode(384, 385), new Huffman.HuffmanNode(243, 207), new Huffman.HuffmanNode(386, 387),
                new Huffman.HuffmanNode(388, 389), new Huffman.HuffmanNode(390, 391), new Huffman.HuffmanNode(249, 392), new Huffman.HuffmanNode(393, 394),
                new Huffman.HuffmanNode(112, 395), new Huffman.HuffmanNode(396, 159), new Huffman.HuffmanNode(397, 398), new Huffman.HuffmanNode(24, 399),
                new Huffman.HuffmanNode(400, 401), new Huffman.HuffmanNode(402, 403), new Huffman.HuffmanNode(12, 404), new Huffman.HuffmanNode(48, 405),
                new Huffman.HuffmanNode(406, 407), new Huffman.HuffmanNode(408, 409), new Huffman.HuffmanNode(410, 411), new Huffman.HuffmanNode(412, 251),
                new Huffman.HuffmanNode(96, 413), new Huffman.HuffmanNode(6, 247), new Huffman.HuffmanNode(239, 414), new Huffman.HuffmanNode(415, 416),
                new Huffman.HuffmanNode(417, 418), new Huffman.HuffmanNode(419, 420), new Huffman.HuffmanNode(253, 421), new Huffman.HuffmanNode(422, 423),
                new Huffman.HuffmanNode(424, 191), new Huffman.HuffmanNode(425, 223), new Huffman.HuffmanNode(426, 427), new Huffman.HuffmanNode(428, 429),
                new Huffman.HuffmanNode(430, 431), new Huffman.HuffmanNode(432, 433), new Huffman.HuffmanNode(434, 16), new Huffman.HuffmanNode(435, 436),
                new Huffman.HuffmanNode(437, 438), new Huffman.HuffmanNode(8, 439), new Huffman.HuffmanNode(440, 441), new Huffman.HuffmanNode(442, 443),
                new Huffman.HuffmanNode(444, 2), new Huffman.HuffmanNode(4, 445), new Huffman.HuffmanNode(446, 447), new Huffman.HuffmanNode(448, 449),
                new Huffman.HuffmanNode(450, 451), new Huffman.HuffmanNode(248, 31), new Huffman.HuffmanNode(15, 64), new Huffman.HuffmanNode(452, 240),
                new Huffman.HuffmanNode(453, 454), new Huffman.HuffmanNode(252, 32), new Huffman.HuffmanNode(63, 455), new Huffman.HuffmanNode(224, 456),
                new Huffman.HuffmanNode(7, 457), new Huffman.HuffmanNode(458, 459), new Huffman.HuffmanNode(460, 3), new Huffman.HuffmanNode(461, 192),
                new Huffman.HuffmanNode(462, 463), new Huffman.HuffmanNode(464, 254), new Huffman.HuffmanNode(465, 127), new Huffman.HuffmanNode(466, 467),
                new Huffman.HuffmanNode(468, 469), new Huffman.HuffmanNode(470, 471), new Huffman.HuffmanNode(472, 473), new Huffman.HuffmanNode(474, 475),
                new Huffman.HuffmanNode(1, 476), new Huffman.HuffmanNode(128, 477), new Huffman.HuffmanNode(478, 479), new Huffman.HuffmanNode(480, 481),
                new Huffman.HuffmanNode(482, 483), new Huffman.HuffmanNode(484, 485), new Huffman.HuffmanNode(486, 487), new Huffman.HuffmanNode(488, 489),
                new Huffman.HuffmanNode(490, 491), new Huffman.HuffmanNode(492, 493), new Huffman.HuffmanNode(494, 495), new Huffman.HuffmanNode(496, 497),
                new Huffman.HuffmanNode(498, 499), new Huffman.HuffmanNode(500, 501), new Huffman.HuffmanNode(502, 503), new Huffman.HuffmanNode(504, 505),
                new Huffman.HuffmanNode(506, 255), new Huffman.HuffmanNode(507, 508), new Huffman.HuffmanNode(0, 509), new Huffman.HuffmanNode(0, 0)
        };
    }

    private EgaGraphArmageddon() {}
}
