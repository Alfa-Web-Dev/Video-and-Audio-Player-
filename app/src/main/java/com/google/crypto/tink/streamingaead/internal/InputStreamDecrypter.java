package com.google.crypto.tink.streamingaead.internal;

import com.google.crypto.tink.StreamingAead;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class InputStreamDecrypter extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f41371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InputStream f41372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InputStream f41373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f41374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f41375e;

    public InputStreamDecrypter(List r3, InputStream r4, byte[] r5) {
        this.f41371a = false;
        this.f41372b = null;
        this.f41374d = r3;
        if (r4.markSupported() == false) goto L5;
        this.f41373c = r4;
    L6:
        this.f41373c.mark(Integer.MAX_VALUE);
        this.f41375e = (byte[]) r5.clone();
        return;
    L5:
        this.f41373c = new BufferedInputStream(r4);
        goto L6
    }

    private void d() {
        this.f41373c.mark(0);
    }

    private void h() {
        this.f41373c.reset();
    }

    @Override // java.io.InputStream
    public synchronized int available() {
        monitor-enter(this);
        InputStream r3 = this.f41372b;     // Catch: Throwable -> L11
        if (r3 != null) goto L8;
        monitor-exit(this);
        return 0;
    L8:
        int r4 = r3.available();     // Catch: Throwable -> L11
        monitor-exit(this);
        return r4;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        monitor-enter(this);
        this.f41373c.close();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.InputStream
    public synchronized int read() {
        monitor-enter(this);
        byte[] r3 = new byte[1];     // Catch: Throwable -> L10
        if (read(r3) != 1) goto L12;
        int r4 = r3[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        monitor-exit(this);
        return r4;
    L12:
        monitor-exit(this);
        return -1;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // java.io.InputStream
    public synchronized int read(byte[] r3) {
        monitor-enter(this);
        int r4 = read(r3, 0, r3.length);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.io.InputStream
    public synchronized int read(byte[] r5, int r6, int r7) {
        monitor-enter(this);
        if (r7 != 0) goto L34;
        monitor-exit(this);
        return 0;
    L34:
        InputStream r3 = this.f41372b;     // Catch: Throwable -> L12
        if (r3 == null) goto L15;
        int r8 = r3.read(r5, r6, r7);     // Catch: Throwable -> L12
        monitor-exit(this);
        return r8;
    L15:
        if (this.f41371a == true) goto L31;
        this.f41371a = true;     // Catch: Throwable -> L12
        Iterator r4 = this.f41374d.iterator();     // Catch: Throwable -> L12
    L18:
        if (r4.hasNext() == false) goto L29;
        StreamingAead r9 = (StreamingAead) r4.next();     // Catch: Throwable -> L12
        InputStream r10 = r9.c(this.f41373c, this.f41375e);     // Catch: Throwable -> L12 Throwable -> L27
        int r11 = r10.read(r5, r6, r7);     // Catch: Throwable -> L12 Throwable -> L27
        if (r11 == 0) goto L26;
        this.f41372b = r10;     // Catch: Throwable -> L12 Throwable -> L27
        d();     // Catch: Throwable -> L12 Throwable -> L27
        monitor-exit(this);
        return r11;
    L26:
        throw new IOException("Could not read bytes from the ciphertext stream");     // Catch: Throwable -> L12 Throwable -> L27 Throwable -> L27
    L27:
        h();     // Catch: Throwable -> L12
        goto L18
    L29:
        throw new IOException("No matching key found for the ciphertext in the stream.");     // Catch: Throwable -> L12
    L31:
        throw new IOException("No matching key found for the ciphertext in the stream.");     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }
}
