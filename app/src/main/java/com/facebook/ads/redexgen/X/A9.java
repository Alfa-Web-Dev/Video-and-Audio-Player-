package com.facebook.ads.redexgen.X;

import android.os.SystemClock;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class A9 implements YG {
    public static final A9 A00 = null;

    static {
        A00 = new A9();
    }

    public A9() {
    }

    public static A9 A00() {
        return A00;
    }

    @Override // com.facebook.ads.redexgen.X.YG
    public final long ADW() {
        return SystemClock.elapsedRealtime();
    }
}
