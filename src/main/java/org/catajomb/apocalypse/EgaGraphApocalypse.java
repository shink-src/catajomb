package org.catajomb.apocalypse;

import org.catajomb.engine.EgaGraph;
import org.catajomb.engine.Huffman;

/**
 * Static EGA graphics dictionary and offset tables for EgaGraphApocalypse.
 */
public final class EgaGraphApocalypse {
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
    public static final int FIRSTSCALEPIC = 20;
    public static final int EYESTALKUNDER1PIC = 21;
    public static final int EYESTALKUNDER2PIC = 22;
    public static final int EYESTALKUNDER3PIC = 23;
    public static final int EYESTALKUNDER4PIC = 24;
    public static final int EYESTALKUNDER5PIC = 25;
    public static final int EYESTALKRISE1PIC = 26;
    public static final int EYESTALKRISE2PIC = 27;
    public static final int EYESTALKWALK1PIC = 28;
    public static final int EYESTALKWALK2PIC = 29;
    public static final int EYESTALKATTACKPIC = 30;
    public static final int EYESTALKDEATH1PIC = 31;
    public static final int EYESTALKDEATH2PIC = 32;
    public static final int EYESTALKDEATH3PIC = 33;
    public static final int EYESTALKDEATH4PIC = 34;
    public static final int EYESTALKDEATH5PIC = 35;
    public static final int BLOB_SHOT1PIC = 36;
    public static final int BLOBGND1PIC = 37;
    public static final int BLOBGND2PIC = 38;
    public static final int BLOBRISE1PIC = 39;
    public static final int BLOBRISE2PIC = 40;
    public static final int BLOBWALK1PIC = 41;
    public static final int BLOB_SHOT2PIC = 42;
    public static final int BLOBWALK2PIC = 43;
    public static final int BLOBWALK3PIC = 44;
    public static final int BLOBDEATH1PIC = 45;
    public static final int BLOBDEATH2PIC = 46;
    public static final int BLOBDEATH3PIC = 47;
    public static final int POTIONOBJPIC = 48;
    public static final int RKEYOBJPIC = 49;
    public static final int YKEYOBJPIC = 50;
    public static final int GKEYOBJPIC = 51;
    public static final int BKEYOBJPIC = 52;
    public static final int RGEM1PIC = 53;
    public static final int GGEM1PIC = 54;
    public static final int BGEM1PIC = 55;
    public static final int YGEM1PIC = 56;
    public static final int PGEM1PIC = 57;
    public static final int CHESTOBJPIC = 58;
    public static final int PSHOT1PIC = 59;
    public static final int PSHOT2PIC = 60;
    public static final int PSHOT_EXP1PIC = 61;
    public static final int PSHOT_EXP2PIC = 62;
    public static final int PSHOT_EXP3PIC = 63;
    public static final int HEADPIC = 64;
    public static final int BOLTOBJPIC = 65;
    public static final int BOLT2OBJPIC = 66;
    public static final int BOLT3OBJPIC = 67;
    public static final int NUKEOBJPIC = 68;
    public static final int NUKE2OBJPIC = 69;
    public static final int NUKE3OBJPIC = 70;
    public static final int TIMEOBJ1PIC = 71;
    public static final int TIMEOBJ2PIC = 72;
    public static final int COLUMN5PIC = 73;
    public static final int COLUMN1PIC = 74;
    public static final int FFIRE_POTPIC = 75;
    public static final int COLUMN2PIC = 76;
    public static final int COLUMN3PIC = 77;
    public static final int COLUMN4PIC = 78;
    public static final int OFIRE_POT1PIC = 79;
    public static final int OFIRE_POT2PIC = 80;
    public static final int TOMB1PIC = 81;
    public static final int TOMB2PIC = 82;
    public static final int O_WATER_CHEST1PIC = 83;
    public static final int O_WATER_CHEST2PIC = 84;
    public static final int O_WATER_CHEST3PIC = 85;
    public static final int OLD_CHESTPIC = 86;
    public static final int EYE_WALK1PIC = 87;
    public static final int EYE_WALK2PIC = 88;
    public static final int EYE_WALK3PIC = 89;
    public static final int EYE_OUCH1PIC = 90;
    public static final int EYE_OUCH2PIC = 91;
    public static final int EYE_DEATH1PIC = 92;
    public static final int EYE_DEATH2PIC = 93;
    public static final int EYE_DEATH3PIC = 94;
    public static final int EYE_DEATH4PIC = 95;
    public static final int EYE_SHOT1PIC = 96;
    public static final int EYE_SHOT2PIC = 97;
    public static final int FMAGEWALK1PIC = 98;
    public static final int FMAGEWALK2PIC = 99;
    public static final int FMAGEWALK3PIC = 100;
    public static final int FMAGEATTACK1PIC = 101;
    public static final int FMAGEATTACK2PIC = 102;
    public static final int FMAGEDEATH1PIC = 103;
    public static final int FMAGEDEATH2PIC = 104;
    public static final int FMAGEDEATH3PIC = 105;
    public static final int FMAGESHOT1PIC = 106;
    public static final int FMAGESHOT2PIC = 107;
    public static final int FORCE_FIELD_1PIC = 108;
    public static final int FORCE_FIELD_2PIC = 109;
    public static final int FORCE_FIELD_3PIC = 110;
    public static final int FORCE_FIELD_4PIC = 111;
    public static final int ROBOTANKWALK1PIC = 112;
    public static final int ROBOTANKWALK2PIC = 113;
    public static final int ROBOTANKWALK3PIC = 114;
    public static final int ROBOTANKWALK4PIC = 115;
    public static final int ROBOTANKOUCHPIC = 116;
    public static final int ROBOTANKATTACK1PIC = 117;
    public static final int ROBOTANKATTACK2PIC = 118;
    public static final int ROBOTANKDEATH1PIC = 119;
    public static final int ROBOTANKDEATH2PIC = 120;
    public static final int ROBOTANKDEATH3PIC = 121;
    public static final int ROBOTANKDEATH4PIC = 122;
    public static final int RAMBONEWALK1PIC = 123;
    public static final int RAMBONEWALK2PIC = 124;
    public static final int RAMBONEWALK3PIC = 125;
    public static final int RAMBONEWALK4PIC = 126;
    public static final int RAMBONEATTACK1PIC = 127;
    public static final int RAMBONEATTACK2PIC = 128;
    public static final int RAMBONEATTACK3PIC = 129;
    public static final int RAMBONEDEATH1PIC = 130;
    public static final int RAMBONEDEATH2PIC = 131;
    public static final int RAMBONEDEATH3PIC = 132;
    public static final int RAMBONESHOT1PIC = 133;
    public static final int RAMBONESHOT2PIC = 134;
    public static final int STOMPYWALK1PIC = 135;
    public static final int STOMPYWALK2PIC = 136;
    public static final int STOMPYWALK3PIC = 137;
    public static final int STOMPYWALK4PIC = 138;
    public static final int STOMPYATTACK1PIC = 139;
    public static final int STOMPYATTACK2PIC = 140;
    public static final int STOMPYDEATH1PIC = 141;
    public static final int STOMPYDEATH2PIC = 142;
    public static final int STOMPYDEATH3PIC = 143;
    public static final int STOMPYDEATH4PIC = 144;
    public static final int STOMPYSHOT1PIC = 145;
    public static final int STOMPYSHOT2PIC = 146;
    public static final int STOMPYSHOT3PIC = 147;
    public static final int STOMPYSHOT4PIC = 148;
    public static final int TROLL1PIC = 149;
    public static final int TROLL2PIC = 150;
    public static final int TROLL3PIC = 151;
    public static final int TROLL4PIC = 152;
    public static final int TROLLOUCHPIC = 153;
    public static final int TROLLATTACK1PIC = 154;
    public static final int TROLLATTACK2PIC = 155;
    public static final int TROLLDIE1PIC = 156;
    public static final int TROLLDIE2PIC = 157;
    public static final int TROLLDIE3PIC = 158;
    public static final int WIZARDWALK1PIC = 159;
    public static final int WIZARDWALK2PIC = 160;
    public static final int WIZARDWALK3PIC = 161;
    public static final int WIZARDWALK4PIC = 162;
    public static final int WIZARDDEATH4PIC = 163;
    public static final int WIZARD_SHOT1PIC = 164;
    public static final int WIZARD_SHOT2PIC = 165;
    public static final int WIZARDATTACK1PIC = 166;
    public static final int WIZARDATTACK2PIC = 167;
    public static final int WIZARDOUCHPIC = 168;
    public static final int WIZARDDEATH1PIC = 169;
    public static final int WIZARDDEATH2PIC = 170;
    public static final int WIZARDDEATH3PIC = 171;
    public static final int INVIS_FIZZ1PIC = 172;
    public static final int INVIS_FIZZ2PIC = 173;
    public static final int INVIS_DEATH1PIC = 174;
    public static final int INVIS_DEATH2PIC = 175;
    public static final int INVIS_DEATH3PIC = 176;
    public static final int INVIS_FIZZ3PIC = 177;
    public static final int BUG_WALK1PIC = 178;
    public static final int BUG_WALK2PIC = 179;
    public static final int BUG_WALK3PIC = 180;
    public static final int BUG_ATTACK1PIC = 181;
    public static final int BUG_ATTACK2PIC = 182;
    public static final int BUG_DEATH1PIC = 183;
    public static final int BUG_DEATH2PIC = 184;
    public static final int BUG_SHOT1PIC = 185;
    public static final int BUG_SHOT2PIC = 186;
    public static final int CYBORG1PIC = 187;
    public static final int CYBORG2PIC = 188;
    public static final int CYBORG3PIC = 189;
    public static final int CYBORG4PIC = 190;
    public static final int CYBORGATTACK1PIC = 191;
    public static final int CYBORGATTACK2PIC = 192;
    public static final int CYBORGATTACK3PIC = 193;
    public static final int CYBORGOUCHPIC = 194;
    public static final int CYBORGDIE1PIC = 195;
    public static final int CYBORGDIE2PIC = 196;
    public static final int GREL1PIC = 197;
    public static final int GREL2PIC = 198;
    public static final int GRELATTACKPIC = 199;
    public static final int GRELHITPIC = 200;
    public static final int GRELDIE1PIC = 201;
    public static final int GRELDIE2PIC = 202;
    public static final int GRELDIE3PIC = 203;
    public static final int GRELDIE4PIC = 204;
    public static final int GRELDIE5PIC = 205;
    public static final int GRELDIE6PIC = 206;
    public static final int SKULL_SHOTPIC = 207;
    public static final int RAYFLY1PIC = 208;
    public static final int RAYFLY2PIC = 209;
    public static final int RAYFLY3PIC = 210;
    public static final int RAYSHOT1PIC = 211;
    public static final int RAYSHOT2PIC = 212;
    public static final int RAYSHOOT1PIC = 213;
    public static final int RAYSHOOT2PIC = 214;
    public static final int RAYDEATH1PIC = 215;
    public static final int RAYDEATH2PIC = 216;
    public static final int RAYRISEPIC = 217;
    public static final int PORTAL1PIC = 218;
    public static final int PORTAL2PIC = 219;
    public static final int PORTAL3PIC = 220;
    public static final int PORTAL4PIC = 221;
    public static final int PORTAL5PIC = 222;
    public static final int PORTAL6PIC = 223;
    public static final int DEMON1PIC = 224;
    public static final int DEMON2PIC = 225;
    public static final int DEMON3PIC = 226;
    public static final int DEMON4PIC = 227;
    public static final int DEMONATTACK1PIC = 228;
    public static final int DEMONATTACK2PIC = 229;
    public static final int DEMONATTACK3PIC = 230;
    public static final int DEMONOUCHPIC = 231;
    public static final int DEMONDIE1PIC = 232;
    public static final int DEMONDIE2PIC = 233;
    public static final int DEMONDIE3PIC = 234;
    public static final int FIRSTWALLPIC = 235;
    public static final int NEMESISPIC = 236;
    public static final int ALTARLEFTPIC = 237;
    public static final int ALTARRIGHTPIC = 238;
    public static final int TEMPLEWALLLIGHTPIC = 239;
    public static final int TEMPLEWALLDARKPIC = 240;
    public static final int TORCHWALL1PIC = 241;
    public static final int TORCHWALL2PIC = 242;
    public static final int BRNBRKLIGHTPIC = 243;
    public static final int BRNBRKDARKPIC = 244;
    public static final int BRNBRKEMLIGHTPIC = 245;
    public static final int BRNBRKEMDARKPIC = 246;
    public static final int FIREWALL1PIC = 247;
    public static final int FIREWALL2PIC = 248;
    public static final int FIREWALL3PIC = 249;
    public static final int FIREWALL4PIC = 250;
    public static final int IRONGATEPIC = 251;
    public static final int BRNFLGLIGHTPIC = 252;
    public static final int BRNFLGDARKPIC = 253;
    public static final int BRNFLGVINELIGHTPIC = 254;
    public static final int BRNFLGVINEDARKPIC = 255;
    public static final int BRNFLGDMGLIGHTPIC = 256;
    public static final int BRNFLGDMGDARKPIC = 257;
    public static final int SPACEDMG1LIGHTPIC = 258;
    public static final int SPACEDMG1DARKPIC = 259;
    public static final int SPACEDMG2LIGHTPIC = 260;
    public static final int SPACEDMG2DARKPIC = 261;
    public static final int SPACE1LIGHTPIC = 262;
    public static final int SPACE1DARKPIC = 263;
    public static final int SPACE2LIGHTPIC = 264;
    public static final int SPACE2DARKPIC = 265;
    public static final int SPACE3LIGHTPIC = 266;
    public static final int SPACE3DARKPIC = 267;
    public static final int SPACE4LIGHTPIC = 268;
    public static final int SPACE4DARKPIC = 269;
    public static final int SPACE5LIGHTPIC = 270;
    public static final int SPACE5DARKPIC = 271;
    public static final int SPACE6LIGHTPIC = 272;
    public static final int SPACE6DARKPIC = 273;
    public static final int SPACE7LIGHTPIC = 274;
    public static final int SPACE7DARKPIC = 275;
    public static final int SPACE8LIGHTPIC = 276;
    public static final int SPACE8DARKPIC = 277;
    public static final int SPACE10LIGHTPIC = 278;
    public static final int SPACE10DARKPIC = 279;
    public static final int RUSTDOORLIGHTPIC = 280;
    public static final int RUSTDOORDARKPIC = 281;
    public static final int SPACE11LIGHTPIC = 282;
    public static final int SPACE11DARKPIC = 283;
    public static final int SPACE12LIGHTPIC = 284;
    public static final int SPACE12DARKPIC = 285;
    public static final int SPACE13LIGHTPIC = 286;
    public static final int SPACE13DARKPIC = 287;
    public static final int SPACE14LIGHTPIC = 288;
    public static final int SPACE14DARKPIC = 289;
    public static final int SPACEDMG5LIGHTPIC = 290;
    public static final int SPACEDMG5DARKPIC = 291;
    public static final int SPACEDMG6LIGHTPIC = 292;
    public static final int SPACEDMG6DARKPIC = 293;
    public static final int SPCDOOR1LIGHTPIC = 294;
    public static final int SPCDOOR1DARKPIC = 295;
    public static final int SPCDOOR2LIGHTPIC = 296;
    public static final int SPCDOOR2DARKPIC = 297;
    public static final int SPCDOOR3LIGHTPIC = 298;
    public static final int SPCDOOR3DARKPIC = 299;
    public static final int SPCDOOR4LIGHTPIC = 300;
    public static final int SPCDOOR4DARKPIC = 301;
    public static final int COLUMNSLIGHTPIC = 302;
    public static final int COLUMNSDARKPIC = 303;
    public static final int DEMONSTATUELIGHTPIC = 304;
    public static final int DEMONSTATUEDARKPIC = 305;
    public static final int TROLLSTATUELIGHTPIC = 306;
    public static final int TROLLSTATUEDARKPIC = 307;
    public static final int BRNDMGVINELIGHTPIC = 308;
    public static final int BRNDMGVINEDARKPIC = 309;
    public static final int HORNDOORPIC = 310;
    public static final int RUNEDOORPIC = 311;
    public static final int IRONDMGLIGHTPIC = 312;
    public static final int IRONDMGDARKPIC = 313;
    public static final int IRONLIGHTPIC = 314;
    public static final int IRONDARKPIC = 315;
    public static final int TROLLLIGHTPIC = 316;
    public static final int TROLLDARKPIC = 317;
    public static final int TROLLBLOODYLIGHTPIC = 318;
    public static final int TROLLBLOODYDARKPIC = 319;
    public static final int STONEDOORLIGHTPIC = 320;
    public static final int STONEDOORDARKPIC = 321;
    public static final int IRONWTR1LIGHTPIC = 322;
    public static final int IRONWTR2LIGHTPIC = 323;
    public static final int IRONWTR3LIGHTPIC = 324;
    public static final int IRONWTR1DARKPIC = 325;
    public static final int IRONWTR2DARKPIC = 326;
    public static final int IRONWTR3DARKPIC = 327;
    public static final int RUSTWTR1LIGHTPIC = 328;
    public static final int RUSTWTR2LIGHTPIC = 329;
    public static final int RUSTWTR3LIGHTPIC = 330;
    public static final int RUSTWTR1DARKPIC = 331;
    public static final int RUSTWTR2DARKPIC = 332;
    public static final int RUSTWTR3DARKPIC = 333;
    public static final int CEMETARYLIGHTPIC = 334;
    public static final int CEMETARYDARKPIC = 335;
    public static final int WGRATE1LIGHTPIC = 336;
    public static final int WGRATE2LIGHTPIC = 337;
    public static final int WGRATE3LIGHTPIC = 338;
    public static final int WGRATE1DARKPIC = 339;
    public static final int WGRATE2DARKPIC = 340;
    public static final int WGRATE3DARKPIC = 341;
    public static final int BWGRATE1PIC = 342;
    public static final int BWGRATE2PIC = 343;
    public static final int GWGRATE3PIC = 344;
    public static final int EGYPT2LIGHTPIC = 345;
    public static final int EGYPT3LIGHTPIC = 346;
    public static final int EGYPT2DARKPIC = 347;
    public static final int EGYPT3DARKPIC = 348;
    public static final int BRNFLGWINDOWLIGHTPIC = 349;
    public static final int BRNFLGWINDOWDARKPIC = 350;
    public static final int ENDPIC = 351;
    public static final int SGRATEPIC = 352;
    public static final int EXP_WALL_1PIC = 353;
    public static final int EXP_WALL_2PIC = 354;
    public static final int EXP_WALL_3PIC = 355;
    public static final int WATER_EXP_WALL_1PIC = 356;
    public static final int WATER_EXP_WALL_2PIC = 357;
    public static final int WATER_EXP_WALL_3PIC = 358;
    public static final int MAS_WIN_LIGHTPIC = 359;
    public static final int MAS_WIN_DARKPIC = 360;
    public static final int MAS_VINE1_LIGHTPIC = 361;
    public static final int MAS_VINE1_DARKPIC = 362;
    public static final int MAS_DOOR_LIGHTPIC = 363;
    public static final int MAS_DOOR_DARKPIC = 364;
    public static final int MAS_VINE2_LIGHTPIC = 365;
    public static final int MAS_VINE2_DARKPIC = 366;
    public static final int TAP1PIC = 367;
    public static final int TAP2PIC = 368;
    public static final int TAP3PIC = 369;
    public static final int LASTWALLPIC = 370;
    public static final int HAND1PICM = 371;
    public static final int NORTHICONSPR = 372;
    public static final int FIRSTTILESIZE8 = 373;
    public static final int FIRSTTILESIZE8MASKED = 374;
    public static final int FIRSTTILESIZE16 = 375;
    public static final int LASTTILESIZE16 = 589;
    public static final int FIRSTTILESIZE16MASKED = 592;
    public static final int LASTTILESIZE16MASKED = 662;
    public static final int LEVEL1TEXT = 663;
    public static final int LEVEL2TEXT = 664;
    public static final int LEVEL3TEXT = 665;
    public static final int LEVEL4TEXT = 666;
    public static final int LEVEL5TEXT = 667;
    public static final int LEVEL6TEXT = 668;
    public static final int LEVEL7TEXT = 669;
    public static final int LEVEL8TEXT = 670;
    public static final int LEVEL9TEXT = 671;
    public static final int LEVEL10TEXT = 672;
    public static final int LEVEL11TEXT = 673;
    public static final int LEVEL12TEXT = 674;
    public static final int LEVEL13TEXT = 675;
    public static final int LEVEL14TEXT = 676;
    public static final int LEVEL15TEXT = 677;
    public static final int LEVEL16TEXT = 678;
    public static final int LEVEL17TEXT = 679;
    public static final int LEVEL18TEXT = 680;
    public static final int PIRACY = 681;
    public static final int ENUMEND = 682;

