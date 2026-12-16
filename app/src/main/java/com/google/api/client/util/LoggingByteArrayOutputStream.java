package com.google.api.client.util;

import java.io.ByteArrayOutputStream;
import java.text.NumberFormat;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class LoggingByteArrayOutputStream extends ByteArrayOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f35586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f35587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f35588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Level f35589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Logger f35590e;

    public LoggingByteArrayOutputStream(Logger r3, Level r4, int r5) {
        this.f35590e = (Logger) Preconditions.d(r3);
        this.f35589d = (Level) Preconditions.d(r4);
        if (r5 < 0) goto L5;
        boolean r6 = true;
    L6:
        Preconditions.a(r6);
        this.f35587b = r5;
        return;
    L5:
        r6 = false;
        goto L6
    }

    private static void a(StringBuilder r3, int r4) {
        if (r4 != 1) goto L6;
        r3.append("1 byte");
        return;
    L6:
        r3.append(NumberFormat.getInstance().format(r4));
        r3.append(" bytes");
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (this.f35588c == false) goto L6;
    L18:
        monitor-exit(this);
        return;
    L6:
        if (this.f35586a == 0) goto L17;
        StringBuilder r3 = new StringBuilder();     // Catch: Throwable -> L12
        r3.append("Total: ");     // Catch: Throwable -> L12
        a(r3, this.f35586a);     // Catch: Throwable -> L12
        int r4 = ((ByteArrayOutputStream) this).count;     // Catch: Throwable -> L12
        if (r4 != 0) goto L10;
    L14:
        this.f35590e.config(r3.toString());     // Catch: Throwable -> L12
        if (((ByteArrayOutputStream) this).count == 0) goto L17;
        this.f35590e.log(this.f35589d, toString("UTF-8").replaceAll("[\\x00-\\x09\\x0B\\x0C\\x0E-\\x1F\\x7F]", " "));     // Catch: Throwable -> L12
        goto L17
    L10:
        if (r4 >= this.f35586a) goto L14;
        r3.append(" (logging first ");     // Catch: Throwable -> L12
        a(r3, ((ByteArrayOutputStream) this).count);     // Catch: Throwable -> L12
        r3.append(")");     // Catch: Throwable -> L12
    L17:
        this.f35588c = true;     // Catch: Throwable -> L12
        goto L18
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public synchronized void write(int r3) {
        monitor-enter(this);
        Preconditions.a(!this.f35588c);     // Catch: Throwable -> L7
        this.f35586a++;     // Catch: Throwable -> L7
        if (((ByteArrayOutputStream) this).count >= this.f35587b) goto L9;
        super.write(r3);     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public synchronized void write(byte[] r3, int r4, int r5) {
        monitor-enter(this);
        Preconditions.a(!this.f35588c);     // Catch: Throwable -> L10
        this.f35586a += r5;     // Catch: Throwable -> L10
        int r6 = ((ByteArrayOutputStream) this).count;     // Catch: Throwable -> L10
        int r7 = this.f35587b;     // Catch: Throwable -> L10
        if (r6 >= r7) goto L12;
        int r8 = r6 + r5;     // Catch: Throwable -> L10
        if (r8 <= r7) goto L8;
        r5 = r5 + (r7 - r8);     // Catch: Throwable -> L10
    L8:
        super.write(r3, r4, r5);     // Catch: Throwable -> L10
    L12:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
