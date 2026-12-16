package com.mbridge.msdk.playercommon.exoplayer2.util;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class ReusableBufferedOutputStream extends BufferedOutputStream {
    private boolean closed;

    public ReusableBufferedOutputStream(OutputStream r3) {
        super(r3);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.closed = true;
        flush();     // Catch: Throwable -> L5
        th = null;
    L16:
        ((BufferedOutputStream) this).out.close();     // Catch: Throwable -> L8
    L11:
        if (th == null) goto L18;
        Util.sneakyThrow(th);
        return;
    L18:
        return;
    L8:
        th = move-exception;
        if (th != null) goto L11;
        th = th;
    L5:
        th = th;
        goto L16
    }

    public void reset(OutputStream r3) {
        Assertions.checkState(this.closed);
        ((BufferedOutputStream) this).out = r3;
        ((BufferedOutputStream) this).count = 0;
        this.closed = false;
    }

    public ReusableBufferedOutputStream(OutputStream r3, int r4) {
        super(r3, r4);
    }
}
