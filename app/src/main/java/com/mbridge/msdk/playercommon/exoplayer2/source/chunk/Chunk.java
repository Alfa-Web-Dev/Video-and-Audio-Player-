package com.mbridge.msdk.playercommon.exoplayer2.source.chunk;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.Loader;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Chunk implements Loader.Loadable {
    protected final DataSource dataSource;
    public final DataSpec dataSpec;
    public final long endTimeUs;
    public final long startTimeUs;
    public final Format trackFormat;

    @Nullable
    public final Object trackSelectionData;
    public final int trackSelectionReason;
    public final int type;

    public Chunk(DataSource r3, DataSpec r4, int r5, Format r6, int r7, @Nullable Object r8, long r9, long r10) {
        this.dataSource = (DataSource) Assertions.checkNotNull(r3);
        this.dataSpec = (DataSpec) Assertions.checkNotNull(r4);
        this.type = r5;
        this.trackFormat = r6;
        this.trackSelectionReason = r7;
        this.trackSelectionData = r8;
        this.startTimeUs = r9;
        this.endTimeUs = r10;
    }

    public abstract long bytesLoaded();

    public final long getDurationUs() {
        return this.endTimeUs - this.startTimeUs;
    }
}
