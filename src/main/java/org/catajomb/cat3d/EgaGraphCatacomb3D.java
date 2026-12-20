package org.catajomb.cat3d;

import org.catajomb.engine.EgaGraph;
import org.catajomb.engine.Huffman;

/**
 * Static EGA graphics dictionary and offset tables for EgaGraphCatacomb3D.
 */
public final class EgaGraphCatacomb3D {
    public static final int CP_MAINMENUPIC = 5;
    public static final int CP_NEWGAMEMENUPIC = 6;
    public static final int CP_LOADMENUPIC = 7;
    public static final int CP_SAVEMENUPIC = 8;
    public static final int CP_CONFIGMENUPIC = 9;
    public static final int CP_SOUNDMENUPIC = 10;
    public static final int CP_MUSICMENUPIC = 11;
    public static final int CP_KEYBOARDMENUPIC = 12;
    public static final int CP_KEYMOVEMENTPIC = 13;
    public static final int CP_KEYBUTTONPIC = 14;
    public static final int CP_JOYSTICKMENUPIC = 15;
    public static final int CP_OPTIONSMENUPIC = 16;
    public static final int CP_PADDLEWARPIC = 17;
    public static final int CP_QUITPIC = 18;
    public static final int CP_JOYSTICKPIC = 19;
    public static final int CP_MENUSCREENPIC = 20;
    public static final int TITLEPIC = 21;
    public static final int CREDITSPIC = 22;
    public static final int HIGHSCORESPIC = 23;
    public static final int FINALEPIC = 24;
    public static final int STATUSPIC = 25;
    public static final int SIDEBARSPIC = 26;
    public static final int SCROLLTOPPIC = 27;
    public static final int SCROLL1PIC = 28;
    public static final int SCROLL2PIC = 29;
    public static final int SCROLL3PIC = 30;
    public static final int SCROLL4PIC = 31;
    public static final int SCROLL5PIC = 32;
    public static final int SCROLL6PIC = 33;
    public static final int SCROLL7PIC = 34;
    public static final int SCROLL8PIC = 35;
    public static final int FIRSTLATCHPIC = 36;
    public static final int NOSHOTPOWERPIC = 37;
    public static final int SHOTPOWERPIC = 38;
    public static final int NOBODYPIC = 39;
    public static final int BODYPIC = 40;
    public static final int COMPAS1PIC = 41;
    public static final int COMPAS2PIC = 42;
    public static final int COMPAS3PIC = 43;
    public static final int COMPAS4PIC = 44;
    public static final int COMPAS5PIC = 45;
    public static final int COMPAS6PIC = 46;
    public static final int COMPAS7PIC = 47;
    public static final int COMPAS8PIC = 48;
    public static final int COMPAS9PIC = 49;
    public static final int COMPAS10PIC = 50;
    public static final int COMPAS11PIC = 51;
    public static final int COMPAS12PIC = 52;
    public static final int COMPAS13PIC = 53;
    public static final int COMPAS14PIC = 54;
    public static final int COMPAS15PIC = 55;
    public static final int COMPAS16PIC = 56;
    public static final int DEADPIC = 57;
    public static final int FIRSTSCALEPIC = 58;
    public static final int ORC1PIC = 59;
    public static final int ORC2PIC = 60;
    public static final int ORC3PIC = 61;
    public static final int ORC4PIC = 62;
    public static final int ORCATTACK1PIC = 63;
    public static final int ORCATTACK2PIC = 64;
    public static final int ORCOUCHPIC = 65;
    public static final int ORCDIE1PIC = 66;
    public static final int ORCDIE2PIC = 67;
    public static final int ORCDIE3PIC = 68;
    public static final int TROLL1PIC = 69;
    public static final int TROLL2PIC = 70;
    public static final int TROLL3PIC = 71;
    public static final int TROLL4PIC = 72;
    public static final int TROLLOUCHPIC = 73;
    public static final int TROLLATTACK1PIC = 74;
    public static final int TROLLATTACK2PIC = 75;
    public static final int TROLLATTACK3PIC = 76;
    public static final int TROLLDIE1PIC = 77;
    public static final int TROLLDIE2PIC = 78;
    public static final int TROLLDIE3PIC = 79;
    public static final int WARP1PIC = 80;
    public static final int WARP2PIC = 81;
    public static final int WARP3PIC = 82;
    public static final int WARP4PIC = 83;
    public static final int BOLTOBJPIC = 84;
    public static final int BOLTOBJ2PIC = 85;
    public static final int NUKEOBJPIC = 86;
    public static final int NUKEOBJ2PIC = 87;
    public static final int POTIONOBJPIC = 88;
    public static final int RKEYOBJPIC = 89;
    public static final int YKEYOBJPIC = 90;
    public static final int GKEYOBJPIC = 91;
    public static final int BKEYOBJPIC = 92;
    public static final int SCROLLOBJPIC = 93;
    public static final int CHESTOBJPIC = 94;
    public static final int PSHOT1PIC = 95;
    public static final int PSHOT2PIC = 96;
    public static final int BIGPSHOT1PIC = 97;
    public static final int BIGPSHOT2PIC = 98;
    public static final int DEMON1PIC = 99;
    public static final int DEMON2PIC = 100;
    public static final int DEMON3PIC = 101;
    public static final int DEMON4PIC = 102;
    public static final int DEMONATTACK1PIC = 103;
    public static final int DEMONATTACK2PIC = 104;
    public static final int DEMONATTACK3PIC = 105;
    public static final int DEMONOUCHPIC = 106;
    public static final int DEMONDIE1PIC = 107;
    public static final int DEMONDIE2PIC = 108;
    public static final int DEMONDIE3PIC = 109;
    public static final int MAGE1PIC = 110;
    public static final int MAGE2PIC = 111;
    public static final int MAGEOUCHPIC = 112;
    public static final int MAGEATTACKPIC = 113;
    public static final int MAGEDIE1PIC = 114;
    public static final int MAGEDIE2PIC = 115;
    public static final int BAT1PIC = 116;
    public static final int BAT2PIC = 117;
    public static final int BAT3PIC = 118;
    public static final int BAT4PIC = 119;
    public static final int BATDIE1PIC = 120;
    public static final int BATDIE2PIC = 121;
    public static final int GREL1PIC = 122;
    public static final int GREL2PIC = 123;
    public static final int GRELATTACKPIC = 124;
    public static final int GRELHITPIC = 125;
    public static final int GRELDIE1PIC = 126;
    public static final int GRELDIE2PIC = 127;
    public static final int GRELDIE3PIC = 128;
    public static final int GRELDIE4PIC = 129;
    public static final int GRELDIE5PIC = 130;
    public static final int GRELDIE6PIC = 131;
    public static final int NEMESISPIC = 132;
    public static final int FIRSTWALLPIC = 133;
    public static final int EXPWALL1PIC = 134;
    public static final int EXPWALL2PIC = 135;
    public static final int EXPWALL3PIC = 136;
    public static final int WALL1LPIC = 137;
    public static final int WALL1DPIC = 138;
    public static final int WALL2DPIC = 139;
    public static final int WALL2LPIC = 140;
    public static final int WALL3DPIC = 141;
    public static final int WALL3LPIC = 142;
    public static final int WALL4DPIC = 143;
    public static final int WALL4LPIC = 144;
    public static final int WALL5DPIC = 145;
    public static final int WALL5LPIC = 146;
    public static final int WALL6DPIC = 147;
    public static final int WALL6LPIC = 148;
    public static final int WALL7DPIC = 149;
    public static final int WALL7LPIC = 150;
    public static final int RDOOR1PIC = 151;
    public static final int RDOOR2PIC = 152;
    public static final int YDOOR1PIC = 153;
    public static final int YDOOR2PIC = 154;
    public static final int GDOOR1PIC = 155;
    public static final int GDOOR2PIC = 156;
    public static final int BDOOR1PIC = 157;
    public static final int BDOOR2PIC = 158;
    public static final int ENTERPLAQUEPIC = 159;
    public static final int CP_MENUMASKPICM = 160;
    public static final int HAND1PICM = 161;
    public static final int HAND2PICM = 162;
    public static final int PADDLESPR = 163;
    public static final int BALLSPR = 164;
    public static final int BALL1PIXELTOTHERIGHTSPR = 165;
    public static final int FIRSTTILESIZE8 = 166;
    public static final int FIRSTTILESIZE8MASKED = 167;
    public static final int FIRSTTILESIZE16 = 168;
    public static final int LASTTILESIZE16 = 382;
    public static final int FIRSTTILESIZE16MASKED = 385;
    public static final int LASTTILESIZE16MASKED = 429;
    public static final int LEVEL1TEXT = 456;
    public static final int LEVEL2TEXT = 457;
    public static final int LEVEL3TEXT = 458;
    public static final int LEVEL4TEXT = 459;
    public static final int LEVEL5TEXT = 460;
    public static final int LEVEL6TEXT = 461;
    public static final int LEVEL7TEXT = 462;
    public static final int LEVEL8TEXT = 463;
    public static final int LEVEL9TEXT = 464;
    public static final int LEVEL10TEXT = 465;
    public static final int LEVEL11TEXT = 466;
    public static final int LEVEL12TEXT = 467;
    public static final int LEVEL13TEXT = 468;
    public static final int LEVEL14TEXT = 469;
    public static final int LEVEL15TEXT = 470;
    public static final int LEVEL16TEXT = 471;
    public static final int LEVEL17TEXT = 472;
    public static final int LEVEL18TEXT = 473;
    public static final int LEVEL19TEXT = 474;
    public static final int LEVEL20TEXT = 475;
    public static final int OUTOFMEM = 476;
    public static final int PIRACY = 477;
    public static final int ENUMEND = 478;

