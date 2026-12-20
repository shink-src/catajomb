package org.catajomb.engine;

import java.util.ArrayList;
import java.util.List;

/**
 * Implements classic Wolf3D/Catacomb fizzle-fade screen transition overlay.
 */
public class FadeEffect {
    private Picture picture = null;
    private long pixelsRemoved = 64000L;
    private int rndval = 0;

    public void setOverlay(IRenderer renderer) {
        int textureId = (picture != null) ? picture.getTextureId() : 0;
        picture = renderer.getScreenCapture(textureId);
        pixelsRemoved = 0L;
        rndval = 0;
    }

    public void drawOverlay(IRenderer renderer, long milliSec) {
        long totalDurationInMilliSec = 1000L;
        if (milliSec <= totalDurationInMilliSec) {
            int rndmask = 0x00012000;
            int rndbitsY = 8;
            int screenWidth = 320;
            int screenHeight = 200;

            long pixelsToRemove = (milliSec * screenWidth * screenHeight) / totalDurationInMilliSec;
            List<IRenderer.PixelCoord> coordinates = new ArrayList<>();
            for (long p = pixelsRemoved; p < pixelsToRemove; p++) {
                int x = rndval >>> rndbitsY;
                int y = rndval & ((1 << rndbitsY) - 1);

                rndval = (rndval >>> 1) ^ ((rndval & 1) != 0 ? 0 : rndmask);
                if (x >= screenWidth || y >= screenHeight) {
                    if (rndval == 0) {
                        break;
                    }
                    p--;
                    continue;
                }
                coordinates.add(new IRenderer.PixelCoord(x, y));
                if (rndval == 0) {
                    break;
                }
            }
            pixelsRemoved = pixelsToRemove;
            renderer.removePixelsFromScreenCapture(coordinates);
        }
        renderer.renderScreenCapture(picture);
    }

    public boolean overlayActive() {
        return pixelsRemoved > 0L;
    }
}
