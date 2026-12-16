package com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4;

import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
final class TrackSampleTable {
    public final long durationUs;
    public final int[] flags;
    public final int maximumSize;
    public final long[] offsets;
    public final int sampleCount;
    public final int[] sizes;
    public final long[] timestampsUs;
    public final Track track;

    public TrackSampleTable(Track r5, long[] r6, int[] r7, int r8, long[] r9, int[] r10, long r11) {
        boolean r3 = false;
        if (r7.length != r9.length) goto L5;
        boolean r4 = true;
    L6:
        Assertions.checkArgument(r4);
        if (r6.length != r9.length) goto L9;
        boolean r12 = true;
    L10:
        Assertions.checkArgument(r12);
        if (r10.length != r9.length) goto L13;
        r3 = true;
    L13:
        Assertions.checkArgument(r3);
        this.track = r5;
        this.offsets = r6;
        this.sizes = r7;
        this.maximumSize = r8;
        this.timestampsUs = r9;
        this.flags = r10;
        this.durationUs = r11;
        this.sampleCount = r6.length;
        return;
    L9:
        r12 = false;
        goto L10
    L5:
        r4 = false;
        goto L6
    }

    public int getIndexOfEarlierOrEqualSynchronizationSample(long r4) {
        int r5 = Util.binarySearchFloor(this.timestampsUs, r4, true, false);
    L3:
        if (r5 < 0) goto L8;
        if ((this.flags[r5] & 1) != 0) goto L6;
        r5 = r5 - 1;
        goto L3
    L6:
        return r5;
    L8:
        return -1;
    }

    public int getIndexOfLaterOrEqualSynchronizationSample(long r4) {
        int r5 = Util.binarySearchCeil(this.timestampsUs, r4, true, false);
    L4:
        if (r5 >= this.timestampsUs.length) goto L9;
        if ((this.flags[r5] & 1) != 0) goto L7;
        r5 = r5 + 1;
        goto L4
    L7:
        return r5;
    L9:
        return -1;
    }
}
