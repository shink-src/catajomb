package org.catajomb.armageddon;

import org.catajomb.engine.AudioRepository;
import org.catajomb.engine.Huffman;

/**
 * Static audio repository definitions for AudioRepositoryArmageddon.
 */
public final class AudioRepositoryArmageddon {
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
    public static final int NOWAYSND = 25;
    public static final int WARPSND = 26;
    public static final int HIT_GATESND = 27;
    public static final int GETGEMSND = 28;
    public static final int BOOMSND = 29;
    public static final int GRELM_DEADSND = 30;
    public static final int FREEZETIMESND = 31;
    public static final int TIMERETURNSND = 32;
    public static final int TICKSND = 33;
    public static final int BODY_EXPLODESND = 34;
    public static final int LASTSOUND = 35;

    public static final Huffman.HuffmanNode[] AUDIO_DICTIONARY = createAudioDictionary();

    public static final int[] AUDIO_REPOSITORY_OFFSETS = {
            0, 29, 203, 328, 398, 445, 510, 624, 688, 701, 735, 793,
            864, 949, 983, 992, 1001, 1067, 1097, 1284, 1313, 1365, 1445, 1491,
            1538, 1547, 1579, 1740, 1845, 1938, 2055, 2160, 2250, 2350, 2362, 2428,
            2469, 2662, 2799, 2889, 2957, 3046, 3172, 3255, 3286, 3396, 3517, 3607,
            3672, 3724, 3745, 3765, 3814, 3853, 4059, 4101, 4166, 4267, 4367, 4424,
            4448, 4499, 4519, 4542, 4583, 4773, 4910, 5015, 5127, 5159, 6325, 6325,
            6325, 6325, 6325, 6325, 6325, 6325, 6325, 6325, 6325, 6325, 6325, 6325,
            6325, 6325, 6325, 6325, 6325, 6325, 6325, 6325, 6325, 6325, 6325, 6325,
            6325, 6325, 6325, 6325, 6325, 6325, 6325, 6325, 6325, 5300, 7104
    };

    public static final AudioRepository.AudioRepositoryStaticData AUDIO_REPOSITORY_ARMAGEDDON =
            new AudioRepository.AudioRepositoryStaticData("AUDIO.ARM", AUDIO_REPOSITORY_OFFSETS, AUDIO_DICTIONARY, LASTSOUND, true);

