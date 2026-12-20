package org.catajomb.audio;

import org.catajomb.engine.AdlibSound;
import org.catajomb.engine.BinaryUtils;
import org.catajomb.engine.FileChunk;
import org.catajomb.engine.PCSound;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.SourceDataLine;

/**
 * Sound Manager ported from ReflectionHLE (id_sd.cpp + be_audio_mixer.c + be_audio_opl.c),
 * outputting 16-bit stereo PCM via javax.sound.sampled.
 */
public final class SoundDriver {
    public static final int SAMPLE_RATE = 44100;
    public static final int TICK_BASE = 70;

    private static final int AL_CHAR = 0x20;
    private static final int AL_SCALE = 0x40;
    private static final int AL_ATTACK = 0x60;
    private static final int AL_SUS = 0x80;
    private static final int AL_WAVE = 0xE0;
    private static final int AL_FREQ_L = 0xA0;
    private static final int AL_FREQ_H = 0xB0;
    private static final int AL_EFFECTS = 0xBD;

    private static final int SQ_MAX_TRACKS = 10;
    private static final int[] CARRIERS = {3, 4, 5, 11, 12, 13, 19, 20, 21};
    private static final int[] MODULATORS = {0, 1, 2, 8, 9, 10, 16, 17, 18};

    // Write-timing delay samples (~80us per register write, matches be_audio_opl.c)
    private static final int OPL_WRITE_TIMING_SAMPLES = 4;
    private static final int OPL_PREBUF_FRAMES = 4096;

    private static final SoundDriver INSTANCE = new SoundDriver();

    private final Object lock = new Object();
    private final NukedOPL3 oplChip = new NukedOPL3(SAMPLE_RATE);
    private final PCSpeakerSynth pcSpeaker = new PCSpeakerSynth(SAMPLE_RATE);
    private final AdlibSound alZeroInst = new AdlibSound();
    private final int[] pcSoundLookup = new int[255];

    private final short[] oplPreBuf = new short[OPL_PREBUF_FRAMES * 2];
    private int oplPreBufRead = 0;
    private int oplPreBufWrite = 0;
    private int oplPreBufCount = 0;

    private boolean started = false;
    private boolean adLibPresent = false;
    private SoundMode soundMode = SoundMode.OFF;
    private MusicMode musicMode = MusicMode.OFF;

    // PC sound state
    private byte[] pcSoundData;
    private int pcSoundPos;
    private int pcLengthLeft;
    private int pcLastSample;

    // AdLib SFX state
    private byte[] alSoundData;
    private int alSoundPos;
    private int alLengthLeft;
    private int alBlock;

    // AdLib IMF music state
    private boolean sqActive;
    private byte[] sqHack;
    private int sqHackPos;
    private int sqHackLen;
    private int sqHackSeqLen;
    private long sqHackTime;
    private long alTimeCount;
    private int t0Count = 1;

    // Timing accumulator for sample-accurate ISR ticks
    private int timerRateHz = TICK_BASE * 2;
    private double samplesPerTick = (double) SAMPLE_RATE / (TICK_BASE * 2);
    private double sampleTickAccum = 0.0;

    // Audio playback thread
    private volatile boolean running = false;
    private Thread audioThread;
    private SourceDataLine audioLine;

    private SoundDriver() {
    }

    public static SoundDriver getInstance() {
        return INSTANCE;
    }

    public void startup() {
        synchronized (lock) {
            if (started) {
                return;
            }
            oplChip.reset(SAMPLE_RATE);
            pcSpeaker.setSampleRate(SAMPLE_RATE);
            pcSpeaker.setConstVal(false);
            clearPreBuffer();
            alTimeCount = 0;
            t0Count = 1;
            sampleTickAccum = 0.0;

            setSoundMode(SoundMode.OFF);
            setMusicMode(MusicMode.OFF);

            adLibPresent = detectAdLib();
            for (int i = 0; i < 255; i++) {
                pcSoundLookup[i] = i * 60;
            }

            started = true;
            startAudioThread();
        }
    }