    public static final Huffman.HuffmanNode[] DICTIONARY_EGA_GRAPH_CATACOMB3D_V100 = createDict_EGA_GRAPH_CATACOMB3D_V100();
    public static final int[] OFFSETS_EGA_GRAPH_CATACOMB3D_V100 = {
            0, 379, 393, 424, 1684, 2633, 2826, 3097, 3293, 3484, 3779, 4131,
            4348, 4648, 4951, 5205, 5465, 5721, 5875, 5981, 6328, 25283, 41922, 55996,
            66306, 76748, 79680, 81521, 83012, 88342, 94318, 99505, 103924, 108755, 114061, 118860,
            124776, 124795, 124975, 125609, 126440, 127324, 128423, 129538, 130648, 131733, 132793, 133887,
            134996, 136121, 137218, 138333, 139429, 140510, 141573, 142662, 143759, 144867, 151673, 151688,
            152219, 152778, 153319, 153873, 154338, 154838, 155372, 155820, 156195, 156535, 157377, 158181,
            158980, 159806, 160624, 161634, 162684, 163641, 164522, 165149, 165709, 166567, 167393, 168207,
            169045, 169261, 169477, 169675, 169875, 170110, 170330, 170565, 170797, 171018, 171336, 171845,
            172000, 172155, 172447, 172754, 173614, 174451, 175300, 176144, 177070, 178111, 178989, 179898,
            180906, 181637, 182240, 182996, 183751, 184254, 184990, 185379, 185731, 186102, 186490, 186861,
            187228, 187572, 187851, 188921, 189991, 190797, 191581, 192268, 192784, 193328, 193906, 194449,
            194881, 195943, 195954, 196740, 197640, 198544, 200071, 201103, 202102, 203585, 204508, 205385,
            206551, 208261, 209050, 210379, 211095, 211792, 212397, 213100, 213957, 214827, 215843, 216861,
            217718, 218588, 219453, 220326, 221673, 224704, 225922, 227440, 227469, 227501, 227541, 228875,
            229160, 229177, 229262, 229369, 229441, 229559, 229628, 229670, 229729, 229837, 229971, 230059,
            230189, 230281, 230350, 230437, 230533, 230638, -1, -1, 230727, 230828, -1, -1,
            230910, 231030, -1, -1, 231131, 231231, -1, -1, 231312, 231413, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            231495, 231542, 231626, 231713, 231785, 231877, 231951, 232022, 232101, 232194, 232277, 232352,
            232443, 232512, 232606, 232700, 232792, 232871, 232960, 233044, 233118, 233183, 233272, 233356,
            233450, 233542, 233618, 233691, 233738, 233785, 233832, 233879, 233926, 233973, 234020, -1,
            -1, 234071, 234225, 234360, 234510, 234655, 234773, 234841, 234939, 235025, 235134, 235221,
            235308, 235463, 235617, 235774, 235933, 236083, 236240, 236390, 236550, 236711, 236806, 236919,
            237026, 237181, 237229, 237328, 237405, 237548, 237664, 237778, 237930, 238084, 238233, -1,
            238388, 238515, 238634, 238702, 238802, 238895, 239021, 239141, 239210, 239312, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            239405, 239788, 240157, 240667, 241148, 241656, 242138, 242628, 243156, 243642, 244085, 244578,
            245090, 245622, 246136, 246616, 247125, 247628, 248144, 248668, 249272, 253609, 258007
    };
    public static final EgaGraph.EgaGraphStaticData EGA_GRAPH_CATACOMB3D_V100 =
            new EgaGraph.EgaGraphStaticData("EGAGRAPH.C3D", OFFSETS_EGA_GRAPH_CATACOMB3D_V100, DICTIONARY_EGA_GRAPH_CATACOMB3D_V100, CP_MAINMENUPIC, FIRSTSCALEPIC, FIRSTWALLPIC, CP_MENUMASKPICM, PADDLESPR, FIRSTTILESIZE8, FIRSTTILESIZE8MASKED, FIRSTTILESIZE16, LASTTILESIZE16, FIRSTTILESIZE16MASKED, LASTTILESIZE16MASKED, LEVEL1TEXT, LEVEL20TEXT, HAND1PICM);

