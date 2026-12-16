package com.google.api.client.util;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
final class ByteCountingOutputStream extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    long f35522a;

    ByteCountingOutputStream() {
    }

    @Override // java.io.OutputStream
    public void write(byte[] r3, int r4, int r5) {
        this.f35522a += (long) r5;
    }

    @Override // java.io.OutputStream
    public void write(int r5) {
        this.f35522a++;
    }
}
