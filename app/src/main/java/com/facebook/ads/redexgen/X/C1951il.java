package com.facebook.ads.redexgen.X;

import android.database.Observable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.il, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1951il extends Observable<AbstractC1952im> {
    public C1951il() {
    }

    public final void A00() {
        int r3 = this.mObservers.size() - 1;
    L3:
        if (r3 < 0) goto L5;
        ((AbstractC1952im) this.mObservers.get(r3)).A01();
        r3 = r3 - 1;
        goto L3
    }

    public final void A01(int r3, int r4) {
        A02(r3, r4, null);
    }

    public final void A02(int r3, int r4, Object r5) {
        int r6 = this.mObservers.size() - 1;
    L3:
        if (r6 < 0) goto L5;
        ((AbstractC1952im) this.mObservers.get(r6)).A02(r3, r4, r5);
        r6 = r6 - 1;
        goto L3
    }
}
