package com.inmobi.media;

import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class C5 extends FilterOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D5 f46359a;

    public C5(D5 r3, FileOutputStream r4) {
        this.f46359a = r3;
        super(r4);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ((FilterOutputStream) this).out.close();     // Catch: IOException -> L4
        return;
    L4:
        this.f46359a.f46413c = true;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public final void flush() {
        ((FilterOutputStream) this).out.flush();     // Catch: IOException -> L4
        return;
    L4:
        this.f46359a.f46413c = true;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int r3) {
        ((FilterOutputStream) this).out.write(r3);     // Catch: IOException -> L4
        return;
    L4:
        this.f46359a.f46413c = true;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] r3, int r4, int r5) {
        ((FilterOutputStream) this).out.write(r3, r4, r5);     // Catch: IOException -> L4
        return;
    L4:
        this.f46359a.f46413c = true;
    }
}
