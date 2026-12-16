package com.mbridge.msdk.playercommon.exoplayer2.source.chunk;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MediaChunk extends Chunk {
    public final long chunkIndex;

    public MediaChunk(DataSource r12, DataSpec r13, Format r14, int r15, Object r16, long r17, long r19, long r21) {
        super(r12, r13, 1, r14, r15, r16, r17, r19);
        Assertions.checkNotNull(r14);
        this.chunkIndex = r21;
    }

    public long getNextChunkIndex() {
        long r3 = this.chunkIndex;
        if (r3 != (-1)) goto L5;
        return -1;
    L5:
        return r3 + 1;
    }

    public abstract boolean isLoadCompleted();
}
