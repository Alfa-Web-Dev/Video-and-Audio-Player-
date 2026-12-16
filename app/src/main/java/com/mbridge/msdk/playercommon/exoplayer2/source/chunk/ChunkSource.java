package com.mbridge.msdk.playercommon.exoplayer2.source.chunk;

import com.mbridge.msdk.playercommon.exoplayer2.SeekParameters;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface ChunkSource {
    long getAdjustedSeekPositionUs(long r3, SeekParameters r4);

    void getNextChunk(MediaChunk r3, long r4, long r5, ChunkHolder r6);

    int getPreferredQueueSize(long r3, List<? extends MediaChunk> r4);

    void maybeThrowError() throws IOException;

    void onChunkLoadCompleted(Chunk r3);

    boolean onChunkLoadError(Chunk r3, boolean r4, Exception r5);
}
