package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class X5 {
    public final int A00;
    public final long A01;

    public X5(int r3, long r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    public /* synthetic */ X5(int r3, long r4, X2 r5) {
        this(r3, r4);
    }

    public static /* synthetic */ int A00(X5 r3) {
        return r3.A00;
    }

    public static /* synthetic */ long A01(X5 r3) {
        return r3.A01;
    }

    public final boolean A02() {
        if (this.A00 != 0) goto L5;
        return true;
    L5:
        if (this.A00 == 1) goto L8;
        return false;
    L8:
        return true;
    }
}
