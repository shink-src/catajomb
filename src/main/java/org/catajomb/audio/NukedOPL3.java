package org.catajomb.audio;

/**
 * Pure-Java port of Nuked OPL3 (YMF262) emulator (opl3.c / opl3.h).
 * Copyright (C) 2013-2020 Nuke.YKT, 2026 Tony Gies (Nuked-OPL3-fast), LGPLv2.1+.
 */
public final class NukedOPL3 {
    public static final int OPL_SAMPLE_RATE = 49716;
    private static final int OPL_WRITEBUF_SIZE = 1024;
    private static final int OPL_WRITEBUF_DELAY = 2;
    private static final int RSM_FRAC = 10;

    private static final int CH_2OP = 0;
    private static final int CH_4OP = 1;
    private static final int CH_4OP2 = 2;
    private static final int CH_DRUM = 3;

    private static final int EGK_NORM = 0x01;
    private static final int EGK_DRUM = 0x02;

    private static final int EG_ATTACK = 0;
    private static final int EG_DECAY = 1;
    private static final int EG_SUSTAIN = 2;
    private static final int EG_RELEASE = 3;

    private static final int MOD_ZERO = 0;
    private static final int MOD_SELF_FB = 1;
    private static final int MOD_SLOT_OUT = 2;

    private static final int[] EXP_ROM = {
            0xff4, 0xfea, 0xfde, 0xfd4, 0xfc8, 0xfbe, 0xfb4, 0xfa8,
            0xf9e, 0xf92, 0xf88, 0xf7e, 0xf72, 0xf68, 0xf5c, 0xf52,
            0xf48, 0xf3e, 0xf32, 0xf28, 0xf1e, 0xf14, 0xf08, 0xefe,
            0xef4, 0xeea, 0xee0, 0xed4, 0xeca, 0xec0, 0xeb6, 0xeac,
            0xea2, 0xe98, 0xe8e, 0xe84, 0xe7a, 0xe70, 0xe66, 0xe5c,
            0xe52, 0xe48, 0xe3e, 0xe34, 0xe2a, 0xe20, 0xe16, 0xe0c,
            0xe04, 0xdfa, 0xdf0, 0xde6, 0xddc, 0xdd2, 0xdca, 0xdc0,
            0xdb6, 0xdac, 0xda4, 0xd9a, 0xd90, 0xd88, 0xd7e, 0xd74,
            0xd6a, 0xd62, 0xd58, 0xd50, 0xd46, 0xd3c, 0xd34, 0xd2a,
            0xd22, 0xd18, 0xd10, 0xd06, 0xcfe, 0xcf4, 0xcec, 0xce2,
            0xcda, 0xcd0, 0xcc8, 0xcbe, 0xcb6, 0xcae, 0xca4, 0xc9c,
            0xc92, 0xc8a, 0xc82, 0xc78, 0xc70, 0xc68, 0xc60, 0xc56,
            0xc4e, 0xc46, 0xc3c, 0xc34, 0xc2c, 0xc24, 0xc1c, 0xc12,
            0xc0a, 0xc02, 0xbfa, 0xbf2, 0xbea, 0xbe0, 0xbd8, 0xbd0,
            0xbc8, 0xbc0, 0xbb8, 0xbb0, 0xba8, 0xba0, 0xb98, 0xb90,
            0xb88, 0xb80, 0xb78, 0xb70, 0xb68, 0xb60, 0xb58, 0xb50,
            0xb48, 0xb40, 0xb38, 0xb32, 0xb2a, 0xb22, 0xb1a, 0xb12,
            0xb0a, 0xb02, 0xafc, 0xaf4, 0xaec, 0xae4, 0xade, 0xad6,
            0xace, 0xac6, 0xac0, 0xab8, 0xab0, 0xaa8, 0xaa2, 0xa9a,
            0xa92, 0xa8c, 0xa84, 0xa7c, 0xa76, 0xa6e, 0xa68, 0xa60,
            0xa58, 0xa52, 0xa4a, 0xa44, 0xa3c, 0xa36, 0xa2e, 0xa28,
            0xa20, 0xa18, 0xa12, 0xa0c, 0xa04, 0x9fe, 0x9f6, 0x9f0,
            0x9e8, 0x9e2, 0x9da, 0x9d4, 0x9ce, 0x9c6, 0x9c0, 0x9b8,
            0x9b2, 0x9ac, 0x9a4, 0x99e, 0x998, 0x990, 0x98a, 0x984,
            0x97c, 0x976, 0x970, 0x96a, 0x962, 0x95c, 0x956, 0x950,
            0x948, 0x942, 0x93c, 0x936, 0x930, 0x928, 0x922, 0x91c,
            0x916, 0x910, 0x90a, 0x904, 0x8fc, 0x8f6, 0x8f0, 0x8ea,
            0x8e4, 0x8de, 0x8d8, 0x8d2, 0x8cc, 0x8c6, 0x8c0, 0x8ba,
            0x8b4, 0x8ae, 0x8a8, 0x8a2, 0x89c, 0x896, 0x890, 0x88a,
            0x884, 0x87e, 0x878, 0x872, 0x86c, 0x866, 0x860, 0x85a,
            0x854, 0x850, 0x84a, 0x844, 0x83e, 0x838, 0x832, 0x82c,
            0x828, 0x822, 0x81c, 0x816, 0x810, 0x80c, 0x806, 0x800
    };

    private static final int[] MT = {
            1, 2, 4, 6, 8, 10, 12, 14, 16, 18, 20, 20, 24, 24, 30, 30
    };

    private static final int[] KSL_ROM = {
            0, 32, 40, 45, 48, 51, 53, 55, 56, 58, 59, 60, 61, 62, 63, 64
    };

    private static final int[] KSL_SHIFT = {8, 1, 2, 0};

    private static final int[][] EG_INCSTEP = {
            {0, 0, 0, 0},
            {1, 0, 0, 0},
            {1, 0, 1, 0},
            {1, 1, 1, 0}
    };

    private static final int[] AD_SLOT = {
            0, 1, 2, 3, 4, 5, -1, -1, 6, 7, 8, 9, 10, 11, -1, -1,
            12, 13, 14, 15, 16, 17, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1
    };

