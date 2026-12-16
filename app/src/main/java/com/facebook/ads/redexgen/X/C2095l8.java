package com.facebook.ads.redexgen.X;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.l8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2095l8 {
    public final AtomicBoolean A00;

    public C2095l8() {
        this.A00 = new AtomicBoolean(false);
    }

    public final void A00(boolean r3) {
        this.A00.set(r3);
    }

    public final boolean A01() {
        return this.A00.get();
    }
}
