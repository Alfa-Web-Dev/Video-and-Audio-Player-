package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class ByteArrayDataSink implements DataSink {
    private ByteArrayOutputStream stream;

    public ByteArrayDataSink() {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSink
    public void close() throws IOException {
        this.stream.close();
    }

    public byte[] getData() {
        ByteArrayOutputStream r3 = this.stream;
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.toByteArray();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSink
    public void open(DataSpec r5) throws IOException {
        long r3 = r5.length;
        if (r3 != (-1)) goto L7;
        this.stream = new ByteArrayOutputStream();
        return;
    L7:
        if (r3 > 2147483647L) goto L9;
        boolean r4 = true;
    L10:
        Assertions.checkArgument(r4);
        this.stream = new ByteArrayOutputStream((int) r5.length);
        return;
    L9:
        r4 = false;
        goto L10
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSink
    public void write(byte[] r3, int r4, int r5) throws IOException {
        this.stream.write(r3, r4, r5);
    }
}
