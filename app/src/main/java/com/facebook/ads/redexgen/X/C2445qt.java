package com.facebook.ads.redexgen.X;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2445qt {
    public static C2445qt A02;
    public final C0917Ft A00;
    public final C2447qv A01;

    public C2445qt(C0952Hc r3, Executor r4, C2147ly r5) {
        this.A01 = new C2447qv(r3);
        this.A00 = new C0917Ft(r4, r5, r3);
    }

    private void A00() {
        this.A01.A03(this.A00);
    }

    public static void A01(C0952Hc r3, Executor r4, C2147ly r5) {
        if (C2205mv.A1c(r3) == true) goto L6;
        return;
    L6:
        if (A02 != null) goto L9;
        A02 = new C2445qt(r3, r4, r5);
        A02.A00();
        return;
    L9:
        A02.A02(r5);
    }

    private void A02(C2147ly r3) {
        C0917Ft.A08(this.A00, r3);
    }
}
