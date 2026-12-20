package org.catajomb.system;

import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.catajomb.engine.DynamicLight;
import org.catajomb.engine.EgaColor;
import org.catajomb.engine.ExplosionEffect;
import org.catajomb.engine.ExplosionTextureGenerator;
import org.catajomb.engine.Font;
import org.catajomb.engine.IRenderer;
import org.catajomb.engine.Logging;
import org.catajomb.engine.OverscanBorder;
import org.catajomb.engine.Picture;
import org.catajomb.engine.PixelScaler;
import org.catajomb.engine.Renderable3DScene;
import org.catajomb.engine.Renderable3DTiles;
import org.catajomb.engine.Renderable3DWalls;
import org.catajomb.engine.RenderableAutoMapIso;
import org.catajomb.engine.RenderableAutoMapTopDown;
import org.catajomb.engine.RenderableSprites;
import org.catajomb.engine.RenderableText;
import org.catajomb.engine.RenderableTiles;
import org.catajomb.engine.TextureAtlas;
import org.catajomb.engine.Uint16Utility;
import org.catajomb.engine.ViewPorts;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

/**
 * OpenGL compatibility-profile implementation of {@link IRenderer} using LWJGL 3.
 */
public class RendererOpenGL implements IRenderer {
    private static final float FLOOR_Z = 2.0f;
    private static final float PLAYER_Z = 1.5f;
    private static final float CEILING_Z = 1.0f;

    private record CachedTexture(int width, int height, byte[] pixelData) {
    }

    private int windowWidth = 800;
    private int windowHeight = 600;
    private int textureFilter = GL11.GL_NEAREST;
    private TextureUpscaleSetting currentTextureUpscale = TextureUpscaleSetting.OFF;
    private int maxTextureSize = 4096;
    private boolean currentVSync = true;
    private final int[] singleColorTexture = new int[EgaColor.EGA_RANGE];
    private final Map<Integer, CachedTexture> cachedTextures = new LinkedHashMap<>();
    private int explosionGlowTexture = 0;
    private int explosionRingTexture = 0;
    private int lensFlareGhostTexture = 0;

    private String graphicsApiVersion = "";
    private String graphicsAdapterVendor = "";
    private String graphicsAdapterModel = "";
    private final boolean isVSyncSupported = true;
    private OpenGLFrameBuffer openGLFramebuffer;

    @Override
    public void setup() {
        String apiVersion = GL11.glGetString(GL11.GL_VERSION);
        this.graphicsApiVersion = (apiVersion != null) ? apiVersion : "";
        String vendor = GL11.glGetString(GL11.GL_VENDOR);
        this.graphicsAdapterVendor = (vendor != null) ? vendor : "";
        String renderer = GL11.glGetString(GL11.GL_RENDERER);
        this.graphicsAdapterModel = (renderer != null) ? renderer : "";
        int queriedMax = GL11.glGetInteger(GL11.GL_MAX_TEXTURE_SIZE);
        if (queriedMax > 0) {
            this.maxTextureSize = queriedMax;
        }

        GL11.glEnable(GL11.GL_TEXTURE_2D);
        GL11.glShadeModel(GL11.GL_SMOOTH);
        GL11.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GL11.glClearDepth(1.0);
        GL11.glEnable(GL11.GL_DEPTH_TEST);
        GL11.glDepthFunc(GL11.GL_LEQUAL);
        GL11.glHint(GL11.GL_PERSPECTIVE_CORRECTION_HINT, GL11.GL_NICEST);
        GL11.glCullFace(GL11.GL_FRONT);

        for (int i = 0; i < EgaColor.EGA_RANGE; i++) {
            singleColorTexture[i] = generateSingleColorTexture(i);
        }
        int fxSize = ExplosionTextureGenerator.DEFAULT_TEXTURE_SIZE;
        explosionGlowTexture = generateTextureId();
        uploadRgbaTexture(fxSize, fxSize,
                ExplosionTextureGenerator.createGlowStarburstTexture(fxSize), explosionGlowTexture);
        explosionRingTexture = generateTextureId();
        uploadRgbaTexture(fxSize, fxSize,
                ExplosionTextureGenerator.createShockwaveRingTexture(fxSize), explosionRingTexture);
        lensFlareGhostTexture = generateTextureId();
        uploadRgbaTexture(fxSize, fxSize,
                ExplosionTextureGenerator.createLensFlareGhostTexture(fxSize), lensFlareGhostTexture);

        openGLFramebuffer = new OpenGLFrameBuffer();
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
        this.textureFilter = (frameSettings.textureFilter() == TextureFilterSetting.NEAREST)
                ? GL11.GL_NEAREST : GL11.GL_LINEAR;

        TextureUpscaleSetting requestedUpscale = (frameSettings.textureUpscale() != null)
                ? frameSettings.textureUpscale() : TextureUpscaleSetting.OFF;
        if (requestedUpscale != currentTextureUpscale) {
            currentTextureUpscale = requestedUpscale;
            for (Map.Entry<Integer, CachedTexture> entry : cachedTextures.entrySet()) {
                CachedTexture cached = entry.getValue();
                uploadTextureWithUpscale(
                        cached.width(), cached.height(), cached.pixelData(), entry.getKey(), currentTextureUpscale);
            }
        }

        boolean vSyncEnabled = frameSettings.vSyncEnabled();
        if (vSyncEnabled != currentVSync) {
            GLFW.glfwSwapInterval(vSyncEnabled ? 1 : 0);
            currentVSync = vSyncEnabled;
        }

        GL11.glClear(GL11.GL_COLOR_BUFFER_BIT | GL11.GL_DEPTH_BUFFER_BIT);
    }

    @Override
    public int generateTextureId() {
        return GL11.glGenTextures();
    }

    @Override
    public void loadPixelDataIntoTexture(int width, int height, byte[] pixelData, int textureId) {
        cachedTextures.put(textureId, new CachedTexture(width, height, pixelData.clone()));
        uploadTextureWithUpscale(width, height, pixelData, textureId, currentTextureUpscale);
    }

    private void uploadTextureWithUpscale(
            int width, int height, byte[] pixelData, int textureId, TextureUpscaleSetting upscale) {
        int factor = upscale.getScaleFactor();
        while (factor > 1 && ((long) width * factor > maxTextureSize || (long) height * factor > maxTextureSize)) {
            factor /= 2;
        }
        byte[] uploadData = (factor == 1) ? pixelData : PixelScaler.upscale(pixelData, width, height, factor);
        uploadRgbaTexture(width * factor, height * factor, uploadData, textureId);
    }

    private void uploadRgbaTexture(int width, int height, byte[] pixelData, int textureId) {
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, textureId);
        int glError = GL11.glGetError();
        if (glError != GL11.GL_NO_ERROR) {
            Logging.getInstance().fatalError("Error binding texture (id=" + textureId
                    + "): glBindTexture returned " + errorCodeToString(glError));
        }

        ByteBuffer buffer = MemoryUtil.memAlloc(pixelData.length);
        try {
            buffer.put(pixelData);
            buffer.flip();
            GL11.glTexImage2D(GL11.GL_TEXTURE_2D, 0, GL11.GL_RGBA, width, height, 0,
                    GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, buffer);
        } finally {
            MemoryUtil.memFree(buffer);
        }

