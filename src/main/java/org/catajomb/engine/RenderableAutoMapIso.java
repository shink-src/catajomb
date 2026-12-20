package org.catajomb.engine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Contains all data needed to render an isometric automap.
 */
public class RenderableAutoMapIso {
    public record QuadCoordinates(
            float x1, float y1,
            float x2, float y2,
            float x3, float y3,
            float x4, float y4) {
    }

    private final Renderable3DWalls walls = new Renderable3DWalls();
    private final Map<Integer, List<QuadCoordinates>> wallCaps = new LinkedHashMap<>();
    private final Renderable3DTiles floorTiles = new Renderable3DTiles();
    private final RenderableSprites sprites = new RenderableSprites();
    private final RenderableText text;
    private final ViewPorts.ViewPortRect3D original3DViewArea;
    private boolean fullHeightView = false;
    private float aspectRatio = 1.0f;
    private float originX = 1.0f;
    private float originY = 1.0f;
    private float playerX = 1.0f;
    private float playerY = 1.0f;
    private float playerAngle = 0.0f;

    public RenderableAutoMapIso(Font font, ViewPorts.ViewPortRect3D original3DViewArea) {
        this.original3DViewArea = original3DViewArea;
        this.text = new RenderableText(font);
    }

    public void prepareFrame(float aspectRatio, float originX, float originY) {
        this.aspectRatio = aspectRatio;
        this.originX = originX;
        this.originY = originY;
        this.sprites.reset(100.0f, 100.0f, 0.0f);
        this.walls.reset();
        this.wallCaps.clear();
        this.floorTiles.reset();
        this.text.reset();
    }

    public void finalizeFrame() {
        sprites.sortSpritesBackToFront();
    }

    public float getAspectRatio() {
        return aspectRatio;
    }

    public void setFullHeightView(boolean fullHeightView) {
        this.fullHeightView = fullHeightView;
    }

    public ViewPorts.ViewPortRect3D getOriginal3DViewArea() {
        return Renderable3DScene.computeActive3DViewArea(original3DViewArea, fullHeightView);
    }

    public float getOriginX() {
        return originX;
    }

    public float getOriginY() {
        return originY;
    }

    public float getPlayerX() {
        return playerX;
    }

    public float getPlayerY() {
        return playerY;
    }

    public float getPlayerAngle() {
        return playerAngle;
    }

    public Renderable3DWalls getWalls() {
        return walls;
    }

    public Map<Integer, List<QuadCoordinates>> getWallCaps() {
        return Collections.unmodifiableMap(wallCaps);
    }

    public Renderable3DTiles getFloorTiles() {
        return floorTiles;
    }

    public RenderableSprites getSprites() {
        return sprites;
    }

    public RenderableText getText() {
        return text;
    }

    public void setPlayerPosition(float x, float y, float angle) {
        this.playerX = x;
        this.playerY = y;
        this.playerAngle = angle;
    }

    public void addNorthWall(int x, int y, int textureId) {
        walls.addWall(textureId, new Renderable3DWalls.WallCoordinate(x + 1, y, x, y));
    }

    public void addWestWall(int x, int y, int textureId) {
        walls.addWall(textureId, new Renderable3DWalls.WallCoordinate(x, y, x, y + 1));
    }

    public void addWallCap(int x, int y, int mainColor, int centerColor) {
        if (centerColor != mainColor) {
            float border = 0.2f;
            wallCaps.computeIfAbsent(centerColor, k -> new ArrayList<>()).add(new QuadCoordinates(
                    x + border, y + border,
                    x + 1.0f - border, y + border,
                    x + 1.0f - border, y + 1.0f - border,
                    x + border, y + 1.0f - border));
            List<QuadCoordinates> mainList = wallCaps.computeIfAbsent(mainColor, k -> new ArrayList<>());
            mainList.add(new QuadCoordinates(
                    x, y,
                    x + 1.0f, y,
                    x + 1.0f - border, y + border,
                    x + border, y + border));
            mainList.add(new QuadCoordinates(
                    x + 1.0f, y,
                    x + 1.0f, y + 1.0f,
                    x + 1.0f - border, y + 1.0f - border,
                    x + 1.0f - border, y + border));
            mainList.add(new QuadCoordinates(
                    x + 1.0f, y + 1.0f,
                    x, y + 1.0f,
                    x + border, y + 1.0f - border,
                    x + 1.0f - border, y + 1.0f - border));
            mainList.add(new QuadCoordinates(
                    x, y + 1.0f,
                    x, y,
                    x + border, y + border,
                    x + border, y + 1.0f - border));
        } else {
            wallCaps.computeIfAbsent(mainColor, k -> new ArrayList<>()).add(new QuadCoordinates(
                    x, y,
                    x + 1.0f, y,
                    x + 1.0f, y + 1.0f,
                    x, y + 1.0f));
        }
    }

    public Renderable3DTiles getFloorTilesMutable() {
        return floorTiles;
    }

    public RenderableSprites getSpritesMutable() {
        return sprites;
    }

    public RenderableText getTextMutable() {
        return text;
    }
}
