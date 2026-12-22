package org.catajomb.engine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Contains all data needed for the renderer to draw a 3D scene.
 */
public class Renderable3DScene {
    public static final float WALL_HEIGHT_NORMAL = 1.0f;
    public static final float WALL_HEIGHT_DOUBLE = 2.0f;

    public record WallVerticalTier(float bottomZ, float topZ, float bottomV, float topV) {
    }

    public static List<WallVerticalTier> computeWallVerticalTiers(float floorZ, float wallHeight) {
        float remaining = Math.max(0.0f, wallHeight);
        if (remaining <= 0.0f) {
            return List.of();
        }
        List<WallVerticalTier> tiers = new ArrayList<>();
        float currentBottomZ = floorZ;
        while (remaining > 1e-4f) {
            float tierHeight = Math.min(1.0f, remaining);
            float tierTopZ = currentBottomZ - tierHeight;
            // Wall bottom uses V=1.0, top of a full 1-unit course uses V=0.0.
            tiers.add(new WallVerticalTier(currentBottomZ, tierTopZ, 1.0f, 1.0f - tierHeight));
            currentBottomZ = tierTopZ;
            remaining -= tierHeight;
        }
        return tiers;
    }

    private final ViewPorts.ViewPortRect3D original3DViewArea;
    private final Renderable3DWalls walls = new Renderable3DWalls();
    private final Renderable3DTiles tiles3D = new Renderable3DTiles();
    private final RenderableSprites sprites = new RenderableSprites();
    private final List<DynamicLight> dynamicLights = new ArrayList<>();
    private final List<ExplosionEffect> explosionEffects = new ArrayList<>();
    private float aspectRatio = 1.0f;
    private float cameraX = 1.0f;
    private float cameraY = 1.0f;
    private float angle = 1.0f;
    private boolean depthShading = true;
    private boolean dynamicLighting = false;
    private boolean rayTracing = false;
    private boolean pathTracing = false;
    private boolean rtReflections = true;
    private boolean surfaceRelief = true;
    private boolean volumetricFog = true;
    private int rtDenoising = ConfigurationSettings.CVAR_ITEM_ID_RT_DENOISING_STANDARD;
    private boolean waterLevel = false;
    private boolean outdoorLevel = false;
    private float timeSeconds = 0.0f;
    private float wallHeight = WALL_HEIGHT_NORMAL;
    private boolean fullHeightView = false;
    private int fieldOfView = 25;
    private boolean originalScreenResolution = false;

    public Renderable3DScene(ViewPorts.ViewPortRect3D original3DViewArea) {
        this.original3DViewArea = original3DViewArea;
    }

    public void prepareFrame(
            float aspectRatio,
            float playerX,
            float playerY,
            float angle,
            boolean depthShading,
            int fieldOfView,
            boolean originalScreenResolution,
            boolean cameraBehindPlayer) {
        prepareFrame(
                aspectRatio,
                playerX,
                playerY,
                angle,
                depthShading,
                fieldOfView,
                originalScreenResolution,
                cameraBehindPlayer,
                false);
    }

    public void prepareFrame(
            float aspectRatio,
            float playerX,
            float playerY,
            float angle,
            boolean depthShading,
            int fieldOfView,
            boolean originalScreenResolution,
            boolean cameraBehindPlayer,
            boolean dynamicLighting) {
        prepareFrame(
                aspectRatio,
                playerX,
                playerY,
                angle,
                depthShading,
                fieldOfView,
                originalScreenResolution,
                cameraBehindPlayer,
                dynamicLighting,
                WALL_HEIGHT_NORMAL);
    }

    public void prepareFrame(
            float aspectRatio,
            float playerX,
            float playerY,
            float angle,
            boolean depthShading,
            int fieldOfView,
            boolean originalScreenResolution,
            boolean cameraBehindPlayer,
            boolean dynamicLighting,
            float wallHeight) {
        this.aspectRatio = aspectRatio;
        updateCamera(playerX, playerY, angle, cameraBehindPlayer);
        this.angle = angle;
        this.depthShading = depthShading;
        this.dynamicLighting = dynamicLighting;
        this.wallHeight = (wallHeight > 0.0f) ? wallHeight : WALL_HEIGHT_NORMAL;
        this.dynamicLights.clear();
        this.explosionEffects.clear();
        this.fieldOfView = fieldOfView;
        this.walls.reset();
        this.tiles3D.reset();
        this.sprites.reset(this.cameraX, this.cameraY, angle);
        this.originalScreenResolution = originalScreenResolution;
    }

    public void finalizeFrame() {
        sprites.sortSpritesBackToFront();
    }

    public void updateCamera(float playerX, float playerY, float angle, boolean cameraBehindPlayer) {
        float angleInRadians = GameMath.degreesToRadians(angle + 180.0f);
        float distanceFromPlayerToCamera = 0.4f;
        this.cameraX = cameraBehindPlayer
                ? playerX + distanceFromPlayerToCamera * (float) Math.sin(angleInRadians)
                : playerX;
        this.cameraY = cameraBehindPlayer
                ? playerY - distanceFromPlayerToCamera * (float) Math.cos(angleInRadians)
                : playerY;
    }

    public float getAspectRatio() {
        return aspectRatio;
    }

    public ViewPorts.ViewPortRect3D getOriginal3DViewArea() {
        return original3DViewArea;
    }

