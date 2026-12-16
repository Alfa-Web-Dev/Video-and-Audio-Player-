package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1091Mr<V> {
    public int A00;
    public int A01;
    public long[] A02;
    public V[] A03;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Mr != com.facebook.ads.androidx.media3.common.util.TimedValueQueue<V> */
    public C1091Mr() {
        this(10);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Mr != com.facebook.ads.androidx.media3.common.util.TimedValueQueue<V> */
    public C1091Mr(int r3) {
        this.A02 = new long[r3];
        this.A03 = (V[]) A00(r3);
    }

    public static <V> V[] A00(int r3) {
        return (V[]) new Object[r3];
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Mr != com.facebook.ads.androidx.media3.common.util.TimedValueQueue<V> */
    public final synchronized void A01() {
        monitor-enter(this);
        this.A00 = 0;     // Catch: Throwable -> L7
        this.A01 = 0;     // Catch: Throwable -> L7
        Arrays.fill(this.A03, null);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
