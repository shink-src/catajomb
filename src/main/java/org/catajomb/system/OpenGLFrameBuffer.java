package org.catajomb.system;

import java.nio.ByteBuffer;
import org.catajomb.engine.Logging;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

/**
 * Offscreen OpenGL framebuffer (FBO) for rendering at original 320x200 DOS resolution.
 */
public class OpenGLFrameBuffer {
    private final boolean isSupported;
    private int frameBufferObject = 0;
    private int textureIdColor = 0;
    private int textureIdDepth = 0;
    private int bufferWidth = 320;
    private int bufferHeight = 200;

    public OpenGLFrameBuffer() {
        if (!GL.getCapabilities().OpenGL30) {
            Logging.getInstance().addLogMessage("OpenGL 3.0 framebuffer objects not supported");
            this.isSupported = false;
            return;
        }

        this.frameBufferObject = GL30.glGenFramebuffers();
        this.textureIdColor = GL11.glGenTextures();
        this.textureIdDepth = GL11.glGenTextures();

        resizeBuffer(bufferWidth, bufferHeight);

        GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, frameBufferObject);
        int status = GL30.glCheckFramebufferStatus(GL30.GL_DRAW_FRAMEBUFFER);
        GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, 0);

        if (status != GL30.GL_FRAMEBUFFER_COMPLETE) {
            Logging.getInstance().addLogMessage(
                    "Framebuffer not complete; glCheckFramebufferStatus returned "
                            + status + " (" + frameBufferStatusToString(status) + ")");
            this.isSupported = false;
            return;
        }

        Logging.getInstance().addLogMessage("OpenGL frame buffer is supported");
        this.isSupported = true;
    }

    public boolean isSupported() {
        return isSupported;
    }

    public void resizeBuffer(int width, int height) {
        GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, frameBufferObject);

        GL11.glBindTexture(GL11.GL_TEXTURE_2D, textureIdColor);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_NEAREST);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_NEAREST);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_S, GL11.GL_CLAMP);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_T, GL11.GL_CLAMP);
        GL11.glTexImage2D(GL11.GL_TEXTURE_2D, 0, GL11.GL_RGBA, width, height, 0,
                GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, (ByteBuffer) null);

        GL11.glBindTexture(GL11.GL_TEXTURE_2D, textureIdDepth);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_NEAREST);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_NEAREST);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_S, GL11.GL_CLAMP);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_T, GL11.GL_CLAMP);
        GL11.glTexImage2D(GL11.GL_TEXTURE_2D, 0, GL11.GL_DEPTH_COMPONENT, width, height, 0,
                GL11.GL_DEPTH_COMPONENT, GL11.GL_FLOAT, (ByteBuffer) null);

        GL11.glBindTexture(GL11.GL_TEXTURE_2D, 0);

        GL30.glFramebufferTexture2D(GL30.GL_DRAW_FRAMEBUFFER, GL30.GL_COLOR_ATTACHMENT0,
                GL11.GL_TEXTURE_2D, textureIdColor, 0);
        GL30.glFramebufferTexture2D(GL30.GL_DRAW_FRAMEBUFFER, GL30.GL_DEPTH_ATTACHMENT,
                GL11.GL_TEXTURE_2D, textureIdDepth, 0);

        GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, 0);

        this.bufferWidth = width;
        this.bufferHeight = height;
    }

    public void bind(int width, int height) {
        if (width != bufferWidth || height != bufferHeight) {
            resizeBuffer(width, height);
        }
        GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, frameBufferObject);
    }

    public void unbind() {
        GL30.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, 0);
    }

    public int getTextureId() {
        return textureIdColor;
    }

    private static String frameBufferStatusToString(int status) {
        return switch (status) {
            case GL30.GL_FRAMEBUFFER_COMPLETE -> "GL_FRAMEBUFFER_COMPLETE";
            case GL30.GL_FRAMEBUFFER_INCOMPLETE_ATTACHMENT -> "GL_FRAMEBUFFER_INCOMPLETE_ATTACHMENT";
            case GL30.GL_FRAMEBUFFER_INCOMPLETE_MISSING_ATTACHMENT -> "GL_FRAMEBUFFER_INCOMPLETE_MISSING_ATTACHMENT";
            case GL30.GL_FRAMEBUFFER_INCOMPLETE_DRAW_BUFFER -> "GL_FRAMEBUFFER_INCOMPLETE_DRAW_BUFFER";
            case GL30.GL_FRAMEBUFFER_INCOMPLETE_READ_BUFFER -> "GL_FRAMEBUFFER_INCOMPLETE_READ_BUFFER";
            case GL30.GL_FRAMEBUFFER_UNSUPPORTED -> "GL_FRAMEBUFFER_UNSUPPORTED";
            default -> "Unknown";
        };
    }
}
