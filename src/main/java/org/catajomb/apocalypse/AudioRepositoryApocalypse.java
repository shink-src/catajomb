package org.catajomb.apocalypse;

import org.catajomb.engine.AudioRepository;
import org.catajomb.engine.Huffman;

/**
 * Static audio repository definitions for AudioRepositoryApocalypse.
 */
public final class AudioRepositoryApocalypse {
    public static final int HITWALLSND = 0;
    public static final int WARPUPSND = 1;
    public static final int WARPDOWNSND = 2;
    public static final int GETBOLTSND = 3;
    public static final int GETNUKESND = 4;
    public static final int GETPOTIONSND = 5;
    public static final int GETKEYSND = 6;
    public static final int PORTALSND = 7;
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
    public static final int LARGEMONSTERSND = 35;
    public static final int SMALLMONSTERSND = 36;
    public static final int LASTSOUND = 37;

    public static final Huffman.HuffmanNode[] AUDIO_DICTIONARY = createAudioDictionary();

    public static final int[] AUDIO_REPOSITORY_OFFSETS = {
            0, 29, 203, 327, 397, 444, 510, 623, 691, 700, 734, 791,
            862, 947, 982, 991, 1000, 1065, 1094, 1281, 1310, 1362, 1441, 1487,
            1534, 1543, 1575, 1736, 1842, 1936, 2051, 2156, 2245, 2345, 2357, 2418,
            2499, 2551, 2592, 2786, 2922, 3010, 3078, 3167, 3293, 3333, 3364, 3473,
            3594, 3684, 3750, 3803, 3824, 3844, 3894, 3933, 4139, 4181, 4246, 4346,
            4447, 4505, 4530, 4582, 4602, 4626, 4667, 4857, 4994, 5099, 5206, 5239,
            5374, 5489, 6671, 6671, 6671, 6671, 6671, 6671, 6671, 6671, 6671, 6671,
            6671, 6671, 6671, 6671, 6671, 6671, 6671, 6671, 6671, 6671, 6671, 6671,
            6671, 6671, 6671, 6671, 6671, 6671, 6671, 6671, 6671, 6671, 6671, 6671,
            6671, 6671, 6671, 5559, 7366
    };

    public static final AudioRepository.AudioRepositoryStaticData AUDIO_REPOSITORY_APOCALYPSE =
            new AudioRepository.AudioRepositoryStaticData("AUDIO.APC", AUDIO_REPOSITORY_OFFSETS, AUDIO_DICTIONARY, LASTSOUND, true);

