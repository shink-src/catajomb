package org.catajomb.engine;

import org.catajomb.input.GamepadAxis;
import org.catajomb.input.GamepadButton;
import org.catajomb.input.KeyCode;

/**
 * Manages automap scrolling, mode cycling, and rendering dispatch.
 */
public class AutoMap {
    private float originX = 0.0f;
    private float originY = 0.0f;
    private long lastActionTimestamp = 0L;
    private Level.AutoMapType autoMapType = Level.AutoMapType.ACTOR_AT_VIEW;
    private boolean cheat = false;
    private float accumulatedMouseX = 0.0f;
    private float accumulatedMouseY = 0.0f;

    public void setCheat(boolean enabled) {
        this.cheat = enabled;
    }

    public void drawClassic(IRenderer renderer, EgaGraph egaGraph, Level level, int additionalMargin) {
        level.drawAutoMap(renderer, egaGraph, additionalMargin, (int) originX, (int) originY, autoMapType, cheat);
    }

    public void setupIso(RenderableAutoMapIso renderableAutoMapIso, EgaGraph egaGraph, Level level, float aspectRatio) {
        level.setupAutoMapIso(renderableAutoMapIso, egaGraph, aspectRatio, originX, originY, cheat);
    }

    public void setupTopDown(
            RenderableAutoMapTopDown rendererAutoMapTopDown,
            EgaGraph egaGraph,
            Level level,
            float aspectRatio,
            int tileSize,
            int additionalMargin) {
        level.setupAutoMapTopDown(rendererAutoMapTopDown, egaGraph, aspectRatio, tileSize, additionalMargin,
                originX, originY, cheat);
    }

