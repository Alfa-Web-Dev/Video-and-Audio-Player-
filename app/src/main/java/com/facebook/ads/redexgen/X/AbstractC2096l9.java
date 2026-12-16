package com.facebook.ads.redexgen.X;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.l9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2096l9 {
    public static final AtomicReference<C0951Hb> A00 = null;

    static {
        A00 = new AtomicReference();
    }

    public static C0951Hb A00() {
        return A00.get();
    }

    public static void A01(C0951Hb r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        AbstractC0936Gm.A00(A00, null, r3);
    }
}
