package org.catajomb.audio;

import org.catajomb.engine.AdlibSound;
import org.catajomb.engine.BinaryUtils;
import org.catajomb.engine.FileChunk;
import org.catajomb.engine.PCSound;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NukedOPL3AudioTest {
    @Test
    void opl3GeneratesNonZeroWaveformOnNoteOn() {
        NukedOPL3 opl = new NukedOPL3(44100);
        // Setup simple sine FM voice on channel 0 (modulator=0, carrier=3)
        opl.writeReg(0x20, 0x01); // mod mult=1
        opl.writeReg(0x40, 0x10); // mod level
        opl.writeReg(0x60, 0xF0); // mod attack=15, decay=0
        opl.writeReg(0x80, 0x0F); // mod sustain=0, release=15
        opl.writeReg(0x23, 0x01); // car mult=1
        opl.writeReg(0x43, 0x00); // car level=max
        opl.writeReg(0x63, 0xF0); // car attack=15, decay=0
        opl.writeReg(0x83, 0x0F); // car sustain=0, release=15
        opl.writeReg(0xC0, 0x31); // additive, L+R enabled
        opl.writeReg(0xA0, 0x98); // fnum low
        opl.writeReg(0xB0, 0x31); // key-on + block 4 + fnum high

        short[] out = new short[2048 * 2];
        opl.generateStream(out, 0, 2048);

        long energy = 0;
        for (short s : out) {
            energy += Math.abs((int) s);
        }
        assertTrue(energy > 0, "Expected non-zero OPL3 audio energy after key-on");
    }

    @Test
    void pcSpeakerGeneratesSquareWave() {
        PCSpeakerSynth spk = new PCSpeakerSynth(44100);
        spk.setInvFreq(2700); // ~440 Hz
        short[] mono = new short[1024];
        spk.generateSamples(mono, 0, mono.length);

        boolean hasZero = false;
        boolean hasHigh = false;
        for (short s : mono) {
            if (s == 0) hasZero = true;
            if (s > 0) hasHigh = true;
        }
        assertTrue(hasZero && hasHigh, "Expected alternating square-wave samples");
    }

    @Test
    void soundDriverSequencesPcAdlibAndMusicSafely() {
        SoundDriver sd = SoundDriver.getInstance();
        sd.startup();
        try {
            // Test PC sound
            sd.setSoundMode(SoundMode.PC);
            byte[] pcBytes = new byte[6 + 10];
            BinaryUtils.writeInt32LE(pcBytes, 0, 10);
            BinaryUtils.writeUInt16LE(pcBytes, 4, 1);
            for (int i = 0; i < 10; i++) pcBytes[6 + i] = (byte) (40 + i);
            sd.playPCSound(new PCSound(new FileChunk(pcBytes)));
            assertTrue(sd.isSoundPlaying());

            short[] stereo = new short[4096 * 2];
            sd.renderSamples(stereo, 4096);
            long pcEnergy = 0;
            for (short s : stereo) pcEnergy += Math.abs((int) s);
            assertTrue(pcEnergy > 0, "Expected PC speaker sound energy");

            // Test AdLib sound + IMF music
            sd.setSoundMode(SoundMode.ADLIB);
            sd.setMusicMode(MusicMode.ADLIB);

            byte[] alBytes = new byte[23 + 8];
            BinaryUtils.writeInt32LE(alBytes, 0, 8);
            BinaryUtils.writeUInt16LE(alBytes, 4, 1);
            alBytes[6 + 0] = 0x01; // mChar
            alBytes[6 + 1] = 0x01; // cChar
            alBytes[6 + 4] = (byte) 0xF0; // mAttack
            alBytes[6 + 5] = (byte) 0xF0; // cAttack
            alBytes[6 + 6] = 0x0F; // mSus
            alBytes[6 + 7] = 0x0F; // cSus
            alBytes[22] = 4; // octave
            for (int i = 0; i < 8; i++) alBytes[23 + i] = (byte) (0x80 + i * 4);
            sd.playAdlibSound(new AdlibSound(new FileChunk(alBytes)));
            assertTrue(sd.isSoundPlaying());

            // Minimal IMF chunk: set channel 1 + key on
            byte[] imf = new byte[12];
            imf[0] = 0x21; imf[1] = 0x01; BinaryUtils.writeUInt16LE(imf, 2, 0);
            imf[4] = 0x64; imf[5] = (byte) 0xF0; BinaryUtils.writeUInt16LE(imf, 6, 0);
            imf[8] = (byte) 0xB1; imf[9] = 0x31; BinaryUtils.writeUInt16LE(imf, 10, 100);
            sd.startMusic(new FileChunk(imf));

            sd.renderSamples(stereo, 4096);
            long alEnergy = 0;
            for (short s : stereo) alEnergy += Math.abs((int) s);
            assertTrue(alEnergy > 0, "Expected AdLib audio energy");
        } finally {
            sd.shutdown();
        }
    }
}