    public static final Huffman.HuffmanNode[] DICTIONARY_EGA_GRAPH_APOCALYPSE = createDict_EGA_GRAPH_APOCALYPSE();
    public static final int[] OFFSETS_EGA_GRAPH_APOCALYPSE = {
            0, 816, 823, 840, 2098, 17810, 23881, 24495, 24508, 25244, 25989, 26693,
            27342, 27984, 28381, 28436, 28491, 28541, 28593, 28643, 28656, 28669, 28947, 29321,
            29706, 30069, 30454, 31098, 32041, 33054, 34138, 35123, 36162, 37247, 38402, 39693,
            40460, 40730, 41142, 41556, 42040, 42654, 43301, 43543, 44190, 44846, 45574, 46336,
            47027, 47396, 47653, 47922, 48181, 48449, 48664, 48879, 49098, 49327, 49551, 50179,
            50466, 50738, 51220, 51762, 52221, 53612, 53905, 54198, 54487, 54778, 55076, 55365,
            55787, 56209, 56754, 57310, 58085, 58713, 59281, 59841, 60623, 61411, 62211, 62925,
            63488, 64077, 64701, 65433, 65741, 66051, 66360, 66650, 66929, 67492, 68051, 68563,
            68935, 69222, 69494, 70493, 71549, 72321, 73093, 73858, 74788, 75643, 76154, 76612,
            77043, 78320, 79572, 80803, 82111, 83350, 84520, 85720, 86911, 87981, 89230, 90469,
            91930, 93386, 94563, 95789, 96646, 97478, 98328, 99171, 100013, 100855, 101689, 102642,
            103727, 104239, 104490, 104743, 105803, 106854, 107914, 108967, 110013, 111044, 112156, 113435,
            114387, 115084, 115619, 116164, 116328, 116479, 117349, 118213, 119063, 119933, 120793, 121876,
            122989, 123945, 124686, 125383, 125995, 126628, 127253, 127887, 128264, 128444, 128626, 129177,
            129780, 130413, 130965, 131530, 132056, 133304, 134625, 135813, 136899, 137696, 139022, 140049,
            141043, 142053, 143005, 143913, 144905, 145587, 145774, 145958, 147324, 148623, 149989, 151296,
            152722, 154300, 155686, 156928, 158091, 158887, 160033, 161185, 161939, 162750, 163483, 164026,
            164639, 165352, 165981, 166460, 166771, 167534, 168335, 169144, 169400, 169657, 170315, 171069,
            171895, 172657, 173448, 173818, 174207, 174563, 174937, 175322, 175682, 176756, 177765, 178815,
            179840, 180967, 182230, 183314, 184398, 185629, 186537, 187228, 187241, 188651, 189982, 191157,
            192083, 192918, 194145, 195369, 196209, 196962, 198048, 198981, 199908, 200769, 201680, 202575,
            204126, 204978, 205773, 207112, 208191, 209186, 210073, 211260, 212713, 214006, 215545, 216615,
            218006, 219149, 220595, 221606, 222890, 223969, 225402, 226837, 228045, 229349, 230516, 231789,
            232887, 233989, 234976, 236076, 237129, 238455, 239766, 241646, 243404, 245261, 247005, 248872,
            250622, 252487, 254214, 255841, 257178, 258697, 259997, 261200, 262428, 263474, 264484, 265720,
            266819, 267917, 268857, 270390, 271826, 273278, 274662, 276075, 277440, 278713, 279744, 281369,
            282942, 284062, 285076, 286127, 287043, 288165, 289238, 290619, 291816, 293170, 294459, 295402,
            296345, 297304, 298153, 298991, 299847, 300851, 301857, 302879, 303823, 304759, 305716, 306869,
            307981, 309099, 310231, 311396, 312399, 313400, 314438, 315563, 316702, 317874, 319069, 320519,
            321666, 323101, 323937, 324713, 326121, 327247, 328073, 329003, 329977, 330931, 331955, 332936,
            334304, 335454, 336932, 338346, 339675, 340933, 342452, 343925, 345754, 347209, 348812, 348842,
            350478, 350508, 352137, 352437, 352470, 352526, 352582, 352692, 352818, 352904, 352988, 353073,
            353154, 353261, 353370, 353473, 353555, 353665, 353775, 353852, 353956, 354076, 354143, 354218,
            354327, 354406, 354506, 354611, 354678, 354746, 354806, 354878, 354984, 355089, 355209, 355319,
            355375, 355431, 355524, 355640, 355708, 355776, 355846, 355914, 356032, 356138, 356277, 356397,
            356520, 356576, 356687, 356794, 356909, 357017, 357144, 357259, 357315, 357371, 357487, 357588,
            357721, 357850, 357965, 358054, 358138, 358221, 358322, 358418, 358513, 358598, 358681, 358737,
            358852, 358952, 359087, 359198, 359254, 359343, 359427, 359517, 359608, 359693, 359776, 359863,
            359919, 360018, 360108, 360198, 360315, 360425, 360536, 360652, 360708, 360764, 360820, 360876,
            360932, 360988, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, 361087, 361143, 361224, 361307, 361384, 361475, 361553, 361629, 361711,
            361804, 361886, 361963, 362053, 362128, 362221, 362314, 362405, 362487, 362572, 362654, 362729,
            362799, 362882, 362963, 363053, 363141, 363217, 363293, 363349, 363405, 363461, 363517, 363573,
            363629, 363685, -1, -1, 363745, 363886, 364010, 364149, 364281, 364394, 364506, 364617,
            364719, 364825, 364924, 365030, 365137, 365207, 365346, 365487, 365637, 365768, 365887, 366029,
            366139, 366247, 366365, 366477, 366597, 366713, 366837, 366987, 367095, 367235, 367363, 367465,
            367578, 367619, 367660, 367701, 367828, 367967, 368077, 368176, 368297, 368415, 368537, 368670,
            368801, 368928, 369041, 369189, 369292, 369366, 369495, 369634, 369755, 369890, 369931, 369972,
            370013, 370054, 370095, 370136, 370177, 370218, 370259, 370300, 370341, 370382, 370423, 370464,
            370505, 370546, 370587, 370628, 371043, 371520, 371770, 372359, 372816, 373317, 373599, 373937,
            374414, 374778, 375205, 375512, 376209, 376369, 377039, 377783, 377881, 377979, 382078
    };
    public static final EgaGraph.EgaGraphStaticData EGA_GRAPH_APOCALYPSE =
            new EgaGraph.EgaGraphStaticData("EGAGRAPH.APC", OFFSETS_EGA_GRAPH_APOCALYPSE, DICTIONARY_EGA_GRAPH_APOCALYPSE, FINALEPIC, FIRSTSCALEPIC, FIRSTWALLPIC, HAND1PICM, NORTHICONSPR, FIRSTTILESIZE8, FIRSTTILESIZE8MASKED, FIRSTTILESIZE16, LASTTILESIZE16, FIRSTTILESIZE16MASKED, LASTTILESIZE16MASKED, LEVEL1TEXT, LEVEL18TEXT, HAND1PICM);

