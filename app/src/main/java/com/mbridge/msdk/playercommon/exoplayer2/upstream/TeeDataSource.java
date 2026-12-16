package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class TeeDataSource implements DataSource {
    private long bytesRemaining;
    private final DataSink dataSink;
    private boolean dataSinkNeedsClosing;
    private final DataSource upstream;

    public TeeDataSource(DataSource r3, DataSink r4) {
        this.upstream = (DataSource) Assertions.checkNotNull(r3);
        this.dataSink = (DataSink) Assertions.checkNotNull(r4);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public void close() throws IOException {
        this.upstream.close();     // Catch: Throwable -> L8
        if (this.dataSinkNeedsClosing == false) goto L15;
        this.dataSinkNeedsClosing = false;
        this.dataSink.close();
        return;
    L15:
        return;
    L8:
        th = move-exception;
        if (this.dataSinkNeedsClosing == false) goto L12;
        this.dataSinkNeedsClosing = false;
        this.dataSink.close();
    L12:
        throw th;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return this.upstream.getUri();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public long open(DataSpec r12) throws IOException {
        long r7 = this.upstream.open(r12);
        this.bytesRemaining = r7;
        if (r7 != 0) goto L6;
        return 0;
    L6:
        if (r12.length == (-1)) goto L8;
    L10:
        this.dataSinkNeedsClosing = true;
        this.dataSink.open(r12);
        return this.bytesRemaining;
    L8:
        if (r7 == (-1)) goto L10;
        r12 = new DataSpec(r12.uri, r12.absoluteStreamPosition, r12.position, r7, r12.key, r12.flags);
        goto L10
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public int read(byte[] r5, int r6, int r7) throws IOException {
        if (this.bytesRemaining != 0) goto L6;
        return -1;
    L6:
        int r8 = this.upstream.read(r5, r6, r7);
        if (r8 <= 0) goto L11;
        this.dataSink.write(r5, r6, r8);
        long r9 = this.bytesRemaining;
        if (r9 == (-1)) goto L11;
        this.bytesRemaining = r9 - ((long) r8);
    L11:
        return r8;
    }
}
