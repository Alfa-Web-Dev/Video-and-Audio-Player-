package com.facebook.ads.redexgen.X;

import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2167mJ {
    public static C2167mJ A00;

    static {
        A00 = new C2167mJ();
    }

    public C2167mJ() {
    }

    public static C2167mJ A00() {
        return A00;
    }

    public final H7 A01(C2097lA r3, boolean r4) {
        return new H7(r3, r4, new C2078kp());
    }

    public final Map<String, String> A02(C2097lA r3) {
        return A01(r3, false).A06();
    L5:
        th = move-exception;
        r3.A08().A4j(th);
        return C2159mB.A01(r3);
    }
}