    private static final int[] CH_SLOT = {
            0, 1, 2, 6, 7, 8, 12, 13, 14, 18, 19, 20, 24, 25, 26, 30, 31, 32
    };

    private static final class Opl3Slot {
        Opl3Channel channel;
        NukedOPL3 chip;
        int modSourceKind = MOD_ZERO;
        Opl3Slot modSlot;
        boolean useTremolo;
        int pgReset;
        long pgPhase;
        long pgInc;
        short out;
        short fbmod;
        short prout;
        int egRout;
        int egOut;
        int egTlKsl;
        int pgPhaseOut;
        int key;
        int egGen;
        int regVib;
        int regMult;
        int regWf;
        int slotNum;
        int egKsl;
        int egKs;
        int regType;
        int regKsr;
        int regKsl;
        int regTl;
        int regAr;
        int regDr;
        int regSl;
        int regRr;
        final int[] egRates = new int[4];
        final int[] egRateHi = new int[4];
        final int[] egRateLo = new int[4];
    }

    private static final class Opl3Channel {
        final Opl3Slot[] slotz = new Opl3Slot[2];
        Opl3Channel pair;
        NukedOPL3 chip;
        final Opl3Slot[] outSlots = new Opl3Slot[4];
        int outCnt;
        int chtype;
        int fNum;
        int block;
        int fb;
        int con;
        int alg;
        int ksv;
        int cha;
        int chb;
        int chc;
        int chd;
        int chNum;
    }

    private static final class WriteBufEntry {
        long time;
        int reg;
        int data;
    }

    private final Opl3Channel[] channels = new Opl3Channel[18];
    private final Opl3Slot[] slots = new Opl3Slot[36];
    private int timer;
    private long egTimer;
    private int egTimerRem;
    private int egState;
    private int egAdd;
    private int egTimerLo;
    private int newm;
    private int nts;
    private int rhy;
    private int vibpos;
    private int vibshift;
    private int tremolo;
    private int tremolopos;
    private int tremoloshift;
    private int tremoloDirty;
    private long noise;
    private final int[] mixbuff = new int[4];
    private int rmHhBit2;
    private int rmHhBit3;
    private int rmHhBit7;
    private int rmHhBit8;
    private int rmTcBit3;
    private int rmTcBit5;

    private int rateratio;
    private int samplecnt;
    private final short[] oldsamples = new short[4];
    private final short[] samples = new short[4];

    private long writebufSamplecnt;
    private int writebufCur;
    private int writebufLast;
    private long writebufLasttime;
    private final WriteBufEntry[] writebuf = new WriteBufEntry[OPL_WRITEBUF_SIZE];

    public NukedOPL3(int sampleRate) {
        for (int i = 0; i < OPL_WRITEBUF_SIZE; i++) {
            writebuf[i] = new WriteBufEntry();
        }
        reset(sampleRate);
    }

    public void reset(int sampleRate) {
        timer = 0;
        egTimer = 0;
        egTimerRem = 0;
        egState = 0;
        egAdd = 0;
        egTimerLo = 0;
        newm = 0;
        nts = 0;
        rhy = 0;
        vibpos = 0;
        tremolo = 0;
        tremolopos = 0;
        tremoloDirty = 0;
        mixbuff[0] = mixbuff[1] = mixbuff[2] = mixbuff[3] = 0;
        rmHhBit2 = rmHhBit3 = rmHhBit7 = rmHhBit8 = rmTcBit3 = rmTcBit5 = 0;
        samplecnt = 0;
        oldsamples[0] = oldsamples[1] = oldsamples[2] = oldsamples[3] = 0;
        samples[0] = samples[1] = samples[2] = samples[3] = 0;
        writebufSamplecnt = 0;
        writebufCur = 0;
        writebufLast = 0;
        writebufLasttime = 0;
        for (int i = 0; i < OPL_WRITEBUF_SIZE; i++) {
            writebuf[i].time = 0;
            writebuf[i].reg = 0;
            writebuf[i].data = 0;
        }

        for (int slotnum = 0; slotnum < 36; slotnum++) {
            Opl3Slot slot = new Opl3Slot();
            slots[slotnum] = slot;
            slot.chip = this;
            slot.modSourceKind = MOD_ZERO;
            slot.modSlot = null;
            slot.egRout = 0x1ff;
            slot.egOut = 0x1ff;
            slot.egGen = EG_RELEASE;
            slot.useTremolo = false;
            slot.slotNum = slotnum;
        }

        for (int channum = 0; channum < 18; channum++) {
            channels[channum] = new Opl3Channel();
        }
        for (int channum = 0; channum < 18; channum++) {
            Opl3Channel channel = channels[channum];
            int localChSlot = CH_SLOT[channum];
            channel.slotz[0] = slots[localChSlot];
            channel.slotz[1] = slots[localChSlot + 3];
            slots[localChSlot].channel = channel;
            slots[localChSlot + 3].channel = channel;
            if ((channum % 9) < 3) {
                channel.pair = channels[channum + 3];
            } else if ((channum % 9) < 6) {
                channel.pair = channels[channum - 3];
            }
            channel.chip = this;
            channel.outSlots[0] = null;
            channel.outSlots[1] = null;
            channel.outSlots[2] = null;
            channel.outSlots[3] = null;
            channel.outCnt = 0;
            channel.chtype = CH_2OP;
            channel.cha = 0xffff;
            channel.chb = 0xffff;
            channel.chNum = channum;
            channelSetupAlg(channel);
        }

        noise = 1;
        rateratio = (sampleRate << RSM_FRAC) / OPL_SAMPLE_RATE;
        tremoloshift = 4;
        vibshift = 1;
    }

    private static void envelopeUpdateKSL(Opl3Slot slot) {
        int ksl = (KSL_ROM[slot.channel.fNum >>> 6] << 2)
                - ((0x08 - slot.channel.block) << 5);
        if (ksl < 0) {
            ksl = 0;
        }
        slot.egKsl = ksl & 0xFF;
        slot.egTlKsl = ((slot.regTl << 2) + (slot.egKsl >>> KSL_SHIFT[slot.regKsl])) & 0xFFFF;
    }

