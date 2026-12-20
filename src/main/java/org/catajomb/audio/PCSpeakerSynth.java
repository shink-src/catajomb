package org.catajomb.audio;

/**
 * PC speaker square-wave synthesizer ported from ReflectionHLE (be_audio_pcspkr.c).
 */
public final class PCSpeakerSynth {
    public static final int PC_PIT_RATE = 1_193_182;
    private static final short PC_SPEAKER_TOP_VAL = 8192;

    private int sampleRate;
    private boolean connected;
    private short currentSample;
    private long halfCycleCounter;
    private long halfCycleUpperBound;

    public PCSpeakerSynth(int sampleRate) {
        this.sampleRate = sampleRate;
    }

    public synchronized void setSampleRate(int sampleRate) {
        this.sampleRate = sampleRate;
    }

    public synchronized void setInvFreq(int spkInvFreq) {
        this.connected = true;
        this.currentSample = 0;
        this.halfCycleCounter = 0;
        this.halfCycleUpperBound = (long) sampleRate * (spkInvFreq & 0xFFFF);
        if (this.halfCycleUpperBound <= 0) {
            this.connected = false;
        }
    }

    public synchronized void setConstVal(boolean isUp) {
        this.connected = false;
        this.currentSample = isUp ? PC_SPEAKER_TOP_VAL : 0;
    }

    public synchronized void generateSamples(short[] outMono, int offset, int length) {
        if (!connected || halfCycleUpperBound <= 0) {
            for (int i = 0; i < length; i++) {
                outMono[offset + i] = currentSample;
            }
            return;
        }

        for (int i = 0; i < length; i++) {
            outMono[offset + i] = currentSample;
            halfCycleCounter += 2L * PC_PIT_RATE;
            if (halfCycleCounter >= halfCycleUpperBound) {
                halfCycleCounter %= halfCycleUpperBound;
                currentSample = (currentSample < (PC_SPEAKER_TOP_VAL / 2)) ? PC_SPEAKER_TOP_VAL : 0;
            }
        }
    }
}
