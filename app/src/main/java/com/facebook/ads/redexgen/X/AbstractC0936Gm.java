package com.facebook.ads.redexgen.X;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract /* synthetic */ class AbstractC0936Gm {
    public static /* synthetic */ boolean A00(AtomicReference r3, Object r4, Object r5) {
    L3:
        if (r3.compareAndSet(r4, r5) == true) goto L4;
        if (r3.get() == r4) goto L3;
        return false;
    L4:
        return true;
    }
}