    private static void envelopeUpdateRate(Opl3Slot slot) {
        slot.egKs = (slot.channel.ksv >>> ((slot.regKsr ^ 1) << 1)) & 0xFF;
        for (int ii = 0; ii < 4; ii++) {
            int rate = (slot.egKs + (slot.egRates[ii] << 2)) & 0xFF;
            int rateHi = rate >>> 2;
            if ((rateHi & 0x10) != 0) {
                rateHi = 0x0f;
            }
            slot.egRateHi[ii] = rateHi;
            slot.egRateLo[ii] = rate & 0x03;
        }
    }

    private static void envelopeCalc(Opl3Slot slot) {
        int trem = slot.useTremolo ? slot.chip.tremolo : 0;
        slot.egOut = (slot.egRout + slot.egTlKsl + trem) & 0xFFFF;

        int reset = 0;
        int regRate;
        if (slot.key != 0 && slot.egGen == EG_RELEASE) {
            reset = 1;
            regRate = slot.egRates[0];
        } else {
            regRate = slot.egRates[slot.egGen];
        }
        slot.pgReset = reset;
        boolean nonzero = (regRate != 0);
        int rateHi;
        int rateLo;
        if (reset != 0) {
            rateHi = slot.egRateHi[0];
            rateLo = slot.egRateLo[0];
        } else {
            rateHi = slot.egRateHi[slot.egGen];
            rateLo = slot.egRateLo[slot.egGen];
        }
        int egShift = (rateHi + slot.chip.egAdd) & 0xFF;
        int shift = 0;
        if (nonzero) {
            if (rateHi < 12) {
                if (slot.chip.egState != 0) {
                    switch (egShift) {
                        case 12 -> shift = 1;
                        case 13 -> shift = (rateLo >>> 1) & 0x01;
                        case 14 -> shift = rateLo & 0x01;
                        default -> { }
                    }
                }
            } else {
                shift = (rateHi & 0x03) + EG_INCSTEP[rateLo][slot.chip.egTimerLo];
                if ((shift & 0x04) != 0) {
                    shift = 0x03;
                }
                if (shift == 0) {
                    shift = slot.chip.egState;
                }
            }
        }

        int egRout = slot.egRout;
        int egInc = 0;
        boolean egOff = false;
        if (reset != 0 && rateHi == 0x0f) {
            egRout = 0x00;
        }
        if ((slot.egRout & 0x1f8) == 0x1f8) {
            egOff = true;
        }
        if (slot.egGen != EG_ATTACK && reset == 0 && egOff) {
            egRout = 0x1ff;
        }
        switch (slot.egGen) {
            case EG_ATTACK -> {
                if (slot.egRout == 0) {
                    slot.egGen = EG_DECAY;
                } else if (slot.key != 0 && shift > 0 && rateHi != 0x0f) {
                    egInc = (short) ((~slot.egRout) >> (4 - shift));
                }
            }
            case EG_DECAY -> {
                if ((slot.egRout >>> 4) == slot.regSl) {
                    slot.egGen = EG_SUSTAIN;
                } else if (!egOff && reset == 0 && shift > 0) {
                    egInc = 1 << (shift - 1);
                }
            }
            case EG_SUSTAIN, EG_RELEASE -> {
                if (!egOff && reset == 0 && shift > 0) {
                    egInc = 1 << (shift - 1);
                }
            }
        }
        slot.egRout = (egRout + egInc) & 0x1ff;
        if (reset != 0) {
            slot.egGen = EG_ATTACK;
        }
        if (slot.key == 0) {
            slot.egGen = EG_RELEASE;
        }
    }

    private static void envelopeKeyOn(Opl3Slot slot, int type) {
        slot.key |= type;
    }

    private static void envelopeKeyOff(Opl3Slot slot, int type) {
        slot.key &= ~type;
    }

    private static void phaseUpdateInc(Opl3Slot slot) {
        long basefreq = ((long) slot.channel.fNum << slot.channel.block) >>> 1;
        slot.pgInc = ((basefreq * MT[slot.regMult]) >>> 1) & 0xFFFFFFFFL;
    }

    private static void phaseGenerate(Opl3Slot slot) {
        NukedOPL3 chip = slot.chip;
        long phaseinc;
        if (slot.regVib != 0) {
            int fNum = slot.channel.fNum;
            int range = (fNum >>> 7) & 7;
            int vibpos = chip.vibpos;

            if ((vibpos & 3) == 0) {
                range = 0;
            } else if ((vibpos & 1) != 0) {
                range >>>= 1;
            }
            range >>>= chip.vibshift;

            if ((vibpos & 4) != 0) {
                range = -range;
            }
            fNum = (fNum + range) & 0xFFFF;
            long basefreq = ((long) fNum << slot.channel.block) >>> 1;
            phaseinc = ((basefreq * MT[slot.regMult]) >>> 1) & 0xFFFFFFFFL;
        } else {
            phaseinc = slot.pgInc;
        }

        int phase = (int) ((slot.pgPhase >>> 9) & 0xFFFFL);
        if (slot.pgReset != 0) {
            slot.pgPhase = 0;
        }
        slot.pgPhase = (slot.pgPhase + phaseinc) & 0xFFFFFFFFL;

        long n = chip.noise;
        slot.pgPhaseOut = phase;
        switch (slot.slotNum) {
            case 13 -> { // hh
                chip.rmHhBit2 = (phase >>> 2) & 1;
                chip.rmHhBit3 = (phase >>> 3) & 1;
                chip.rmHhBit7 = (phase >>> 7) & 1;
                chip.rmHhBit8 = (phase >>> 8) & 1;
                if ((chip.rhy & 0x20) != 0) {
                    int rmXor = (chip.rmHhBit2 ^ chip.rmHhBit7)
                            | (chip.rmHhBit3 ^ chip.rmTcBit5)
                            | (chip.rmTcBit3 ^ chip.rmTcBit5);
                    slot.pgPhaseOut = rmXor << 9;
                    if ((rmXor ^ (int) (n & 1L)) != 0) {
                        slot.pgPhaseOut |= 0xd0;
                    } else {
                        slot.pgPhaseOut |= 0x34;
                    }
                }
            }
            case 16 -> { // sd
                if ((chip.rhy & 0x20) != 0) {
                    slot.pgPhaseOut = (chip.rmHhBit8 << 9)
                            | ((chip.rmHhBit8 ^ (int) (n & 1L)) << 8);
                }
            }
            case 17 -> { // tc
                if ((chip.rhy & 0x20) != 0) {
                    chip.rmTcBit3 = (phase >>> 3) & 1;
                    chip.rmTcBit5 = (phase >>> 5) & 1;
                    int rmXor = (chip.rmHhBit2 ^ chip.rmHhBit7)
                            | (chip.rmHhBit3 ^ chip.rmTcBit5)
                            | (chip.rmTcBit3 ^ chip.rmTcBit5);
                    slot.pgPhaseOut = (rmXor << 9) | 0x80;
                }
            }
            default -> { }
        }
        long nBit = ((n >>> 14) ^ n) & 0x01L;
        chip.noise = ((n >>> 1) | (nBit << 22)) & 0xFFFFFFFFL;
    }

