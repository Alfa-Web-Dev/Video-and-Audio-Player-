package com.inmobi.media;

import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public final class E5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f46475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f46476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public D5 f46477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H5 f46478e;

    public E5(H5 r3, String r4) {
        this.f46478e = r3;
        this.f46474a = r4;
        this.f46475b = new long[r3.f46688h];
    }

    public final File a(int r5) {
        return new File(this.f46478e.f46682b, this.f46474a + "." + r5);
    }

    public final File b(int r5) {
        return new File(this.f46478e.f46682b, this.f46474a + "." + r5 + ".tmp");
    }
}
