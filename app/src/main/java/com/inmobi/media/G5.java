package com.inmobi.media;

import java.io.Closeable;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class G5 implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream[] f46626a;

    public G5(InputStream[] r3) {
        this.f46626a = r3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        InputStream[] r3 = this.f46626a;
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        AbstractC2817bl.a(r3[r5]);
        r5 = r5 + 1;
        goto L3
    }
}
