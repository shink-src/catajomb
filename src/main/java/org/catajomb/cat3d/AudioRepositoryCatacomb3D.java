package org.catajomb.cat3d;

import org.catajomb.engine.AudioRepository;
import org.catajomb.engine.Huffman;

/**
 * Static audio repository definitions for AudioRepositoryCatacomb3D.
 */
public final class AudioRepositoryCatacomb3D {
    public static final int HITWALLSND = 0;
    public static final int WARPUPSND = 1;
    public static final int WARPDOWNSND = 2;
    public static final int GETBOLTSND = 3;
    public static final int GETNUKESND = 4;
    public static final int GETPOTIONSND = 5;
    public static final int GETKEYSND = 6;
    public static final int GETSCROLLSND = 7;
    public static final int GETPOINTSSND = 8;
    public static final int USEBOLTSND = 9;
    public static final int USENUKESND = 10;
    public static final int USEPOTIONSND = 11;
    public static final int USEKEYSND = 12;
    public static final int NOITEMSND = 13;
    public static final int WALK1SND = 14;
    public static final int WALK2SND = 15;
    public static final int TAKEDAMAGESND = 16;
    public static final int MONSTERMISSSND = 17;
    public static final int GAMEOVERSND = 18;
    public static final int SHOOTSND = 19;
    public static final int BIGSHOOTSND = 20;
    public static final int SHOOTWALLSND = 21;
    public static final int SHOOTMONSTERSND = 22;
    public static final int TAKEDMGHURTSND = 23;
    public static final int BALLBOUNCESND = 24;
    public static final int COMPSCOREDSND = 25;
    public static final int KEENSCOREDSND = 26;
    public static final int COMPPADDLESND = 27;
    public static final int KEENPADDLESND = 28;
    public static final int NOWAYSND = 29;
    public static final int LASTSOUND = 30;

    public static final Huffman.HuffmanNode[] AUDIO_DICTIONARY = createAudioDictionary();

    public static final int[] AUDIO_REPOSITORY_OFFSETS = {
            0, 16, 137, 234, 284, 331, 379, 432, 491, 502, 538, 588,
            638, 715, 749, 758, 767, 838, 865, 1033, 1063, 1113, 1149, 1195,
            1237, 1246, 1295, 1340, 1351, 1360, 1395, 1421, 1552, 1657, 1725, 1787,
            1852, 1925, 2001, 2031, 2079, 2174, 2239, 2413, 2463, 2482, 2501, 2553,
            2590, 2780, 2820, 2880, 2924, 2985, 3041, 3065, 3137, 3198, 3222, 3246,
            4284, 4284, 4284, 4284, 4284, 4284, 4284, 4284, 4284, 4284, 4284, 4284,
            4284, 4284, 4284, 4284, 4284, 4284, 4284, 4284, 4284, 4284, 4284, 4284,
            4284, 4284, 4284, 4284, 4284, 4284, 3300, 5062
    };

    public static final AudioRepository.AudioRepositoryStaticData AUDIO_REPOSITORY_CATACOMB3D =
            new AudioRepository.AudioRepositoryStaticData("AUDIO.C3D", AUDIO_REPOSITORY_OFFSETS, AUDIO_DICTIONARY, LASTSOUND, false);

