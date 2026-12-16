package com.google.common.hash;

import com.google.common.annotations.Beta;
import java.io.FilterOutputStream;

/* JADX INFO: loaded from: classes4.dex */
@Beta
@ElementTypesAreNonnullByDefault
public final class HashingOutputStream extends FilterOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Hasher f37472a;

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ((FilterOutputStream) this).out.close();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int r3) {
        this.f37472a.a((byte) r3);
        ((FilterOutputStream) this).out.write(r3);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] r3, int r4, int r5) {
        this.f37472a.d(r3, r4, r5);
        ((FilterOutputStream) this).out.write(r3, r4, r5);
    }
}
