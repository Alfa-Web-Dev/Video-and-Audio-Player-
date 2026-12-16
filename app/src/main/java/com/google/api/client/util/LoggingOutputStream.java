package com.google.api.client.util;

import java.io.FilterOutputStream;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class LoggingOutputStream extends FilterOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LoggingByteArrayOutputStream f35592a;

    public LoggingOutputStream(OutputStream r3, Logger r4, Level r5, int r6) {
        super(r3);
        this.f35592a = new LoggingByteArrayOutputStream(r4, r5, r6);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f35592a.close();
        super.close();
    }

    public final LoggingByteArrayOutputStream d() {
        return this.f35592a;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int r3) {
        ((FilterOutputStream) this).out.write(r3);
        this.f35592a.write(r3);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] r3, int r4, int r5) {
        ((FilterOutputStream) this).out.write(r3, r4, r5);
        this.f35592a.write(r3, r4, r5);
    }
}
