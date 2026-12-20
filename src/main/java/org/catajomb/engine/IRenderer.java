package org.catajomb.engine;

import java.util.List;

/**
 * Abstract interface for all 2D/3D rendering tasks.
 */
public interface IRenderer {
    enum TextureFilterSetting {
        NEAREST,
        LINEAR
    }

    enum TextureUpscaleSetting {
        OFF(1),
        SCALE_2X(2),
        SCALE_4X(4);

        private final int scaleFactor;

        TextureUpscaleSetting(int scaleFactor) {
            this.scaleFactor = scaleFactor;
        }

        public int getScaleFactor() {
            return scaleFactor;
        }
    }

    record FrameSettings(
            TextureFilterSetting textureFilter,
            boolean vSyncEnabled,
            TextureUpscaleSetting textureUpscale) {
        public FrameSettings(TextureFilterSetting textureFilter, boolean vSyncEnabled) {
            this(textureFilter, vSyncEnabled, TextureUpscaleSetting.OFF);
        }
    }

    record PixelCoord(int x, int y) {
    }

    // Screen setup
    void setup();

    default void beginFrame() {
    }

    default void endFrame() {
    }

    default void destroy() {
    }

    void setWindowDimensions(int windowWidth, int windowHeight);

    int getWindowWidth();

    int getWindowHeight();

    void setFrameSettings(FrameSettings frameSettings);

    // Texture creation
    int generateTextureId();

    void loadPixelDataIntoTexture(int width, int height, byte[] pixelData, int textureId);

    // 2D rendering
    void prepare2DRendering(boolean helpWindow);

    void unprepare2DRendering();

    default void push2DTransform(float anchorX, float anchorY, float scale) {
    }

    default void pop2DTransform() {
    }

    void render2DPicture(Picture picture, int offsetX, int offsetY);

    void render2DPictureSegment(
            Picture picture,
            int offsetX,
            int offsetY,
            int segmentOffsetX,
            int segmentOffsetY,
            int segmentWidth,
            int segmentHeight);

    void render2DBar(int x, int y, int width, int height, int colorIndex);

    void renderTiles(RenderableTiles renderableTiles);

    void renderText(RenderableText renderableText);

    int getAdditionalMarginDueToWideScreen(float aspectRatio);

    // 3D rendering
    void render3DScene(Renderable3DScene renderable3DScene);

    void renderAutoMapTopDown(RenderableAutoMapTopDown autoMapTopDown);

    void renderAutoMapIso(RenderableAutoMapIso autoMapIso);

    // Screen capture
    Picture getScreenCapture(int textureId);

    void removePixelsFromScreenCapture(List<PixelCoord> coordinates);

    void renderScreenCapture(Picture screenCapture);

    // Capabilities
    String getGraphicsApiVersion();

    String getGraphicsAdapterVendor();

    String getGraphicsAdapterModel();

    boolean isVSyncSupported();

    boolean isOriginalScreenResolutionSupported();

    default boolean isRayTracingSupported() {
        return false;
    }
}
