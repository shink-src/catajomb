package org.catajomb.engine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Contains a map of texture IDs to 3D wall quads.
 */
public class Renderable3DWalls {
    public record WallCoordinate(int x1, int y1, int x2, int y2) {
    }

    private final Map<Integer, List<WallCoordinate>> textureToWallsMap = new LinkedHashMap<>();

    public void addWall(int textureId, WallCoordinate coordinate) {
        textureToWallsMap.computeIfAbsent(textureId, k -> new ArrayList<>()).add(coordinate);
    }

    public Map<Integer, List<WallCoordinate>> getTextureToWallsMap() {
        return Collections.unmodifiableMap(textureToWallsMap);
    }

    public void reset() {
        textureToWallsMap.clear();
    }
}
