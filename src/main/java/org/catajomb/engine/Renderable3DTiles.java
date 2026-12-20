package org.catajomb.engine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Contains floor/ceiling colors and tile coordinates for 3D rendering.
 */
public class Renderable3DTiles {
    public record TileCoordinate(int x, int y) {
    }

    private int floorColor = EgaColor.EGA_BLACK;
    private int ceilingColor = EgaColor.EGA_BLACK;
    private boolean onlyFloor = false;
    private final List<TileCoordinate> tileCoordinates = new ArrayList<>();

    public void addTile(TileCoordinate coordinate) {
        tileCoordinates.add(coordinate);
    }

    public int getFloorColor() {
        return floorColor;
    }

    public int getCeilingColor() {
        return ceilingColor;
    }

    public void setFloorColor(int color) {
        this.floorColor = color;
    }

    public void setCeilingColor(int color) {
        this.ceilingColor = color;
    }

    public boolean isOnlyFloor() {
        return onlyFloor;
    }

    public void setOnlyFloor(boolean onlyFloor) {
        this.onlyFloor = onlyFloor;
    }

    public List<TileCoordinate> getTileCoordinates() {
        return Collections.unmodifiableList(tileCoordinates);
    }

    public void reset() {
        tileCoordinates.clear();
    }
}