    private static int getMod(Opl3Slot slot) {
        return switch (slot.modSourceKind) {
            case MOD_SELF_FB -> slot.fbmod;
            case MOD_SLOT_OUT -> slot.modSlot.out;
            default -> 0;
        };
    }

    private static void slotGenerate(Opl3Slot slot) {
        int phase = (slot.pgPhaseOut + getMod(slot)) & 0xFFFF;
        int envelope = slot.egOut;
        int wfData = OplWfRom.LOGSIN_WF[slot.regWf][phase & 0x3ff];
        int neg = (((short) wfData) >> 15) & 0xFFFF;
        int level = (wfData & 0x7fff) + (envelope << 3);
        if (level > 0x1fff) {
            level = 0x1fff;
        }
        slot.out = (short) ((EXP_ROM[level & 0xff] >>> (level >>> 8)) ^ neg);
    }

    private static void slotGenerateSilent(Opl3Slot slot) {
        int phase = (slot.pgPhaseOut + getMod(slot)) & 0xFFFF;
        int wfData = OplWfRom.LOGSIN_WF[slot.regWf][phase & 0x3ff];
        slot.out = (short) (((short) wfData) >> 15);
    }

    private static void slotCalcFB(Opl3Slot slot) {
        if (slot.channel.fb != 0) {
            slot.fbmod = (short) ((slot.prout + slot.out) >> (0x09 - slot.channel.fb));
        } else {
            slot.fbmod = 0;
        }
        slot.prout = slot.out;
    }

    private static void slotWrite20(Opl3Slot slot, int data) {
        slot.useTremolo = ((data >>> 7) & 0x01) != 0;
        slot.regVib = (data >>> 6) & 0x01;
        slot.regType = (data >>> 5) & 0x01;
        slot.egRates[2] = slot.regType != 0 ? 0 : slot.regRr;
        slot.regKsr = (data >>> 4) & 0x01;
        slot.regMult = data & 0x0f;
        envelopeUpdateRate(slot);
        phaseUpdateInc(slot);
    }

    private static void slotWrite40(Opl3Slot slot, int data) {
        slot.regKsl = (data >>> 6) & 0x03;
        slot.regTl = data & 0x3f;
        envelopeUpdateKSL(slot);
    }

    private static void slotWrite60(Opl3Slot slot, int data) {
        slot.regAr = (data >>> 4) & 0x0f;
        slot.regDr = data & 0x0f;
        slot.egRates[0] = slot.regAr;
        slot.egRates[1] = slot.regDr;
        envelopeUpdateRate(slot);
    }

    private static void slotWrite80(Opl3Slot slot, int data) {
        slot.regSl = (data >>> 4) & 0x0f;
        if (slot.regSl == 0x0f) {
            slot.regSl = 0x1f;
        }
        slot.regRr = data & 0x0f;
        slot.egRates[2] = slot.regType != 0 ? 0 : slot.regRr;
        slot.egRates[3] = slot.regRr;
        envelopeUpdateRate(slot);
    }

    private static void slotWriteE0(Opl3Slot slot, int data) {
        slot.regWf = data & 0x07;
        if (slot.chip.newm == 0) {
            slot.regWf &= 0x03;
        }
    }

    private static void setModSlot(Opl3Slot target, Opl3Slot source) {
        if (source == null) {
            target.modSourceKind = MOD_ZERO;
            target.modSlot = null;
        } else {
            target.modSourceKind = MOD_SLOT_OUT;
            target.modSlot = source;
        }
    }

    private static void setModSelfFB(Opl3Slot target) {
        target.modSourceKind = MOD_SELF_FB;
        target.modSlot = target;
    }

