package org.catajomb.engine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Contains all data needed to render a top-down HD automap.
 */
public class RenderableAutoMapTopDown {
    public record PictureCoordinate(int x, int y) {
    }

    private final Renderable3DTiles floorTiles = new Renderable3DTiles();
    private final Renderable3DTiles borderTiles = new Renderable3DTiles();
    private final RenderableTiles tilesSize16;
    private final RenderableTiles tilesSize16Masked;
    private final RenderableText text;
    private final Map<Picture, List<PictureCoordinate>> pictures = new LinkedHashMap<>();
    private final Map<Integer, List<PictureCoordinate>> wallCaps = new LinkedHashMap<>();
    private final ViewPorts.ViewPortRect3D original3DViewArea;
    private boolean fullHeightView = false;
    private float aspectRatio = 1.0f;
    private float originX = 0.0f;
    private float originY = 0.0f;
    private float playerX = 0.0f;
    private float playerY = 0.0f;
    private float playerAngle = 0.0f;
    private int tileSize = 0;

    public RenderableAutoMapTopDown(
            Font font,
            ViewPorts.ViewPortRect3D original3DViewArea,
            TextureAtlas textureAtlasTilesSize16,
            TextureAtlas textureAtlasTilesSize16Masked) {
        this.text = new RenderableText(font);
        this.original3DViewArea = original3DViewArea;
        this.tilesSize16 = new RenderableTiles(textureAtlasTilesSize16);
        this.tilesSize16Masked = new RenderableTiles(textureAtlasTilesSize16Masked);
    }

    public void prepareFrame(float aspectRatio, int tileSize, float originX, float originY) {
        this.aspectRatio = aspectRatio;
        this.tileSize = tileSize;
        this.originX = originX;
        this.originY = originY;
        this.floorTiles.reset();
        this.borderTiles.reset();
        this.tilesSize16.reset();
        this.tilesSize16Masked.reset();
        this.wallCaps.clear();
        this.text.reset();
        this.pictures.clear();
    }

    public float getAspectRatio() {
        return aspectRatio;
    }

    public int getTileSize() {
        return tileSize;
    }

    public void setFullHeightView(boolean fullHeightView) {
        this.fullHeightView = fullHeightView;
    }

    public ViewPorts.ViewPortRect3D getOriginal3DViewArea() {
        return Renderable3DScene.computeActive3DViewArea(original3DViewArea, fullHeightView);
    }

    public Renderable3DTiles getFloorTiles() {
        return floorTiles;
    }

    public Renderable3DTiles getBorderTiles() {
        return borderTiles;
    }

    public RenderableTiles getTilesSize16() {
        return tilesSize16;
    }

    public RenderableTiles getTilesSize16Masked() {
        return tilesSize16Masked;
    }

    public Map<Picture, List<PictureCoordinate>> getPictures() {
        return Collections.unmodifiableMap(pictures);
    }

    public Map<Integer, List<PictureCoordinate>> getWallCaps() {
        return Collections.unmodifiableMap(wallCaps);
    }

    public RenderableText getText() {
        return text;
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

    public void setPlayerPosition(float x, float y, float angle) {
        this.playerX = x;
        this.playerY = y;
        this.playerAngle = angle;
    }

    public void addPicture(Picture picture, PictureCoordinate coordinate) {
        pictures.computeIfAbsent(picture, k -> new ArrayList<>()).add(coordinate);
    }

    public void addWallCap(int color, PictureCoordinate coordinate) {
        wallCaps.computeIfAbsent(color, k -> new ArrayList<>()).add(coordinate);
    }

    public Renderable3DTiles getFloorTilesMutable() {
        return floorTiles;
    }

    public Renderable3DTiles getBorderTilesMutable() {
        return borderTiles;
    }

    public RenderableTiles getTilesSize16Mutable() {
        return tilesSize16;
    }

    public RenderableTiles getTilesSize16MaskedMutable() {
        return tilesSize16Masked;
    }

    public RenderableText getTextMutable() {
        return text;
    }
}
