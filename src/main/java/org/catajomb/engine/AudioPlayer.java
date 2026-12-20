package org.catajomb.engine;

import org.catajomb.audio.SoundDriver;
import org.catajomb.audio.SoundMode;

/**
 * Throttles and dispatches sound effects and IMF music tracks through SoundDriver.
 */
public class AudioPlayer {
    private static final long MINIMUM_TIME_BETWEEN_SOUNDS_IN_MS = 50L;

    private final AudioRepository audioRepository;
    private long ticksOfLastPlayedSound = 0L;

    public AudioPlayer(AudioRepository audioRepository) {
        this.audioRepository = audioRepository;
    }

    public void play(int index) {
        long currentTicks = Clock.getTicks();
        if (currentTicks > ticksOfLastPlayedSound + MINIMUM_TIME_BETWEEN_SOUNDS_IN_MS) {
            ticksOfLastPlayedSound = currentTicks;
            SoundDriver driver = SoundDriver.getInstance();
            if (driver.getSoundMode() == SoundMode.ADLIB) {
                AdlibSound sound = audioRepository.getAdlibSound(index);
                if (sound != null) {
                    driver.playAdlibSound(sound);
                }
            } else if (driver.getSoundMode() == SoundMode.PC) {
                PCSound sound = audioRepository.getPCSound(index);
                if (sound != null) {
                    driver.playPCSound(sound);
                }
            }
        }
    }

    public void startMusic(int index) {
        FileChunk musicTrack = audioRepository.getMusicTrack(index);
        if (musicTrack != null) {
            SoundDriver.getInstance().startMusic(musicTrack);
        }
    }

    public void stopMusic() {
        SoundDriver.getInstance().musicOff();
    }

    public boolean isPlaying() {
        return SoundDriver.getInstance().isSoundPlaying();
    }
}
