package com.mbridge.msdk.playercommon.exoplayer2.source.chunk;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseMediaChunk extends MediaChunk {
    private int[] firstSampleIndices;
    private BaseMediaChunkOutput output;
    public final long seekTimeUs;

    public BaseMediaChunk(DataSource r13, DataSpec r14, Format r15, int r16, Object r17, long r18, long r20, long r22, long r24) {
        super(r13, r14, r15, r16, r17, r18, r20, r24);
        this.seekTimeUs = r22;
    }

    public final int getFirstSampleIndex(int r3) {
        return this.firstSampleIndices[r3];
    }

    protected final BaseMediaChunkOutput getOutput() {
        return this.output;
    }

    public void init(BaseMediaChunkOutput r3) {
        this.output = r3;
        this.firstSampleIndices = r3.getWriteIndices();
    }
}