    private static Huffman.HuffmanNode[] createDict_EGA_GRAPH_APOCALYPSE() {
        return new Huffman.HuffmanNode[] {
                new Huffman.HuffmanNode(90, 150), new Huffman.HuffmanNode(154, 210), new Huffman.HuffmanNode(178, 75), new Huffman.HuffmanNode(218, 89),
                new Huffman.HuffmanNode(53, 166), new Huffman.HuffmanNode(181, 157), new Huffman.HuffmanNode(214, 106), new Huffman.HuffmanNode(173, 133),
                new Huffman.HuffmanNode(212, 172), new Huffman.HuffmanNode(141, 165), new Huffman.HuffmanNode(164, 180), new Huffman.HuffmanNode(45, 149),
                new Huffman.HuffmanNode(162, 182), new Huffman.HuffmanNode(93, 138), new Huffman.HuffmanNode(82, 139), new Huffman.HuffmanNode(86, 137),
                new Huffman.HuffmanNode(229, 37), new Huffman.HuffmanNode(177, 118), new Huffman.HuffmanNode(186, 94), new Huffman.HuffmanNode(50, 151),
                new Huffman.HuffmanNode(202, 42), new Huffman.HuffmanNode(107, 185), new Huffman.HuffmanNode(73, 69), new Huffman.HuffmanNode(43, 83),
                new Huffman.HuffmanNode(169, 81), new Huffman.HuffmanNode(147, 70), new Huffman.HuffmanNode(163, 41), new Huffman.HuffmanNode(148, 161),
                new Huffman.HuffmanNode(174, 256), new Huffman.HuffmanNode(145, 91), new Huffman.HuffmanNode(78, 257), new Huffman.HuffmanNode(76, 258),
                new Huffman.HuffmanNode(77, 201), new Huffman.HuffmanNode(155, 211), new Huffman.HuffmanNode(259, 233), new Huffman.HuffmanNode(260, 38),
                new Huffman.HuffmanNode(74, 153), new Huffman.HuffmanNode(52, 117), new Huffman.HuffmanNode(209, 146), new Huffman.HuffmanNode(261, 98),
                new Huffman.HuffmanNode(262, 263), new Huffman.HuffmanNode(54, 84), new Huffman.HuffmanNode(264, 265), new Huffman.HuffmanNode(158, 167),
                new Huffman.HuffmanNode(266, 213), new Huffman.HuffmanNode(267, 26), new Huffman.HuffmanNode(92, 268), new Huffman.HuffmanNode(269, 205),
                new Huffman.HuffmanNode(179, 87), new Huffman.HuffmanNode(88, 171), new Huffman.HuffmanNode(22, 270), new Huffman.HuffmanNode(221, 271),
                new Huffman.HuffmanNode(234, 215), new Huffman.HuffmanNode(109, 217), new Huffman.HuffmanNode(44, 203), new Huffman.HuffmanNode(272, 273),
                new Huffman.HuffmanNode(61, 100), new Huffman.HuffmanNode(274, 58), new Huffman.HuffmanNode(183, 275), new Huffman.HuffmanNode(46, 66),
                new Huffman.HuffmanNode(197, 276), new Huffman.HuffmanNode(105, 142), new Huffman.HuffmanNode(34, 277), new Huffman.HuffmanNode(194, 184),
                new Huffman.HuffmanNode(278, 279), new Huffman.HuffmanNode(280, 110), new Huffman.HuffmanNode(281, 57), new Huffman.HuffmanNode(282, 71),
                new Huffman.HuffmanNode(226, 235), new Huffman.HuffmanNode(113, 283), new Huffman.HuffmanNode(284, 189), new Huffman.HuffmanNode(285, 49),
                new Huffman.HuffmanNode(237, 121), new Huffman.HuffmanNode(286, 168), new Huffman.HuffmanNode(21, 287), new Huffman.HuffmanNode(18, 35),
                new Huffman.HuffmanNode(67, 288), new Huffman.HuffmanNode(55, 187), new Huffman.HuffmanNode(289, 236), new Huffman.HuffmanNode(198, 290),
                new Huffman.HuffmanNode(79, 59), new Huffman.HuffmanNode(230, 245), new Huffman.HuffmanNode(108, 291), new Huffman.HuffmanNode(222, 292),
                new Huffman.HuffmanNode(114, 293), new Huffman.HuffmanNode(294, 134), new Huffman.HuffmanNode(295, 29), new Huffman.HuffmanNode(36, 242),
                new Huffman.HuffmanNode(296, 68), new Huffman.HuffmanNode(196, 297), new Huffman.HuffmanNode(219, 298), new Huffman.HuffmanNode(299, 300),
                new Huffman.HuffmanNode(19, 301), new Huffman.HuffmanNode(302, 51), new Huffman.HuffmanNode(303, 102), new Huffman.HuffmanNode(304, 305),
                new Huffman.HuffmanNode(72, 200), new Huffman.HuffmanNode(306, 156), new Huffman.HuffmanNode(307, 25), new Huffman.HuffmanNode(27, 116),
                new Huffman.HuffmanNode(175, 39), new Huffman.HuffmanNode(308, 176), new Huffman.HuffmanNode(309, 216), new Huffman.HuffmanNode(206, 33),
                new Huffman.HuffmanNode(103, 310), new Huffman.HuffmanNode(104, 244), new Huffman.HuffmanNode(220, 311), new Huffman.HuffmanNode(130, 312),
                new Huffman.HuffmanNode(313, 65), new Huffman.HuffmanNode(314, 123), new Huffman.HuffmanNode(20, 228), new Huffman.HuffmanNode(315, 115),
                new Huffman.HuffmanNode(232, 97), new Huffman.HuffmanNode(316, 317), new Huffman.HuffmanNode(318, 47), new Huffman.HuffmanNode(319, 17),
                new Huffman.HuffmanNode(144, 238), new Huffman.HuffmanNode(320, 190), new Huffman.HuffmanNode(208, 321), new Huffman.HuffmanNode(188, 101),
                new Huffman.HuffmanNode(322, 80), new Huffman.HuffmanNode(323, 324), new Huffman.HuffmanNode(325, 250), new Huffman.HuffmanNode(125, 326),
                new Huffman.HuffmanNode(119, 111), new Huffman.HuffmanNode(327, 328), new Huffman.HuffmanNode(204, 329), new Huffman.HuffmanNode(330, 246),
                new Huffman.HuffmanNode(152, 331), new Huffman.HuffmanNode(332, 195), new Huffman.HuffmanNode(40, 136), new Huffman.HuffmanNode(333, 334),
                new Huffman.HuffmanNode(335, 225), new Huffman.HuffmanNode(336, 337), new Huffman.HuffmanNode(9, 23), new Huffman.HuffmanNode(338, 11),
                new Huffman.HuffmanNode(30, 339), new Huffman.HuffmanNode(340, 341), new Huffman.HuffmanNode(95, 342), new Huffman.HuffmanNode(343, 344),
                new Huffman.HuffmanNode(345, 346), new Huffman.HuffmanNode(347, 348), new Huffman.HuffmanNode(349, 350), new Huffman.HuffmanNode(351, 13),
                new Huffman.HuffmanNode(352, 353), new Huffman.HuffmanNode(160, 122), new Huffman.HuffmanNode(354, 355), new Huffman.HuffmanNode(120, 241),
                new Huffman.HuffmanNode(356, 357), new Huffman.HuffmanNode(358, 359), new Huffman.HuffmanNode(360, 361), new Huffman.HuffmanNode(362, 131),
                new Huffman.HuffmanNode(60, 363), new Huffman.HuffmanNode(124, 135), new Huffman.HuffmanNode(364, 365), new Huffman.HuffmanNode(366, 367),
                new Huffman.HuffmanNode(368, 199), new Huffman.HuffmanNode(369, 227), new Huffman.HuffmanNode(85, 170), new Huffman.HuffmanNode(370, 129),
                new Huffman.HuffmanNode(371, 10), new Huffman.HuffmanNode(372, 126), new Huffman.HuffmanNode(373, 143), new Huffman.HuffmanNode(14, 374),
                new Huffman.HuffmanNode(375, 193), new Huffman.HuffmanNode(62, 376), new Huffman.HuffmanNode(377, 378), new Huffman.HuffmanNode(5, 379),
                new Huffman.HuffmanNode(380, 381), new Huffman.HuffmanNode(56, 382), new Huffman.HuffmanNode(383, 384), new Huffman.HuffmanNode(385, 159),
                new Huffman.HuffmanNode(386, 387), new Huffman.HuffmanNode(28, 388), new Huffman.HuffmanNode(389, 207), new Huffman.HuffmanNode(390, 391),
                new Huffman.HuffmanNode(392, 393), new Huffman.HuffmanNode(394, 395), new Huffman.HuffmanNode(396, 112), new Huffman.HuffmanNode(397, 231),
                new Huffman.HuffmanNode(398, 399), new Huffman.HuffmanNode(249, 400), new Huffman.HuffmanNode(401, 48), new Huffman.HuffmanNode(402, 96),
                new Huffman.HuffmanNode(403, 404), new Huffman.HuffmanNode(239, 405), new Huffman.HuffmanNode(12, 406), new Huffman.HuffmanNode(243, 407),
                new Huffman.HuffmanNode(140, 408), new Huffman.HuffmanNode(6, 409), new Huffman.HuffmanNode(410, 99), new Huffman.HuffmanNode(411, 412),
                new Huffman.HuffmanNode(413, 251), new Huffman.HuffmanNode(414, 415), new Huffman.HuffmanNode(416, 417), new Huffman.HuffmanNode(132, 418),
                new Huffman.HuffmanNode(24, 419), new Huffman.HuffmanNode(420, 421), new Huffman.HuffmanNode(422, 423), new Huffman.HuffmanNode(424, 425),
                new Huffman.HuffmanNode(426, 427), new Huffman.HuffmanNode(428, 429), new Huffman.HuffmanNode(430, 431), new Huffman.HuffmanNode(432, 191),
                new Huffman.HuffmanNode(433, 434), new Huffman.HuffmanNode(223, 435), new Huffman.HuffmanNode(253, 436), new Huffman.HuffmanNode(437, 4),
                new Huffman.HuffmanNode(438, 439), new Huffman.HuffmanNode(440, 240), new Huffman.HuffmanNode(441, 442), new Huffman.HuffmanNode(443, 444),
                new Huffman.HuffmanNode(445, 2), new Huffman.HuffmanNode(446, 447), new Huffman.HuffmanNode(448, 449), new Huffman.HuffmanNode(15, 450),
                new Huffman.HuffmanNode(64, 451), new Huffman.HuffmanNode(31, 248), new Huffman.HuffmanNode(452, 453), new Huffman.HuffmanNode(224, 454),
                new Huffman.HuffmanNode(7, 455), new Huffman.HuffmanNode(32, 247), new Huffman.HuffmanNode(456, 8), new Huffman.HuffmanNode(63, 457),
                new Huffman.HuffmanNode(252, 458), new Huffman.HuffmanNode(16, 192), new Huffman.HuffmanNode(459, 460), new Huffman.HuffmanNode(461, 3),
                new Huffman.HuffmanNode(462, 463), new Huffman.HuffmanNode(464, 465), new Huffman.HuffmanNode(466, 467), new Huffman.HuffmanNode(468, 469),
                new Huffman.HuffmanNode(254, 470), new Huffman.HuffmanNode(471, 127), new Huffman.HuffmanNode(472, 473), new Huffman.HuffmanNode(474, 1),
                new Huffman.HuffmanNode(475, 128), new Huffman.HuffmanNode(476, 477), new Huffman.HuffmanNode(478, 479), new Huffman.HuffmanNode(480, 481),
                new Huffman.HuffmanNode(482, 483), new Huffman.HuffmanNode(484, 485), new Huffman.HuffmanNode(486, 487), new Huffman.HuffmanNode(488, 489),
                new Huffman.HuffmanNode(490, 491), new Huffman.HuffmanNode(492, 493), new Huffman.HuffmanNode(494, 495), new Huffman.HuffmanNode(496, 497),
                new Huffman.HuffmanNode(498, 499), new Huffman.HuffmanNode(500, 501), new Huffman.HuffmanNode(502, 503), new Huffman.HuffmanNode(504, 505),
                new Huffman.HuffmanNode(506, 255), new Huffman.HuffmanNode(507, 0), new Huffman.HuffmanNode(508, 509), new Huffman.HuffmanNode(0, 0)
        };
    }

    private EgaGraphApocalypse() {}
}
