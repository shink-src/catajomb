package org.catajomb.engine;

/**
 * Computes 2D orthographic and 3D viewport rectangles matching classic 4:3 or widescreen aspect ratios.
 */
public final class ViewPorts {
    private static final float ORIGINAL_ASPECT_RATIO = 4.0f / 3.0f;

    public record ViewPortRect2D(double left, double right, double top, double bottom) {
    }

    public static final class ViewPortRect3D {
        public final int left;
        public final int bottom;
        public final int width;
        public final int height;

        public ViewPortRect3D(int left, int bottom, int width, int height) {
            this.left = left;
            this.bottom = bottom;
            this.width = width;
            this.height = height;
        }
    }

    private ViewPorts() {
    }

    public static ViewPortRect2D getOrtho2D(int windowWidth, int windowHeight, boolean helpWindow) {
        float windowAspectRatio = (float) windowWidth / (float) windowHeight;
        double originalWidthInPixels = helpWindow ? 640.0 : 320.0;
        double originalHeightInPixels = 200.0;
        double overscanBorderWidth = OverscanBorder.getBorderWidth();
        double overscanBorderHeight = OverscanBorder.getBorderHeight();

        double left;
        double right;
        double top;
        double bottom;

        if (windowAspectRatio > ORIGINAL_ASPECT_RATIO) {
            top = -overscanBorderHeight;
            bottom = originalHeightInPixels + overscanBorderHeight;
            double originalWidth = (float) windowHeight * ORIGINAL_ASPECT_RATIO;
            double windowWidthInClassicPixels = ((double) windowWidth / originalWidth)
                    * (originalWidthInPixels + (2.0 * overscanBorderWidth));
            double borderWidth = (windowWidthInClassicPixels - originalWidthInPixels) * 0.5;
            left = -borderWidth;
            right = originalWidthInPixels + borderWidth;
        } else {
            left = -overscanBorderWidth;
            right = originalWidthInPixels + overscanBorderWidth;
            double originalHeight = (double) windowHeight / (1.0 / windowAspectRatio) * (1.0 / ORIGINAL_ASPECT_RATIO);
            double windowHeightInClassicPixels = ((double) windowHeight / originalHeight)
                    * (originalHeightInPixels + (2.0 * overscanBorderHeight));
            double borderHeight = (windowHeightInClassicPixels - originalHeightInPixels) * 0.5;
            top = -borderHeight;
            bottom = originalHeightInPixels + borderHeight;
        }

        return new ViewPortRect2D(left, right, top, bottom);
    }

    public static ViewPortRect3D get3D(
            int windowWidth,
            int windowHeight,
            float aspectRatio,
            ViewPortRect3D original3DViewArea) {
        float configuredAspectRatio = aspectRatio;
        float windowAspectRatio = (float) windowWidth / (float) windowHeight;
        int overscanBorderWidth = OverscanBorder.getBorderWidth();
        int overscanBorderHeight = OverscanBorder.getBorderHeight();

        int originalScreenHeightInPixels = 200 + (2 * overscanBorderHeight);
        int originalBottomBorderHeightInPixels =
                originalScreenHeightInPixels - original3DViewArea.bottom - overscanBorderHeight;
        int original3DViewHeightInPixels = original3DViewArea.height;
        float normalizedBottomBorderHeight =
                (float) originalBottomBorderHeightInPixels / (float) originalScreenHeightInPixels;
        float normalized3DViewHeight =
                (float) original3DViewHeightInPixels / (float) originalScreenHeightInPixels;

        int originalScreenWidthInPixels = 320 + (2 * overscanBorderWidth);

        int left;
        int bottom;
        int width;
        int height;

        if (ORIGINAL_ASPECT_RATIO > windowAspectRatio) {
            float originalPixelWidth = (float) windowWidth / originalScreenWidthInPixels;
            float originalPixelHeight = originalPixelWidth * 1.2f;

            left = (int) (originalPixelWidth * (float) overscanBorderWidth);
            width = (int) ((original3DViewArea.width - original3DViewArea.left) * originalPixelWidth) + 1;

            int gameHeight = (int) (originalPixelHeight * 200.0f);
            int bottomBorder = (int) ((windowHeight - gameHeight) * 0.5);

            height = (int) (originalPixelHeight * original3DViewArea.height);
            bottom = bottomBorder + (int) (originalPixelHeight * (200 - original3DViewArea.bottom));
        } else {
            bottom = (int) (windowHeight * normalizedBottomBorderHeight);
            height = (int) (windowHeight * normalized3DViewHeight);

            float appliedAspectRatio = Math.min(configuredAspectRatio, windowAspectRatio);
            float originalPixelHeight = (float) windowHeight / originalScreenHeightInPixels;
            float originalPixelWidth = originalPixelHeight * ORIGINAL_ASPECT_RATIO * (200.0f / 320.0f);

            int rightBorderWidthInOriginalPixels = 320 - original3DViewArea.width - original3DViewArea.left;
            int gameWidth = (int) ((float) windowHeight * appliedAspectRatio);
            left = (int) ((windowWidth - gameWidth) * 0.5 + ((float) overscanBorderWidth * originalPixelWidth));
            width = (int) (gameWidth - (((2 * overscanBorderWidth) + rightBorderWidthInOriginalPixels) * originalPixelWidth) + 1);
        }

        return new ViewPortRect3D(left, bottom, width, height);
    }
}
