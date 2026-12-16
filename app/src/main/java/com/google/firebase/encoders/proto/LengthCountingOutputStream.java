package com.google.firebase.encoders.proto;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
final class LengthCountingOutputStream extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f43826a;

    LengthCountingOutputStream() {
        this.f43826a = 0;
    }

    long d() {
        return this.f43826a;
    }

    @Override // java.io.OutputStream
    public void write(int r5) {
        this.f43826a++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] r5) {
        this.f43826a += (long) r5.length;
    }

    @Override // java.io.OutputStream
    public void write(byte[] r3, int r4, int r5) {
        if (r4 < 0) goto L12;
        if (r4 > r3.length) goto L12;
        if (r5 < 0) goto L12;
        int r6 = r4 + r5;
        if (r6 > r3.length) goto L12;
        if (r6 < 0) goto L12;
        this.f43826a += (long) r5;
        return;
    L12:
        throw new IndexOutOfBoundsException();
    }
}
