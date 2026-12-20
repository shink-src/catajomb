package org.catajomb.system;

import java.nio.DoubleBuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.system.MemoryStack;

/**
 * Local implementation of GLU helper functions (gluPerspective, gluOrtho2D, gluLookAt).
 */
public final class OpenGLUtilityLocal {
    private OpenGLUtilityLocal() {
    }

    public static void gluPerspective(double fovY, double aspect, double zNear, double zFar) {
        double fH = Math.tan(fovY / 360.0 * Math.PI) * zNear;
        double fW = fH * aspect;
        GL11.glFrustum(-fW, fW, -fH, fH, zNear, zFar);
    }

    public static void gluOrtho2D(double left, double right, double bottom, double top) {
        GL11.glOrtho(left, right, bottom, top, -1.0, 1.0);
    }

    public static void gluLookAt(
            double eyeX, double eyeY, double eyeZ,
            double centerX, double centerY, double centerZ,
            double upX, double upY, double upZ) {
        double fx = centerX - eyeX;
        double fy = centerY - eyeY;
        double fz = centerZ - eyeZ;
        double fLen = Math.sqrt(fx * fx + fy * fy + fz * fz);
        fx /= fLen;
        fy /= fLen;
        fz /= fLen;

        double uLen = Math.sqrt(upX * upX + upY * upY + upZ * upZ);
        double uxNorm = upX / uLen;
        double uyNorm = upY / uLen;
        double uzNorm = upZ / uLen;

        double sx = fy * uzNorm - fz * uyNorm;
        double sy = fz * uxNorm - fx * uzNorm;
        double sz = fx * uyNorm - fy * uxNorm;
        double sLen = Math.sqrt(sx * sx + sy * sy + sz * sz);
        sx /= sLen;
        sy /= sLen;
        sz /= sLen;

        double ux = sy * fz - sz * fy;
        double uy = sz * fx - sx * fz;
        double uz = sx * fy - sy * fx;
        double uxLen = Math.sqrt(ux * ux + uy * uy + uz * uz);
        ux /= uxLen;
        uy /= uxLen;
        uz /= uxLen;

        try (MemoryStack stack = MemoryStack.stackPush()) {
            DoubleBuffer mat = stack.doubles(
                    sx, ux, -fx, 0.0,
                    sy, uy, -fy, 0.0,
                    sz, uz, -fz, 0.0,
                    0.0, 0.0, 0.0, 1.0);
            GL11.glMultMatrixd(mat);
        }
        GL11.glTranslated(-eyeX, -eyeY, -eyeZ);
    }
}
