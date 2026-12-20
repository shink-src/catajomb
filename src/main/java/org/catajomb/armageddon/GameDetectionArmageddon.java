package org.catajomb.armageddon;

import java.util.Map;

/**
 * Expected game data files and byte sizes for GameDetectionArmageddon version detection.
 */
public final class GameDetectionArmageddon {
    public static final Map<String, Long> ARMAGEDDON_FILES = Map.ofEntries(
            Map.entry("AUDIO.ARM", 7104L),
            Map.entry("EGAGRAPH.ARM", 355832L),
            Map.entry("GAMEMAPS.ARM", 17653L),
            Map.entry("SHP1.ARM", 1376L),
            Map.entry("SHP2.ARM", 3991L),
            Map.entry("SHP3.ARM", 15036L),
            Map.entry("SHP4.ARM", 15568L),
            Map.entry("SHP5.ARM", 13234L),
            Map.entry("SHP6.ARM", 10861L),
            Map.entry("SHP7.ARM", 9414L),
            Map.entry("SHP8.ARM", 749L),
            Map.entry("SHP9.ARM", 9182L),
            Map.entry("SHP10.ARM", 9930L),
            Map.entry("SHP11.ARM", 398L),
            Map.entry("SHP12.ARM", 417L),
            Map.entry("SHP13.ARM", 329L),
            Map.entry("SHP14.ARM", 1688L)
    );

    private GameDetectionArmageddon() {}
}