    private static void channelSetupAlg(Opl3Channel channel) {
        if (channel.chtype == CH_DRUM) {
            if (channel.chNum == 7 || channel.chNum == 8) {
                setModSlot(channel.slotz[0], null);
                setModSlot(channel.slotz[1], null);
                return;
            }
            switch (channel.alg & 0x01) {
                case 0x00 -> {
                    setModSelfFB(channel.slotz[0]);
                    setModSlot(channel.slotz[1], channel.slotz[0]);
                }
                case 0x01 -> {
                    setModSelfFB(channel.slotz[0]);
                    setModSlot(channel.slotz[1], null);
                }
            }
            return;
        }
        if ((channel.alg & 0x08) != 0) {
            return;
        }
        if ((channel.alg & 0x04) != 0) {
            channel.pair.outSlots[0] = null;
            channel.pair.outSlots[1] = null;
            channel.pair.outSlots[2] = null;
            channel.pair.outSlots[3] = null;
            channel.pair.outCnt = 0;
            switch (channel.alg & 0x03) {
                case 0x00 -> {
                    setModSelfFB(channel.pair.slotz[0]);
                    setModSlot(channel.pair.slotz[1], channel.pair.slotz[0]);
                    setModSlot(channel.slotz[0], channel.pair.slotz[1]);
                    setModSlot(channel.slotz[1], channel.slotz[0]);
                    channel.outSlots[0] = channel.slotz[1];
                    channel.outSlots[1] = null;
                    channel.outSlots[2] = null;
                    channel.outSlots[3] = null;
                    channel.outCnt = 1;
                }
                case 0x01 -> {
                    setModSelfFB(channel.pair.slotz[0]);
                    setModSlot(channel.pair.slotz[1], channel.pair.slotz[0]);
                    setModSlot(channel.slotz[0], null);
                    setModSlot(channel.slotz[1], channel.slotz[0]);
                    channel.outSlots[0] = channel.pair.slotz[1];
                    channel.outSlots[1] = channel.slotz[1];
                    channel.outSlots[2] = null;
                    channel.outSlots[3] = null;
                    channel.outCnt = 2;
                }
                case 0x02 -> {
                    setModSelfFB(channel.pair.slotz[0]);
                    setModSlot(channel.pair.slotz[1], null);
                    setModSlot(channel.slotz[0], channel.pair.slotz[1]);
                    setModSlot(channel.slotz[1], channel.slotz[0]);
                    channel.outSlots[0] = channel.pair.slotz[0];
                    channel.outSlots[1] = channel.slotz[1];
                    channel.outSlots[2] = null;
                    channel.outSlots[3] = null;
                    channel.outCnt = 2;
                }
                case 0x03 -> {
                    setModSelfFB(channel.pair.slotz[0]);
                    setModSlot(channel.pair.slotz[1], null);
                    setModSlot(channel.slotz[0], channel.pair.slotz[1]);
                    setModSlot(channel.slotz[1], null);
                    channel.outSlots[0] = channel.pair.slotz[0];
                    channel.outSlots[1] = channel.slotz[0];
                    channel.outSlots[2] = channel.slotz[1];
                    channel.outSlots[3] = null;
                    channel.outCnt = 3;
                }
            }
        } else {
            switch (channel.alg & 0x01) {
                case 0x00 -> {
                    setModSelfFB(channel.slotz[0]);
                    setModSlot(channel.slotz[1], channel.slotz[0]);
                    channel.outSlots[0] = channel.slotz[1];
                    channel.outSlots[1] = null;
                    channel.outSlots[2] = null;
                    channel.outSlots[3] = null;
                    channel.outCnt = 1;
                }
                case 0x01 -> {
                    setModSelfFB(channel.slotz[0]);
                    setModSlot(channel.slotz[1], null);
                    channel.outSlots[0] = channel.slotz[0];
                    channel.outSlots[1] = channel.slotz[1];
                    channel.outSlots[2] = null;
                    channel.outSlots[3] = null;
                    channel.outCnt = 2;
                }
            }
        }
    }

    private static void channelUpdateAlg(Opl3Channel channel) {
        channel.alg = channel.con;
        if (channel.chip.newm != 0) {
            if (channel.chtype == CH_4OP) {
                channel.pair.alg = 0x04 | (channel.con << 1) | channel.pair.con;
                channel.alg = 0x08;
                channelSetupAlg(channel.pair);
            } else if (channel.chtype == CH_4OP2) {
                channel.alg = 0x04 | (channel.pair.con << 1) | channel.con;
                channel.pair.alg = 0x08;
                channelSetupAlg(channel);
            } else {
                channelSetupAlg(channel);
            }
        } else {
            channelSetupAlg(channel);
        }
    }

    private static void channelUpdateRhythm(NukedOPL3 chip, int data) {
        chip.rhy = data & 0x3f;
        if ((chip.rhy & 0x20) != 0) {
            Opl3Channel channel6 = chip.channels[6];
            Opl3Channel channel7 = chip.channels[7];
            Opl3Channel channel8 = chip.channels[8];
            channel6.outSlots[0] = channel6.slotz[1];
            channel6.outSlots[1] = channel6.slotz[1];
            channel6.outSlots[2] = null;
            channel6.outSlots[3] = null;
            channel6.outCnt = 2;
            channel7.outSlots[0] = channel7.slotz[0];
            channel7.outSlots[1] = channel7.slotz[0];
            channel7.outSlots[2] = channel7.slotz[1];
            channel7.outSlots[3] = channel7.slotz[1];
            channel7.outCnt = 4;
            channel8.outSlots[0] = channel8.slotz[0];
            channel8.outSlots[1] = channel8.slotz[0];
            channel8.outSlots[2] = channel8.slotz[1];
            channel8.outSlots[3] = channel8.slotz[1];
            channel8.outCnt = 4;
            for (int chnum = 6; chnum < 9; chnum++) {
                chip.channels[chnum].chtype = CH_DRUM;
            }
            channelSetupAlg(channel6);
            channelSetupAlg(channel7);
            channelSetupAlg(channel8);
            if ((chip.rhy & 0x01) != 0) envelopeKeyOn(channel7.slotz[0], EGK_DRUM);
            else envelopeKeyOff(channel7.slotz[0], EGK_DRUM);
            if ((chip.rhy & 0x02) != 0) envelopeKeyOn(channel8.slotz[1], EGK_DRUM);
            else envelopeKeyOff(channel8.slotz[1], EGK_DRUM);
            if ((chip.rhy & 0x04) != 0) envelopeKeyOn(channel8.slotz[0], EGK_DRUM);
            else envelopeKeyOff(channel8.slotz[0], EGK_DRUM);
            if ((chip.rhy & 0x08) != 0) envelopeKeyOn(channel7.slotz[1], EGK_DRUM);
            else envelopeKeyOff(channel7.slotz[1], EGK_DRUM);
            if ((chip.rhy & 0x10) != 0) {
                envelopeKeyOn(channel6.slotz[0], EGK_DRUM);
                envelopeKeyOn(channel6.slotz[1], EGK_DRUM);
            } else {
                envelopeKeyOff(channel6.slotz[0], EGK_DRUM);
                envelopeKeyOff(channel6.slotz[1], EGK_DRUM);
            }
        } else {
            for (int chnum = 6; chnum < 9; chnum++) {
                chip.channels[chnum].chtype = CH_2OP;
                channelSetupAlg(chip.channels[chnum]);
                envelopeKeyOff(chip.channels[chnum].slotz[0], EGK_DRUM);
                envelopeKeyOff(chip.channels[chnum].slotz[1], EGK_DRUM);
            }
        }
    }

