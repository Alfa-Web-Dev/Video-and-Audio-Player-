package com.airbnb.lottie.utils;

import androidx.core.os.TraceCompat;

/* JADX INFO: loaded from: classes2.dex */
public class LottieTrace {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f23247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f23248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f23249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f23250d;

    public LottieTrace() {
        this.f23247a = new String[5];
        this.f23248b = new long[5];
        this.f23249c = 0;
        this.f23250d = 0;
    }

    public void a(String r5) {
        int r3 = this.f23249c;
        if (r3 != 5) goto L6;
        this.f23250d++;
        return;
    L6:
        this.f23247a[r3] = r5;
        this.f23248b[r3] = System.nanoTime();
        TraceCompat.beginSection(r5);
        this.f23249c++;
    }

    public float b(String r5) {
        int r3 = this.f23250d;
        if (r3 <= 0) goto L6;
        this.f23250d = r3 - 1;
        return 0.0f;
    L6:
        int r4 = this.f23249c - 1;
        this.f23249c = r4;
        if (r4 == (-1)) goto L15;
        if (r5.equals(this.f23247a[r4]) == false) goto L13;
        TraceCompat.endSection();
        return (System.nanoTime() - this.f23248b[this.f23249c]) / 1000000.0f;
    L13:
        throw new IllegalStateException("Unbalanced trace call " + r5 + ". Expected " + this.f23247a[this.f23249c] + ".");
    L15:
        throw new IllegalStateException("Can't end trace section. There are none.");
    }
}
