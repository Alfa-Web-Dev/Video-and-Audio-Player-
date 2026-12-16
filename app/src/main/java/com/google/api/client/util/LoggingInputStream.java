package com.google.api.client.util;

import java.io.FilterInputStream;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class LoggingInputStream extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LoggingByteArrayOutputStream f35591a;

    public LoggingInputStream(InputStream r3, Logger r4, Level r5, int r6) {
        super(r3);
        this.f35591a = new LoggingByteArrayOutputStream(r4, r5, r6);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f35591a.close();
        super.close();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        int r3 = super.read();
        this.f35591a.write(r3);
        return r3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] r3, int r4, int r5) {
        int r6 = super.read(r3, r4, r5);
        if (r6 <= 0) goto L5;
        this.f35591a.write(r3, r4, r6);
    L5:
        return r6;
    }
}