        glError = GL11.glGetError();
        if (glError != GL11.GL_NO_ERROR) {
            Logging.getInstance().fatalError("Error loading pixel data into texture (id=" + textureId
                    + ";width=" + width + ";height=" + height
                    + "): glTexImage2D returned " + errorCodeToString(glError));
        }

        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_S, GL12.GL_CLAMP_TO_EDGE);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_T, GL12.GL_CLAMP_TO_EDGE);
    }

    private void bindTexture(int textureId) {
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, textureId);
        int glError = GL11.glGetError();
        if (glError == GL11.GL_INVALID_VALUE) {
            Logging.getInstance().fatalError("Error binding texture (id=" + textureId
                    + "): glBindTexture returned " + errorCodeToString(glError));
        }
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, textureFilter);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, textureFilter);
    }

    private void bindLinearTexture(int textureId) {
        GL11.glBindTexture(GL11.GL_TEXTURE_2D, textureId);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
    }

    private static String errorCodeToString(int errorCode) {
        return switch (errorCode) {
            case GL11.GL_NO_ERROR -> "GL_NO_ERROR";
            case GL11.GL_INVALID_ENUM -> "GL_INVALID_ENUM";
            case GL11.GL_INVALID_VALUE -> "GL_INVALID_VALUE";
            case GL11.GL_INVALID_OPERATION -> "GL_INVALID_OPERATION";
            case GL11.GL_STACK_OVERFLOW -> "GL_STACK_OVERFLOW";
            case GL11.GL_STACK_UNDERFLOW -> "GL_STACK_UNDERFLOW";
            case GL11.GL_OUT_OF_MEMORY -> "GL_OUT_OF_MEMORY";
            default -> "unknown error";
        };
    }

    private int generateSingleColorTexture(int colorIndex) {
        int bytesPerOutputPixel = 4;
        int width = 8;
        int height = 8;
        byte[] textureImage = new byte[width * height * bytesPerOutputPixel];

        EgaColor.RgbColor outputColor = EgaColor.egaToRgb(colorIndex);
        int outputPixelOffset = 0;
        for (int i = 0; i < width * height; i++) {
            textureImage[outputPixelOffset] = (byte) outputColor.red();
            textureImage[outputPixelOffset + 1] = (byte) outputColor.green();
            textureImage[outputPixelOffset + 2] = (byte) outputColor.blue();
            textureImage[outputPixelOffset + 3] = (byte) 255;
            outputPixelOffset += bytesPerOutputPixel;
        }

        int textureId = generateTextureId();
        uploadRgbaTexture(width, height, textureImage, textureId);
        return textureId;
    }

    @Override
    public void renderText(RenderableText renderableText) {
        List<RenderableText.RenderableCharacter> characters = renderableText.getText();
        Font font = renderableText.getFont();
        if (characters.isEmpty()) {
            return;
        }

        TextureAtlas textureAtlas = font.getTextureAtlas();
        bindTexture(textureAtlas.getTextureId());

        int previousColor = EgaColor.EGA_BLACK;

        GL11.glBegin(GL11.GL_QUADS);
        for (int chari = 0; chari < characters.size(); chari++) {
            RenderableText.RenderableCharacter character = characters.get(chari);
            int currentColor = character.color();
            if (chari == 0 || currentColor != previousColor) {
                EgaColor.RgbColor colorInRGB = EgaColor.egaToRgb(currentColor);
                GL11.glColor3f(
                        (float) colorInRGB.red() / 256.0f,
                        (float) colorInRGB.green() / 256.0f,
                        (float) colorInRGB.blue() / 256.0f);
                previousColor = currentColor;
            }

            int charIndex = character.imageIndex() & 0xFF;
            int offsetX = character.offsetX();
            int offsetY = character.offsetY();
            int charWidth = font.getCharacterWidth(charIndex);
            int charHeight = textureAtlas.getImageHeight();
            float textureHeight = textureAtlas.getImageRelativeHeight();
            float textureWidth = textureAtlas.getImageRelativeWidth()
                    * ((float) charWidth / (float) textureAtlas.getImageWidth());
            float textureOffsetX = textureAtlas.getImageRelativeOffsetX(charIndex);
            float textureOffsetY = textureAtlas.getImageRelativeOffsetY(charIndex);

            GL11.glTexCoord2f(textureOffsetX, textureOffsetY + textureHeight);
            GL11.glVertex2i(offsetX, offsetY + charHeight);
            GL11.glTexCoord2f(textureOffsetX + textureWidth, textureOffsetY + textureHeight);
            GL11.glVertex2i(offsetX + charWidth, offsetY + charHeight);
            GL11.glTexCoord2f(textureOffsetX + textureWidth, textureOffsetY);
            GL11.glVertex2i(offsetX + charWidth, offsetY);
            GL11.glTexCoord2f(textureOffsetX, textureOffsetY);
            GL11.glVertex2i(offsetX, offsetY);
        }
        GL11.glEnd();

        GL11.glColor3f(1.0f, 1.0f, 1.0f);
    }

    @Override
    public void prepare2DRendering(boolean helpWindow) {
        GL11.glViewport(0, 0, windowWidth, windowHeight);
        GL11.glColor3f(1.0f, 1.0f, 1.0f);
        GL11.glDisable(GL11.GL_DEPTH_TEST);
        GL11.glEnable(GL11.GL_TEXTURE_2D);
        GL11.glEnable(GL11.GL_BLEND);
        GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);

        GL11.glMatrixMode(GL11.GL_PROJECTION);
        GL11.glLoadIdentity();

        ViewPorts.ViewPortRect2D rect = ViewPorts.getOrtho2D(windowWidth, windowHeight, helpWindow);
        OpenGLUtilityLocal.gluOrtho2D(rect.left(), rect.right(), rect.bottom(), rect.top());

        GL11.glMatrixMode(GL11.GL_MODELVIEW);
        GL11.glLoadIdentity();
        GL11.glDisable(GL11.GL_LIGHTING);
    }

    @Override
    public void unprepare2DRendering() {
        GL11.glDisable(GL11.GL_BLEND);
    }

    @Override
    public void push2DTransform(float anchorX, float anchorY, float scale) {
        GL11.glMatrixMode(GL11.GL_MODELVIEW);
        GL11.glPushMatrix();
        GL11.glTranslatef(anchorX, anchorY, 0.0f);
        GL11.glScalef(scale, scale, 1.0f);
        GL11.glTranslatef(-anchorX, -anchorY, 0.0f);
    }

    @Override
    public void pop2DTransform() {
        GL11.glMatrixMode(GL11.GL_MODELVIEW);
        GL11.glPopMatrix();
    }

    @Override
    public void render2DPicture(Picture picture, int offsetX, int offsetY) {
        if (picture == null) {
            return;
        }
        bindTexture(picture.getTextureId());

        int width = picture.getImageWidth();
        int height = picture.getImageHeight();
        float relativeImageWidth = (float) picture.getImageWidth() / (float) picture.getTextureWidth();
        float relativeImageHeight = (float) picture.getImageHeight() / (float) picture.getTextureHeight();

        GL11.glBegin(GL11.GL_QUADS);
        GL11.glTexCoord2f(0, relativeImageHeight);
        GL11.glVertex2i(offsetX, offsetY + height);
        GL11.glTexCoord2f(relativeImageWidth, relativeImageHeight);
        GL11.glVertex2i(offsetX + width, offsetY + height);
        GL11.glTexCoord2f(relativeImageWidth, 0);
        GL11.glVertex2i(offsetX + width, offsetY);
        GL11.glTexCoord2f(0, 0);
        GL11.glVertex2i(offsetX, offsetY);
        GL11.glEnd();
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
        if (picture == null) {
            return;
        }
        bindTexture(picture.getTextureId());

        float textureWidth = (float) picture.getTextureWidth();
        float textureHeight = (float) picture.getTextureHeight();

        GL11.glBegin(GL11.GL_QUADS);
        GL11.glTexCoord2f(segmentOffsetX / textureWidth, (segmentOffsetY + segmentHeight) / textureHeight);
        GL11.glVertex2i(offsetX, offsetY + segmentHeight);
        GL11.glTexCoord2f((segmentOffsetX + segmentWidth) / textureWidth, (segmentOffsetY + segmentHeight) / textureHeight);
        GL11.glVertex2i(offsetX + segmentWidth, offsetY + segmentHeight);
        GL11.glTexCoord2f((segmentOffsetX + segmentWidth) / textureWidth, segmentOffsetY / textureHeight);
        GL11.glVertex2i(offsetX + segmentWidth, offsetY);
        GL11.glTexCoord2f(segmentOffsetX / textureWidth, segmentOffsetY / textureHeight);
        GL11.glVertex2i(offsetX, offsetY);
        GL11.glEnd();
    }

    @Override
    public void render2DBar(int x, int y, int width, int height, int colorIndex) {
        bindTexture(singleColorTexture[colorIndex]);

        GL11.glBegin(GL11.GL_QUADS);
        GL11.glTexCoord2i(0, 1);
        GL11.glVertex2i(x, y + height);
        GL11.glTexCoord2i(1, 1);
        GL11.glVertex2i(x + width, y + height);
        GL11.glTexCoord2i(1, 0);
        GL11.glVertex2i(x + width, y);
        GL11.glTexCoord2i(0, 0);
        GL11.glVertex2i(x, y);
        GL11.glEnd();
    }

    @Override
    public void renderTiles(RenderableTiles renderableTiles) {
        TextureAtlas textureAtlas = renderableTiles.getTextureAtlas();
        List<RenderableTiles.RenderableTile> tiles = renderableTiles.getTiles();
        if (tiles.isEmpty()) {
            return;
        }

        int imageWidth = textureAtlas.getImageWidth();
        int imageHeight = textureAtlas.getImageWidth();
        float imageRelWidth = textureAtlas.getImageRelativeWidth();
        float imageRelHeight = textureAtlas.getImageRelativeHeight();

        bindTexture(textureAtlas.getTextureId());

        GL11.glBegin(GL11.GL_QUADS);
        for (RenderableTiles.RenderableTile tile : tiles) {
            int offsetX = tile.offsetX();
            int offsetY = tile.offsetY();
            float imageRelOffsetX = textureAtlas.getImageRelativeOffsetX(tile.imageIndex());
            float imageRelOffsetY = textureAtlas.getImageRelativeOffsetY(tile.imageIndex());

            GL11.glTexCoord2f(imageRelOffsetX + imageRelWidth, imageRelOffsetY + imageRelHeight);
            GL11.glVertex2i(offsetX + imageWidth, offsetY + imageHeight);
            GL11.glTexCoord2f(imageRelOffsetX, imageRelOffsetY + imageRelHeight);
            GL11.glVertex2i(offsetX, offsetY + imageHeight);
            GL11.glTexCoord2f(imageRelOffsetX, imageRelOffsetY);
            GL11.glVertex2i(offsetX, offsetY);
            GL11.glTexCoord2f(imageRelOffsetX + imageRelWidth, imageRelOffsetY);
            GL11.glVertex2i(offsetX + imageWidth, offsetY);
        }
        GL11.glEnd();
    }

    private void applyDepthShading(Renderable3DScene renderable3DScene) {
        if (renderable3DScene.getDepthShading()) {
            try (MemoryStack stack = MemoryStack.stackPush()) {
                GL11.glEnable(GL11.GL_LIGHTING);
                GL11.glLightfv(GL11.GL_LIGHT1, GL11.GL_AMBIENT, stack.floats(1.0f, 1.0f, 1.0f, 1.0f));
                GL11.glLightfv(GL11.GL_LIGHT1, GL11.GL_DIFFUSE, stack.floats(1.0f, 1.0f, 1.0f, 1.0f));
                GL11.glLightfv(GL11.GL_LIGHT1, GL11.GL_POSITION, stack.floats(
                        renderable3DScene.getCameraX(),
                        renderable3DScene.getCameraY(),
                        -PLAYER_Z,
                        1.0f));
                GL11.glEnable(GL11.GL_LIGHT1);
            }
        }
    }

    @Override
    public void render3DScene(Renderable3DScene renderable3DScene) {
        if (renderable3DScene.getOriginalScreenResolution() && isOriginalScreenResolutionSupported()) {
            ViewPorts.ViewPortRect3D rect3D = renderable3DScene.getActive3DViewArea();
            int additionalMargin = getAdditionalMarginDueToWideScreen(renderable3DScene.getAspectRatio());
            int bufferWidth = rect3D.width + (additionalMargin * 2);
            openGLFramebuffer.bind(bufferWidth, rect3D.height);

            GL11.glClear(GL11.GL_COLOR_BUFFER_BIT | GL11.GL_DEPTH_BUFFER_BIT);
            GL11.glViewport(0, 0, bufferWidth, rect3D.height);
            GL11.glEnable(GL11.GL_DEPTH_TEST);
            GL11.glDepthFunc(GL11.GL_LEQUAL);
            GL11.glHint(GL11.GL_PERSPECTIVE_CORRECTION_HINT, GL11.GL_NICEST);
            GL11.glCullFace(GL11.GL_FRONT);

            GL11.glMatrixMode(GL11.GL_PROJECTION);
            GL11.glLoadIdentity();

            double aspect = (double) bufferWidth / ((double) rect3D.height * 1.2);
            OpenGLUtilityLocal.gluPerspective(renderable3DScene.getEffectiveFieldOfView(), aspect, 0.2, 100.0);

            GL11.glRotatef(90.0f, 1.0f, 0.0f, 0.0f);
            GL11.glRotatef(renderable3DScene.getAngle(), 0.0f, 0.0f, -1.0f);
            GL11.glTranslatef(-renderable3DScene.getCameraX(), -renderable3DScene.getCameraY(), -PLAYER_Z);

            GL11.glMatrixMode(GL11.GL_MODELVIEW);
            GL11.glLoadIdentity();
            GL11.glNormal3f(0.0f, 0.0f, -1.0f);

            render3DGeometry(renderable3DScene);

            openGLFramebuffer.unbind();

            prepare2DRendering(false);
            GL11.glDisable(GL11.GL_BLEND);
            bindTexture(openGLFramebuffer.getTextureId());

            int width = bufferWidth;
            int height = rect3D.height;
            int offsetX = rect3D.left - additionalMargin;
            int offsetY = rect3D.bottom - rect3D.height;
            GL11.glBegin(GL11.GL_QUADS);
            GL11.glTexCoord2i(0, 1);
            GL11.glVertex2i(offsetX, offsetY);
            GL11.glTexCoord2i(1, 1);
            GL11.glVertex2i(offsetX + width, offsetY);
            GL11.glTexCoord2i(1, 0);
            GL11.glVertex2i(offsetX + width, offsetY + height);
            GL11.glTexCoord2i(0, 0);
            GL11.glVertex2i(offsetX, offsetY + height);
            GL11.glEnd();
            GL11.glEnable(GL11.GL_BLEND);
        } else {
            ViewPorts.ViewPortRect3D rect = ViewPorts.get3D(
                    windowWidth,
                    windowHeight,
                    renderable3DScene.getAspectRatio(),
                    renderable3DScene.getActive3DViewArea());

            GL11.glViewport(rect.left, rect.bottom, rect.width, rect.height);
            GL11.glEnable(GL11.GL_DEPTH_TEST);
            GL11.glDepthFunc(GL11.GL_LEQUAL);
            GL11.glHint(GL11.GL_PERSPECTIVE_CORRECTION_HINT, GL11.GL_NICEST);
            GL11.glCullFace(GL11.GL_FRONT);

            GL11.glMatrixMode(GL11.GL_PROJECTION);
            GL11.glLoadIdentity();

            double aspect = (double) rect.width / (double) rect.height;
            OpenGLUtilityLocal.gluPerspective(renderable3DScene.getEffectiveFieldOfView(), aspect, 0.2, 100.0);

            GL11.glRotatef(90.0f, 1.0f, 0.0f, 0.0f);
            GL11.glRotatef(renderable3DScene.getAngle(), 0.0f, 0.0f, -1.0f);
            GL11.glTranslatef(-renderable3DScene.getCameraX(), -renderable3DScene.getCameraY(), -PLAYER_Z);

            GL11.glMatrixMode(GL11.GL_MODELVIEW);
            GL11.glLoadIdentity();
            GL11.glNormal3f(0.0f, 0.0f, -1.0f);

            render3DGeometry(renderable3DScene);
        }
    }

    private void render3DGeometry(Renderable3DScene scene) {
        if (scene.getDynamicLighting()) {
            GL11.glDisable(GL11.GL_LIGHTING);
            GL11.glShadeModel(GL11.GL_SMOOTH);
            render3DTilesLit(scene.get3DTiles(), scene);
            render3DWallsLit(scene.getWalls(), scene);
            renderSpritesLit(scene.getSprites(), scene);
            if (!scene.getExplosionEffects().isEmpty()) {
                renderExplosionEffectsGL(scene);
            }
            GL11.glColor3f(1.0f, 1.0f, 1.0f);
        } else {
            if (scene.getDepthShading()) {
                applyDepthShading(scene);
            } else {
                GL11.glDisable(GL11.GL_LIGHTING);
            }
            GL11.glShadeModel(GL11.GL_SMOOTH);
            GL11.glColor3f(1.0f, 1.0f, 1.0f);
            float ceilingZ = scene.getCeilingZ();
            render3DTiles(scene.get3DTiles(), ceilingZ);
            render3DWalls(scene.getWalls(), scene.getWallHeight());
            renderSprites(scene.getSprites());
        }
    }

    private void renderExplosionEffectsGL(Renderable3DScene scene) {
        List<ExplosionEffect> effects = scene.getExplosionEffects();
        if (effects.isEmpty() || explosionGlowTexture == 0) {
            return;
        }

        double camRad = Math.toRadians(scene.getAngle());
        float rightX = (float) Math.cos(camRad);
        float rightY = (float) Math.sin(camRad);
        float camX = scene.getCameraX();
        float camY = scene.getCameraY();

        GL11.glEnable(GL11.GL_BLEND);
        GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE);
        GL11.glDepthMask(false);

        // 1. World-space additive explosion layers
        for (ExplosionEffect e : effects) {
            float p = Math.min(1.0f, Math.max(0.0f, e.progress()));
            float invP = 1.0f - p;
            float intensity = e.intensity();

            float toCamX = camX - e.x();
            float toCamY = camY - e.y();
            float toCamLen = (float) Math.sqrt(toCamX * toCamX + toCamY * toCamY);
            float nudgeX = (toCamLen > 1e-4f) ? (toCamX / toCamLen) * 0.08f : 0.0f;
            float nudgeY = (toCamLen > 1e-4f) ? (toCamY / toCamLen) * 0.08f : 0.0f;
            float ex = e.x() + nudgeX;
            float ey = e.y() + nudgeY;
            float ez = e.z();

            float coreSize = (0.42f + 0.55f * p) * intensity;
            float coreAlpha = (float) Math.pow(invP, 1.25);
            float cr = 1.0f;
            float cg = 0.96f - 0.52f * p;
            float cb = 0.85f * (1.0f - Math.min(1.0f, p * 1.45f));

            bindLinearTexture(explosionGlowTexture);
            GL11.glColor4f(cr, cg, cb, coreAlpha);
            GL11.glBegin(GL11.GL_QUADS);
            emitBillboardQuadGL(ex, ey, ez, rightX, rightY, coreSize, coreSize);
            GL11.glEnd();

            float ringSize = (0.14f + 0.78f * p) * intensity;
            float ringAlpha = (float) Math.pow(invP, 1.45) * 0.85f;
            bindLinearTexture(explosionRingTexture);
            GL11.glColor4f(1.0f, 0.72f, 0.28f, ringAlpha);
            GL11.glBegin(GL11.GL_QUADS);
            emitBillboardQuadGL(ex, ey, ez, rightX, rightY, ringSize, ringSize);
            GL11.glEnd();

            bindLinearTexture(explosionGlowTexture);
            if (p < 0.75f) {
                float barAlpha = (float) Math.pow(1.0 - (p / 0.75), 1.4) * 0.85f;
                GL11.glColor4f(1.0f, 0.90f, 0.65f, barAlpha);
                GL11.glBegin(GL11.GL_QUADS);
                emitBillboardQuadGL(ex, ey, ez, rightX, rightY, coreSize * 3.2f, coreSize * 0.28f);
                GL11.glEnd();
            }

            GL11.glColor4f(1.0f, 0.82f - 0.35f * p, 0.28f, invP * 0.95f);
            GL11.glBegin(GL11.GL_QUADS);
            int sparkCount = 10;
            for (int s = 0; s < sparkCount; s++) {
                double hash = Math.sin((e.seed() + s * 17) * 12.9898) * 43758.5453;
                double frac = hash - Math.floor(hash);
                double angle = (s * (Math.PI * 2.0 / sparkCount)) + (frac - 0.5) * 0.45;
                float speed = 0.65f + (float) frac * 0.75f;
                float dist = (0.12f + 0.85f * p * speed) * intensity;
                float spX = ex + (float) Math.cos(angle) * dist * rightX;
                float spY = ey + (float) Math.cos(angle) * dist * rightY;
                float spZ = ez - (float) Math.sin(angle) * dist + (0.22f * p * p);
                float spSize = (0.09f - 0.04f * p) * intensity;
                emitBillboardQuadGL(spX, spY, spZ, rightX, rightY, spSize, spSize);
            }
            GL11.glEnd();
        }

        // 2. Screen-space optical lens flares in OpenGL NDC
        ViewPorts.ViewPortRect3D rect = ViewPorts.get3D(
                windowWidth, windowHeight, scene.getAspectRatio(), scene.getActive3DViewArea());
        double aspect = (double) rect.width / (double) Math.max(1, rect.height);
        double fovY = scene.getEffectiveFieldOfView();

        GL11.glDisable(GL11.GL_DEPTH_TEST);
        GL11.glMatrixMode(GL11.GL_PROJECTION);
        GL11.glPushMatrix();
        GL11.glLoadIdentity();
        GL11.glMatrixMode(GL11.GL_MODELVIEW);
        GL11.glPushMatrix();
        GL11.glLoadIdentity();

        for (ExplosionEffect e : effects) {
            List<ExplosionEffect.LensFlareElement> flares = ExplosionEffect.computeLensFlareElements(
                    e, camX, camY, scene.getAngle(), fovY, aspect);
            for (ExplosionEffect.LensFlareElement f : flares) {
                bindLinearTexture(f.streak() ? explosionGlowTexture : lensFlareGhostTexture);
                GL11.glColor4f(f.r(), f.g(), f.b(), f.alpha());
                float cx = f.ndcX();
                float cy = f.ndcYGl();
                float hw = f.halfWidthNdc();
                float hh = f.halfHeightNdc();
                GL11.glBegin(GL11.GL_QUADS);
                GL11.glTexCoord2f(0.0f, 1.0f);
                GL11.glVertex2f(cx - hw, cy - hh);
                GL11.glTexCoord2f(1.0f, 1.0f);
                GL11.glVertex2f(cx + hw, cy - hh);
                GL11.glTexCoord2f(1.0f, 0.0f);
                GL11.glVertex2f(cx + hw, cy + hh);
                GL11.glTexCoord2f(0.0f, 0.0f);
                GL11.glVertex2f(cx - hw, cy + hh);
                GL11.glEnd();
            }
        }

        GL11.glPopMatrix();
        GL11.glMatrixMode(GL11.GL_PROJECTION);
        GL11.glPopMatrix();
        GL11.glMatrixMode(GL11.GL_MODELVIEW);

        GL11.glEnable(GL11.GL_DEPTH_TEST);
        GL11.glDepthMask(true);
        GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
        GL11.glDisable(GL11.GL_BLEND);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
    }

    private static void emitBillboardQuadGL(
            float cx, float cy, float cz, float rightX, float rightY, float halfW, float halfH) {
        float xL = cx - rightX * halfW;
        float yL = cy - rightY * halfW;
        float xR = cx + rightX * halfW;
        float yR = cy + rightY * halfW;
        float zBottom = cz + halfH;
        float zTop = cz - halfH;
        GL11.glTexCoord2f(0.0f, 1.0f);
        GL11.glVertex3f(xL, yL, zBottom);
        GL11.glTexCoord2f(1.0f, 1.0f);
        GL11.glVertex3f(xR, yR, zBottom);
        GL11.glTexCoord2f(1.0f, 0.0f);
        GL11.glVertex3f(xR, yR, zTop);
        GL11.glTexCoord2f(0.0f, 0.0f);
        GL11.glVertex3f(xL, yL, zTop);
    }

    @Override
    public int getAdditionalMarginDueToWideScreen(float aspectRatio) {
        ViewPorts.ViewPortRect2D rect = ViewPorts.getOrtho2D(windowWidth, windowHeight, false);
        if (aspectRatio < (4.0f / 3.0f) + 0.0001f) {
            return 0;
        }
        double marginIncludingOverscanBorder = (rect.right() - rect.left() - 320.0) / 2.0;
        double overscanBorderWidth = OverscanBorder.getBorderWidth();
        double marginExcludingOverscanBorder = marginIncludingOverscanBorder - overscanBorderWidth;
        return (marginExcludingOverscanBorder > 0.0) ? (int) (marginExcludingOverscanBorder + 0.5) : 0;
    }

    private void render3DWalls(Renderable3DWalls walls, float wallHeight) {
        List<Renderable3DScene.WallVerticalTier> tiers =
                Renderable3DScene.computeWallVerticalTiers(FLOOR_Z, wallHeight);
        GL11.glEnable(GL11.GL_CULL_FACE);
        Map<Integer, List<Renderable3DWalls.WallCoordinate>> textureToWallsMap = walls.getTextureToWallsMap();
        for (Map.Entry<Integer, List<Renderable3DWalls.WallCoordinate>> entry : textureToWallsMap.entrySet()) {
            int textureId = entry.getKey();
            bindTexture(textureId);

            GL11.glBegin(GL11.GL_QUADS);
            for (Renderable3DWalls.WallCoordinate coordinate : entry.getValue()) {
                for (Renderable3DScene.WallVerticalTier tier : tiers) {
                    GL11.glTexCoord2f(1.0f, tier.bottomV());
                    GL11.glVertex3f(coordinate.x1(), coordinate.y1(), tier.bottomZ());
                    GL11.glTexCoord2f(0.0f, tier.bottomV());
                    GL11.glVertex3f(coordinate.x2(), coordinate.y2(), tier.bottomZ());
                    GL11.glTexCoord2f(0.0f, tier.topV());
                    GL11.glVertex3f(coordinate.x2(), coordinate.y2(), tier.topZ());
                    GL11.glTexCoord2f(1.0f, tier.topV());
                    GL11.glVertex3f(coordinate.x1(), coordinate.y1(), tier.topZ());
                }
            }
            GL11.glEnd();
        }
        GL11.glDisable(GL11.GL_CULL_FACE);
    }

    private void render3DWallsLit(Renderable3DWalls walls, Renderable3DScene scene) {
        List<DynamicLight> lights = scene.getDynamicLights();
        float camX = scene.getCameraX();
        float camY = scene.getCameraY();
        boolean depthShading = scene.getDepthShading();
        float ceilingZ = scene.getCeilingZ();
        float wallHeight = scene.getWallHeight();
        List<Renderable3DScene.WallVerticalTier> tiers =
                Renderable3DScene.computeWallVerticalTiers(FLOOR_Z, wallHeight);
        float[] rgb = new float[3];

        GL11.glEnable(GL11.GL_CULL_FACE);
        Map<Integer, List<Renderable3DWalls.WallCoordinate>> textureToWallsMap = walls.getTextureToWallsMap();
        for (Map.Entry<Integer, List<Renderable3DWalls.WallCoordinate>> entry : textureToWallsMap.entrySet()) {
            bindTexture(entry.getKey());

            GL11.glBegin(GL11.GL_QUADS);
            for (Renderable3DWalls.WallCoordinate coordinate : entry.getValue()) {
                float x1 = coordinate.x1();
                float y1 = coordinate.y1();
                float x2 = coordinate.x2();
                float y2 = coordinate.y2();
                float dx = x2 - x1;
                float dy = y2 - y1;
                float nx = dy;
                float ny = -dx;
                float len = (float) Math.sqrt(nx * nx + ny * ny);
                if (len > 1e-4f) {
                    nx /= len;
                    ny /= len;
                }

                float cx = (x1 + x2) * 0.5f;
                float cy = (y1 + y2) * 0.5f;
                float cz = (FLOOR_Z + ceilingZ) * 0.5f;
                float margin = 1.0f + Math.max(0.0f, wallHeight - 1.0f) * 0.5f;
                boolean nearLight = DynamicLight.isAnyLightNear(cx, cy, cz, margin, lights);
                int subdivU = nearLight ? 4 : 1;

                for (Renderable3DScene.WallVerticalTier tier : tiers) {
                    float tierHeight = tier.bottomZ() - tier.topZ();
                    int subdivV = nearLight ? Math.max(1, Math.round(4.0f * tierHeight)) : 1;
                    float dzTier = tier.topZ() - tier.bottomZ();
                    float dvTier = tier.topV() - tier.bottomV();

                    for (int i = 0; i < subdivU; i++) {
                        float u0 = i / (float) subdivU;
                        float u1 = (i + 1) / (float) subdivU;
                        float wx0 = x1 + dx * u0;
                        float wy0 = y1 + dy * u0;
                        float wx1 = x1 + dx * u1;
                        float wy1 = y1 + dy * u1;
                        for (int j = 0; j < subdivV; j++) {
                            float f0 = j / (float) subdivV;
                            float f1 = (j + 1) / (float) subdivV;
                            float z0 = tier.bottomZ() + dzTier * f0;
                            float z1 = tier.bottomZ() + dzTier * f1;
                            float t0 = tier.bottomV() + dvTier * f0;
                            float t1 = tier.bottomV() + dvTier * f1;

                            DynamicLight.computeVertexLighting(wx0, wy0, z0, nx, ny, 0.0f, true, camX, camY, depthShading, lights, rgb);
                            GL11.glColor3f(rgb[0], rgb[1], rgb[2]);
                            GL11.glTexCoord2f(1.0f - u0, t0);
                            GL11.glVertex3f(wx0, wy0, z0);

                            DynamicLight.computeVertexLighting(wx1, wy1, z0, nx, ny, 0.0f, true, camX, camY, depthShading, lights, rgb);
                            GL11.glColor3f(rgb[0], rgb[1], rgb[2]);
                            GL11.glTexCoord2f(1.0f - u1, t0);
                            GL11.glVertex3f(wx1, wy1, z0);

                            DynamicLight.computeVertexLighting(wx1, wy1, z1, nx, ny, 0.0f, true, camX, camY, depthShading, lights, rgb);
                            GL11.glColor3f(rgb[0], rgb[1], rgb[2]);
                            GL11.glTexCoord2f(1.0f - u1, t1);
                            GL11.glVertex3f(wx1, wy1, z1);

                            DynamicLight.computeVertexLighting(wx0, wy0, z1, nx, ny, 0.0f, true, camX, camY, depthShading, lights, rgb);
                            GL11.glColor3f(rgb[0], rgb[1], rgb[2]);
                            GL11.glTexCoord2f(1.0f - u0, t1);
                            GL11.glVertex3f(wx0, wy0, z1);
                        }
                    }
                }
            }
            GL11.glEnd();
        }
        GL11.glDisable(GL11.GL_CULL_FACE);
    }

    private void renderSpritesLit(RenderableSprites renderableSprites, Renderable3DScene scene) {
        List<RenderableSprites.RenderableSprite> sprites = renderableSprites.getSprites();
        if (sprites.isEmpty()) {
            return;
        }

        List<DynamicLight> lights = scene.getDynamicLights();
        float camX = scene.getCameraX();
        float camY = scene.getCameraY();
        boolean depthShading = scene.getDepthShading();
        float[] rgb = new float[3];

        GL11.glEnable(GL11.GL_BLEND);
        GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
        GL11.glDepthMask(false);
        GL11.glPushMatrix();

        int previousTextureId = 0;
        for (RenderableSprites.RenderableSprite sprite : sprites) {
            Picture picture = sprite.picture;
            float offsetX = sprite.offsetX;
            float offsetY = sprite.offsetY;
            RenderableSprites.SpriteOrientation orientation = sprite.orientation;

            GL11.glMatrixMode(GL11.GL_MODELVIEW);
            GL11.glLoadIdentity();
            GL11.glTranslatef(offsetX, offsetY, 0.0f);

            float angle = switch (orientation) {
                case ROTATED_TOWARDS_PLAYER -> renderableSprites.getAngle();
                case ISOMETRIC -> 315.0f;
                case ALONG_Y_AXIS -> 90.0f;
                case ALONG_X_AXIS -> 0.0f;
            };
            GL11.glRotatef(angle, 0.0f, 0.0f, 1.0f);

            float halfWidth = (float) picture.getImageWidth() / 128.0f;
            float topZ = CEILING_Z + ((float) picture.getImageHeight() / 64.0f) * (FLOOR_Z - CEILING_Z);

            int textureId = picture.getTextureId();
            if (textureId != previousTextureId || previousTextureId == 0) {
                bindTexture(textureId);
                previousTextureId = textureId;
            }

            float zOffset = (orientation == RenderableSprites.SpriteOrientation.ROTATED_TOWARDS_PLAYER)
                    ? 0.0625f : 0.0f;

            float relativeImageWidth = (float) picture.getImageWidth() / (float) picture.getTextureWidth();
            float relativeImageHeight = (float) picture.getImageHeight() / (float) picture.getTextureHeight();

            DynamicLight.computeVertexLighting(offsetX, offsetY, PLAYER_Z, 0.0f, 0.0f, 0.0f, false, camX, camY, depthShading, lights, rgb);
            GL11.glColor3f(rgb[0], rgb[1], rgb[2]);

            GL11.glBegin(GL11.GL_QUADS);
            GL11.glTexCoord2f(0.0f, 0.0f);
            GL11.glVertex3f(-halfWidth, 0.0f, CEILING_Z + zOffset);
            GL11.glTexCoord2f(relativeImageWidth, 0.0f);
            GL11.glVertex3f(halfWidth, 0.0f, CEILING_Z + zOffset);
            GL11.glTexCoord2f(relativeImageWidth, relativeImageHeight);
            GL11.glVertex3f(halfWidth, 0.0f, topZ + zOffset);
            GL11.glTexCoord2f(0.0f, relativeImageHeight);
            GL11.glVertex3f(-halfWidth, 0.0f, topZ + zOffset);
            GL11.glEnd();
        }

        GL11.glColor3f(1.0f, 1.0f, 1.0f);
        GL11.glPopMatrix();
        GL11.glDepthMask(true);
        GL11.glDisable(GL11.GL_BLEND);
    }

    private void render3DTilesLit(Renderable3DTiles tiles, Renderable3DScene scene) {
        List<DynamicLight> lights = scene.getDynamicLights();
        float camX = scene.getCameraX();
        float camY = scene.getCameraY();
        boolean depthShading = scene.getDepthShading();
        float[] rgb = new float[3];

        GL11.glDepthMask(false);
        bindTexture(singleColorTexture[tiles.getFloorColor()]);

        List<Renderable3DTiles.TileCoordinate> tileCoordinates = tiles.getTileCoordinates();
        GL11.glBegin(GL11.GL_QUADS);
        for (Renderable3DTiles.TileCoordinate tile : tileCoordinates) {
            float tileX = tile.x();
            float tileY = tile.y();
            int subdiv = DynamicLight.isAnyLightNear(tileX + 0.5f, tileY + 0.5f, FLOOR_Z, 1.0f, lights) ? 4 : 1;
            emitLitHorizontalTile(tileX, tileY, FLOOR_Z, 0.0f, 0.0f, -1.0f, subdiv, camX, camY, depthShading, lights, rgb);
        }
        GL11.glEnd();

        if (!tiles.isOnlyFloor()) {
            float ceilingZ = scene.getCeilingZ();
            bindTexture(singleColorTexture[tiles.getCeilingColor()]);
            GL11.glBegin(GL11.GL_QUADS);
            for (Renderable3DTiles.TileCoordinate tile : tileCoordinates) {
                float tileX = tile.x();
                float tileY = tile.y();
                int subdiv = DynamicLight.isAnyLightNear(tileX + 0.5f, tileY + 0.5f, ceilingZ, 1.0f, lights) ? 4 : 1;
                emitLitHorizontalTile(tileX, tileY, ceilingZ, 0.0f, 0.0f, 1.0f, subdiv, camX, camY, depthShading, lights, rgb);
            }
            GL11.glEnd();
        }

        GL11.glDepthMask(true);
    }

    private static void emitLitHorizontalTile(
            float tileX,
            float tileY,
            float z,
            float nx,
            float ny,
            float nz,
            int subdiv,
            float camX,
            float camY,
            boolean depthShading,
            List<DynamicLight> lights,
            float[] rgb) {
        for (int i = 0; i < subdiv; i++) {
            float u0 = i / (float) subdiv;
            float u1 = (i + 1) / (float) subdiv;
            float x0 = tileX + u0;
            float x1 = tileX + u1;
            for (int j = 0; j < subdiv; j++) {
                float v0 = j / (float) subdiv;
                float v1 = (j + 1) / (float) subdiv;
                float y0 = tileY + v0;
                float y1 = tileY + v1;

                DynamicLight.computeVertexLighting(x1, y0, z, nx, ny, nz, true, camX, camY, depthShading, lights, rgb);
                GL11.glColor3f(rgb[0], rgb[1], rgb[2]);
                GL11.glTexCoord2f(v0, u1);
                GL11.glVertex3f(x1, y0, z);

                DynamicLight.computeVertexLighting(x1, y1, z, nx, ny, nz, true, camX, camY, depthShading, lights, rgb);
                GL11.glColor3f(rgb[0], rgb[1], rgb[2]);
                GL11.glTexCoord2f(v1, u1);
                GL11.glVertex3f(x1, y1, z);

                DynamicLight.computeVertexLighting(x0, y1, z, nx, ny, nz, true, camX, camY, depthShading, lights, rgb);
                GL11.glColor3f(rgb[0], rgb[1], rgb[2]);
                GL11.glTexCoord2f(v1, u0);
                GL11.glVertex3f(x0, y1, z);

                DynamicLight.computeVertexLighting(x0, y0, z, nx, ny, nz, true, camX, camY, depthShading, lights, rgb);
                GL11.glColor3f(rgb[0], rgb[1], rgb[2]);
                GL11.glTexCoord2f(v0, u0);
                GL11.glVertex3f(x0, y0, z);
            }
        }
    }

    private void renderSprites(RenderableSprites renderableSprites) {
        List<RenderableSprites.RenderableSprite> sprites = renderableSprites.getSprites();
        if (sprites.isEmpty()) {
            return;
        }

        GL11.glEnable(GL11.GL_BLEND);
        GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
        GL11.glDepthMask(false);
        GL11.glPushMatrix();

        int previousTextureId = 0;
        for (RenderableSprites.RenderableSprite sprite : sprites) {
            Picture picture = sprite.picture;
            float offsetX = sprite.offsetX;
            float offsetY = sprite.offsetY;
            RenderableSprites.SpriteOrientation orientation = sprite.orientation;

            GL11.glMatrixMode(GL11.GL_MODELVIEW);
            GL11.glLoadIdentity();
            GL11.glTranslatef(offsetX, offsetY, 0.0f);

            float angle = switch (orientation) {
                case ROTATED_TOWARDS_PLAYER -> renderableSprites.getAngle();
                case ISOMETRIC -> 315.0f;
                case ALONG_Y_AXIS -> 90.0f;
                case ALONG_X_AXIS -> 0.0f;
            };
            GL11.glRotatef(angle, 0.0f, 0.0f, 1.0f);

            float halfWidth = (float) picture.getImageWidth() / 128.0f;
            float topZ = CEILING_Z + ((float) picture.getImageHeight() / 64.0f) * (FLOOR_Z - CEILING_Z);

            int textureId = picture.getTextureId();
            if (textureId != previousTextureId || previousTextureId == 0) {
                bindTexture(textureId);
                previousTextureId = textureId;
            }

            float zOffset = (orientation == RenderableSprites.SpriteOrientation.ROTATED_TOWARDS_PLAYER)
                    ? 0.0625f : 0.0f;

            float relativeImageWidth = (float) picture.getImageWidth() / (float) picture.getTextureWidth();
            float relativeImageHeight = (float) picture.getImageHeight() / (float) picture.getTextureHeight();

            GL11.glBegin(GL11.GL_QUADS);
            GL11.glTexCoord2f(0.0f, 0.0f);
            GL11.glVertex3f(-halfWidth, 0.0f, CEILING_Z + zOffset);
            GL11.glTexCoord2f(relativeImageWidth, 0.0f);
            GL11.glVertex3f(halfWidth, 0.0f, CEILING_Z + zOffset);
            GL11.glTexCoord2f(relativeImageWidth, relativeImageHeight);
            GL11.glVertex3f(halfWidth, 0.0f, topZ + zOffset);
            GL11.glTexCoord2f(0.0f, relativeImageHeight);
            GL11.glVertex3f(-halfWidth, 0.0f, topZ + zOffset);
            GL11.glEnd();
        }

        GL11.glPopMatrix();
        GL11.glDepthMask(true);
        GL11.glDisable(GL11.GL_BLEND);
    }

    private void render3DTiles(Renderable3DTiles tiles, float ceilingZ) {
        GL11.glDepthMask(false);
        bindTexture(singleColorTexture[tiles.getFloorColor()]);

        List<Renderable3DTiles.TileCoordinate> tileCoordinates = tiles.getTileCoordinates();
        GL11.glBegin(GL11.GL_QUADS);
        for (Renderable3DTiles.TileCoordinate tile : tileCoordinates) {
            float tileX = tile.x();
            float tileY = tile.y();
            GL11.glTexCoord2i(0, 1);
            GL11.glVertex3f(tileX + 1.0f, tileY, FLOOR_Z);
            GL11.glTexCoord2i(1, 1);
            GL11.glVertex3f(tileX + 1.0f, tileY + 1.0f, FLOOR_Z);
            GL11.glTexCoord2i(1, 0);
            GL11.glVertex3f(tileX, tileY + 1.0f, FLOOR_Z);
            GL11.glTexCoord2i(0, 0);
            GL11.glVertex3f(tileX, tileY, FLOOR_Z);
        }
        GL11.glEnd();

        if (!tiles.isOnlyFloor()) {
            bindTexture(singleColorTexture[tiles.getCeilingColor()]);
            GL11.glBegin(GL11.GL_QUADS);
            for (Renderable3DTiles.TileCoordinate tile : tileCoordinates) {
                float tileX = tile.x();
                float tileY = tile.y();
                GL11.glTexCoord2i(0, 1);
                GL11.glVertex3f(tileX + 1.0f, tileY, ceilingZ);
                GL11.glTexCoord2i(1, 1);
                GL11.glVertex3f(tileX + 1.0f, tileY + 1.0f, ceilingZ);
                GL11.glTexCoord2i(1, 0);
                GL11.glVertex3f(tileX, tileY + 1.0f, ceilingZ);
                GL11.glTexCoord2i(0, 0);
                GL11.glVertex3f(tileX, tileY, ceilingZ);
            }
            GL11.glEnd();
        }

        GL11.glDepthMask(true);
    }

    @Override
    public void renderAutoMapTopDown(RenderableAutoMapTopDown autoMapTopDown) {
        int wallsScaleFactor = autoMapTopDown.getTileSize() / 16;
        int textScaleFactor = 2;
        prepareTopDownRendering(autoMapTopDown.getAspectRatio(), autoMapTopDown.getOriginal3DViewArea(), wallsScaleFactor);

        int tileSize = autoMapTopDown.getTileSize();
        renderTopDownFloorTiles(autoMapTopDown.getFloorTiles(), tileSize);
        renderTopDownFloorTiles(autoMapTopDown.getBorderTiles(), tileSize);

        for (Map.Entry<Picture, List<RenderableAutoMapTopDown.PictureCoordinate>> picturePair : autoMapTopDown.getPictures().entrySet()) {
            Picture picture = picturePair.getKey();
            bindTexture(picture.getTextureId());
            int width = picture.getImageWidth();
            int height = picture.getImageHeight();
            float relativeImageWidth = (float) picture.getImageWidth() / (float) picture.getTextureWidth();
            float relativeImageHeight = (float) picture.getImageHeight() / (float) picture.getTextureHeight();

            GL11.glBegin(GL11.GL_QUADS);
            for (RenderableAutoMapTopDown.PictureCoordinate coordinate : picturePair.getValue()) {
                int offsetX = coordinate.x();
                int offsetY = coordinate.y();
                GL11.glTexCoord2f(0, relativeImageHeight);
                GL11.glVertex2i(offsetX, offsetY + height);
                GL11.glTexCoord2f(relativeImageWidth, relativeImageHeight);
                GL11.glVertex2i(offsetX + width, offsetY + height);
                GL11.glTexCoord2f(relativeImageWidth, 0);
                GL11.glVertex2i(offsetX + width, offsetY);
                GL11.glTexCoord2f(0, 0);
                GL11.glVertex2i(offsetX, offsetY);
            }
            GL11.glEnd();
        }

        renderTiles(autoMapTopDown.getTilesSize16());
        renderTiles(autoMapTopDown.getTilesSize16Masked());

        int border = tileSize / 4;
        int width = tileSize - (2 * border);
        for (Map.Entry<Integer, List<RenderableAutoMapTopDown.PictureCoordinate>> wallCapPair : autoMapTopDown.getWallCaps().entrySet()) {
            bindTexture(singleColorTexture[wallCapPair.getKey()]);
            GL11.glBegin(GL11.GL_QUADS);
            for (RenderableAutoMapTopDown.PictureCoordinate coordinate : wallCapPair.getValue()) {
                int x = coordinate.x();
                int y = coordinate.y();
                GL11.glTexCoord2i(0, 1);
                GL11.glVertex2i(x, y + width);
                GL11.glTexCoord2i(1, 1);
                GL11.glVertex2i(x + width, y + width);
                GL11.glTexCoord2i(1, 0);
                GL11.glVertex2i(x + width, y);
                GL11.glTexCoord2i(0, 0);
                GL11.glVertex2i(x, y);
            }
            GL11.glEnd();
        }

        if (autoMapTopDown.getTileSize() == 64) {
            int playerMarkerColor = getAutomapPlayerMarkerColor(autoMapTopDown.getFloorTiles().getFloorColor());
            bindTexture(singleColorTexture[playerMarkerColor]);

            GL11.glPushMatrix();
            float playerX = (autoMapTopDown.getPlayerX() - autoMapTopDown.getOriginX()) * 64.0f;
            float playerY = (autoMapTopDown.getPlayerY() - autoMapTopDown.getOriginY()) * 64.0f;

            GL11.glTranslatef(playerX, playerY, CEILING_Z);
            GL11.glRotatef(autoMapTopDown.getPlayerAngle(), 0.0f, 0.0f, 1.0f);

            GL11.glBegin(GL11.GL_QUADS);
            GL11.glTexCoord2i(0, 1);
            GL11.glVertex2f(6.4f, 25.6f);
            GL11.glTexCoord2i(1, 1);
            GL11.glVertex2f(-6.4f, 25.6f);
            GL11.glTexCoord2i(1, 0);
            GL11.glVertex2f(-6.4f, 0.0f);
            GL11.glTexCoord2i(0, 0);
            GL11.glVertex2f(6.4f, 0.0f);
            GL11.glEnd();

            GL11.glBegin(GL11.GL_TRIANGLES);
            GL11.glTexCoord2i(0, 1);
            GL11.glVertex2f(25.6f, 0.0f);
            GL11.glTexCoord2i(1, 1);
            GL11.glVertex2f(0.0f, -25.6f);
            GL11.glTexCoord2i(1, 0);
            GL11.glVertex2f(-25.6f, 0.0f);
            GL11.glEnd();

            GL11.glPopMatrix();

            prepareTopDownRendering(autoMapTopDown.getAspectRatio(), autoMapTopDown.getOriginal3DViewArea(), textScaleFactor);
        }

        renderText(autoMapTopDown.getText());
    }

    @Override
    public void renderAutoMapIso(RenderableAutoMapIso autoMapIso) {
        float xScale = prepareIsoRendering(
                autoMapIso.getAspectRatio(),
                autoMapIso.getOriginal3DViewArea(),
                autoMapIso.getOriginX(),
                autoMapIso.getOriginY());

        GL11.glDisable(GL11.GL_LIGHTING);
        GL11.glColor3f(1.0f, 1.0f, 1.0f);
        render3DTiles(autoMapIso.getFloorTiles(), CEILING_Z);
        render3DWalls(autoMapIso.getWalls(), Renderable3DScene.WALL_HEIGHT_NORMAL);
        renderIsoWallCaps(autoMapIso.getWallCaps());
        renderSprites(autoMapIso.getSprites());

        int playerMarkerColor = getAutomapPlayerMarkerColor(autoMapIso.getFloorTiles().getFloorColor());
        bindTexture(singleColorTexture[playerMarkerColor]);

        float playerX = autoMapIso.getPlayerX();
        float playerY = autoMapIso.getPlayerY();

        GL11.glPushMatrix();
        GL11.glTranslatef(playerX, playerY, CEILING_Z);
        GL11.glRotatef(autoMapIso.getPlayerAngle(), 0.0f, 0.0f, 1.0f);

        GL11.glBegin(GL11.GL_QUADS);
        GL11.glTexCoord2i(0, 1);
        GL11.glVertex3f(0.1f, 0.4f, 0.0f);
        GL11.glTexCoord2i(1, 1);
        GL11.glVertex3f(-0.1f, 0.4f, 0.0f);
        GL11.glTexCoord2i(1, 0);
        GL11.glVertex3f(-0.1f, 0.0f, 0.0f);
        GL11.glTexCoord2i(0, 0);
        GL11.glVertex3f(0.1f, 0.0f, 0.0f);
        GL11.glEnd();

        GL11.glBegin(GL11.GL_TRIANGLES);
        GL11.glTexCoord2i(0, 1);
        GL11.glVertex3f(0.4f, 0.0f, 0.0f);
        GL11.glTexCoord2i(1, 1);
        GL11.glVertex3f(0.0f, -0.4f, 0.0f);
        GL11.glTexCoord2i(1, 0);
        GL11.glVertex3f(-0.4f, 0.0f, 0.0f);
        GL11.glEnd();

        GL11.glPopMatrix();

        prepareIsoRenderingText(autoMapIso.getOriginX(), autoMapIso.getOriginY(), xScale);
        renderText(autoMapIso.getText());
    }

    @Override
    public boolean isVSyncSupported() {
        return isVSyncSupported;
    }

    @Override
    public boolean isOriginalScreenResolutionSupported() {
        return openGLFramebuffer != null && openGLFramebuffer.isSupported();
    }

    private float prepareIsoRendering(
            float aspectRatio,
            ViewPorts.ViewPortRect3D original3DViewArea,
            float originX,
            float originY) {
        ViewPorts.ViewPortRect3D rect = ViewPorts.get3D(windowWidth, windowHeight, aspectRatio, original3DViewArea);
        GL11.glViewport(rect.left, rect.bottom, rect.width, rect.height);
        GL11.glEnable(GL11.GL_DEPTH_TEST);
        GL11.glDepthFunc(GL11.GL_LEQUAL);
        GL11.glHint(GL11.GL_PERSPECTIVE_CORRECTION_HINT, GL11.GL_NICEST);
        GL11.glCullFace(GL11.GL_FRONT);

        GL11.glMatrixMode(GL11.GL_PROJECTION);
        GL11.glLoadIdentity();

        double x = originX + 9.0;
        double y = originY + 9.0;
        double z = -1.0;
        double dist = Math.sqrt(1.0 / 3.0);
        float xScale = (float) rect.width / (float) rect.height * 6.0f;
        GL11.glOrtho(-xScale, xScale, -4.0f, 4.0f, -20.0f, 20.0f);
        OpenGLUtilityLocal.gluLookAt(dist + x, dist + y, z - dist, x, y, z, 0.0, 0.0, -1.0);
        GL11.glMatrixMode(GL11.GL_MODELVIEW);
        GL11.glLoadIdentity();
        GL11.glShadeModel(GL11.GL_SMOOTH);

        return xScale;
    }

    private void prepareIsoRenderingText(float originX, float originY, float xScale) {
        GL11.glDisable(GL11.GL_DEPTH_TEST);
        GL11.glMatrixMode(GL11.GL_PROJECTION);
        GL11.glLoadIdentity();

        double x = (originX + 9.0) * 32.0;
        double y = (originY + 9.0) * 32.0;
        double z = -1.0;
        double dist = Math.sqrt(1.0 / 3.0);
        GL11.glOrtho(-xScale * 32.0f, xScale * 32.0f, -128.0f, 128.0f, -640.0f, 640.0f);
        OpenGLUtilityLocal.gluLookAt(dist + x, dist + y, z - dist, x, y, z, 0.0, 0.0, -1.0);
        GL11.glMatrixMode(GL11.GL_MODELVIEW);
        GL11.glLoadIdentity();
        GL11.glShadeModel(GL11.GL_SMOOTH);

        GL11.glEnable(GL11.GL_TEXTURE_2D);
        GL11.glEnable(GL11.GL_BLEND);
        GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
    }

    private void prepareTopDownRendering(
            float aspectRatio,
            ViewPorts.ViewPortRect3D original3DViewArea,
            int scale) {
        ViewPorts.ViewPortRect3D rect = ViewPorts.get3D(windowWidth, windowHeight, aspectRatio, original3DViewArea);
        GL11.glViewport(rect.left, rect.bottom, rect.width, rect.height);
        GL11.glColor3f(1.0f, 1.0f, 1.0f);
        GL11.glDisable(GL11.GL_DEPTH_TEST);
        GL11.glEnable(GL11.GL_TEXTURE_2D);
        GL11.glEnable(GL11.GL_BLEND);
        GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);

        GL11.glMatrixMode(GL11.GL_PROJECTION);
        GL11.glLoadIdentity();

        ViewPorts.ViewPortRect2D rect2D = ViewPorts.getOrtho2D(windowWidth, windowHeight, false);
        double additionalMargin = (rect.left == 0) ? rect2D.right() - rect2D.left() - 320.0 : 0.0;
        double orthoRight = ((double) original3DViewArea.width + additionalMargin) * (double) scale;
        double orthoBottom = (double) (original3DViewArea.bottom * scale);
        OpenGLUtilityLocal.gluOrtho2D(0.0, orthoRight, orthoBottom, 0.0);

        GL11.glMatrixMode(GL11.GL_MODELVIEW);
        GL11.glLoadIdentity();
        GL11.glDisable(GL11.GL_LIGHTING);
    }

    private void renderIsoWallCaps(Map<Integer, List<RenderableAutoMapIso.QuadCoordinates>> wallCaps) {
        GL11.glEnable(GL11.GL_CULL_FACE);
        for (Map.Entry<Integer, List<RenderableAutoMapIso.QuadCoordinates>> wallCap : wallCaps.entrySet()) {
            bindTexture(singleColorTexture[wallCap.getKey()]);
            GL11.glBegin(GL11.GL_QUADS);
            for (RenderableAutoMapIso.QuadCoordinates coordinate : wallCap.getValue()) {
                GL11.glTexCoord2i(1, 1);
                GL11.glVertex3f(coordinate.x1(), coordinate.y1(), CEILING_Z);
                GL11.glTexCoord2i(0, 1);
                GL11.glVertex3f(coordinate.x2(), coordinate.y2(), CEILING_Z);
                GL11.glTexCoord2i(0, 0);
                GL11.glVertex3f(coordinate.x3(), coordinate.y3(), CEILING_Z);
                GL11.glTexCoord2i(1, 0);
                GL11.glVertex3f(coordinate.x4(), coordinate.y4(), CEILING_Z);
            }
            GL11.glEnd();
        }
        GL11.glDisable(GL11.GL_CULL_FACE);
    }

    private void renderTopDownFloorTiles(Renderable3DTiles tiles, int tileSize) {
        bindTexture(singleColorTexture[tiles.getFloorColor()]);
        GL11.glBegin(GL11.GL_QUADS);
        for (Renderable3DTiles.TileCoordinate floorTile : tiles.getTileCoordinates()) {
            GL11.glTexCoord2f(0.0f, 1.0f);
            GL11.glVertex2i(floorTile.x(), floorTile.y() + tileSize);
            GL11.glTexCoord2f(1.0f, 1.0f);
            GL11.glVertex2i(floorTile.x() + tileSize, floorTile.y() + tileSize);
            GL11.glTexCoord2f(1.0f, 0.0f);
            GL11.glVertex2i(floorTile.x() + tileSize, floorTile.y());
            GL11.glTexCoord2f(0.0f, 0.0f);
            GL11.glVertex2i(floorTile.x(), floorTile.y());
        }
        GL11.glEnd();
    }

    @Override
    public Picture getScreenCapture(int textureId) {
        int rawSize = windowWidth * windowHeight * 4;
        ByteBuffer rawBuffer = MemoryUtil.memAlloc(rawSize);
        byte[] rawPixelData = new byte[rawSize];
        try {
            GL11.glReadPixels(0, 0, windowWidth, windowHeight, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, rawBuffer);
            rawBuffer.get(rawPixelData);
        } finally {
            MemoryUtil.memFree(rawBuffer);
        }

        int textureWidth = Uint16Utility.nearestPowerOfTwo(windowWidth);
        int textureHeight = Uint16Utility.nearestPowerOfTwo(windowHeight);
        byte[] texturePixelData = new byte[textureWidth * textureHeight * 4];

        for (int y = 0; y < windowHeight; y++) {
            int srcRow = (windowHeight - 1 - y) * windowWidth * 4;
            int dstRow = y * textureWidth * 4;
            System.arraycopy(rawPixelData, srcRow, texturePixelData, dstRow, windowWidth * 4);
        }

        int newTextureId = (textureId == 0) ? generateTextureId() : textureId;
        uploadRgbaTexture(textureWidth, textureHeight, texturePixelData, newTextureId);
        GL11.glClear(GL11.GL_STENCIL_BUFFER_BIT);

        return new Picture(newTextureId, windowWidth, windowHeight, textureWidth, textureHeight);
    }

    @Override
    public void removePixelsFromScreenCapture(List<PixelCoord> coordinates) {
        GL11.glColorMask(false, false, false, false);
        GL11.glDepthMask(false);
        GL11.glEnable(GL11.GL_STENCIL_TEST);

        GL11.glStencilFunc(GL11.GL_ALWAYS, 1, 1);
        GL11.glStencilOp(GL11.GL_REPLACE, GL11.GL_REPLACE, GL11.GL_REPLACE);

        ViewPorts.ViewPortRect2D rect = ViewPorts.getOrtho2D(windowWidth, windowHeight, false);
        int xMin = (int) Math.floor(rect.left());
        int xMax = (int) Math.ceil(rect.right());

        GL11.glBegin(GL11.GL_QUADS);
        for (PixelCoord coordinate : coordinates) {
            int xFirst = coordinate.x();
            while (xFirst >= xMin + 320) {
                xFirst -= 320;
            }
            int y = coordinate.y();
            for (int x = xFirst; x < xMax; x += 320) {
                GL11.glVertex2i(x, y + 1);
                GL11.glVertex2i(x + 1, y + 1);
                GL11.glVertex2i(x + 1, y);
                GL11.glVertex2i(x, y);
            }
        }
        GL11.glEnd();

        GL11.glColorMask(true, true, true, true);
        GL11.glDepthMask(true);
        GL11.glDisable(GL11.GL_STENCIL_TEST);
    }

    @Override
    public void renderScreenCapture(Picture screenCapture) {
        if (screenCapture == null) {
            return;
        }

        GL11.glEnable(GL11.GL_STENCIL_TEST);
        GL11.glStencilFunc(GL11.GL_NOTEQUAL, 1, 1);
        GL11.glStencilOp(GL11.GL_KEEP, GL11.GL_KEEP, GL11.GL_KEEP);

        bindTexture(screenCapture.getTextureId());

        GL11.glBegin(GL11.GL_QUADS);
        ViewPorts.ViewPortRect2D rect = ViewPorts.getOrtho2D(windowWidth, windowHeight, false);
        float relativeImageWidth = (float) screenCapture.getImageWidth() / (float) screenCapture.getTextureWidth();
        float relativeImageHeight = (float) screenCapture.getImageHeight() / (float) screenCapture.getTextureHeight();
        GL11.glTexCoord2f(0, relativeImageHeight);
        GL11.glVertex2d(rect.left(), rect.bottom());
        GL11.glTexCoord2f(relativeImageWidth, relativeImageHeight);
        GL11.glVertex2d(rect.right(), rect.bottom());
        GL11.glTexCoord2f(relativeImageWidth, 0);
        GL11.glVertex2d(rect.right(), rect.top());
        GL11.glTexCoord2f(0, 0);
        GL11.glVertex2d(rect.left(), rect.top());
        GL11.glEnd();

        GL11.glDisable(GL11.GL_STENCIL_TEST);
    }

    @Override
    public String getGraphicsApiVersion() {
        return graphicsApiVersion;
    }

    @Override
    public String getGraphicsAdapterVendor() {
        return graphicsAdapterVendor;
    }

    @Override
    public String getGraphicsAdapterModel() {
        return graphicsAdapterModel;
    }

    private static int getAutomapPlayerMarkerColor(int floorColor) {
        return (floorColor == EgaColor.EGA_BRIGHT_WHITE || floorColor == EgaColor.EGA_BRIGHT_YELLOW)
                ? EgaColor.EGA_DARK_GRAY : EgaColor.EGA_BRIGHT_YELLOW;
    }
}
