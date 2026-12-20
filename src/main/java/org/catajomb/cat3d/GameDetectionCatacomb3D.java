package org.catajomb.cat3d;

import java.util.Map;

/**
 * Expected game data files and byte sizes for GameDetectionCatacomb3D version detection.
 */
public final class GameDetectionCatacomb3D {
    public static final Map<String, Long> CATACOMB3D_FILES_V100 = Map.ofEntries(
            Map.entry("AUDIO.C3D", 5062L),
            Map.entry("EGAGRAPH.C3D", 258007L),
            Map.entry("GAMEMAPS.C3D", 14288L)
    );

    public static final Map<String, Long> CATACOMB3D_FILES_V122 = Map.ofEntries(
            Map.entry("AUDIO.C3D", 5062L),
            Map.entry("EGAGRAPH.C3D", 256899L),
            Map.entry("GAMEMAPS.C3D", 14288L)
    );

    private GameDetectionCatacomb3D() {}
}