    public static final Huffman.HuffmanNode[] DICTIONARY_EGA_GRAPH_CATACOMB3D_V122 = createDict_EGA_GRAPH_CATACOMB3D_V122();
    public static final int[] OFFSETS_EGA_GRAPH_CATACOMB3D_V122 = {
            0, 379, 393, 424, 1683, 2632, 2825, 3095, 3288, 3476, 3769, 4120,
            4337, 4637, 4940, 5194, 5454, 5709, 5862, 5968, 6315, 25288, 40549, 54890,
            65238, 75705, 78631, 80471, 81964, 87247, 93222, 98412, 102832, 107662, 112967, 117766,
            123681, 123700, 123880, 124514, 125346, 126231, 127331, 128448, 129560, 130647, 131709, 132805,
            133916, 135044, 136142, 137259, 138357, 139440, 140505, 141596, 142695, 143805, 150613, 150628,
            151159, 151718, 152259, 152813, 153278, 153778, 154312, 154760, 155135, 155475, 156316, 157120,
            157919, 158744, 159562, 160571, 161620, 162577, 163458, 164086, 164646, 165505, 166331, 167145,
            167983, 168200, 168416, 168615, 168816, 169051, 169271, 169507, 169739, 169961, 170279, 170788,
            170943, 171098, 171390, 171697, 172557, 173396, 174247, 175092, 176018, 177060, 177938, 178847,
            179855, 180587, 181190, 181946, 182701, 183204, 183943, 184333, 184685, 185057, 185445, 185817,
            186184, 186529, 186808, 187879, 188951, 189758, 190544, 191231, 191747, 192292, 192871, 193414,
            193846, 194908, 194919, 195705, 196604, 197508, 199037, 200068, 201065, 202547, 203466, 204330,
            205496, 207204, 207993, 209322, 210037, 210734, 211339, 212042, 212899, 213768, 214784, 215801,
            216658, 217527, 218392, 219264, 220609, 223640, 224858, 226376, 226405, 226437, 226477, 227799,
            228084, 228101, 228186, 228293, 228365, 228483, 228552, 228594, 228653, 228761, 228895, 228983,
            229113, 229205, 229275, 229362, 229458, 229562, -1, -1, 229651, 229752, -1, -1,
            229834, 229954, -1, -1, 230055, 230155, -1, -1, 230236, 230337, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            230419, 230466, 230549, 230635, 230707, 230799, 230873, 230944, 231023, 231116, 231199, 231274,
            231365, 231434, 231528, 231622, 231714, 231793, 231882, 231965, 232039, 232103, 232192, 232276,
            232369, 232461, 232537, 232609, 232656, 232703, 232750, 232797, 232844, 232891, 232938, -1,
            -1, 232989, 233142, 233276, 233425, 233570, 233688, 233756, 233854, 233940, 234049, 234136,
            234223, 234378, 234532, 234689, 234848, 234998, 235155, 235305, 235465, 235626, 235721, 235834,
            235941, 236095, 236143, 236242, 236319, 236462, 236577, 236691, 236844, 236999, 237149, -1,
            237305, 237432, 237551, 237619, 237719, 237812, 237938, 238058, 238126, 238228, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1,
            238321, 238704, 239073, 239582, 240062, 240569, 241051, 241540, 242067, 242552, 242994, 243486,
            243998, 244530, 245043, 245523, 246031, 246533, 247049, 247569, 248166, 252502, 256899
    };
    public static final EgaGraph.EgaGraphStaticData EGA_GRAPH_CATACOMB3D_V122 =
            new EgaGraph.EgaGraphStaticData("EGAGRAPH.C3D", OFFSETS_EGA_GRAPH_CATACOMB3D_V122, DICTIONARY_EGA_GRAPH_CATACOMB3D_V122, CP_MAINMENUPIC, FIRSTSCALEPIC, FIRSTWALLPIC, CP_MENUMASKPICM, PADDLESPR, FIRSTTILESIZE8, FIRSTTILESIZE8MASKED, FIRSTTILESIZE16, LASTTILESIZE16, FIRSTTILESIZE16MASKED, LASTTILESIZE16MASKED, LEVEL1TEXT, LEVEL20TEXT, HAND1PICM);