    private static Huffman.HuffmanNode[] createAudioDictionary() {
        return new Huffman.HuffmanNode[] {
                new Huffman.HuffmanNode(171, 173), new Huffman.HuffmanNode(256, 175), new Huffman.HuffmanNode(257, 185), new Huffman.HuffmanNode(258, 206),
                new Huffman.HuffmanNode(259, 213), new Huffman.HuffmanNode(260, 215), new Huffman.HuffmanNode(261, 217), new Huffman.HuffmanNode(262, 220),
                new Huffman.HuffmanNode(263, 222), new Huffman.HuffmanNode(264, 231), new Huffman.HuffmanNode(265, 238), new Huffman.HuffmanNode(266, 248),
                new Huffman.HuffmanNode(267, 250), new Huffman.HuffmanNode(268, 252), new Huffman.HuffmanNode(269, 253), new Huffman.HuffmanNode(270, 254),
                new Huffman.HuffmanNode(271, 87), new Huffman.HuffmanNode(272, 189), new Huffman.HuffmanNode(224, 227), new Huffman.HuffmanNode(229, 234),
                new Huffman.HuffmanNode(247, 273), new Huffman.HuffmanNode(194, 199), new Huffman.HuffmanNode(208, 218), new Huffman.HuffmanNode(274, 275),
                new Huffman.HuffmanNode(230, 251), new Huffman.HuffmanNode(89, 201), new Huffman.HuffmanNode(210, 221), new Huffman.HuffmanNode(225, 233),
                new Huffman.HuffmanNode(236, 276), new Huffman.HuffmanNode(187, 277), new Huffman.HuffmanNode(203, 278), new Huffman.HuffmanNode(214, 216),
                new Huffman.HuffmanNode(279, 280), new Huffman.HuffmanNode(237, 161), new Huffman.HuffmanNode(166, 219), new Huffman.HuffmanNode(226, 232),
                new Huffman.HuffmanNode(281, 134), new Huffman.HuffmanNode(143, 282), new Huffman.HuffmanNode(283, 284), new Huffman.HuffmanNode(243, 94),
                new Huffman.HuffmanNode(124, 133), new Huffman.HuffmanNode(113, 140), new Huffman.HuffmanNode(145, 154), new Huffman.HuffmanNode(169, 285),
                new Huffman.HuffmanNode(202, 286), new Huffman.HuffmanNode(287, 288), new Huffman.HuffmanNode(82, 131), new Huffman.HuffmanNode(147, 190),
                new Huffman.HuffmanNode(204, 209), new Huffman.HuffmanNode(289, 246), new Huffman.HuffmanNode(126, 129), new Huffman.HuffmanNode(152, 290),
                new Huffman.HuffmanNode(195, 223), new Huffman.HuffmanNode(291, 245), new Huffman.HuffmanNode(73, 78), new Huffman.HuffmanNode(120, 141),
                new Huffman.HuffmanNode(159, 164), new Huffman.HuffmanNode(168, 192), new Huffman.HuffmanNode(196, 200), new Huffman.HuffmanNode(205, 211),
                new Huffman.HuffmanNode(59, 292), new Huffman.HuffmanNode(101, 121), new Huffman.HuffmanNode(293, 174), new Huffman.HuffmanNode(191, 197),
                new Huffman.HuffmanNode(294, 54), new Huffman.HuffmanNode(96, 110), new Huffman.HuffmanNode(176, 193), new Huffman.HuffmanNode(295, 13),
                new Huffman.HuffmanNode(61, 108), new Huffman.HuffmanNode(117, 296), new Huffman.HuffmanNode(142, 157), new Huffman.HuffmanNode(8, 12),
                new Huffman.HuffmanNode(106, 130), new Huffman.HuffmanNode(244, 24), new Huffman.HuffmanNode(71, 297), new Huffman.HuffmanNode(127, 136),
                new Huffman.HuffmanNode(298, 299), new Huffman.HuffmanNode(188, 300), new Huffman.HuffmanNode(212, 301), new Huffman.HuffmanNode(55, 93),
                new Huffman.HuffmanNode(144, 151), new Huffman.HuffmanNode(160, 186), new Huffman.HuffmanNode(249, 19), new Huffman.HuffmanNode(75, 302),
                new Huffman.HuffmanNode(100, 115), new Huffman.HuffmanNode(138, 303), new Huffman.HuffmanNode(304, 235), new Huffman.HuffmanNode(305, 255),
                new Huffman.HuffmanNode(66, 68), new Huffman.HuffmanNode(92, 104), new Huffman.HuffmanNode(137, 149), new Huffman.HuffmanNode(165, 172),
                new Huffman.HuffmanNode(177, 28), new Huffman.HuffmanNode(53, 99), new Huffman.HuffmanNode(116, 306), new Huffman.HuffmanNode(307, 308),
                new Huffman.HuffmanNode(309, 239), new Huffman.HuffmanNode(241, 7), new Huffman.HuffmanNode(37, 70), new Huffman.HuffmanNode(91, 107),
                new Huffman.HuffmanNode(36, 310), new Huffman.HuffmanNode(88, 95), new Huffman.HuffmanNode(311, 155), new Huffman.HuffmanNode(312, 313),
                new Huffman.HuffmanNode(314, 315), new Huffman.HuffmanNode(45, 58), new Huffman.HuffmanNode(60, 86), new Huffman.HuffmanNode(98, 114),
                new Huffman.HuffmanNode(119, 146), new Huffman.HuffmanNode(9, 316), new Huffman.HuffmanNode(77, 80), new Huffman.HuffmanNode(317, 112),
                new Huffman.HuffmanNode(125, 318), new Huffman.HuffmanNode(158, 319), new Huffman.HuffmanNode(111, 135), new Huffman.HuffmanNode(153, 182),
                new Huffman.HuffmanNode(320, 64), new Huffman.HuffmanNode(321, 109), new Huffman.HuffmanNode(167, 322), new Huffman.HuffmanNode(132, 162),
                new Huffman.HuffmanNode(170, 323), new Huffman.HuffmanNode(31, 324), new Huffman.HuffmanNode(103, 325), new Huffman.HuffmanNode(123, 326),
                new Huffman.HuffmanNode(44, 51), new Huffman.HuffmanNode(69, 74), new Huffman.HuffmanNode(228, 327), new Huffman.HuffmanNode(23, 29),
                new Huffman.HuffmanNode(62, 328), new Huffman.HuffmanNode(72, 329), new Huffman.HuffmanNode(27, 65), new Huffman.HuffmanNode(330, 81),
                new Huffman.HuffmanNode(331, 128), new Huffman.HuffmanNode(139, 332), new Huffman.HuffmanNode(333, 198), new Huffman.HuffmanNode(334, 57),
                new Huffman.HuffmanNode(102, 150), new Huffman.HuffmanNode(38, 335), new Huffman.HuffmanNode(336, 337), new Huffman.HuffmanNode(180, 21),
                new Huffman.HuffmanNode(338, 39), new Huffman.HuffmanNode(40, 50), new Huffman.HuffmanNode(56, 339), new Huffman.HuffmanNode(83, 90),
                new Huffman.HuffmanNode(340, 341), new Huffman.HuffmanNode(342, 343), new Huffman.HuffmanNode(15, 18), new Huffman.HuffmanNode(35, 344),
                new Huffman.HuffmanNode(345, 346), new Huffman.HuffmanNode(347, 16), new Huffman.HuffmanNode(20, 25), new Huffman.HuffmanNode(48, 52),
                new Huffman.HuffmanNode(348, 11), new Huffman.HuffmanNode(349, 350), new Huffman.HuffmanNode(351, 352), new Huffman.HuffmanNode(84, 353),
                new Huffman.HuffmanNode(30, 32), new Huffman.HuffmanNode(33, 354), new Huffman.HuffmanNode(355, 97), new Huffman.HuffmanNode(207, 356),
                new Huffman.HuffmanNode(79, 357), new Huffman.HuffmanNode(358, 359), new Huffman.HuffmanNode(360, 240), new Huffman.HuffmanNode(34, 361),
                new Huffman.HuffmanNode(47, 362), new Huffman.HuffmanNode(363, 364), new Huffman.HuffmanNode(148, 2), new Huffman.HuffmanNode(365, 366),
                new Huffman.HuffmanNode(367, 368), new Huffman.HuffmanNode(369, 181), new Huffman.HuffmanNode(26, 85), new Huffman.HuffmanNode(370, 371),
                new Huffman.HuffmanNode(105, 372), new Huffman.HuffmanNode(373, 374), new Huffman.HuffmanNode(242, 41), new Huffman.HuffmanNode(46, 375),
                new Huffman.HuffmanNode(376, 178), new Huffman.HuffmanNode(377, 378), new Huffman.HuffmanNode(379, 163), new Huffman.HuffmanNode(6, 380),
                new Huffman.HuffmanNode(381, 382), new Huffman.HuffmanNode(383, 384), new Huffman.HuffmanNode(17, 385), new Huffman.HuffmanNode(4, 14),
                new Huffman.HuffmanNode(386, 387), new Huffman.HuffmanNode(388, 389), new Huffman.HuffmanNode(390, 391), new Huffman.HuffmanNode(392, 156),
                new Huffman.HuffmanNode(393, 122), new Huffman.HuffmanNode(394, 395), new Huffman.HuffmanNode(118, 396), new Huffman.HuffmanNode(397, 398),
                new Huffman.HuffmanNode(399, 400), new Huffman.HuffmanNode(401, 63), new Huffman.HuffmanNode(3, 22), new Huffman.HuffmanNode(402, 403),
                new Huffman.HuffmanNode(404, 76), new Huffman.HuffmanNode(405, 5), new Huffman.HuffmanNode(406, 43), new Huffman.HuffmanNode(407, 408),
                new Huffman.HuffmanNode(409, 410), new Huffman.HuffmanNode(411, 412), new Huffman.HuffmanNode(413, 414), new Huffman.HuffmanNode(184, 415),
                new Huffman.HuffmanNode(67, 416), new Huffman.HuffmanNode(417, 418), new Huffman.HuffmanNode(419, 420), new Huffman.HuffmanNode(421, 183),
                new Huffman.HuffmanNode(422, 423), new Huffman.HuffmanNode(424, 425), new Huffman.HuffmanNode(426, 427), new Huffman.HuffmanNode(428, 429),
                new Huffman.HuffmanNode(430, 431), new Huffman.HuffmanNode(432, 433), new Huffman.HuffmanNode(434, 179), new Huffman.HuffmanNode(435, 436),
                new Huffman.HuffmanNode(437, 438), new Huffman.HuffmanNode(439, 440), new Huffman.HuffmanNode(441, 442), new Huffman.HuffmanNode(49, 443),
                new Huffman.HuffmanNode(444, 445), new Huffman.HuffmanNode(446, 1), new Huffman.HuffmanNode(10, 447), new Huffman.HuffmanNode(448, 449),
                new Huffman.HuffmanNode(450, 451), new Huffman.HuffmanNode(452, 453), new Huffman.HuffmanNode(454, 455), new Huffman.HuffmanNode(456, 457),
                new Huffman.HuffmanNode(458, 42), new Huffman.HuffmanNode(459, 460), new Huffman.HuffmanNode(461, 462), new Huffman.HuffmanNode(463, 464),
                new Huffman.HuffmanNode(465, 466), new Huffman.HuffmanNode(467, 468), new Huffman.HuffmanNode(469, 470), new Huffman.HuffmanNode(471, 472),
                new Huffman.HuffmanNode(473, 474), new Huffman.HuffmanNode(475, 476), new Huffman.HuffmanNode(477, 478), new Huffman.HuffmanNode(479, 480),
                new Huffman.HuffmanNode(481, 482), new Huffman.HuffmanNode(483, 484), new Huffman.HuffmanNode(485, 486), new Huffman.HuffmanNode(487, 488),
                new Huffman.HuffmanNode(489, 490), new Huffman.HuffmanNode(491, 492), new Huffman.HuffmanNode(493, 494), new Huffman.HuffmanNode(495, 496),
                new Huffman.HuffmanNode(497, 498), new Huffman.HuffmanNode(499, 500), new Huffman.HuffmanNode(501, 502), new Huffman.HuffmanNode(503, 504),
                new Huffman.HuffmanNode(505, 506), new Huffman.HuffmanNode(507, 0), new Huffman.HuffmanNode(508, 509), new Huffman.HuffmanNode(0, 0)
        };
    }

    private AudioRepositoryApocalypse() {}
}