    private static void channelWriteA0(Opl3Channel channel, int data) {
        if (channel.chip.newm != 0 && channel.chtype == CH_4OP2) {
            return;
        }
        channel.fNum = (channel.fNum & 0x300) | data;
        channel.ksv = (channel.block << 1) | ((channel.fNum >>> (0x09 - channel.chip.nts)) & 0x01);
        envelopeUpdateKSL(channel.slotz[0]);
        envelopeUpdateKSL(channel.slotz[1]);
        envelopeUpdateRate(channel.slotz[0]);
        envelopeUpdateRate(channel.slotz[1]);
        phaseUpdateInc(channel.slotz[0]);
        phaseUpdateInc(channel.slotz[1]);
        if (channel.chip.newm != 0 && channel.chtype == CH_4OP) {
            channel.pair.fNum = channel.fNum;
            channel.pair.ksv = channel.ksv;
            envelopeUpdateKSL(channel.pair.slotz[0]);
            envelopeUpdateKSL(channel.pair.slotz[1]);
            envelopeUpdateRate(channel.pair.slotz[0]);
            envelopeUpdateRate(channel.pair.slotz[1]);
            phaseUpdateInc(channel.pair.slotz[0]);
            phaseUpdateInc(channel.pair.slotz[1]);
        }
    }

    private static void channelWriteB0(Opl3Channel channel, int data) {
        if (channel.chip.newm != 0 && channel.chtype == CH_4OP2) {
            return;
        }
        channel.fNum = (channel.fNum & 0xff) | ((data & 0x03) << 8);
        channel.block = (data >>> 2) & 0x07;
        channel.ksv = (channel.block << 1) | ((channel.fNum >>> (0x09 - channel.chip.nts)) & 0x01);
        envelopeUpdateKSL(channel.slotz[0]);
        envelopeUpdateKSL(channel.slotz[1]);
        envelopeUpdateRate(channel.slotz[0]);
        envelopeUpdateRate(channel.slotz[1]);
        phaseUpdateInc(channel.slotz[0]);
        phaseUpdateInc(channel.slotz[1]);
        if (channel.chip.newm != 0 && channel.chtype == CH_4OP) {
            channel.pair.fNum = channel.fNum;
            channel.pair.block = channel.block;
            channel.pair.ksv = channel.ksv;
            envelopeUpdateKSL(channel.pair.slotz[0]);
            envelopeUpdateKSL(channel.pair.slotz[1]);
            envelopeUpdateRate(channel.pair.slotz[0]);
            envelopeUpdateRate(channel.pair.slotz[1]);
            phaseUpdateInc(channel.pair.slotz[0]);
            phaseUpdateInc(channel.pair.slotz[1]);
        }
    }

    private static void channelWriteC0(Opl3Channel channel, int data) {
        channel.fb = (data & 0x0e) >>> 1;
        channel.con = data & 0x01;
        channelUpdateAlg(channel);
        if (channel.chip.newm != 0) {
            channel.cha = ((data >>> 4) & 0x01) != 0 ? 0xffff : 0;
            channel.chb = ((data >>> 5) & 0x01) != 0 ? 0xffff : 0;
            channel.chc = ((data >>> 6) & 0x01) != 0 ? 0xffff : 0;
            channel.chd = ((data >>> 7) & 0x01) != 0 ? 0xffff : 0;
        } else {
            channel.cha = channel.chb = 0xffff;
            channel.chc = channel.chd = 0;
        }
    }

    private static void channelKeyOn(Opl3Channel channel) {
        if (channel.chip.newm != 0) {
            if (channel.chtype == CH_4OP) {
                envelopeKeyOn(channel.slotz[0], EGK_NORM);
                envelopeKeyOn(channel.slotz[1], EGK_NORM);
                envelopeKeyOn(channel.pair.slotz[0], EGK_NORM);
                envelopeKeyOn(channel.pair.slotz[1], EGK_NORM);
            } else if (channel.chtype == CH_2OP || channel.chtype == CH_DRUM) {
                envelopeKeyOn(channel.slotz[0], EGK_NORM);
                envelopeKeyOn(channel.slotz[1], EGK_NORM);
            }
        } else {
            envelopeKeyOn(channel.slotz[0], EGK_NORM);
            envelopeKeyOn(channel.slotz[1], EGK_NORM);
        }
    }

    private static void channelKeyOff(Opl3Channel channel) {
        if (channel.chip.newm != 0) {
            if (channel.chtype == CH_4OP) {
                envelopeKeyOff(channel.slotz[0], EGK_NORM);
                envelopeKeyOff(channel.slotz[1], EGK_NORM);
                envelopeKeyOff(channel.pair.slotz[0], EGK_NORM);
                envelopeKeyOff(channel.pair.slotz[1], EGK_NORM);
            } else if (channel.chtype == CH_2OP || channel.chtype == CH_DRUM) {
                envelopeKeyOff(channel.slotz[0], EGK_NORM);
                envelopeKeyOff(channel.slotz[1], EGK_NORM);
            }
        } else {
            envelopeKeyOff(channel.slotz[0], EGK_NORM);
            envelopeKeyOff(channel.slotz[1], EGK_NORM);
        }
    }

    private static void channelSet4Op(NukedOPL3 chip, int data) {
        for (int bit = 0; bit < 6; bit++) {
            int chnum = bit;
            if (bit >= 3) {
                chnum += 6;
            }
            if (((data >>> bit) & 0x01) != 0) {
                chip.channels[chnum].chtype = CH_4OP;
                chip.channels[chnum + 3].chtype = CH_4OP2;
                channelUpdateAlg(chip.channels[chnum]);
            } else {
                chip.channels[chnum].chtype = CH_2OP;
                chip.channels[chnum + 3].chtype = CH_2OP;
                channelUpdateAlg(chip.channels[chnum]);
                channelUpdateAlg(chip.channels[chnum + 3]);
            }
        }
    }

    private static short clipSample(int sample) {
        if (sample > 32767) return 32767;
        if (sample < -32768) return -32768;
        return (short) sample;
    }