    private static Huffman.HuffmanNode[] createAudioDictionary() {
        return new Huffman.HuffmanNode[] {
                new Huffman.HuffmanNode(171, 173), new Huffman.HuffmanNode(256, 175), new Huffman.HuffmanNode(257, 185), new Huffman.HuffmanNode(258, 187),
                new Huffman.HuffmanNode(259, 206), new Huffman.HuffmanNode(260, 213), new Huffman.HuffmanNode(261, 215), new Huffman.HuffmanNode(262, 217),
                new Huffman.HuffmanNode(263, 220), new Huffman.HuffmanNode(264, 222), new Huffman.HuffmanNode(265, 231), new Huffman.HuffmanNode(266, 238),
                new Huffman.HuffmanNode(267, 248), new Huffman.HuffmanNode(268, 252), new Huffman.HuffmanNode(269, 254), new Huffman.HuffmanNode(270, 189),
                new Huffman.HuffmanNode(271, 192), new Huffman.HuffmanNode(201, 219), new Huffman.HuffmanNode(224, 227), new Huffman.HuffmanNode(229, 230),
                new Huffman.HuffmanNode(234, 89), new Huffman.HuffmanNode(110, 126), new Huffman.HuffmanNode(272, 176), new Huffman.HuffmanNode(194, 199),
                new Huffman.HuffmanNode(273, 208), new Huffman.HuffmanNode(274, 275), new Huffman.HuffmanNode(250, 93), new Huffman.HuffmanNode(99, 101),
                new Huffman.HuffmanNode(102, 121), new Huffman.HuffmanNode(152, 172), new Huffman.HuffmanNode(174, 210), new Huffman.HuffmanNode(216, 221),
                new Huffman.HuffmanNode(223, 233), new Huffman.HuffmanNode(276, 236), new Huffman.HuffmanNode(243, 253), new Huffman.HuffmanNode(82, 86),
                new Huffman.HuffmanNode(87, 94), new Huffman.HuffmanNode(277, 120), new Huffman.HuffmanNode(134, 143), new Huffman.HuffmanNode(145, 157),
                new Huffman.HuffmanNode(169, 278), new Huffman.HuffmanNode(188, 279), new Huffman.HuffmanNode(280, 203), new Huffman.HuffmanNode(281, 225),
                new Huffman.HuffmanNode(237, 239), new Huffman.HuffmanNode(246, 61), new Huffman.HuffmanNode(78, 95), new Huffman.HuffmanNode(96, 106),
                new Huffman.HuffmanNode(108, 123), new Huffman.HuffmanNode(140, 151), new Huffman.HuffmanNode(154, 159), new Huffman.HuffmanNode(166, 170),
                new Huffman.HuffmanNode(191, 232), new Huffman.HuffmanNode(282, 70), new Huffman.HuffmanNode(283, 100), new Huffman.HuffmanNode(284, 107),
                new Huffman.HuffmanNode(113, 124), new Huffman.HuffmanNode(138, 144), new Huffman.HuffmanNode(285, 161), new Huffman.HuffmanNode(286, 287),
                new Huffman.HuffmanNode(218, 288), new Huffman.HuffmanNode(289, 235), new Huffman.HuffmanNode(290, 247), new Huffman.HuffmanNode(249, 90),
                new Huffman.HuffmanNode(91, 104), new Huffman.HuffmanNode(115, 127), new Huffman.HuffmanNode(131, 133), new Huffman.HuffmanNode(209, 226),
                new Huffman.HuffmanNode(12, 29), new Huffman.HuffmanNode(32, 57), new Huffman.HuffmanNode(291, 292), new Huffman.HuffmanNode(109, 293),
                new Huffman.HuffmanNode(114, 119), new Huffman.HuffmanNode(129, 130), new Huffman.HuffmanNode(294, 137), new Huffman.HuffmanNode(295, 146),
                new Huffman.HuffmanNode(296, 297), new Huffman.HuffmanNode(197, 298), new Huffman.HuffmanNode(204, 299), new Huffman.HuffmanNode(300, 244),
                new Huffman.HuffmanNode(26, 28), new Huffman.HuffmanNode(69, 71), new Huffman.HuffmanNode(92, 98), new Huffman.HuffmanNode(111, 156),
                new Huffman.HuffmanNode(164, 195), new Huffman.HuffmanNode(301, 27), new Huffman.HuffmanNode(34, 58), new Huffman.HuffmanNode(60, 65),
                new Huffman.HuffmanNode(66, 302), new Huffman.HuffmanNode(303, 304), new Huffman.HuffmanNode(305, 147), new Huffman.HuffmanNode(149, 153),
                new Huffman.HuffmanNode(306, 307), new Huffman.HuffmanNode(308, 202), new Huffman.HuffmanNode(214, 241), new Huffman.HuffmanNode(20, 68),
                new Huffman.HuffmanNode(88, 141), new Huffman.HuffmanNode(168, 193), new Huffman.HuffmanNode(196, 205), new Huffman.HuffmanNode(309, 64),
                new Huffman.HuffmanNode(310, 311), new Huffman.HuffmanNode(312, 313), new Huffman.HuffmanNode(148, 314), new Huffman.HuffmanNode(315, 177),
                new Huffman.HuffmanNode(316, 317), new Huffman.HuffmanNode(318, 13), new Huffman.HuffmanNode(118, 165), new Huffman.HuffmanNode(167, 200),
                new Huffman.HuffmanNode(319, 62), new Huffman.HuffmanNode(320, 321), new Huffman.HuffmanNode(322, 323), new Huffman.HuffmanNode(212, 19),
                new Huffman.HuffmanNode(36, 59), new Huffman.HuffmanNode(125, 132), new Huffman.HuffmanNode(198, 255), new Huffman.HuffmanNode(324, 325),
                new Huffman.HuffmanNode(41, 56), new Huffman.HuffmanNode(72, 75), new Huffman.HuffmanNode(326, 327), new Huffman.HuffmanNode(328, 329),
                new Huffman.HuffmanNode(330, 135), new Huffman.HuffmanNode(331, 158), new Huffman.HuffmanNode(332, 333), new Huffman.HuffmanNode(334, 335),
                new Huffman.HuffmanNode(245, 7), new Huffman.HuffmanNode(25, 35), new Huffman.HuffmanNode(45, 73), new Huffman.HuffmanNode(80, 128),
                new Huffman.HuffmanNode(136, 162), new Huffman.HuffmanNode(8, 18), new Huffman.HuffmanNode(336, 37), new Huffman.HuffmanNode(44, 337),
                new Huffman.HuffmanNode(338, 339), new Huffman.HuffmanNode(112, 160), new Huffman.HuffmanNode(340, 251), new Huffman.HuffmanNode(116, 341),
                new Huffman.HuffmanNode(342, 39), new Huffman.HuffmanNode(55, 343), new Huffman.HuffmanNode(344, 345), new Huffman.HuffmanNode(346, 347),
                new Huffman.HuffmanNode(348, 349), new Huffman.HuffmanNode(350, 23), new Huffman.HuffmanNode(51, 76), new Huffman.HuffmanNode(351, 21),
                new Huffman.HuffmanNode(38, 74), new Huffman.HuffmanNode(352, 353), new Huffman.HuffmanNode(180, 354), new Huffman.HuffmanNode(211, 33),
                new Huffman.HuffmanNode(77, 103), new Huffman.HuffmanNode(117, 355), new Huffman.HuffmanNode(24, 356), new Huffman.HuffmanNode(357, 142),
                new Huffman.HuffmanNode(358, 359), new Huffman.HuffmanNode(360, 81), new Huffman.HuffmanNode(84, 181), new Huffman.HuffmanNode(207, 361),
                new Huffman.HuffmanNode(9, 83), new Huffman.HuffmanNode(362, 363), new Huffman.HuffmanNode(186, 49), new Huffman.HuffmanNode(53, 364),
                new Huffman.HuffmanNode(63, 365), new Huffman.HuffmanNode(97, 366), new Huffman.HuffmanNode(139, 2), new Huffman.HuffmanNode(367, 368),
                new Huffman.HuffmanNode(369, 370), new Huffman.HuffmanNode(47, 48), new Huffman.HuffmanNode(79, 85), new Huffman.HuffmanNode(105, 150),
                new Huffman.HuffmanNode(155, 242), new Huffman.HuffmanNode(371, 16), new Huffman.HuffmanNode(22, 372), new Huffman.HuffmanNode(54, 373),
                new Huffman.HuffmanNode(374, 375), new Huffman.HuffmanNode(376, 377), new Huffman.HuffmanNode(378, 379), new Huffman.HuffmanNode(182, 380),
                new Huffman.HuffmanNode(381, 382), new Huffman.HuffmanNode(383, 384), new Huffman.HuffmanNode(31, 228), new Huffman.HuffmanNode(385, 386),
                new Huffman.HuffmanNode(387, 388), new Huffman.HuffmanNode(389, 390), new Huffman.HuffmanNode(17, 11), new Huffman.HuffmanNode(14, 391),
                new Huffman.HuffmanNode(190, 240), new Huffman.HuffmanNode(392, 46), new Huffman.HuffmanNode(393, 394), new Huffman.HuffmanNode(395, 396),
                new Huffman.HuffmanNode(397, 398), new Huffman.HuffmanNode(399, 400), new Huffman.HuffmanNode(401, 402), new Huffman.HuffmanNode(403, 6),
                new Huffman.HuffmanNode(15, 50), new Huffman.HuffmanNode(404, 405), new Huffman.HuffmanNode(406, 40), new Huffman.HuffmanNode(43, 407),
                new Huffman.HuffmanNode(408, 163), new Huffman.HuffmanNode(409, 410), new Huffman.HuffmanNode(411, 412), new Huffman.HuffmanNode(413, 414),
                new Huffman.HuffmanNode(415, 30), new Huffman.HuffmanNode(178, 5), new Huffman.HuffmanNode(416, 417), new Huffman.HuffmanNode(418, 419),
                new Huffman.HuffmanNode(420, 421), new Huffman.HuffmanNode(422, 423), new Huffman.HuffmanNode(424, 425), new Huffman.HuffmanNode(426, 427),
                new Huffman.HuffmanNode(428, 122), new Huffman.HuffmanNode(429, 430), new Huffman.HuffmanNode(4, 431), new Huffman.HuffmanNode(432, 433),
                new Huffman.HuffmanNode(434, 3), new Huffman.HuffmanNode(435, 436), new Huffman.HuffmanNode(437, 183), new Huffman.HuffmanNode(438, 439),
                new Huffman.HuffmanNode(67, 52), new Huffman.HuffmanNode(440, 184), new Huffman.HuffmanNode(441, 442), new Huffman.HuffmanNode(443, 444),
                new Huffman.HuffmanNode(445, 446), new Huffman.HuffmanNode(1, 447), new Huffman.HuffmanNode(448, 449), new Huffman.HuffmanNode(450, 451),
                new Huffman.HuffmanNode(452, 179), new Huffman.HuffmanNode(453, 454), new Huffman.HuffmanNode(455, 456), new Huffman.HuffmanNode(10, 457),
                new Huffman.HuffmanNode(458, 459), new Huffman.HuffmanNode(460, 461), new Huffman.HuffmanNode(462, 463), new Huffman.HuffmanNode(464, 465),
                new Huffman.HuffmanNode(466, 467), new Huffman.HuffmanNode(468, 469), new Huffman.HuffmanNode(470, 42), new Huffman.HuffmanNode(471, 472),
                new Huffman.HuffmanNode(473, 474), new Huffman.HuffmanNode(475, 476), new Huffman.HuffmanNode(477, 478), new Huffman.HuffmanNode(479, 480),
                new Huffman.HuffmanNode(481, 482), new Huffman.HuffmanNode(483, 484), new Huffman.HuffmanNode(485, 486), new Huffman.HuffmanNode(487, 488),
                new Huffman.HuffmanNode(489, 490), new Huffman.HuffmanNode(491, 492), new Huffman.HuffmanNode(493, 494), new Huffman.HuffmanNode(495, 496),
                new Huffman.HuffmanNode(497, 498), new Huffman.HuffmanNode(499, 500), new Huffman.HuffmanNode(501, 502), new Huffman.HuffmanNode(503, 504),
                new Huffman.HuffmanNode(505, 506), new Huffman.HuffmanNode(507, 508), new Huffman.HuffmanNode(0, 509), new Huffman.HuffmanNode(0, 0)
        };
    }

    private AudioRepositoryCatacomb3D() {}
}