    public void shutdown() {
        synchronized (lock) {
            if (!started) {
                return;
            }
            running = false;
        }
        if (audioThread != null) {
            try {
                audioThread.join(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            audioThread = null;
        }
        synchronized (lock) {
            if (audioLine != null) {
                try {
                    audioLine.stop();
                    audioLine.close();
                } catch (Exception ignored) {
                }
                audioLine = null;
            }
            musicOff();
            shutDevice();
            cleanDevice();
            started = false;
        }
    }

    private void startAudioThread() {
        AudioFormat format = new AudioFormat((float) SAMPLE_RATE, 16, 2, true, false);
        try {
            DataLine.Info info = new DataLine.Info(SourceDataLine.class, format);
            if (!AudioSystem.isLineSupported(info)) {
                return;
            }
            SourceDataLine line = (SourceDataLine) AudioSystem.getLine(info);
            line.open(format, 4096 * 4);
            line.start();
            audioLine = line;
            running = true;
            audioThread = new Thread(this::audioLoop, "Catajomb-Audio");
            audioThread.setDaemon(true);
            audioThread.start();
        } catch (LineUnavailableException | IllegalArgumentException | SecurityException e) {
            // Headless or no audio device available: run silently without crashing
            audioLine = null;
            running = false;
        }
    }

    private void audioLoop() {
        final int framesPerChunk = 512;
        final short[] stereoShorts = new short[framesPerChunk * 2];
        final byte[] pcmBytes = new byte[framesPerChunk * 4];
        while (running) {
            renderSamples(stereoShorts, framesPerChunk);
            for (int i = 0; i < framesPerChunk * 2; i++) {
                short s = stereoShorts[i];
                pcmBytes[i * 2] = (byte) (s & 0xFF);
                pcmBytes[i * 2 + 1] = (byte) ((s >>> 8) & 0xFF);
            }
            SourceDataLine line = audioLine;
            if (line != null && running) {
                line.write(pcmBytes, 0, pcmBytes.length);
            }
        }
    }

    /**
     * Renders {@code numFrames} stereo frames (interleaved L, R) advancing timer interrupts sample-accurately.
     * Exposed as public so tests can verify synthesized output deterministically without audio hardware.
     */
    public void renderSamples(short[] stereoOut, int numFrames) {
        synchronized (lock) {
            short[] pcMono = new short[numFrames];
            short[] oplStereo = new short[numFrames * 2];

            int framesRemaining = numFrames;
            int frameOffset = 0;
            while (framesRemaining > 0) {
                if (sampleTickAccum <= 0.0) {
                    serviceTimer();
                    sampleTickAccum += samplesPerTick;
                }
                int chunk = Math.min(framesRemaining, Math.max(1, (int) Math.ceil(sampleTickAccum)));
                pcSpeaker.generateSamples(pcMono, frameOffset, chunk);
                generateOplChunk(oplStereo, frameOffset * 2, chunk);
                sampleTickAccum -= chunk;
                frameOffset += chunk;
                framesRemaining -= chunk;
            }

            for (int i = 0; i < numFrames; i++) {
                int pc = pcMono[i];
                int left = oplStereo[i * 2] + pc;
                int right = oplStereo[i * 2 + 1] + pc;
                stereoOut[i * 2] = clamp16(left);
                stereoOut[i * 2 + 1] = clamp16(right);
            }
        }
    }

    private static short clamp16(int val) {
        if (val > 32767) return 32767;
        if (val < -32768) return -32768;
        return (short) val;
    }

    private void clearPreBuffer() {
        oplPreBufRead = 0;
        oplPreBufWrite = 0;
        oplPreBufCount = 0;
    }

    private void generateOplChunk(short[] dst, int shortOffset, int numFrames) {
        int fromPre = Math.min(numFrames, oplPreBufCount);
        for (int i = 0; i < fromPre; i++) {
            dst[shortOffset + i * 2] = oplPreBuf[oplPreBufRead * 2];
            dst[shortOffset + i * 2 + 1] = oplPreBuf[oplPreBufRead * 2 + 1];
            oplPreBufRead = (oplPreBufRead + 1) % OPL_PREBUF_FRAMES;
        }
        oplPreBufCount -= fromPre;
        int rem = numFrames - fromPre;
        if (rem > 0) {
            oplChip.generateStream(dst, shortOffset + fromPre * 2, rem);
        }
    }

    private void alOut(int reg, int val) {
        if (!adLibPresent) {
            return;
        }
        oplChip.writeReg(reg, val);
        int space = OPL_PREBUF_FRAMES - oplPreBufCount;
        int toGen = Math.min(OPL_WRITE_TIMING_SAMPLES, space);
        for (int i = 0; i < toGen; i++) {
            oplChip.generateResampled(oplPreBuf, oplPreBufWrite * 2);
            oplPreBufWrite = (oplPreBufWrite + 1) % OPL_PREBUF_FRAMES;
            oplPreBufCount++;
        }
    }

    private boolean detectAdLib() {
        adLibPresent = true;
        alOut(4, 0x60);
        alOut(4, 0x80);
        alOut(2, 0xFF);
        alOut(4, 0x21);
        alOut(4, 0x60);
        alOut(4, 0x80);
        for (int i = 1; i <= 0xF5; i++) {
            alOut(i, 0);
        }
        alOut(1, 0x20);
        alOut(8, 0);
        return true;
    }

    public boolean setSoundMode(SoundMode mode) {
        synchronized (lock) {
            stopSound();
            if (mode != soundMode) {
                shutDevice();
                soundMode = mode;
                startDevice();
            }
            setTimerSpeed();
            return true;
        }
    }

    public SoundMode getSoundMode() {
        synchronized (lock) {
            return soundMode;
        }
    }

    public boolean setMusicMode(MusicMode mode) {
        synchronized (lock) {
            boolean result;
            switch (mode) {
                case OFF -> result = true;
                case ADLIB -> result = adLibPresent;
                default -> result = false;
            }
            if (result) {
                musicMode = mode;
            }
            setTimerSpeed();
            return result;
        }
    }

    public MusicMode getMusicMode() {
        synchronized (lock) {
            return musicMode;
        }
    }

    private void setTimerSpeed() {
        timerRateHz = (musicMode == MusicMode.ADLIB) ? (TICK_BASE * 8) : (TICK_BASE * 2);
        samplesPerTick = (double) SAMPLE_RATE / timerRateHz;
    }

    public void playPCSound(PCSound sound) {
        if (sound == null || sound.getData() == null || sound.getLength() <= 0) {
            return;
        }
        synchronized (lock) {
            pcLastSample = -1;
            pcLengthLeft = sound.getLength();
            pcSoundData = sound.getData();
            pcSoundPos = 0;
        }
    }

    public void stopPCSound() {
        synchronized (lock) {
            pcSoundData = null;
            pcSpeaker.setConstVal(false);
        }
    }

    private void pcService() {
        if (pcSoundData != null) {
            int s = pcSoundData[pcSoundPos++] & 0xFF;
            if (s != pcLastSample) {
                pcLastSample = s;
                if (s != 0) {
                    int t = pcSoundLookup[s];
                    pcSpeaker.setInvFreq(t);
                } else {
                    pcSpeaker.setConstVal(false);
                }
            }
            if (--pcLengthLeft <= 0) {
                stopPCSound();
            }
        }
    }

    private void setAdlibFXInst(AdlibSound inst) {
        int m = MODULATORS[0];
        int c = CARRIERS[0];
        alOut(m + AL_CHAR, inst.getMChar());
        alOut(m + AL_SCALE, inst.getMScale());
        alOut(m + AL_ATTACK, inst.getMAttack());
        alOut(m + AL_SUS, inst.getMSus());
        alOut(m + AL_WAVE, inst.getMWave());
        alOut(c + AL_CHAR, inst.getCChar());
        alOut(c + AL_SCALE, inst.getCScale());
        alOut(c + AL_ATTACK, inst.getCAttack());
        alOut(c + AL_SUS, inst.getCSus());
        alOut(c + AL_WAVE, inst.getCWave());
    }

    public void playAdlibSound(AdlibSound sound) {
        if (sound == null || sound.getData() == null || sound.getLength() <= 0) {
            return;
        }
        synchronized (lock) {
            stopAdlibSound();
            alLengthLeft = sound.getLength();
            alSoundData = sound.getData();
            alSoundPos = 0;
            alBlock = ((sound.getOctave() & 7) << 2) | 0x20;
            setAdlibFXInst(sound);
        }
    }

    public void stopAdlibSound() {
        synchronized (lock) {
            alSoundData = null;
            alOut(AL_FREQ_H, 0);
        }
    }

    private void alSoundService() {
        if (alSoundData != null) {
            int s = alSoundData[alSoundPos++] & 0xFF;
            if (s == 0) {
                alOut(AL_FREQ_H, 0);
            } else {
                alOut(AL_FREQ_L, s);
                alOut(AL_FREQ_H, alBlock);
            }
            if (--alLengthLeft <= 0) {
                alSoundData = null;
                alOut(AL_FREQ_H, 0);
            }
        }
    }

    private void musicService() {
        if (!sqActive || sqHack == null) {
            return;
        }
        while (sqHackLen >= 4 && sqHackTime <= alTimeCount) {
            int reg = sqHack[sqHackPos] & 0xFF;
            int val = sqHack[sqHackPos + 1] & 0xFF;
            int delay = BinaryUtils.readUInt16LE(sqHack, sqHackPos + 2);
            sqHackPos += 4;
            sqHackTime = alTimeCount + delay;
            alOut(reg, val);
            sqHackLen -= 4;
        }
        alTimeCount++;
        if (sqHackLen < 4) {
            sqHackPos = 0;
            sqHackLen = sqHackSeqLen;
            alTimeCount = 0;
            sqHackTime = 0;
        }
    }

    private void serviceTimer() {
        if (musicMode == MusicMode.ADLIB) {
            musicService();
            t0Count++;
            if ((t0Count & 3) == 0) {
                switch (soundMode) {
                    case PC -> pcService();
                    case ADLIB -> alSoundService();
                    case OFF -> { }
                }
            }
        } else {
            t0Count++;
            switch (soundMode) {
                case PC -> pcService();
                case ADLIB -> alSoundService();
                case OFF -> { }
            }
        }
    }

    private void shutDevice() {
        switch (soundMode) {
            case PC -> {
                pcSoundData = null;
                pcSpeaker.setConstVal(false);
            }
            case ADLIB -> {
                alOut(AL_EFFECTS, 0);
                alOut(AL_FREQ_H, 0);
                setAdlibFXInst(alZeroInst);
                alSoundData = null;
            }
            case OFF -> { }
        }
        soundMode = SoundMode.OFF;
    }

    private void cleanDevice() {
        if (soundMode == SoundMode.ADLIB || musicMode == MusicMode.ADLIB) {
            alOut(AL_EFFECTS, 0);
            for (int i = 1; i < 0xF5; i++) {
                alOut(i, 0);
            }
        }
    }

    private void startDevice() {
        if (soundMode == SoundMode.ADLIB) {
            alOut(AL_EFFECTS, 0);
            setAdlibFXInst(alZeroInst);
        }
    }

    public boolean isSoundPlaying() {
        synchronized (lock) {
            return switch (soundMode) {
                case PC -> pcSoundData != null;
                case ADLIB -> alSoundData != null;
                case OFF -> false;
            };
        }
    }

    public void stopSound() {
        synchronized (lock) {
            switch (soundMode) {
                case PC -> stopPCSound();
                case ADLIB -> stopAdlibSound();
                case OFF -> { }
            }
        }
    }

    public void musicOn() {
        synchronized (lock) {
            sqActive = true;
        }
    }

    public void musicOff() {
        synchronized (lock) {
            if (musicMode == MusicMode.ADLIB) {
                alOut(AL_EFFECTS, 0);
                for (int i = 0; i < SQ_MAX_TRACKS; i++) {
                    alOut(AL_FREQ_H + i + 1, 0);
                }
            }
            sqActive = false;
        }
    }

    public void startMusic(FileChunk music) {
        synchronized (lock) {
            musicOff();
            if (musicMode == MusicMode.ADLIB && music != null && music.getChunk() != null) {
                sqHack = music.getChunk();
                sqHackPos = 0;
                sqHackSeqLen = sqHackLen = music.getSize();
                sqHackTime = 0;
                alTimeCount = 0;
                musicOn();
            }
        }
    }
}
