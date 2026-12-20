package org.catajomb.engine;

/**
 * Contains metadata for a single OpenGL texture picture (wall, sprite, etc.).
 */
public class Picture {
    private final int textureId;
    private final int imageWidth;
    private final int imageHeight;
    private final int textureWidth;
    private final int textureHeight;

    public Picture(int textureId, int imageWidth, int imageHeight, int textureWidth, int textureHeight) {
        this.textureId = textureId;
        this.imageWidth = imageWidth;
        this.imageHeight = imageHeight;
        this.textureWidth = textureWidth;
        this.textureHeight = textureHeight;
    }

    public int getTextureId() {
        return textureId;
    }

    public int getImageWidth() {
        return imageWidth;
    }

    public int getImageHeight() {
        return imageHeight;
    }

    public int getTextureWidth() {
        return textureWidth;
    }

    public int getTextureHeight() {
        return textureHeight;
    }
}
