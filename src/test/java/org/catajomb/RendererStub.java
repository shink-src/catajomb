package org.catajomb;

import java.util.List;
import org.catajomb.engine.IRenderer;
import org.catajomb.engine.Picture;
import org.catajomb.engine.Renderable3DScene;
import org.catajomb.engine.RenderableAutoMapIso;
import org.catajomb.engine.RenderableAutoMapTopDown;
import org.catajomb.engine.RenderableText;
import org.catajomb.engine.RenderableTiles;

/**
 * Headless test stub implementing {@link IRenderer}.
 */
public class RendererStub implements IRenderer {
    private int windowWidth = 800;
    private int windowHeight = 600;
    private int nextTextureId = 1;

    @Override
    public void setup() {
    }

    @Override
    public void setWindowDimensions(int windowWidth, int windowHeight) {
        this.windowWidth = windowWidth;
        this.windowHeight = windowHeight;
    }

    @Override
    public int getWindowWidth() {
        return windowWidth;
    }

    @Override
    public int getWindowHeight() {
        return windowHeight;
    }

    @Override
    public void setFrameSettings(FrameSettings frameSettings) {
    }

    @Override
    public int generateTextureId() {
        return nextTextureId++;
    }

    @Override
    public void loadPixelDataIntoTexture(int width, int height, byte[] pixelData, int textureId) {
    }

    @Override
    public void prepare2DRendering(boolean helpWindow) {
    }

    @Override
    public void unprepare2DRendering() {
    }

    @Override
    public void render2DPicture(Picture picture, int offsetX, int offsetY) {
    }

    @Override
    public void render2DPictureSegment(
            Picture picture,
            int offsetX,
            int offsetY,
            int segmentOffsetX,
            int segmentOffsetY,
            int segmentWidth,
            int segmentHeight) {
    }

    @Override
    public void render2DBar(int x, int y, int width, int height, int colorIndex) {
    }

    @Override
    public void renderTiles(RenderableTiles renderableTiles) {
    }

    @Override
    public void renderText(RenderableText renderableText) {
    }

    @Override
    public int getAdditionalMarginDueToWideScreen(float aspectRatio) {
        return 0;
    }

    @Override
    public void render3DScene(Renderable3DScene renderable3DScene) {
    }

    @Override
    public void renderAutoMapTopDown(RenderableAutoMapTopDown autoMapTopDown) {
    }

    @Override
    public void renderAutoMapIso(RenderableAutoMapIso autoMapIso) {
    }

    @Override
    public Picture getScreenCapture(int textureId) {
        return null;
    }

    @Override
    public void removePixelsFromScreenCapture(List<PixelCoord> coordinates) {
    }

    @Override
    public void renderScreenCapture(Picture screenCapture) {
    }

    @Override
    public String getGraphicsApiVersion() {
        return "";
    }

    @Override
    public String getGraphicsAdapterVendor() {
        return "";
    }

    @Override
    public String getGraphicsAdapterModel() {
        return "";
    }

    @Override
    public boolean isVSyncSupported() {
        return true;
    }

    @Override
    public boolean isOriginalScreenResolutionSupported() {
        return true;
    }
}
