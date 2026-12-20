package org.catajomb.engine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Collects and back-to-front sorts 3D sprites for rendering.
 */
public class RenderableSprites {
    private static final int MAX_SPRITES_TO_RENDER = 100;

    public enum SpriteOrientation {
        ROTATED_TOWARDS_PLAYER,
        ALONG_X_AXIS,
        ALONG_Y_AXIS,
        ISOMETRIC
    }

    public static final class RenderableSprite {
        public final Picture picture;
        public final float offsetX;
        public final float offsetY;
        public final float distanceToPlayerViewScreen;
        public final SpriteOrientation orientation;

        public RenderableSprite(
                Picture picture,
                float offsetX,
                float offsetY,
                float distanceToPlayerViewScreen,
                SpriteOrientation orientation) {
            this.picture = picture;
            this.offsetX = offsetX;
            this.offsetY = offsetY;
            this.distanceToPlayerViewScreen = distanceToPlayerViewScreen;
            this.orientation = orientation;
        }
    }

    private final List<RenderableSprite> sprites = new ArrayList<>();
    private float playerPosX = 1.0f;
    private float playerPosY = 1.0f;
    private float angle = 0.0f;
    private float pointInPlayerViewScreenX = 0.0f;
    private float pointInPlayerViewScreenY = 0.0f;

    public void reset(float playerPosX, float playerPosY, float angle) {
        this.playerPosX = playerPosX;
        this.playerPosY = playerPosY;
        this.angle = angle;
        this.pointInPlayerViewScreenX =
                this.playerPosX - (float) Math.sin(GameMath.degreesToRadians(this.angle + 90.0f));
        this.pointInPlayerViewScreenY =
                this.playerPosY + (float) Math.cos(GameMath.degreesToRadians(this.angle + 90.0f));
        this.sprites.clear();
    }

    public void addSprite(Picture picture, float offsetX, float offsetY, SpriteOrientation orientation) {
        if (sprites.size() == MAX_SPRITES_TO_RENDER) {
            return;
        }
        float distance = Math.abs(
                ((pointInPlayerViewScreenX - playerPosX) * (playerPosY - offsetY))
                        - ((playerPosX - offsetX) * (pointInPlayerViewScreenY - playerPosY)));
        sprites.add(new RenderableSprite(picture, offsetX, offsetY, distance, orientation));
    }

    public void sortSpritesBackToFront() {
        quickSort(0, sprites.size());
    }

    public List<RenderableSprite> getSprites() {
        return Collections.unmodifiableList(sprites);
    }

    public float getAngle() {
        return angle;
    }

    private void quickSort(int p, int q) {
        if (p < q) {
            int r = partition(p, q);
            quickSort(p, r);
            quickSort(r + 1, q);
        }
    }

    private int partition(int p, int q) {
        float x = sprites.get(p).distanceToPlayerViewScreen;
        int i = p;
        for (int j = p + 1; j < q; j++) {
            if (sprites.get(j).distanceToPlayerViewScreen >= x) {
                i++;
                Collections.swap(sprites, i, j);
            }
        }
        Collections.swap(sprites, i, p);
        return i;
    }
}
