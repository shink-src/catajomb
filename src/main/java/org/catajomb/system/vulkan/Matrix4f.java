package org.catajomb.system.vulkan;

/**
 * Column-major 4x4 matrix math utility tailored for Vulkan clip space
 * (Y axis pointing downward, Z depth mapped to [0, 1]).
 */
public final class Matrix4f {
    public record ViewportRect(int x, int y, int width, int height) {
    }

    private Matrix4f() {
    }

    public static float[] identity() {
        float[] m = new float[16];
        m[0] = 1.0f;
        m[5] = 1.0f;
        m[10] = 1.0f;
        m[15] = 1.0f;
        return m;
    }

    public static float[] copy(float[] src) {
        float[] dst = new float[16];
        System.arraycopy(src, 0, dst, 0, 16);
        return dst;
    }

    public static float[] multiply(float[] a, float[] b) {
        float[] out = new float[16];
        for (int col = 0; col < 4; col++) {
            int colBase = col * 4;
            float b0 = b[colBase];
            float b1 = b[colBase + 1];
            float b2 = b[colBase + 2];
            float b3 = b[colBase + 3];
            out[colBase] = a[0] * b0 + a[4] * b1 + a[8] * b2 + a[12] * b3;
            out[colBase + 1] = a[1] * b0 + a[5] * b1 + a[9] * b2 + a[13] * b3;
            out[colBase + 2] = a[2] * b0 + a[6] * b1 + a[10] * b2 + a[14] * b3;
            out[colBase + 3] = a[3] * b0 + a[7] * b1 + a[11] * b2 + a[15] * b3;
        }
        return out;
    }

    public static float[] translate(float tx, float ty, float tz) {
        float[] m = identity();
        m[12] = tx;
        m[13] = ty;
        m[14] = tz;
        return m;
    }

    public static float[] scale(float sx, float sy, float sz) {
        float[] m = new float[16];
        m[0] = sx;
        m[5] = sy;
        m[10] = sz;
        m[15] = 1.0f;
        return m;
    }

    public static float[] rotateAxis(float angleDeg, float ax, float ay, float az) {
        float len = (float) Math.sqrt(ax * ax + ay * ay + az * az);
        if (len < 1e-6f) {
            return identity();
        }
        float x = ax / len;
        float y = ay / len;
        float z = az / len;
        double rad = Math.toRadians(angleDeg);
        float c = (float) Math.cos(rad);
        float s = (float) Math.sin(rad);
        float ic = 1.0f - c;

        float[] m = identity();
        m[0] = x * x * ic + c;
        m[1] = y * x * ic + z * s;
        m[2] = z * x * ic - y * s;

        m[4] = x * y * ic - z * s;
        m[5] = y * y * ic + c;
        m[6] = z * y * ic + x * s;

        m[8] = x * z * ic + y * s;
        m[9] = y * z * ic - x * s;
        m[10] = z * z * ic + c;
        return m;
    }

    public static float[] lookAt(
            double eyeX, double eyeY, double eyeZ,
            double centerX, double centerY, double centerZ,
            double upX, double upY, double upZ) {
        double fx = centerX - eyeX;
        double fy = centerY - eyeY;
        double fz = centerZ - eyeZ;
        double fLen = Math.sqrt(fx * fx + fy * fy + fz * fz);
        if (fLen > 1e-12) {
            fx /= fLen;
            fy /= fLen;
            fz /= fLen;
        }

        double upLen = Math.sqrt(upX * upX + upY * upY + upZ * upZ);
        double ux = upX;
        double uy = upY;
        double uz = upZ;
        if (upLen > 1e-12) {
            ux /= upLen;
            uy /= upLen;
            uz /= upLen;
        }

        // s = f x up
        double sx = fy * uz - fz * uy;
        double sy = fz * ux - fx * uz;
        double sz = fx * uy - fy * ux;
        double sLen = Math.sqrt(sx * sx + sy * sy + sz * sz);
        if (sLen > 1e-12) {
            sx /= sLen;
            sy /= sLen;
            sz /= sLen;
        }

        // u = s x f
        double vx = sy * fz - sz * fy;
        double vy = sz * fx - sx * fz;
        double vz = sx * fy - sy * fx;

        float[] m = identity();
        m[0] = (float) sx;
        m[4] = (float) sy;
        m[8] = (float) sz;

        m[1] = (float) vx;
        m[5] = (float) vy;
        m[9] = (float) vz;

        m[2] = (float) -fx;
        m[6] = (float) -fy;
        m[10] = (float) -fz;

        m[12] = (float) -(sx * eyeX + sy * eyeY + sz * eyeZ);
        m[13] = (float) -(vx * eyeX + vy * eyeY + vz * eyeZ);
        m[14] = (float) (fx * eyeX + fy * eyeY + fz * eyeZ);
        return m;
    }

    /**
     * Perspective projection matrix for Vulkan clip space (Y flipped, Z in [0, 1]).
     */
    public static float[] perspectiveVulkan(double fovYDeg, double aspect, double zNear, double zFar) {
        double f = 1.0 / Math.tan(Math.toRadians(fovYDeg) * 0.5);
        float[] m = new float[16];
        m[0] = (float) (f / aspect);
        m[5] = (float) (-f);
        m[10] = (float) (zFar / (zNear - zFar));
        m[11] = -1.0f;
        m[14] = (float) ((zNear * zFar) / (zNear - zFar));
        return m;
    }

    /**
     * Orthographic projection matrix for Vulkan clip space (Y flipped, Z in [0, 1]).
     */
    public static float[] orthoVulkan(
            double left, double right, double bottom, double top, double zNear, double zFar) {
        float[] m = new float[16];
        m[0] = (float) (2.0 / (right - left));
        m[5] = (float) (-2.0 / (top - bottom));
        m[10] = (float) (-1.0 / (zFar - zNear));
        m[12] = (float) (-(right + left) / (right - left));
        m[13] = (float) ((top + bottom) / (top - bottom));
        m[14] = (float) (-zNear / (zFar - zNear));
        m[15] = 1.0f;
        return m;
    }

    public static float[] ortho2DVulkan(double left, double right, double bottom, double top) {
        return orthoVulkan(left, right, bottom, top, -1.0, 1.0);
    }

    public static float[] transformPoint(float[] m, float x, float y, float z) {
        float rx = m[0] * x + m[4] * y + m[8] * z + m[12];
        float ry = m[1] * x + m[5] * y + m[9] * z + m[13];
        float rz = m[2] * x + m[6] * y + m[10] * z + m[14];
        float rw = m[3] * x + m[7] * y + m[11] * z + m[15];
        return new float[] { rx, ry, rz, rw };
    }

    /**
     * Converts an OpenGL bottom-left viewport rectangle into a clamped Vulkan top-left viewport.
     */
    public static ViewportRect glViewportToVulkan(
            int left, int bottom, int width, int height, int fbWidth, int fbHeight) {
        int rawX = left;
        int rawY = fbHeight - (bottom + height);
        int x0 = Math.max(0, Math.min(fbWidth, rawX));
        int y0 = Math.max(0, Math.min(fbHeight, rawY));
        int x1 = Math.max(x0, Math.min(fbWidth, rawX + width));
        int y1 = Math.max(y0, Math.min(fbHeight, rawY + height));
        return new ViewportRect(x0, y0, Math.max(1, x1 - x0), Math.max(1, y1 - y0));
    }
}
