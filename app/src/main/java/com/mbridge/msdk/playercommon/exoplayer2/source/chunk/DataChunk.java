package com.mbridge.msdk.playercommon.exoplayer2.source.chunk;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public abstract class DataChunk extends Chunk {
    private static final int READ_GRANULARITY = 16384;
    private byte[] data;
    private int limit;
    private volatile boolean loadCanceled;

    public DataChunk(DataSource r12, DataSpec r13, int r14, Format r15, int r16, Object r17, byte[] r18) {
        super(r12, r13, r14, r15, r16, r17, -9223372036854775807L, -9223372036854775807L);
        this.data = r18;
    }

    private void maybeExpandData() {
        byte[] r3 = this.data;
        if (r3 != null) goto L7;
        this.data = new byte[16384];
        return;
    L7:
        if (r3.length >= (this.limit + 16384)) goto L10;
        this.data = Arrays.copyOf(r3, r3.length + 16384);
        return;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.chunk.Chunk
    public long bytesLoaded() {
        return this.limit;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.Loader.Loadable
    public final void cancelLoad() {
        this.loadCanceled = true;
    }

    protected abstract void consume(byte[] r3, int r4) throws IOException;

    public byte[] getDataHolder() {
        return this.data;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.Loader.Loadable
    public final void load() throws IOException, InterruptedException {
        this.dataSource.open(this.dataSpec);     // Catch: Throwable -> L10
        int r3 = 0;
        this.limit = 0;     // Catch: Throwable -> L10
    L4:
        if (r3 == (-1)) goto L13;
        if (this.loadCanceled == true) goto L13;
        maybeExpandData();     // Catch: Throwable -> L10
        r3 = this.dataSource.read(this.data, this.limit, 16384);     // Catch: Throwable -> L10
        if (r3 == (-1)) goto L4;
        this.limit += r3;     // Catch: Throwable -> L10
    L13:
        if (this.loadCanceled == true) goto L15;
        consume(this.data, this.limit);     // Catch: Throwable -> L10
    L15:
        Util.closeQuietly(this.dataSource);
        return;
    L10:
        th = move-exception;
        Util.closeQuietly(this.dataSource);
        throw th;
    }
}
