package com.facebook.ads.redexgen.X;

import android.util.SparseArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.oj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2314oj {
    public final SparseArray<int[]> A00;

    public C2314oj() {
        this.A00 = new SparseArray();
    }

    public final void A00(int r3, int[] r4) {
        this.A00.put(r3, r4);
    }

    public final boolean A01(int r3) {
        if (this.A00.indexOfKey(r3) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final int[] A02(int r3) {
        return this.A00.get(r3);
    }
}
