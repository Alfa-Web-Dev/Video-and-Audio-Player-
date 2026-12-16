package com.mbridge.msdk.playercommon.exoplayer2.source.chunk;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.DummyTrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.source.SampleQueue;

/* JADX INFO: loaded from: classes5.dex */
public final class BaseMediaChunkOutput implements ChunkExtractorWrapper.TrackOutputProvider {
    private static final String TAG = "BaseMediaChunkOutput";
    private final SampleQueue[] sampleQueues;
    private final int[] trackTypes;

    public BaseMediaChunkOutput(int[] r3, SampleQueue[] r4) {
        this.trackTypes = r3;
        this.sampleQueues = r4;
    }

    public int[] getWriteIndices() {
        int[] r3 = new int[this.sampleQueues.length];
        int r4 = 0;
    L3:
        SampleQueue[] r5 = this.sampleQueues;
        if (r4 >= r5.length) goto L9;
        SampleQueue r6 = r5[r4];
        if (r6 == null) goto L8;
        r3[r4] = r6.getWriteIndex();
    L8:
        r4 = r4 + 1;
        goto L3
    L9:
        return r3;
    }

    public void setSampleOffsetUs(long r5) {
        SampleQueue[] r3 = this.sampleQueues;
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L8;
        SampleQueue r7 = r3[r6];
        if (r7 == null) goto L7;
        r7.setSampleOffsetUs(r5);
    L7:
        r6 = r6 + 1;
        goto L3
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkExtractorWrapper.TrackOutputProvider
    public TrackOutput track(int r3, int r4) {
        int r5 = 0;
    L3:
        int[] r6 = this.trackTypes;
        if (r5 >= r6.length) goto L10;
        if (r4 == r6[r5]) goto L8;
        r5 = r5 + 1;
        goto L3
    L8:
        return this.sampleQueues[r5];
    L10:
        Log.e(TAG, "Unmatched track of type: " + r4);
        return new DummyTrackOutput();
    }
}
