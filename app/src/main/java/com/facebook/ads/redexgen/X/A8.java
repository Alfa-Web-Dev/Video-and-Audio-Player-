package com.facebook.ads.redexgen.X;

import android.util.Log;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class A8 implements YJ {
    public int A00;

    public A8() {
    }

    @Override // com.facebook.ads.redexgen.X.YJ
    public final void AAX(String r3, String r4) {
        Log.i(r3, r4);
    }

    @Override // com.facebook.ads.redexgen.X.YJ
    public final void AAY(String r3, String r4, Throwable r5) {
        Log.i(r3, r4, r5);
    }

    @Override // com.facebook.ads.redexgen.X.YJ
    public final boolean ABG(int r3) {
        if (this.A00 > r3) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.YJ
    public final void AKr(int r3) {
        this.A00 = r3;
    }
}