    private static Huffman.HuffmanNode[] createAudioDictionary() {
        return new Huffman.HuffmanNode[] {
                new Huffman.HuffmanNode(171, 173), new Huffman.HuffmanNode(256, 175), new Huffman.HuffmanNode(257, 185), new Huffman.HuffmanNode(258, 187),
                new Huffman.HuffmanNode(259, 206), new Huffman.HuffmanNode(260, 208), new Huffman.HuffmanNode(261, 213), new Huffman.HuffmanNode(262, 215),
                new Huffman.HuffmanNode(263, 217), new Huffman.HuffmanNode(264, 220), new Huffman.HuffmanNode(265, 222), new Huffman.HuffmanNode(266, 231),
                new Huffman.HuffmanNode(267, 238), new Huffman.HuffmanNode(268, 248), new Huffman.HuffmanNode(269, 250), new Huffman.HuffmanNode(270, 252),
                new Huffman.HuffmanNode(271, 253), new Huffman.HuffmanNode(272, 254), new Huffman.HuffmanNode(273, 189), new Huffman.HuffmanNode(274, 224),
                new Huffman.HuffmanNode(225, 227), new Huffman.HuffmanNode(229, 234), new Huffman.HuffmanNode(247, 275), new Huffman.HuffmanNode(194, 199),
                new Huffman.HuffmanNode(218, 276), new Huffman.HuffmanNode(277, 230), new Huffman.HuffmanNode(89, 201), new Huffman.HuffmanNode(210, 221),
                new Huffman.HuffmanNode(226, 233), new Huffman.HuffmanNode(236, 278), new Huffman.HuffmanNode(251, 87), new Huffman.HuffmanNode(279, 203),
                new Huffman.HuffmanNode(216, 280), new Huffman.HuffmanNode(281, 237), new Huffman.HuffmanNode(161, 166), new Huffman.HuffmanNode(214, 219),
                new Huffman.HuffmanNode(232, 282), new Huffman.HuffmanNode(94, 133), new Huffman.HuffmanNode(134, 143), new Huffman.HuffmanNode(154, 283),
                new Huffman.HuffmanNode(284, 285), new Huffman.HuffmanNode(243, 246), new Huffman.HuffmanNode(124, 145), new Huffman.HuffmanNode(169, 286),
                new Huffman.HuffmanNode(82, 113), new Huffman.HuffmanNode(140, 147), new Huffman.HuffmanNode(287, 202), new Huffman.HuffmanNode(288, 289),
                new Huffman.HuffmanNode(245, 59), new Huffman.HuffmanNode(73, 131), new Huffman.HuffmanNode(152, 190), new Huffman.HuffmanNode(209, 78),
                new Huffman.HuffmanNode(101, 126), new Huffman.HuffmanNode(129, 141), new Huffman.HuffmanNode(290, 174), new Huffman.HuffmanNode(188, 291),
                new Huffman.HuffmanNode(223, 120), new Huffman.HuffmanNode(121, 159), new Huffman.HuffmanNode(164, 168), new Huffman.HuffmanNode(176, 192),
                new Huffman.HuffmanNode(195, 196), new Huffman.HuffmanNode(204, 205), new Huffman.HuffmanNode(292, 293), new Huffman.HuffmanNode(96, 294),
                new Huffman.HuffmanNode(142, 295), new Huffman.HuffmanNode(157, 191), new Huffman.HuffmanNode(197, 296), new Huffman.HuffmanNode(297, 244),
                new Huffman.HuffmanNode(61, 108), new Huffman.HuffmanNode(110, 13), new Huffman.HuffmanNode(106, 298), new Huffman.HuffmanNode(127, 130),
                new Huffman.HuffmanNode(299, 211), new Huffman.HuffmanNode(8, 12), new Huffman.HuffmanNode(24, 71), new Huffman.HuffmanNode(93, 115),
                new Huffman.HuffmanNode(193, 200), new Huffman.HuffmanNode(300, 100), new Huffman.HuffmanNode(104, 117), new Huffman.HuffmanNode(136, 138),
                new Huffman.HuffmanNode(301, 144), new Huffman.HuffmanNode(151, 158), new Huffman.HuffmanNode(177, 302), new Huffman.HuffmanNode(303, 241),
                new Huffman.HuffmanNode(249, 19), new Huffman.HuffmanNode(55, 75), new Huffman.HuffmanNode(137, 212), new Huffman.HuffmanNode(235, 304),
                new Huffman.HuffmanNode(66, 68), new Huffman.HuffmanNode(305, 306), new Huffman.HuffmanNode(255, 70), new Huffman.HuffmanNode(91, 92),
                new Huffman.HuffmanNode(95, 99), new Huffman.HuffmanNode(149, 160), new Huffman.HuffmanNode(165, 172), new Huffman.HuffmanNode(307, 28),
                new Huffman.HuffmanNode(308, 107), new Huffman.HuffmanNode(111, 116), new Huffman.HuffmanNode(309, 310), new Huffman.HuffmanNode(311, 239),
                new Huffman.HuffmanNode(36, 37), new Huffman.HuffmanNode(53, 114), new Huffman.HuffmanNode(155, 312), new Huffman.HuffmanNode(7, 58),
                new Huffman.HuffmanNode(60, 77), new Huffman.HuffmanNode(86, 88), new Huffman.HuffmanNode(119, 313), new Huffman.HuffmanNode(125, 146),
                new Huffman.HuffmanNode(153, 314), new Huffman.HuffmanNode(315, 316), new Huffman.HuffmanNode(317, 45), new Huffman.HuffmanNode(98, 318),
                new Huffman.HuffmanNode(9, 80), new Huffman.HuffmanNode(319, 135), new Huffman.HuffmanNode(320, 321), new Huffman.HuffmanNode(322, 323),
                new Huffman.HuffmanNode(64, 109), new Huffman.HuffmanNode(112, 162), new Huffman.HuffmanNode(167, 182), new Huffman.HuffmanNode(31, 324),
                new Huffman.HuffmanNode(74, 132), new Huffman.HuffmanNode(170, 69), new Huffman.HuffmanNode(325, 123), new Huffman.HuffmanNode(23, 29),
                new Huffman.HuffmanNode(51, 103), new Huffman.HuffmanNode(326, 327), new Huffman.HuffmanNode(128, 328), new Huffman.HuffmanNode(21, 27),
                new Huffman.HuffmanNode(44, 62), new Huffman.HuffmanNode(228, 329), new Huffman.HuffmanNode(330, 32), new Huffman.HuffmanNode(331, 102),
                new Huffman.HuffmanNode(332, 65), new Huffman.HuffmanNode(72, 186), new Huffman.HuffmanNode(57, 81), new Huffman.HuffmanNode(333, 90),
                new Huffman.HuffmanNode(334, 335), new Huffman.HuffmanNode(139, 336), new Huffman.HuffmanNode(150, 337), new Huffman.HuffmanNode(338, 339),
                new Huffman.HuffmanNode(38, 54), new Huffman.HuffmanNode(198, 340), new Huffman.HuffmanNode(341, 342), new Huffman.HuffmanNode(180, 343),
                new Huffman.HuffmanNode(20, 35), new Huffman.HuffmanNode(39, 52), new Huffman.HuffmanNode(56, 83), new Huffman.HuffmanNode(18, 344),
                new Huffman.HuffmanNode(345, 97), new Huffman.HuffmanNode(16, 346), new Huffman.HuffmanNode(25, 48), new Huffman.HuffmanNode(50, 347),
                new Huffman.HuffmanNode(348, 349), new Huffman.HuffmanNode(350, 351), new Huffman.HuffmanNode(15, 33), new Huffman.HuffmanNode(79, 84),
                new Huffman.HuffmanNode(352, 353), new Huffman.HuffmanNode(354, 355), new Huffman.HuffmanNode(11, 30), new Huffman.HuffmanNode(356, 47),
                new Huffman.HuffmanNode(357, 358), new Huffman.HuffmanNode(207, 359), new Huffman.HuffmanNode(34, 360), new Huffman.HuffmanNode(361, 362),
                new Huffman.HuffmanNode(363, 148), new Huffman.HuffmanNode(364, 365), new Huffman.HuffmanNode(2, 40), new Huffman.HuffmanNode(181, 366),
                new Huffman.HuffmanNode(367, 240), new Huffman.HuffmanNode(26, 368), new Huffman.HuffmanNode(369, 370), new Huffman.HuffmanNode(371, 85),
                new Huffman.HuffmanNode(41, 372), new Huffman.HuffmanNode(105, 373), new Huffman.HuffmanNode(374, 46), new Huffman.HuffmanNode(375, 376),
                new Huffman.HuffmanNode(242, 377), new Huffman.HuffmanNode(378, 178), new Huffman.HuffmanNode(379, 380), new Huffman.HuffmanNode(381, 382),
                new Huffman.HuffmanNode(163, 6), new Huffman.HuffmanNode(17, 383), new Huffman.HuffmanNode(384, 4), new Huffman.HuffmanNode(385, 386),
                new Huffman.HuffmanNode(387, 388), new Huffman.HuffmanNode(389, 118), new Huffman.HuffmanNode(14, 390), new Huffman.HuffmanNode(391, 392),
                new Huffman.HuffmanNode(393, 394), new Huffman.HuffmanNode(395, 156), new Huffman.HuffmanNode(396, 397), new Huffman.HuffmanNode(398, 122),
                new Huffman.HuffmanNode(399, 400), new Huffman.HuffmanNode(401, 402), new Huffman.HuffmanNode(3, 403), new Huffman.HuffmanNode(63, 404),
                new Huffman.HuffmanNode(405, 76), new Huffman.HuffmanNode(406, 407), new Huffman.HuffmanNode(408, 22), new Huffman.HuffmanNode(409, 5),
                new Huffman.HuffmanNode(43, 410), new Huffman.HuffmanNode(411, 412), new Huffman.HuffmanNode(413, 184), new Huffman.HuffmanNode(414, 415),
                new Huffman.HuffmanNode(416, 67), new Huffman.HuffmanNode(417, 418), new Huffman.HuffmanNode(419, 420), new Huffman.HuffmanNode(421, 183),
                new Huffman.HuffmanNode(422, 423), new Huffman.HuffmanNode(424, 425), new Huffman.HuffmanNode(426, 427), new Huffman.HuffmanNode(428, 429),
                new Huffman.HuffmanNode(430, 431), new Huffman.HuffmanNode(432, 433), new Huffman.HuffmanNode(179, 434), new Huffman.HuffmanNode(435, 436),
                new Huffman.HuffmanNode(437, 438), new Huffman.HuffmanNode(439, 440), new Huffman.HuffmanNode(441, 49), new Huffman.HuffmanNode(442, 443),
                new Huffman.HuffmanNode(444, 445), new Huffman.HuffmanNode(1, 446), new Huffman.HuffmanNode(447, 448), new Huffman.HuffmanNode(449, 450),
                new Huffman.HuffmanNode(10, 451), new Huffman.HuffmanNode(452, 453), new Huffman.HuffmanNode(454, 455), new Huffman.HuffmanNode(456, 457),
                new Huffman.HuffmanNode(458, 459), new Huffman.HuffmanNode(42, 460), new Huffman.HuffmanNode(461, 462), new Huffman.HuffmanNode(463, 464),
                new Huffman.HuffmanNode(465, 466), new Huffman.HuffmanNode(467, 468), new Huffman.HuffmanNode(469, 470), new Huffman.HuffmanNode(471, 472),
                new Huffman.HuffmanNode(473, 474), new Huffman.HuffmanNode(475, 476), new Huffman.HuffmanNode(477, 478), new Huffman.HuffmanNode(479, 480),
                new Huffman.HuffmanNode(481, 482), new Huffman.HuffmanNode(483, 484), new Huffman.HuffmanNode(485, 486), new Huffman.HuffmanNode(487, 488),
                new Huffman.HuffmanNode(489, 490), new Huffman.HuffmanNode(491, 492), new Huffman.HuffmanNode(493, 494), new Huffman.HuffmanNode(495, 496),
                new Huffman.HuffmanNode(497, 498), new Huffman.HuffmanNode(499, 500), new Huffman.HuffmanNode(501, 502), new Huffman.HuffmanNode(503, 504),
                new Huffman.HuffmanNode(505, 506), new Huffman.HuffmanNode(507, 0), new Huffman.HuffmanNode(508, 509), new Huffman.HuffmanNode(0, 0)
        };
    }

    private AudioRepositoryArmageddon() {}
}
