package com.mbridge.msdk.playercommon.exoplayer2.extractor.wav;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekPoint;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
final class WavHeader implements SeekMap {
    private final int averageBytesPerSecond;
    private final int bitsPerSample;
    private final int blockAlignment;
    private long dataSize;
    private long dataStartPosition;
    private final int encoding;
    private final int numChannels;
    private final int sampleRateHz;

    public WavHeader(int r3, int r4, int r5, int r6, int r7, int r8) {
        this.numChannels = r3;
        this.sampleRateHz = r4;
        this.averageBytesPerSecond = r5;
        this.blockAlignment = r6;
        this.bitsPerSample = r7;
        this.encoding = r8;
    }

    public int getBitrate() {
        return (this.sampleRateHz * this.bitsPerSample) * this.numChannels;
    }

    public int getBytesPerFrame() {
        return this.blockAlignment;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
        return ((this.dataSize / ((long) this.blockAlignment)) * 1000000) / ((long) this.sampleRateHz);
    }

    public int getEncoding() {
        return this.encoding;
    }

    public int getNumChannels() {
        return this.numChannels;
    }

    public int getSampleRateHz() {
        return this.sampleRateHz;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long r11) {
        long r3 = (((long) this.averageBytesPerSecond) * r11) / 1000000;
        long r4 = this.blockAlignment;
        long r5 = Util.constrainValue((r3 / r4) * r4, 0, this.dataSize - r4);
        long r6 = this.dataStartPosition + r5;
        long r7 = getTimeUs(r6);
        SeekPoint r8 = new SeekPoint(r7, r6);
        if (r7 >= r11) goto L10;
        long r12 = this.dataSize;
        long r9 = this.blockAlignment;
        if (r5 == (r12 - r9)) goto L10;
        long r10 = r6 + r9;
        return new SeekMap.SeekPoints(r8, new SeekPoint(getTimeUs(r10), r10));
    L10:
        return new SeekMap.SeekPoints(r8);
    }

    public long getTimeUs(long r3) {
        return (Math.max(0, r3 - this.dataStartPosition) * 1000000) / ((long) this.averageBytesPerSecond);
    }

    public boolean hasDataBounds() {
        if (this.dataStartPosition != 0) goto L5;
        return false;
    L5:
        if (this.dataSize == 0) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }

    public void setDataBounds(long r3, long r4) {
        this.dataStartPosition = r3;
        this.dataSize = r4;
    }
}