    private static Huffman.HuffmanNode[] createDict_EGA_GRAPH_CATACOMB3D_V100() {
        return new Huffman.HuffmanNode[] {
                new Huffman.HuffmanNode(210, 178), new Huffman.HuffmanNode(180, 150), new Huffman.HuffmanNode(218, 214), new Huffman.HuffmanNode(37, 73),
                new Huffman.HuffmanNode(146, 169), new Huffman.HuffmanNode(173, 256), new Huffman.HuffmanNode(163, 74), new Huffman.HuffmanNode(53, 165),
                new Huffman.HuffmanNode(181, 77), new Huffman.HuffmanNode(137, 145), new Huffman.HuffmanNode(154, 211), new Huffman.HuffmanNode(45, 90),
                new Huffman.HuffmanNode(166, 38), new Huffman.HuffmanNode(91, 106), new Huffman.HuffmanNode(122, 172), new Huffman.HuffmanNode(257, 139),
                new Huffman.HuffmanNode(89, 209), new Huffman.HuffmanNode(141, 164), new Huffman.HuffmanNode(258, 149), new Huffman.HuffmanNode(151, 203),
                new Huffman.HuffmanNode(75, 157), new Huffman.HuffmanNode(212, 189), new Huffman.HuffmanNode(259, 133), new Huffman.HuffmanNode(161, 182),
                new Huffman.HuffmanNode(52, 86), new Huffman.HuffmanNode(155, 174), new Huffman.HuffmanNode(66, 92), new Huffman.HuffmanNode(260, 261),
                new Huffman.HuffmanNode(233, 201), new Huffman.HuffmanNode(118, 26), new Huffman.HuffmanNode(237, 44), new Huffman.HuffmanNode(262, 94),
                new Huffman.HuffmanNode(22, 263), new Huffman.HuffmanNode(264, 54), new Huffman.HuffmanNode(202, 36), new Huffman.HuffmanNode(50, 18),
                new Huffman.HuffmanNode(265, 185), new Huffman.HuffmanNode(217, 197), new Huffman.HuffmanNode(41, 147), new Huffman.HuffmanNode(183, 266),
                new Huffman.HuffmanNode(148, 267), new Huffman.HuffmanNode(100, 46), new Huffman.HuffmanNode(268, 269), new Huffman.HuffmanNode(35, 104),
                new Huffman.HuffmanNode(270, 167), new Huffman.HuffmanNode(271, 109), new Huffman.HuffmanNode(272, 70), new Huffman.HuffmanNode(72, 58),
                new Huffman.HuffmanNode(221, 88), new Huffman.HuffmanNode(273, 194), new Huffman.HuffmanNode(220, 274), new Huffman.HuffmanNode(43, 188),
                new Huffman.HuffmanNode(177, 186), new Huffman.HuffmanNode(229, 93), new Huffman.HuffmanNode(275, 82), new Huffman.HuffmanNode(276, 277),
                new Huffman.HuffmanNode(83, 278), new Huffman.HuffmanNode(279, 222), new Huffman.HuffmanNode(280, 228), new Huffman.HuffmanNode(33, 281),
                new Huffman.HuffmanNode(113, 282), new Huffman.HuffmanNode(283, 142), new Huffman.HuffmanNode(284, 215), new Huffman.HuffmanNode(285, 184),
                new Huffman.HuffmanNode(98, 286), new Huffman.HuffmanNode(287, 19), new Huffman.HuffmanNode(288, 125), new Huffman.HuffmanNode(289, 81),
                new Huffman.HuffmanNode(69, 290), new Huffman.HuffmanNode(291, 67), new Huffman.HuffmanNode(292, 226), new Huffman.HuffmanNode(61, 132),
                new Huffman.HuffmanNode(293, 294), new Huffman.HuffmanNode(59, 144), new Huffman.HuffmanNode(117, 295), new Huffman.HuffmanNode(39, 296),
                new Huffman.HuffmanNode(71, 297), new Huffman.HuffmanNode(205, 298), new Huffman.HuffmanNode(299, 300), new Huffman.HuffmanNode(190, 20),
                new Huffman.HuffmanNode(301, 236), new Huffman.HuffmanNode(29, 302), new Huffman.HuffmanNode(200, 242), new Huffman.HuffmanNode(213, 303),
                new Huffman.HuffmanNode(158, 304), new Huffman.HuffmanNode(130, 40), new Huffman.HuffmanNode(305, 136), new Huffman.HuffmanNode(235, 244),
                new Huffman.HuffmanNode(162, 171), new Huffman.HuffmanNode(121, 306), new Huffman.HuffmanNode(208, 65), new Huffman.HuffmanNode(307, 17),
                new Huffman.HuffmanNode(308, 153), new Huffman.HuffmanNode(49, 123), new Huffman.HuffmanNode(309, 230), new Huffman.HuffmanNode(310, 176),
                new Huffman.HuffmanNode(187, 107), new Huffman.HuffmanNode(311, 140), new Huffman.HuffmanNode(312, 313), new Huffman.HuffmanNode(314, 234),
                new Huffman.HuffmanNode(175, 315), new Huffman.HuffmanNode(27, 134), new Huffman.HuffmanNode(108, 316), new Huffman.HuffmanNode(232, 317),
                new Huffman.HuffmanNode(119, 138), new Huffman.HuffmanNode(318, 79), new Huffman.HuffmanNode(196, 319), new Huffman.HuffmanNode(9, 97),
                new Huffman.HuffmanNode(103, 216), new Huffman.HuffmanNode(320, 47), new Huffman.HuffmanNode(11, 238), new Huffman.HuffmanNode(321, 246),
                new Huffman.HuffmanNode(55, 322), new Huffman.HuffmanNode(25, 323), new Huffman.HuffmanNode(324, 34), new Huffman.HuffmanNode(325, 245),
                new Huffman.HuffmanNode(326, 327), new Huffman.HuffmanNode(87, 198), new Huffman.HuffmanNode(328, 329), new Huffman.HuffmanNode(102, 152),
                new Huffman.HuffmanNode(330, 179), new Huffman.HuffmanNode(23, 331), new Huffman.HuffmanNode(126, 332), new Huffman.HuffmanNode(42, 21),
                new Huffman.HuffmanNode(156, 333), new Huffman.HuffmanNode(334, 84), new Huffman.HuffmanNode(199, 193), new Huffman.HuffmanNode(335, 14),
                new Huffman.HuffmanNode(336, 135), new Huffman.HuffmanNode(337, 110), new Huffman.HuffmanNode(338, 250), new Huffman.HuffmanNode(206, 339),
                new Huffman.HuffmanNode(57, 51), new Huffman.HuffmanNode(129, 340), new Huffman.HuffmanNode(341, 342), new Huffman.HuffmanNode(343, 344),
                new Huffman.HuffmanNode(30, 225), new Huffman.HuffmanNode(345, 116), new Huffman.HuffmanNode(168, 346), new Huffman.HuffmanNode(120, 80),
                new Huffman.HuffmanNode(347, 68), new Huffman.HuffmanNode(124, 76), new Huffman.HuffmanNode(114, 348), new Huffman.HuffmanNode(349, 227),
                new Huffman.HuffmanNode(56, 350), new Huffman.HuffmanNode(101, 95), new Huffman.HuffmanNode(351, 28), new Huffman.HuffmanNode(62, 352),
                new Huffman.HuffmanNode(131, 353), new Huffman.HuffmanNode(241, 354), new Huffman.HuffmanNode(355, 60), new Huffman.HuffmanNode(356, 357),
                new Huffman.HuffmanNode(358, 359), new Huffman.HuffmanNode(204, 360), new Huffman.HuffmanNode(361, 362), new Huffman.HuffmanNode(363, 364),
                new Huffman.HuffmanNode(365, 366), new Huffman.HuffmanNode(195, 367), new Huffman.HuffmanNode(368, 369), new Huffman.HuffmanNode(160, 78),
                new Huffman.HuffmanNode(105, 99), new Huffman.HuffmanNode(370, 371), new Huffman.HuffmanNode(372, 115), new Huffman.HuffmanNode(373, 12),
                new Huffman.HuffmanNode(374, 375), new Huffman.HuffmanNode(376, 13), new Huffman.HuffmanNode(5, 377), new Huffman.HuffmanNode(143, 378),
                new Huffman.HuffmanNode(379, 380), new Huffman.HuffmanNode(381, 207), new Huffman.HuffmanNode(382, 383), new Huffman.HuffmanNode(384, 385),
                new Huffman.HuffmanNode(223, 48), new Huffman.HuffmanNode(386, 24), new Huffman.HuffmanNode(387, 388), new Huffman.HuffmanNode(389, 10),
                new Huffman.HuffmanNode(249, 390), new Huffman.HuffmanNode(391, 159), new Huffman.HuffmanNode(243, 392), new Huffman.HuffmanNode(393, 111),
                new Huffman.HuffmanNode(394, 6), new Huffman.HuffmanNode(395, 396), new Huffman.HuffmanNode(397, 398), new Huffman.HuffmanNode(399, 400),
                new Huffman.HuffmanNode(247, 401), new Huffman.HuffmanNode(402, 403), new Huffman.HuffmanNode(231, 219), new Huffman.HuffmanNode(404, 239),
                new Huffman.HuffmanNode(405, 406), new Huffman.HuffmanNode(407, 408), new Huffman.HuffmanNode(409, 410), new Huffman.HuffmanNode(16, 191),
                new Huffman.HuffmanNode(411, 412), new Huffman.HuffmanNode(413, 96), new Huffman.HuffmanNode(414, 415), new Huffman.HuffmanNode(416, 417),
                new Huffman.HuffmanNode(418, 419), new Huffman.HuffmanNode(420, 2), new Huffman.HuffmanNode(421, 422), new Huffman.HuffmanNode(112, 423),
                new Huffman.HuffmanNode(253, 424), new Huffman.HuffmanNode(64, 425), new Huffman.HuffmanNode(426, 427), new Huffman.HuffmanNode(428, 429),
                new Huffman.HuffmanNode(430, 4), new Huffman.HuffmanNode(431, 432), new Huffman.HuffmanNode(433, 434), new Huffman.HuffmanNode(435, 436),
                new Huffman.HuffmanNode(251, 437), new Huffman.HuffmanNode(438, 8), new Huffman.HuffmanNode(439, 440), new Huffman.HuffmanNode(441, 442),
                new Huffman.HuffmanNode(443, 444), new Huffman.HuffmanNode(445, 446), new Huffman.HuffmanNode(447, 448), new Huffman.HuffmanNode(449, 450),
                new Huffman.HuffmanNode(451, 452), new Huffman.HuffmanNode(63, 453), new Huffman.HuffmanNode(252, 15), new Huffman.HuffmanNode(31, 454),
                new Huffman.HuffmanNode(248, 32), new Huffman.HuffmanNode(455, 240), new Huffman.HuffmanNode(456, 192), new Huffman.HuffmanNode(224, 457),
                new Huffman.HuffmanNode(458, 459), new Huffman.HuffmanNode(127, 460), new Huffman.HuffmanNode(461, 462), new Huffman.HuffmanNode(7, 463),
                new Huffman.HuffmanNode(464, 1), new Huffman.HuffmanNode(465, 3), new Huffman.HuffmanNode(466, 467), new Huffman.HuffmanNode(468, 128),
                new Huffman.HuffmanNode(469, 254), new Huffman.HuffmanNode(470, 85), new Huffman.HuffmanNode(170, 471), new Huffman.HuffmanNode(472, 473),
                new Huffman.HuffmanNode(474, 475), new Huffman.HuffmanNode(476, 477), new Huffman.HuffmanNode(478, 479), new Huffman.HuffmanNode(480, 481),
                new Huffman.HuffmanNode(482, 483), new Huffman.HuffmanNode(484, 485), new Huffman.HuffmanNode(486, 487), new Huffman.HuffmanNode(488, 489),
                new Huffman.HuffmanNode(490, 491), new Huffman.HuffmanNode(492, 493), new Huffman.HuffmanNode(494, 495), new Huffman.HuffmanNode(496, 497),
                new Huffman.HuffmanNode(498, 499), new Huffman.HuffmanNode(500, 501), new Huffman.HuffmanNode(502, 503), new Huffman.HuffmanNode(504, 505),
                new Huffman.HuffmanNode(506, 507), new Huffman.HuffmanNode(255, 508), new Huffman.HuffmanNode(0, 509), new Huffman.HuffmanNode(0, 0)
        };
    }

