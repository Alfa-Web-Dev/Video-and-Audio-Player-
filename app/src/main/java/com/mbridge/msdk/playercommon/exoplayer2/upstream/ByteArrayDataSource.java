package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class ByteArrayDataSource implements DataSource {
    private int bytesRemaining;
    private final byte[] data;
    private int readPosition;
    private Uri uri;

    public ByteArrayDataSource(byte[] r3) {
        Assertions.checkNotNull(r3);
        if (r3.length <= 0) goto L5;
        boolean r4 = true;
    L6:
        Assertions.checkArgument(r4);
        this.data = r3;
        return;
    L5:
        r4 = false;
        goto L6
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public void close() throws IOException {
        this.uri = null;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return this.uri;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public long open(DataSpec r8) throws IOException {
        this.uri = r8.uri;
        long r3 = r8.position;
        int r4 = (int) r3;
        this.readPosition = r4;
        long r5 = r8.length;
        if (r5 != (-1)) goto L5;
        r5 = ((long) this.data.length) - r3;
    L5:
        int r6 = (int) r5;
        this.bytesRemaining = r6;
        if (r6 <= 0) goto L12;
        if ((r4 + r6) > this.data.length) goto L12;
        return r6;
    L12:
        throw new IOException("Unsatisfiable range: [" + this.readPosition + ", " + r8.length + "], length: " + this.data.length);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public int read(byte[] r3, int r4, int r5) throws IOException {
        if (r5 != 0) goto L5;
        return 0;
    L5:
        int r6 = this.bytesRemaining;
        if (r6 != 0) goto L9;
        return -1;
    L9:
        int r7 = Math.min(r5, r6);
        System.arraycopy(this.data, this.readPosition, r3, r4, r7);
        this.readPosition += r7;
        this.bytesRemaining -= r7;
        return r7;
    }
}