    public void setFullHeightView(boolean fullHeightView) {
        this.fullHeightView = fullHeightView;
    }

    public boolean isFullHeightView() {
        return fullHeightView;
    }

    public ViewPorts.ViewPortRect3D getActive3DViewArea() {
        return computeActive3DViewArea(original3DViewArea, fullHeightView);
    }

    public double getEffectiveFieldOfView() {
        return computeEffectiveFieldOfView(fieldOfView, original3DViewArea, getActive3DViewArea());
    }

    public static ViewPorts.ViewPortRect3D computeActive3DViewArea(
            ViewPorts.ViewPortRect3D original3DViewArea, boolean fullHeightView) {
        if (!fullHeightView) {
            return original3DViewArea;
        }
        return new ViewPorts.ViewPortRect3D(original3DViewArea.left, 200, original3DViewArea.width, 200);
    }

    public static double computeEffectiveFieldOfView(
            int fieldOfView,
            ViewPorts.ViewPortRect3D original3DViewArea,
            ViewPorts.ViewPortRect3D active3DViewArea) {
        if (original3DViewArea.height <= 0 || active3DViewArea.height == original3DViewArea.height) {
            return fieldOfView;
        }
        double halfOrigFovRad = Math.toRadians(fieldOfView * 0.5);
        double heightRatio = (double) active3DViewArea.height / (double) original3DViewArea.height;
        return Math.toDegrees(2.0 * Math.atan(Math.tan(halfOrigFovRad) * heightRatio));
    }

    public static int computeStatusBarTopY(int baseStatusBarTopY, float statusBarScale) {
        return 200 - Math.round((200 - baseStatusBarTopY) * statusBarScale);
    }

    public float getCameraX() {
        return cameraX;
    }

    public float getCameraY() {
        return cameraY;
    }

    public float getAngle() {
        return angle;
    }

    public Renderable3DWalls getWalls() {
        return walls;
    }

    public Renderable3DTiles get3DTiles() {
        return tiles3D;
    }

    public RenderableSprites getSprites() {
        return sprites;
    }

    public boolean getDepthShading() {
        return depthShading;
    }

    public boolean getDynamicLighting() {
        return dynamicLighting;
    }

    public void setRayTracing(boolean rayTracing) {
        this.rayTracing = rayTracing;
    }

    public boolean getRayTracing() {
        return rayTracing;
    }

    public void setPathTracing(boolean pathTracing) {
        this.pathTracing = pathTracing;
    }

    public boolean getPathTracing() {
        return pathTracing;
    }

    public void setRtReflections(boolean rtReflections) {
        this.rtReflections = rtReflections;
    }

    public boolean getRtReflections() {
        return rtReflections;
    }

    public void setSurfaceRelief(boolean surfaceRelief) {
        this.surfaceRelief = surfaceRelief;
    }

    public boolean getSurfaceRelief() {
        return surfaceRelief;
    }

    public void setVolumetricFog(boolean volumetricFog) {
        this.volumetricFog = volumetricFog;
    }

    public boolean getVolumetricFog() {
        return volumetricFog;
    }

    public void setRtDenoising(int rtDenoising) {
        this.rtDenoising = rtDenoising;
    }

    public int getRtDenoising() {
        return rtDenoising;
    }

    public void setWaterLevel(boolean waterLevel) {
        this.waterLevel = waterLevel;
    }

    public boolean isWaterLevel() {
        return waterLevel;
    }

    public void setOutdoorLevel(boolean outdoorLevel) {
        this.outdoorLevel = outdoorLevel;
    }

    public boolean isOutdoorLevel() {
        return outdoorLevel;
    }

    public void setTimeSeconds(float timeSeconds) {
        this.timeSeconds = timeSeconds;
    }

    public float getTimeSeconds() {
        return timeSeconds;
    }

    public float getWallHeight() {
        return wallHeight;
    }

    public float getCeilingZ() {
        return DynamicLight.FLOOR_Z - wallHeight;
    }

    public void addDynamicLight(DynamicLight light) {
        if (light != null) {
            dynamicLights.add(light);
        }
    }

    public List<DynamicLight> getDynamicLights() {
        return Collections.unmodifiableList(dynamicLights);
    }

    public void addExplosionEffect(ExplosionEffect effect) {
        if (effect != null) {
            explosionEffects.add(effect);
        }
    }

    public List<ExplosionEffect> getExplosionEffects() {
        return Collections.unmodifiableList(explosionEffects);
    }

    public int getFieldOfView() {
        return fieldOfView;
    }

    public boolean getOriginalScreenResolution() {
        return originalScreenResolution;
    }

    public void addNorthWall(int x, int y, int textureId) {
        walls.addWall(textureId, new Renderable3DWalls.WallCoordinate(x + 1, y, x, y));
    }

    public void addSouthWall(int x, int y, int textureId) {
        walls.addWall(textureId, new Renderable3DWalls.WallCoordinate(x, y, x + 1, y));
    }

    public void addWestWall(int x, int y, int textureId) {
        walls.addWall(textureId, new Renderable3DWalls.WallCoordinate(x, y, x, y + 1));
    }

    public void addEastWall(int x, int y, int textureId) {
        walls.addWall(textureId, new Renderable3DWalls.WallCoordinate(x, y + 1, x, y));
    }

    public Renderable3DTiles get3DTilesMutable() {
        return tiles3D;
    }

    public RenderableSprites getSpritesMutable() {
        return sprites;
    }
}
