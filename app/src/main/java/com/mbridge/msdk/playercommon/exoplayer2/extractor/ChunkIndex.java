package com.mbridge.msdk.playercommon.exoplayer2.extractor;

import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class ChunkIndex implements SeekMap {
    private final long durationUs;
    public final long[] durationsUs;
    public final int length;
    public final long[] offsets;
    public final int[] sizes;
    public final long[] timesUs;

    public ChunkIndex(int[] r3, long[] r4, long[] r5, long[] r6) {
        this.sizes = r3;
        this.offsets = r4;
        this.durationsUs = r5;
        this.timesUs = r6;
        int r7 = r3.length;
        this.length = r7;
        if (r7 <= 0) goto L6;
        int r8 = r7 - 1;
        this.durationUs = r5[r8] + r6[r8];
        return;
    L6:
        this.durationUs = 0;
    }

    public int getChunkIndex(long r3) {
        return Util.binarySearchFloor(this.timesUs, r3, true, true);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
        return this.durationUs;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long r8) {
        int r3 = getChunkIndex(r8);
        SeekPoint r4 = new SeekPoint(this.timesUs[r3], this.offsets[r3]);
        if (r4.timeUs >= r8) goto L10;
        if (r3 == (this.length - 1)) goto L10;
        int r5 = r3 + 1;
        return new SeekMap.SeekPoints(r4, new SeekPoint(this.timesUs[r5], this.offsets[r5]));
    L10:
        return new SeekMap.SeekPoints(r4);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }

    public String toString() {
        return "ChunkIndex(length=" + this.length + ", sizes=" + Arrays.toString(this.sizes) + ", offsets=" + Arrays.toString(this.offsets) + ", timeUs=" + Arrays.toString(this.timesUs) + ", durationsUs=" + Arrays.toString(this.durationsUs) + ")";
    }
}