    private static Huffman.HuffmanNode[] createDict_EGA_GRAPH_CATACOMB3D_V122() {
        return new Huffman.HuffmanNode[] {
                new Huffman.HuffmanNode(210, 178), new Huffman.HuffmanNode(180, 150), new Huffman.HuffmanNode(214, 218), new Huffman.HuffmanNode(173, 37),
                new Huffman.HuffmanNode(256, 146), new Huffman.HuffmanNode(73, 74), new Huffman.HuffmanNode(163, 169), new Huffman.HuffmanNode(165, 137),
                new Huffman.HuffmanNode(154, 181), new Huffman.HuffmanNode(77, 145), new Huffman.HuffmanNode(53, 211), new Huffman.HuffmanNode(45, 91),
                new Huffman.HuffmanNode(172, 90), new Huffman.HuffmanNode(106, 139), new Huffman.HuffmanNode(141, 257), new Huffman.HuffmanNode(89, 209),
                new Huffman.HuffmanNode(122, 166), new Huffman.HuffmanNode(258, 38), new Huffman.HuffmanNode(164, 149), new Huffman.HuffmanNode(92, 203),
                new Huffman.HuffmanNode(212, 161), new Huffman.HuffmanNode(182, 75), new Huffman.HuffmanNode(259, 233), new Huffman.HuffmanNode(133, 157),
                new Huffman.HuffmanNode(66, 189), new Huffman.HuffmanNode(52, 86), new Huffman.HuffmanNode(260, 174), new Huffman.HuffmanNode(261, 262),
                new Huffman.HuffmanNode(94, 118), new Huffman.HuffmanNode(26, 155), new Huffman.HuffmanNode(201, 22), new Huffman.HuffmanNode(18, 237),
                new Huffman.HuffmanNode(263, 44), new Huffman.HuffmanNode(54, 264), new Huffman.HuffmanNode(151, 265), new Huffman.HuffmanNode(185, 50),
                new Huffman.HuffmanNode(202, 266), new Huffman.HuffmanNode(183, 147), new Huffman.HuffmanNode(148, 46), new Huffman.HuffmanNode(197, 217),
                new Huffman.HuffmanNode(41, 167), new Huffman.HuffmanNode(36, 267), new Huffman.HuffmanNode(268, 104), new Huffman.HuffmanNode(269, 43),
                new Huffman.HuffmanNode(270, 100), new Huffman.HuffmanNode(271, 35), new Huffman.HuffmanNode(70, 272), new Huffman.HuffmanNode(72, 221),
                new Huffman.HuffmanNode(220, 109), new Huffman.HuffmanNode(58, 273), new Huffman.HuffmanNode(88, 194), new Huffman.HuffmanNode(274, 188),
                new Huffman.HuffmanNode(177, 186), new Huffman.HuffmanNode(275, 82), new Huffman.HuffmanNode(229, 222), new Huffman.HuffmanNode(93, 276),
                new Huffman.HuffmanNode(277, 278), new Huffman.HuffmanNode(83, 279), new Huffman.HuffmanNode(280, 281), new Huffman.HuffmanNode(282, 33),
                new Huffman.HuffmanNode(283, 284), new Huffman.HuffmanNode(184, 285), new Huffman.HuffmanNode(215, 286), new Huffman.HuffmanNode(228, 113),
                new Huffman.HuffmanNode(142, 98), new Huffman.HuffmanNode(287, 288), new Huffman.HuffmanNode(289, 19), new Huffman.HuffmanNode(81, 125),
                new Huffman.HuffmanNode(290, 69), new Huffman.HuffmanNode(291, 61), new Huffman.HuffmanNode(67, 132), new Huffman.HuffmanNode(292, 293),
                new Huffman.HuffmanNode(226, 144), new Huffman.HuffmanNode(59, 294), new Huffman.HuffmanNode(295, 296), new Huffman.HuffmanNode(117, 39),
                new Huffman.HuffmanNode(297, 71), new Huffman.HuffmanNode(205, 298), new Huffman.HuffmanNode(299, 300), new Huffman.HuffmanNode(301, 158),
                new Huffman.HuffmanNode(236, 20), new Huffman.HuffmanNode(302, 29), new Huffman.HuffmanNode(242, 303), new Huffman.HuffmanNode(130, 304),
                new Huffman.HuffmanNode(213, 200), new Huffman.HuffmanNode(305, 306), new Huffman.HuffmanNode(190, 136), new Huffman.HuffmanNode(244, 171),
                new Huffman.HuffmanNode(40, 162), new Huffman.HuffmanNode(208, 235), new Huffman.HuffmanNode(121, 65), new Huffman.HuffmanNode(307, 308),
                new Huffman.HuffmanNode(123, 176), new Huffman.HuffmanNode(49, 309), new Huffman.HuffmanNode(230, 310), new Huffman.HuffmanNode(17, 311),
                new Huffman.HuffmanNode(187, 107), new Huffman.HuffmanNode(312, 140), new Huffman.HuffmanNode(153, 313), new Huffman.HuffmanNode(134, 314),
                new Huffman.HuffmanNode(232, 234), new Huffman.HuffmanNode(315, 175), new Huffman.HuffmanNode(27, 79), new Huffman.HuffmanNode(108, 316),
                new Huffman.HuffmanNode(9, 138), new Huffman.HuffmanNode(11, 119), new Huffman.HuffmanNode(317, 196), new Huffman.HuffmanNode(318, 238),
                new Huffman.HuffmanNode(319, 47), new Huffman.HuffmanNode(320, 216), new Huffman.HuffmanNode(103, 321), new Huffman.HuffmanNode(97, 246),
                new Huffman.HuffmanNode(322, 55), new Huffman.HuffmanNode(323, 324), new Huffman.HuffmanNode(34, 325), new Huffman.HuffmanNode(198, 25),
                new Huffman.HuffmanNode(245, 326), new Huffman.HuffmanNode(87, 327), new Huffman.HuffmanNode(152, 328), new Huffman.HuffmanNode(23, 329),
                new Huffman.HuffmanNode(330, 179), new Huffman.HuffmanNode(331, 332), new Huffman.HuffmanNode(333, 156), new Huffman.HuffmanNode(102, 21),
                new Huffman.HuffmanNode(42, 126), new Huffman.HuffmanNode(84, 334), new Huffman.HuffmanNode(135, 335), new Huffman.HuffmanNode(336, 337),
                new Huffman.HuffmanNode(110, 206), new Huffman.HuffmanNode(129, 338), new Huffman.HuffmanNode(250, 199), new Huffman.HuffmanNode(339, 14),
                new Huffman.HuffmanNode(340, 341), new Huffman.HuffmanNode(193, 225), new Huffman.HuffmanNode(342, 30), new Huffman.HuffmanNode(343, 344),
                new Huffman.HuffmanNode(57, 51), new Huffman.HuffmanNode(345, 120), new Huffman.HuffmanNode(116, 168), new Huffman.HuffmanNode(80, 346),
                new Huffman.HuffmanNode(114, 347), new Huffman.HuffmanNode(68, 56), new Huffman.HuffmanNode(76, 348), new Huffman.HuffmanNode(124, 349),
                new Huffman.HuffmanNode(95, 28), new Huffman.HuffmanNode(350, 227), new Huffman.HuffmanNode(351, 101), new Huffman.HuffmanNode(352, 131),
                new Huffman.HuffmanNode(62, 353), new Huffman.HuffmanNode(204, 354), new Huffman.HuffmanNode(355, 356), new Huffman.HuffmanNode(357, 241),
                new Huffman.HuffmanNode(358, 359), new Huffman.HuffmanNode(360, 361), new Huffman.HuffmanNode(60, 362), new Huffman.HuffmanNode(363, 364),
                new Huffman.HuffmanNode(365, 366), new Huffman.HuffmanNode(367, 368), new Huffman.HuffmanNode(160, 195), new Huffman.HuffmanNode(369, 78),
                new Huffman.HuffmanNode(105, 370), new Huffman.HuffmanNode(371, 99), new Huffman.HuffmanNode(372, 373), new Huffman.HuffmanNode(115, 374),
                new Huffman.HuffmanNode(375, 12), new Huffman.HuffmanNode(376, 5), new Huffman.HuffmanNode(13, 377), new Huffman.HuffmanNode(378, 379),
                new Huffman.HuffmanNode(380, 143), new Huffman.HuffmanNode(381, 207), new Huffman.HuffmanNode(382, 383), new Huffman.HuffmanNode(223, 384),
                new Huffman.HuffmanNode(385, 48), new Huffman.HuffmanNode(386, 387), new Huffman.HuffmanNode(24, 388), new Huffman.HuffmanNode(389, 249),
                new Huffman.HuffmanNode(10, 390), new Huffman.HuffmanNode(159, 391), new Huffman.HuffmanNode(392, 393), new Huffman.HuffmanNode(243, 6),
                new Huffman.HuffmanNode(394, 111), new Huffman.HuffmanNode(395, 396), new Huffman.HuffmanNode(397, 398), new Huffman.HuffmanNode(399, 231),
                new Huffman.HuffmanNode(247, 400), new Huffman.HuffmanNode(401, 402), new Huffman.HuffmanNode(403, 219), new Huffman.HuffmanNode(404, 239),
                new Huffman.HuffmanNode(405, 406), new Huffman.HuffmanNode(407, 408), new Huffman.HuffmanNode(409, 410), new Huffman.HuffmanNode(191, 411),
                new Huffman.HuffmanNode(16, 412), new Huffman.HuffmanNode(96, 413), new Huffman.HuffmanNode(414, 415), new Huffman.HuffmanNode(416, 417),
                new Huffman.HuffmanNode(418, 419), new Huffman.HuffmanNode(420, 2), new Huffman.HuffmanNode(421, 422), new Huffman.HuffmanNode(112, 253),
                new Huffman.HuffmanNode(423, 424), new Huffman.HuffmanNode(425, 64), new Huffman.HuffmanNode(426, 427), new Huffman.HuffmanNode(428, 429),
                new Huffman.HuffmanNode(430, 431), new Huffman.HuffmanNode(432, 4), new Huffman.HuffmanNode(433, 434), new Huffman.HuffmanNode(435, 436),
                new Huffman.HuffmanNode(251, 437), new Huffman.HuffmanNode(438, 439), new Huffman.HuffmanNode(8, 440), new Huffman.HuffmanNode(441, 442),
                new Huffman.HuffmanNode(443, 444), new Huffman.HuffmanNode(445, 446), new Huffman.HuffmanNode(447, 448), new Huffman.HuffmanNode(449, 450),
                new Huffman.HuffmanNode(451, 452), new Huffman.HuffmanNode(252, 453), new Huffman.HuffmanNode(63, 454), new Huffman.HuffmanNode(31, 15),
                new Huffman.HuffmanNode(455, 32), new Huffman.HuffmanNode(240, 248), new Huffman.HuffmanNode(192, 224), new Huffman.HuffmanNode(456, 457),
                new Huffman.HuffmanNode(458, 127), new Huffman.HuffmanNode(459, 460), new Huffman.HuffmanNode(461, 7), new Huffman.HuffmanNode(462, 463),
                new Huffman.HuffmanNode(464, 1), new Huffman.HuffmanNode(3, 465), new Huffman.HuffmanNode(466, 467), new Huffman.HuffmanNode(468, 469),
                new Huffman.HuffmanNode(128, 254), new Huffman.HuffmanNode(470, 85), new Huffman.HuffmanNode(471, 170), new Huffman.HuffmanNode(472, 473),
                new Huffman.HuffmanNode(474, 475), new Huffman.HuffmanNode(476, 477), new Huffman.HuffmanNode(478, 479), new Huffman.HuffmanNode(480, 481),
                new Huffman.HuffmanNode(482, 483), new Huffman.HuffmanNode(484, 485), new Huffman.HuffmanNode(486, 487), new Huffman.HuffmanNode(488, 489),
                new Huffman.HuffmanNode(490, 491), new Huffman.HuffmanNode(492, 493), new Huffman.HuffmanNode(494, 495), new Huffman.HuffmanNode(496, 497),
                new Huffman.HuffmanNode(498, 499), new Huffman.HuffmanNode(500, 501), new Huffman.HuffmanNode(502, 503), new Huffman.HuffmanNode(504, 505),
                new Huffman.HuffmanNode(506, 507), new Huffman.HuffmanNode(255, 508), new Huffman.HuffmanNode(0, 509), new Huffman.HuffmanNode(0, 0)
        };
    }

    private EgaGraphCatacomb3D() {}
}
