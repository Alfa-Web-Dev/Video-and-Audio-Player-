package com.inmobi.media;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes5.dex */
public final class Fj extends ByteArrayOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Gj f46572a;

    public Fj(Gj r3, int r4) {
        this.f46572a = r3;
        super(r4);
    }

    @Override // java.io.ByteArrayOutputStream
    public final synchronized String toString() {
        monitor-enter(this);
        int r3 = ((ByteArrayOutputStream) this).count;     // Catch: Throwable -> L9
        if (r3 <= 0) goto L21;
        int r4 = r3 - 1;     // Catch: Throwable -> L9
        if (((ByteArrayOutputStream) this).buf[r4] != 13) goto L21;
        r3 = r4;
    L21:
        String r5 = new String(((ByteArrayOutputStream) this).buf, 0, r3, this.f46572a.f46659b.name());     // Catch: Throwable -> L9 UnsupportedEncodingException -> L14
        monitor-exit(this);
        return r5;
    L14:
        e = move-exception;
        throw new AssertionError(e);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }
}