    private static void processSlot(Opl3Slot slot) {
        if (slot.key == 0 && slot.egRout == 0x1ff
                && slot.slotNum != 13 && slot.slotNum != 16 && slot.slotNum != 17) {
            NukedOPL3 chip = slot.chip;
            long n = chip.noise;
            long nBit = ((n >>> 14) ^ n) & 0x01L;

            if (slot.channel.fb == 0 && slot.pgInc == 0 && slot.out == 0
                    && getMod(slot) == 0 && slot.egTlKsl == 0 && !slot.useTremolo
                    && slot.pgPhase == 0 && slot.regVib == 0 && slot.regWf == 0) {
                slot.fbmod = 0;
                slot.prout = 0;
                slot.egOut = 0x1ff;
                slot.pgReset = 0;
                slot.egGen = EG_RELEASE;
                slot.pgPhaseOut = 0;
                chip.noise = ((n >>> 1) | (nBit << 22)) & 0xFFFFFFFFL;
                return;
            }

            slotCalcFB(slot);
            slot.egOut = (slot.egRout + slot.egTlKsl + (slot.useTremolo ? chip.tremolo : 0)) & 0xFFFF;
            slot.pgReset = 0;
            slot.egGen = EG_RELEASE;

            long phaseinc;
            if (slot.regVib != 0) {
                int fNum = slot.channel.fNum;
                int range = (fNum >>> 7) & 7;
                int vibpos = chip.vibpos;
                if ((vibpos & 3) == 0) {
                    range = 0;
                } else if ((vibpos & 1) != 0) {
                    range >>>= 1;
                }
                range >>>= chip.vibshift;
                if ((vibpos & 4) != 0) {
                    range = -range;
                }
                fNum = (fNum + range) & 0xFFFF;
                phaseinc = ((((long) fNum << slot.channel.block) >>> 1) * MT[slot.regMult] >>> 1) & 0xFFFFFFFFL;
            } else {
                phaseinc = slot.pgInc;
            }

            int phase = (int) ((slot.pgPhase >>> 9) & 0xFFFFL);
            slot.pgPhase = (slot.pgPhase + phaseinc) & 0xFFFFFFFFL;
            slot.pgPhaseOut = phase;
            chip.noise = ((n >>> 1) | (nBit << 22)) & 0xFFFFFFFFL;

            slotGenerateSilent(slot);
            return;
        }

        if (slot.egGen == EG_SUSTAIN && slot.key != 0 && slot.egRates[EG_SUSTAIN] == 0) {
            slotCalcFB(slot);
            slot.egOut = (slot.egRout + slot.egTlKsl + (slot.useTremolo ? slot.chip.tremolo : 0)) & 0xFFFF;
            slot.pgReset = 0;
            if ((slot.egRout & 0x1f8) == 0x1f8) {
                slot.egRout = 0x1ff;
            }

            if (slot.regVib == 0 && slot.slotNum != 13 && slot.slotNum != 16 && slot.slotNum != 17) {
                NukedOPL3 chip = slot.chip;
                long n = chip.noise;
                long nBit = ((n >>> 14) ^ n) & 0x01L;
                int phase = (int) ((slot.pgPhase >>> 9) & 0xFFFFL);
                slot.pgPhase = (slot.pgPhase + slot.pgInc) & 0xFFFFFFFFL;
                slot.pgPhaseOut = phase;
                chip.noise = ((n >>> 1) | (nBit << 22)) & 0xFFFFFFFFL;
            } else {
                phaseGenerate(slot);
            }

            slotGenerate(slot);
            return;
        }

        slotCalcFB(slot);
        envelopeCalc(slot);
        phaseGenerate(slot);
        slotGenerate(slot);
    }

    private void generate4Ch(short[] buf4) {
        buf4[1] = clipSample(mixbuff[1]);
        buf4[3] = clipSample(mixbuff[3]);

        for (int ii = 0; ii < 15; ii++) {
            processSlot(slots[ii]);
        }

        int mix0 = 0;
        int mix1 = 0;
        for (int ii = 0; ii < 18; ii++) {
            Opl3Channel channel = channels[ii];
            if (channel.outCnt == 0) continue;
            if ((channel.cha | channel.chc) == 0) continue;
            Opl3Slot[] out = channel.outSlots;
            int accm = out[0] != null ? out[0].out : 0;
            if (channel.outCnt > 1) {
                accm += out[1] != null ? out[1].out : 0;
                if (channel.outCnt > 2) {
                    accm += out[2] != null ? out[2].out : 0;
                    if (channel.outCnt > 3) {
                        accm += out[3] != null ? out[3].out : 0;
                    }
                }
            }
            short accm16 = (short) accm;
            mix0 += (short) (accm16 & channel.cha);
            mix1 += (short) (accm16 & channel.chc);
        }
        mixbuff[0] = mix0;
        mixbuff[2] = mix1;

        for (int ii = 15; ii < 18; ii++) {
            processSlot(slots[ii]);
        }

        buf4[0] = clipSample(mixbuff[0]);
        buf4[2] = clipSample(mixbuff[2]);

        for (int ii = 18; ii < 33; ii++) {
            processSlot(slots[ii]);
        }

        mix0 = 0;
        mix1 = 0;
        for (int ii = 0; ii < 18; ii++) {
            Opl3Channel channel = channels[ii];
            if (channel.outCnt == 0) continue;
            Opl3Slot[] out = channel.outSlots;
            int accm = out[0] != null ? out[0].out : 0;
            if (channel.outCnt > 1) {
                accm += out[1] != null ? out[1].out : 0;
                if (channel.outCnt > 2) {
                    accm += out[2] != null ? out[2].out : 0;
                    if (channel.outCnt > 3) {
                        accm += out[3] != null ? out[3].out : 0;
                    }
                }
            }
            short accm16 = (short) accm;
            mix0 += (short) (accm16 & channel.chb);
            mix1 += (short) (accm16 & channel.chd);
        }
        mixbuff[1] = mix0;
        mixbuff[3] = mix1;

        for (int ii = 33; ii < 36; ii++) {
            processSlot(slots[ii]);
        }

        int updateTremolo = tremoloDirty;
        if ((timer & 0x3f) == 0x3f) {
            tremolopos++;
            if (tremolopos == 210) {
                tremolopos = 0;
            }
            updateTremolo = 1;
        }
        if (updateTremolo != 0) {
            if (tremolopos < 105) {
                tremolo = tremolopos >>> tremoloshift;
            } else {
                tremolo = (210 - tremolopos) >>> tremoloshift;
            }
            tremoloDirty = 0;
        }

        if ((timer & 0x3ff) == 0x3ff) {
            vibpos = (vibpos + 1) & 7;
        }

        timer = (timer + 1) & 0xFFFF;

        if (egState != 0) {
            int egTimerLow = (int) (egTimer & 0x1fffL);
            if (egTimerLow == 0) {
                egAdd = 0;
            } else {
                int shift = Integer.numberOfTrailingZeros(egTimerLow);
                egAdd = shift + 1;
            }
            egTimerLo = (int) (egTimer & 0x3L);
        }

        if (egTimerRem != 0 || egState != 0) {
            if (egTimer == 0x0FFFFFFFFFL) {
                egTimer = 0;
                egTimerRem = 1;
            } else {
                egTimer++;
                egTimerRem = 0;
            }
        }

        egState ^= 1;

        while (true) {
            WriteBufEntry wb = writebuf[writebufCur];
            if (wb.time > writebufSamplecnt) {
                break;
            }
            if ((wb.reg & 0x200) == 0) {
                break;
            }
            wb.reg &= 0x1ff;
            writeReg(wb.reg, wb.data);
            writebufCur = (writebufCur + 1) % OPL_WRITEBUF_SIZE;
        }
        writebufSamplecnt++;
    }

