package org.chromium.net.internal.com.google.protobuf;

import java.io.FilterInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
final class zza extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f98338a;

    zza(InputStream r3, int r4) {
        super(r3);
        this.f98338a = r4;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        return Math.min(super.available(), this.f98338a);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        if (this.f98338a > 0) goto L5;
        return -1;
    L5:
        int r3 = super.read();
        if (r3 < 0) goto L8;
        this.f98338a--;
    L8:
        return r3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long r3) {
        int r4 = (int) super.skip(Math.min(r3, this.f98338a));
        if (r4 < 0) goto L6;
        this.f98338a -= r4;
    L6:
        return r4;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] r3, int r4, int r5) {
        int r6 = this.f98338a;
        if (r6 > 0) goto L6;
        return -1;
    L6:
        int r7 = super.read(r3, r4, Math.min(r5, r6));
        if (r7 < 0) goto L9;
        this.f98338a -= r7;
    L9:
        return r7;
    }
}
