package com.facebook.ads.redexgen.X;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class E6 implements InterfaceC2619th {
    public final WeakReference<C6U> A00;

    public E6(C6U r3) {
        this.A00 = new WeakReference(r3);
    }

    public /* synthetic */ E6(C6U r3, C6Z r4) {
        this(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2619th
    public final void AFA(C2618tg r3) {
        C6U r4 = this.A00.get();
        if (r4 != null) goto L5;
        return;
    L5:
        if (r3.A00() == null) goto L9;
        boolean r5 = true;
    L7:
        C6U.A07(r4, r5);
        C6U.A05(r4);
        return;
    L9:
        r5 = false;
        goto L7
    }
}