    private final short[] tmp4 = new short[4];

    public void generate(short[] buf, int offset) {
        generate4Ch(tmp4);
        buf[offset] = tmp4[0];
        buf[offset + 1] = tmp4[1];
    }

    public void generateResampled(short[] buf, int offset) {
        while (samplecnt >= rateratio) {
            oldsamples[0] = samples[0];
            oldsamples[1] = samples[1];
            oldsamples[2] = samples[2];
            oldsamples[3] = samples[3];
            generate4Ch(samples);
            samplecnt -= rateratio;
        }
        buf[offset] = (short) ((oldsamples[0] * (rateratio - samplecnt) + samples[0] * samplecnt) / rateratio);
        buf[offset + 1] = (short) ((oldsamples[1] * (rateratio - samplecnt) + samples[1] * samplecnt) / rateratio);
        samplecnt += 1 << RSM_FRAC;
    }

    public void generateStream(short[] stereoOut, int offset, int numFrames) {
        for (int i = 0; i < numFrames; i++) {
            generateResampled(stereoOut, offset + i * 2);
        }
    }

    public void writeReg(int reg, int value) {
        int high = (reg >>> 8) & 0x01;
        int regm = reg & 0xff;
        int v = value & 0xff;
        switch (regm & 0xf0) {
            case 0x00 -> {
                if (high != 0) {
                    switch (regm & 0x0f) {
                        case 0x04 -> channelSet4Op(this, v);
                        case 0x05 -> newm = v & 0x01;
                    }
                } else {
                    if ((regm & 0x0f) == 0x08) {
                        nts = (v >>> 6) & 0x01;
                    }
                }
            }
            case 0x20, 0x30 -> {
                int s = AD_SLOT[regm & 0x1f];
                if (s >= 0) slotWrite20(slots[18 * high + s], v);
            }
            case 0x40, 0x50 -> {
                int s = AD_SLOT[regm & 0x1f];
                if (s >= 0) slotWrite40(slots[18 * high + s], v);
            }
            case 0x60, 0x70 -> {
                int s = AD_SLOT[regm & 0x1f];
                if (s >= 0) slotWrite60(slots[18 * high + s], v);
            }
            case 0x80, 0x90 -> {
                int s = AD_SLOT[regm & 0x1f];
                if (s >= 0) slotWrite80(slots[18 * high + s], v);
            }
            case 0xe0, 0xf0 -> {
                int s = AD_SLOT[regm & 0x1f];
                if (s >= 0) slotWriteE0(slots[18 * high + s], v);
            }
            case 0xa0 -> {
                if ((regm & 0x0f) < 9) {
                    channelWriteA0(channels[9 * high + (regm & 0x0f)], v);
                }
            }
            case 0xb0 -> {
                if (regm == 0xbd && high == 0) {
                    int tshift = (((v >>> 7) ^ 1) << 1) + 2;
                    if (tremoloshift != tshift) {
                        tremoloDirty = 1;
                    }
                    tremoloshift = tshift;
                    vibshift = ((v >>> 6) & 0x01) ^ 1;
                    channelUpdateRhythm(this, v);
                } else if ((regm & 0x0f) < 9) {
                    Opl3Channel ch = channels[9 * high + (regm & 0x0f)];
                    channelWriteB0(ch, v);
                    if ((v & 0x20) != 0) {
                        channelKeyOn(ch);
                    } else {
                        channelKeyOff(ch);
                    }
                }
            }
            case 0xc0 -> {
                if ((regm & 0x0f) < 9) {
                    channelWriteC0(channels[9 * high + (regm & 0x0f)], v);
                }
            }
        }
    }

    public void writeRegBuffered(int reg, int value) {
        WriteBufEntry wb = writebuf[writebufLast];
        if ((wb.reg & 0x200) != 0) {
            writeReg(wb.reg & 0x1ff, wb.data);
            writebufCur = (writebufLast + 1) % OPL_WRITEBUF_SIZE;
            writebufSamplecnt = wb.time;
        }
        wb.reg = (reg & 0x1ff) | 0x200;
        wb.data = value & 0xff;
        long time1 = writebufLasttime + OPL_WRITEBUF_DELAY;
        long time2 = writebufSamplecnt;
        if (time1 < time2) {
            time1 = time2;
        }
        wb.time = time1;
        writebufLasttime = time1;
        writebufLast = (writebufLast + 1) % OPL_WRITEBUF_SIZE;
    }
}
