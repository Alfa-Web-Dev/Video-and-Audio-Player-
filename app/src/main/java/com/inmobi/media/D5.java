package com.inmobi.media;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class D5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E5 f46411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean[] f46412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f46413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H5 f46414d;

    public D5(H5 r3, E5 r4) {
        this.f46414d = r3;
        this.f46411a = r4;
        if (r4.f46476c == false) goto L5;
        boolean[] r5 = null;
    L6:
        this.f46412b = r5;
        return;
    L5:
        r5 = new boolean[r3.f46688h];
        goto L6
    }

    public final OutputStream a(int r5) {
        H5 r3 = this.f46414d;
        monitor-enter(r3);
        E5 r4 = this.f46411a;     // Catch: Throwable -> L9
        if (r4.f46477d != this) goto L23;
        if (r4.f46476c == true) goto L11;
        this.f46412b[r5] = true;     // Catch: Throwable -> L9
    L11:
        File r6 = r4.b(r5);     // Catch: Throwable -> L9
        FileOutputStream r7 = new FileOutputStream(r6);     // Catch: Throwable -> L9 FileNotFoundException -> L14
    L16:
        C5 r8 = new C5(this, r7);     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return r8;
    L14:
        this.f46414d.f46682b.mkdirs();     // Catch: Throwable -> L9
        r7 = new FileOutputStream(r6);     // Catch: Throwable -> L9 FileNotFoundException -> L19
    L21:
        return H5.f46680q;
    L23:
        throw new IllegalStateException();     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }
}
