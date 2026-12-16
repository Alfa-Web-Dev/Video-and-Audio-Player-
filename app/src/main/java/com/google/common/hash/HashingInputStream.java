package com.google.common.hash;

import com.google.common.annotations.Beta;
import java.io.FilterInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
@Beta
@ElementTypesAreNonnullByDefault
public final class HashingInputStream extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Hasher f37471a;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int r3) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        int r3 = ((FilterInputStream) this).in.read();
        if (r3 == (-1)) goto L5;
        this.f37471a.a((byte) r3);
    L5:
        return r3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() {
        throw new IOException("reset not supported");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] r3, int r4, int r5) {
        int r6 = ((FilterInputStream) this).in.read(r3, r4, r5);
        if (r6 == (-1)) goto L5;
        this.f37471a.d(r3, r4, r6);
    L5:
        return r6;
    }
}
