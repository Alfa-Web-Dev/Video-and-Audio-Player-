package com.mbridge.msdk.playercommon.exoplayer2.util;

import androidx.media3.muxer.MuxerUtil;

/* JADX INFO: loaded from: classes5.dex */
public final class FlacStreamInfo {
    public final int bitsPerSample;
    public final int channels;
    public final int maxBlockSize;
    public final int maxFrameSize;
    public final int minBlockSize;
    public final int minFrameSize;
    public final int sampleRate;
    public final long totalSamples;

    public FlacStreamInfo(byte[] r5, int r6) {
        ParsableBitArray r3 = new ParsableBitArray(r5);
        r3.setPosition(r6 * 8);
        this.minBlockSize = r3.readBits(16);
        this.maxBlockSize = r3.readBits(16);
        this.minFrameSize = r3.readBits(24);
        this.maxFrameSize = r3.readBits(24);
        this.sampleRate = r3.readBits(20);
        this.channels = r3.readBits(3) + 1;
        this.bitsPerSample = r3.readBits(5) + 1;
        this.totalSamples = ((((long) r3.readBits(4)) & 15) << 32) | (((long) r3.readBits(32)) & MuxerUtil.UNSIGNED_INT_MAX_VALUE);
    }

    public int bitRate() {
        return this.bitsPerSample * this.sampleRate;
    }

    public long durationUs() {
        return (this.totalSamples * 1000000) / ((long) this.sampleRate);
    }

    public long getApproxBytesPerFrame() {
        int r3 = this.maxFrameSize;
        if (r3 <= 0) goto L7;
        long r4 = (((long) r3) + ((long) this.minFrameSize)) / 2;
        long r5 = 1;
    L6:
        return r4 + r5;
    L7:
        int r6 = this.minBlockSize;
        if (r6 != this.maxBlockSize) goto L11;
        if (r6 <= 0) goto L11;
        long r7 = r6;
    L12:
        r4 = ((r7 * ((long) this.channels)) * ((long) this.bitsPerSample)) / 8;
        r5 = 64;
    L11:
        r7 = 4096;
        goto L12
    }

    public long getSampleIndex(long r9) {
        return Util.constrainValue((r9 * ((long) this.sampleRate)) / 1000000, 0, this.totalSamples - 1);
    }

    public int maxDecodedFrameSize() {
        return (this.maxBlockSize * this.channels) * (this.bitsPerSample / 8);
    }

    public FlacStreamInfo(int r3, int r4, int r5, int r6, int r7, int r8, int r9, long r10) {
        this.minBlockSize = r3;
        this.maxBlockSize = r4;
        this.minFrameSize = r5;
        this.maxFrameSize = r6;
        this.sampleRate = r7;
        this.channels = r8;
        this.bitsPerSample = r9;
        this.totalSamples = r10;
    }
}
