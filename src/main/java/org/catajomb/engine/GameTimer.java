package org.catajomb.engine;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class GameTimer {
    private static final long STANDARD_FREEZE_TIME_IN_TICS = 3000L;
    private static final long STANDARD_FREEZE_PERIOD_MS = GameMath.ticksToMilliseconds(STANDARD_FREEZE_TIME_IN_TICS);

    private long startTimeForPlayer;
    private long pauseTime;
    private long freezeStartTime;
    private long totalFrozenTime;
    private long freezeTimeDuration;
    private boolean paused;

    public GameTimer() {
        this.paused = true;
        long currentTime = getCurrentTime();
        this.startTimeForPlayer = currentTime;
        this.pauseTime = currentTime;
        this.freezeStartTime = 0;
        this.totalFrozenTime = 0;
        this.freezeTimeDuration = 0;
    }

    public long getMillisecondsForPlayer() {
        return paused ? pauseTime : (getCurrentTime() - startTimeForPlayer);
    }

    public long getTicksForPlayer() {
        return getMillisecondsForPlayer() / 14L;
    }

    public long getMilliSecondsForWorld() {
        long deltaMilliSeconds = getMillisecondsForPlayer();
        if (freezeTimeDuration > 0) {
            if (freezeStartTime + freezeTimeDuration > deltaMilliSeconds) {
                return freezeStartTime - totalFrozenTime;
            } else {
                totalFrozenTime += (deltaMilliSeconds - freezeStartTime);
                freezeTimeDuration = 0;
                freezeStartTime = 0;
            }
        }
        return deltaMilliSeconds - totalFrozenTime;
    }

    public long getTicksForWorld() {
        return getMilliSecondsForWorld() / 14L;
    }

    public void reset() {
        long currentTime = getCurrentTime();
        startTimeForPlayer = currentTime;
        pauseTime = currentTime;
        freezeStartTime = 0;
        totalFrozenTime = 0;
        freezeTimeDuration = 0;
        paused = false;
    }

    public void pause() {
        if (paused) {
            return;
        }
        paused = true;
        pauseTime = getCurrentTime() - startTimeForPlayer;
    }

    public boolean isPaused() {
        return paused;
    }

    public void resume() {
        if (paused) {
            paused = false;
            long currentTime = getCurrentTime() - startTimeForPlayer;
            long pausedMilliseconds = currentTime - pauseTime;
            startTimeForPlayer += pausedMilliseconds;
        }
    }

    public void freezeTime() {
        long playerTime = getMillisecondsForPlayer();
        if (freezeStartTime != 0) {
            totalFrozenTime += (playerTime - freezeStartTime);
        }
        freezeStartTime = playerTime;
        freezeTimeDuration = STANDARD_FREEZE_PERIOD_MS;
    }

    private static long getCurrentTime() {
        return Clock.getTicks();
    }

    public long getRemainingFreezeTime() {
        if (freezeTimeDuration == 0) {
            return 0;
        }
        long delta = freezeStartTime + freezeTimeDuration - getMillisecondsForPlayer();
        return Math.max(0L, delta);
    }

    public long getActualTime() {
        return getCurrentTime();
    }

    public void storeToStream(OutputStream out) throws IOException {
        byte[] buf = new byte[12];
        BinaryUtils.writeInt32LE(buf, 0, (int) getMillisecondsForPlayer());
        BinaryUtils.writeInt32LE(buf, 4, (int) freezeStartTime);
        BinaryUtils.writeInt32LE(buf, 8, (int) totalFrozenTime);
        out.write(buf);
    }

    public boolean loadFromStream(InputStream in) throws IOException {
        byte[] buf = in.readNBytes(12);
        if (buf.length < 12) {
            return false;
        }
        long playerTime = BinaryUtils.readUInt32LE(buf, 0);
        freezeStartTime = BinaryUtils.readUInt32LE(buf, 4);
        totalFrozenTime = BinaryUtils.readUInt32LE(buf, 8);
        startTimeForPlayer = getCurrentTime() - playerTime;
        pauseTime = 0;
        paused = false;
        return true;
    }

    public void loadFreezeTimeFromDosSavedGame(short storedFreezeTime) {
        if (storedFreezeTime > 0) {
            long remainingFreezeTimeInTics = Math.min(storedFreezeTime, STANDARD_FREEZE_TIME_IN_TICS);
            freezeTimeDuration = GameMath.ticksToMilliseconds(remainingFreezeTimeInTics);
            freezeStartTime = getMillisecondsForPlayer();
        }
    }
}
