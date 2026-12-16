package com.facebook.ads.redexgen.X;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Er, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0890Er extends AbstractRunnableC2321oq {
    public final WeakReference<C1518bf> A00;

    public C0890Er(C1518bf r3) {
        this.A00 = new WeakReference(r3);
    }

    public C0890Er(WeakReference<C1518bf> r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2321oq
    public final void A07() {
        C1518bf viewabilityChecker = this.A00.get();
        if (viewabilityChecker == null) goto L6;
        viewabilityChecker.A0U();
        return;
    }
}
