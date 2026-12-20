package org.catajomb.abyss;

import java.util.Map;

/**
 * Expected game data files and byte sizes for Catacomb Abyss version detection.
 */
public final class GameDetectionAbyss {
    public static final Map<String, Long> ABYSS_FILES_V112 = Map.ofEntries(
            Map.entry("AUDIO.ABS", 6904L),
            Map.entry("BEGIN.ABS", 12742L),
            Map.entry("CREDITS.ABS", 15237L),
            Map.entry("EGAGRAPH.ABS", 320626L),
            Map.entry("FINALE.ABS", 11918L),
            Map.entry("GAMEMAPS.ABS", 20433L),
            Map.entry("SDLOGO.ABS", 1431L),
            Map.entry("TITLE.ABS", 17486L)
    );

    public static final Map<String, Long> ABYSS_FILES_V113 = Map.ofEntries(
            Map.entry("AUDIO.ABS", 6904L),
            Map.entry("EGAGRAPH.ABS", 336143L),
            Map.entry("GAMEMAPS.ABS", 20433L),
            Map.entry("SHP01.ABS", 1376L),
            Map.entry("SHP02.ABS", 15181L),
            Map.entry("SHP03.ABS", 13158L),
            Map.entry("SHP04.ABS", 12648L),
            Map.entry("SHP05.ABS", 724L),
            Map.entry("SHP06.ABS", 9182L),
            Map.entry("SHP07.ABS", 9930L),
            Map.entry("SHP08.ABS", 398L),
            Map.entry("SHP09.ABS", 417L),
            Map.entry("SHP10.ABS", 329L),
            Map.entry("SHP11.ABS", 10595L),
            Map.entry("SHP12.ABS", 9182L)
    );

    public static final Map<String, Long> ABYSS_FILES_V124 = Map.ofEntries(
            Map.entry("AUDIO.ABS", 6904L),
            Map.entry("EGAGRAPH.ABS", 335994L),
            Map.entry("GAMEMAPS.ABS", 20433L),
            Map.entry("SHP01.ABS", 1376L),
            Map.entry("SHP02.ABS", 14912L),
            Map.entry("SHP03.ABS", 13186L),
            Map.entry("SHP04.ABS", 12648L),
            Map.entry("SHP05.ABS", 724L),
            Map.entry("SHP06.ABS", 9182L),
            Map.entry("SHP07.ABS", 9930L),
            Map.entry("SHP08.ABS", 398L),
            Map.entry("SHP09.ABS", 417L),
            Map.entry("SHP10.ABS", 329L),
            Map.entry("SHP11.ABS", 10328L),
            Map.entry("SHP12.ABS", 1652L)
    );

    private GameDetectionAbyss() {}
}
