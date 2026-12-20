package org.catajomb;

import org.catajomb.system.vulkan.Matrix4f;
import org.catajomb.system.vulkan.VulkanShaderLoader;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class VulkanMathTest {
    @Test
    void perspectiveVulkanMapsDepthToZeroOneAndFlipsY() {
        float[] p = Matrix4f.perspectiveVulkan(60.0, 16.0 / 9.0, 0.2, 100.0);

        float[] nearPt = Matrix4f.transformPoint(p, 0.0f, 0.0f, -0.2f);
        assertEquals(0.0f, nearPt[2] / nearPt[3], 1e-4f);

        float[] farPt = Matrix4f.transformPoint(p, 0.0f, 0.0f, -100.0f);
        assertEquals(1.0f, farPt[2] / farPt[3], 1e-4f);

        // Positive eye Y should map to negative Vulkan NDC Y (top of screen)
        float[] upPt = Matrix4f.transformPoint(p, 0.0f, 1.0f, -5.0f);
        assertTrue(upPt[1] / upPt[3] < 0.0f);
    }

    @Test
    void ortho2DVulkanMapsTopToMinusOneAndBottomToPlusOne() {
        float[] o = Matrix4f.ortho2DVulkan(0.0, 320.0, 200.0, 0.0);

        float[] topLeft = Matrix4f.transformPoint(o, 0.0f, 0.0f, 0.0f);
        assertEquals(-1.0f, topLeft[0] / topLeft[3], 1e-5f);
        assertEquals(-1.0f, topLeft[1] / topLeft[3], 1e-5f);

        float[] bottomRight = Matrix4f.transformPoint(o, 320.0f, 200.0f, 0.0f);
        assertEquals(1.0f, bottomRight[0] / bottomRight[3], 1e-5f);
        assertEquals(1.0f, bottomRight[1] / bottomRight[3], 1e-5f);
    }

    @Test
    void northWallHasClockwiseScreenSpaceWindingInVulkan() {
        // Camera at (0.5, 2.0, 1.5) looking north (angle = 0 -> toward -Y)
        float[] proj = Matrix4f.perspectiveVulkan(25.0, 4.0 / 3.0, 0.2, 100.0);
        float[] view = Matrix4f.multiply(
                Matrix4f.rotateAxis(90.0f, 1.0f, 0.0f, 0.0f),
                Matrix4f.multiply(
                        Matrix4f.rotateAxis(0.0f, 0.0f, 0.0f, -1.0f),
                        Matrix4f.translate(-0.5f, -2.0f, -1.5f)));
        float[] mvp = Matrix4f.multiply(proj, view);

        // North wall quad: (1,0,2), (0,0,2), (0,0,1), (1,0,1)
        float[] v0 = Matrix4f.transformPoint(mvp, 1.0f, 0.0f, 2.0f);
        float[] v1 = Matrix4f.transformPoint(mvp, 0.0f, 0.0f, 2.0f);
        float[] v2 = Matrix4f.transformPoint(mvp, 0.0f, 0.0f, 1.0f);

        float x0 = v0[0] / v0[3];
        float y0 = v0[1] / v0[3];
        float x1 = v1[0] / v1[3];
        float y1 = v1[1] / v1[3];
        float x2 = v2[0] / v2[3];
        float y2 = v2[1] / v2[3];

        // In Vulkan screen space (+X right, +Y down), positive 2D cross product is clockwise (front-facing).
        float signedArea2 = (x1 - x0) * (y2 - y0) - (y1 - y0) * (x2 - x0);
        assertTrue(signedArea2 > 0.0f, "Expected clockwise winding (positive area), got " + signedArea2);
    }

    @Test
    void glViewportConvertsToClampedTopLeftVulkanViewport() {
        Matrix4f.ViewportRect vp = Matrix4f.glViewportToVulkan(10, 50, 800, 400, 1280, 720);
        assertEquals(10, vp.x());
        assertEquals(270, vp.y());
        assertEquals(800, vp.width());
        assertEquals(400, vp.height());

        Matrix4f.ViewportRect clamped = Matrix4f.glViewportToVulkan(-20, -10, 2000, 1000, 1280, 720);
        assertEquals(0, clamped.x());
        assertEquals(0, clamped.y());
        assertEquals(1280, clamped.width());
        assertEquals(720, clamped.height());
    }

    @Test
    void spirvShadersLoadWithValidMagicHeader() {
        byte[] vert = VulkanShaderLoader.loadSpirvResource("shaders/catacomb.vert.spv");
        byte[] frag = VulkanShaderLoader.loadSpirvResource("shaders/catacomb.frag.spv");
        assertTrue(vert.length > 100 && (vert.length % 4) == 0);
        assertTrue(frag.length > 100 && (frag.length % 4) == 0);
    }
}
