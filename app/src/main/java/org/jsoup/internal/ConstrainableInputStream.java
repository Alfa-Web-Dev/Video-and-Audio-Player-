package org.jsoup.internal;

import java.io.BufferedInputStream;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes6.dex */
public final class ConstrainableInputStream extends BufferedInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f98987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f98988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f98989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f98990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f98991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f98992f;

    private boolean d() {
        if (this.f98990d != 0) goto L6;
        return false;
    L6:
        if ((System.nanoTime() - this.f98989c) <= this.f98990d) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] r3, int r4, int r5) {
        if (this.f98992f == false) goto L5;
    L26:
        return -1;
    L5:
        if (this.f98987a == false) goto L10;
        if (this.f98991e <= 0) goto L26;
    L10:
        if (Thread.interrupted() == false) goto L14;
        this.f98992f = true;
        return -1;
    L14:
        if (d() == true) goto L25;
        if (this.f98987a == false) goto L27;
        int r6 = this.f98991e;
        if (r5 <= r6) goto L27;
        r5 = r6;
    L27:
        int r7 = super.read(r3, r4, r5);     // Catch: SocketTimeoutException -> L22
        this.f98991e -= r7;     // Catch: SocketTimeoutException -> L22
        return r7;
    L22:
        return 0;
    L25:
        throw new SocketTimeoutException("Read timeout");
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public void reset() {
        super.reset();
        this.f98991e = this.f98988b - ((BufferedInputStream) this).markpos;
    }
}