    public void processInput(
            PlayerInput playerInput,
            Level level,
            long timestamp,
            int autoMapMode,
            ViewPorts.ViewPortRect3D original3DViewArea) {
        accumulatedMouseX += playerInput.getRelativeMouseXPos();
        accumulatedMouseY += playerInput.getRelativeMouseYPos();

        long timeInterval = (autoMapMode == ConfigurationSettings.CVAR_ITEM_ID_AUTO_MAP_ORIGINAL) ? 100L : 5L;
        if (timestamp > lastActionTimestamp + timeInterval) {
            int topDownTileSize = 16;
            int topDownMaxTilesX = original3DViewArea.width / topDownTileSize;
            int topDownMaxTilesY = original3DViewArea.height / topDownTileSize;
            float maxOriginX = (float) (level.getLevelWidth() - topDownMaxTilesX);
            float minOriginY = (autoMapMode == ConfigurationSettings.CVAR_ITEM_ID_AUTO_MAP_ISOMETRIC) ? -3.0f : 0.0f;
            float maxOriginY;
            if (autoMapMode == ConfigurationSettings.CVAR_ITEM_ID_AUTO_MAP_TOP_DOWN
                    || autoMapMode == ConfigurationSettings.CVAR_ITEM_ID_AUTO_MAP_TOP_DOWN_HD) {
                maxOriginY = (float) (level.getLevelHeight() - topDownMaxTilesY);
            } else if (autoMapMode == ConfigurationSettings.CVAR_ITEM_ID_AUTO_MAP_ORIGINAL) {
                maxOriginY = (float) (level.getLevelHeight() - 9.0f);
            } else {
                maxOriginY = (float) (level.getLevelHeight() - 5.0f);
            }
            float stepSize = (autoMapMode == ConfigurationSettings.CVAR_ITEM_ID_AUTO_MAP_ORIGINAL) ? 1.0f : 0.125f;
            boolean iso = (autoMapMode == ConfigurationSettings.CVAR_ITEM_ID_AUTO_MAP_ISOMETRIC);

            if (accumulatedMouseX > 5.0) {
                originX += stepSize;
                if (iso) originY -= stepSize;
            }
            if (accumulatedMouseX < -5.0) {
                originX -= stepSize;
                if (iso) originY += stepSize;
            }
            if (accumulatedMouseY > 5.0) {
                originY += stepSize;
                if (iso) originX += stepSize;
            }
            if (accumulatedMouseY < -5.0) {
                originY -= stepSize;
                if (iso) originX -= stepSize;
            }

            int minAxis = 10000;
            if (playerInput.isKeyPressed(KeyCode.RIGHT)
                    || playerInput.isGameControllerButtonPressed(GamepadButton.DPAD_RIGHT)
                    || playerInput.getGameControllerAxisPressed(GamepadAxis.LEFTX) > minAxis
                    || playerInput.getGameControllerAxisPressed(GamepadAxis.RIGHTX) > minAxis) {
                originX += stepSize;
                if (iso) originY -= stepSize;
            }
            if (playerInput.isKeyPressed(KeyCode.LEFT)
                    || playerInput.isGameControllerButtonPressed(GamepadButton.DPAD_LEFT)
                    || playerInput.getGameControllerAxisPressed(GamepadAxis.LEFTX) < -minAxis
                    || playerInput.getGameControllerAxisPressed(GamepadAxis.RIGHTX) < -minAxis) {
                originX -= stepSize;
                if (iso) originY += stepSize;
            }
            if (playerInput.isKeyPressed(KeyCode.DOWN)
                    || playerInput.isGameControllerButtonPressed(GamepadButton.DPAD_DOWN)
                    || playerInput.getGameControllerAxisPressed(GamepadAxis.LEFTY) > minAxis
                    || playerInput.getGameControllerAxisPressed(GamepadAxis.RIGHTY) > minAxis) {
                originY += stepSize;
                if (iso) originX += stepSize;
            }
            if (playerInput.isKeyPressed(KeyCode.UP)
                    || playerInput.isGameControllerButtonPressed(GamepadButton.DPAD_UP)
                    || playerInput.getGameControllerAxisPressed(GamepadAxis.LEFTY) < -minAxis
                    || playerInput.getGameControllerAxisPressed(GamepadAxis.RIGHTY) < -minAxis) {
                originY -= stepSize;
                if (iso) originX -= stepSize;
            }

            if (originX < 0.0f) originX = 0.0f;
            if (originX > maxOriginX) originX = maxOriginX;
            if (originY < minOriginY) originY = minOriginY;
            if (originY > maxOriginY) originY = maxOriginY;

            lastActionTimestamp = timestamp;
            accumulatedMouseX = 0.0f;
            accumulatedMouseY = 0.0f;
        }

        if (playerInput.isKeyJustPressed(KeyCode.LCTRL)
                || playerInput.isKeyJustPressed(KeyCode.RCTRL)
                || playerInput.isGameControllerButtonJustPressed(GamepadButton.NORTH)) {
            Level.AutoMapType[] vals = Level.AutoMapType.values();
            autoMapType = vals[(autoMapType.ordinal() + 1) % vals.length];
        }
    }

    public void resetOrigin(Level level, int autoMapMode) {
        if (autoMapMode == ConfigurationSettings.CVAR_ITEM_ID_AUTO_MAP_ORIGINAL && cheat) {
            originX = 0.0f;
            originY = 0.0f;
        } else {
            float maxOriginX = level.getLevelWidth() - 20.0f;
            float maxOriginY = (autoMapMode == ConfigurationSettings.CVAR_ITEM_ID_AUTO_MAP_TOP_DOWN)
                    ? level.getLevelHeight() - 7.0f
                    : level.getLevelHeight() - 9.0f;
            float bestOriginX = level.getPlayerActor().getX() - 10.0f;
            float bestOriginY = level.getPlayerActor().getY() - 4.0f;
            originX = Math.max(0.0f, Math.min(maxOriginX, bestOriginX));
            originY = Math.max(0.0f, Math.min(maxOriginY, bestOriginY));
        }
    }
}
