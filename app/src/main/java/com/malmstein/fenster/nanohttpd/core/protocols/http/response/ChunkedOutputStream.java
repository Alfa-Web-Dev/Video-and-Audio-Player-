package com.malmstein.fenster.nanohttpd.core.protocols.http.response;

import java.io.FilterOutputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class ChunkedOutputStream extends FilterOutputStream {
    public ChunkedOutputStream(OutputStream r3) {
        super(r3);
    }

    public void d() {
        ((FilterOutputStream) this).out.write("0\r\n\r\n".getBytes());
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int r4) {
        write(new byte[]{(byte) r4}, 0, 1);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] r3) {
        write(r3, 0, r3.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] r4, int r5, int r6) {
        if (r6 != 0) goto L4;
        return;
    L4:
        ((FilterOutputStream) this).out.write(String.format("%x\r\n", new Object[]{Integer.valueOf(r6)}).getBytes());
        ((FilterOutputStream) this).out.write(r4, r5, r6);
        ((FilterOutputStream) this).out.write("\r\n".getBytes());
    }
}
