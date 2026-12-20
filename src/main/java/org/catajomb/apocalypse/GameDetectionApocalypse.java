package org.catajomb.apocalypse;

import java.util.Map;

/**
 * Expected game data files and byte sizes for GameDetectionApocalypse version detection.
 */
public final class GameDetectionApocalypse {
    public static final Map<String, Long> APOCALYPSE_FILES = Map.ofEntries(
            Map.entry("AUDIO.APC", 7366L),
            Map.entry("EGAGRAPH.APC", 382078L),
            Map.entry("GAMEMAPS.APC", 18855L),
            Map.entry("SHP1.APC", 1376L),
            Map.entry("SHP2.APC", 6329L),
            Map.entry("SHP3.APC", 13187L),
            Map.entry("SHP4.APC", 13592L),
            Map.entry("SHP5.APC", 12698L),
            Map.entry("SHP6.APC", 11131L),
            Map.entry("SHP7.APC", 13266L),
            Map.entry("SHP8.APC", 640L),
            Map.entry("SHP9.APC", 9182L),
            Map.entry("SHP10.APC", 9930L),
            Map.entry("SHP11.APC", 398L),
            Map.entry("SHP12.APC", 417L),
            Map.entry("SHP13.APC", 329L),
            Map.entry("SHP14.APC", 1668L)
    );

    private GameDetectionApocalypse() {}
}
