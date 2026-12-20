package org.catajomb;

import org.catajomb.engine.OverscanBorder;
import org.catajomb.engine.ViewPorts;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ViewPortsTest {
    private static final float ORIGINAL_ASPECT_RATIO = 4.0f / 3.0f;
    private static final float FIT_TO_WINDOW_ASPECT_RATIO = 10.0f;
    private static final ViewPorts.ViewPortRect3D ORIGINAL_3D_VIEW_AREA =
            new ViewPorts.ViewPortRect3D(0, 120, 320, 120);

    @Test
    void getOrtho2DClassicWindow() {
        ViewPorts.ViewPortRect2D rect2D = ViewPorts.getOrtho2D(40, 30, false);
        double overscanBorderWidth = OverscanBorder.getBorderWidth();
        double overscanBorderHeight = OverscanBorder.getBorderHeight();

        assertEquals(0.0 - overscanBorderWidth, rect2D.left(), 1e-6);
        assertEquals(320.0 + overscanBorderWidth, rect2D.right(), 1e-6);
        assertEquals(0.0 - overscanBorderHeight, rect2D.top(), 1e-6);
        assertEquals(200.0 + overscanBorderHeight, rect2D.bottom(), 1e-6);
    }

    @Test
    void getOrtho2DWideWindow() {
        ViewPorts.ViewPortRect2D rect2D = ViewPorts.getOrtho2D(80, 30, false);
        double overscanBorderWidth = OverscanBorder.getBorderWidth();
        double overscanBorderHeight = OverscanBorder.getBorderHeight();

        assertEquals(-(160.0 + (2 * overscanBorderWidth)), rect2D.left(), 1e-6);
        assertEquals(480.0 + (2 * overscanBorderWidth), rect2D.right(), 1e-6);
        assertEquals(0.0 - overscanBorderHeight, rect2D.top(), 1e-6);
        assertEquals(200.0 + overscanBorderHeight, rect2D.bottom(), 1e-6);
    }

    @Test
    void getOrtho2DNarrowWindow() {
        ViewPorts.ViewPortRect2D rect2D = ViewPorts.getOrtho2D(20, 30, false);
        double overscanBorderWidth = OverscanBorder.getBorderWidth();
        double overscanBorderHeight = OverscanBorder.getBorderHeight();

        assertEquals(0.0 - overscanBorderWidth, rect2D.left(), 1e-6);
        assertEquals(320.0 + overscanBorderWidth, rect2D.right(), 1e-6);
        assertEquals(-(100.0 + (2 * overscanBorderHeight)), rect2D.top(), 1e-6);
        assertEquals(300.0 + (2 * overscanBorderHeight), rect2D.bottom(), 1e-6);
    }

    @Test
    void get3DWideWindowWithOriginalAspectRatio() {
        ViewPorts.ViewPortRect3D rect3D = ViewPorts.get3D(80, 30, ORIGINAL_ASPECT_RATIO, ORIGINAL_3D_VIEW_AREA);
        assertEquals(20, rect3D.left);
        assertEquals(40, rect3D.width);
        assertEquals(12, rect3D.bottom);
        assertEquals(17, rect3D.height);
    }

    @Test
    void get3DWideWindowWithFitToWindowAspectRatio() {
        ViewPorts.ViewPortRect3D rect3D = ViewPorts.get3D(80, 30, FIT_TO_WINDOW_ASPECT_RATIO, ORIGINAL_3D_VIEW_AREA);
        assertEquals(0, rect3D.left);
        assertEquals(80, rect3D.width);
        assertEquals(12, rect3D.bottom);
        assertEquals(17, rect3D.height);
    }

    @Test
    void get3DNarrowWindowWithOriginalAspectRatio() {
        ViewPorts.ViewPortRect3D rect3D = ViewPorts.get3D(20, 30, ORIGINAL_ASPECT_RATIO, ORIGINAL_3D_VIEW_AREA);
        assertEquals(0, rect3D.left);
        assertEquals(20, rect3D.width);
        assertEquals(13, rect3D.bottom);
        assertEquals(8, rect3D.height);
    }
}
