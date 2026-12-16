package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ir, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1957ir {
    public int A00;
    public int A01;
    public int A02;
    public int A03;

    public C1957ir() {
    }

    private final C1957ir A00(AbstractC1980jE r3, int r4) {
        View r5 = r3.A0H;
        this.A01 = r5.getLeft();
        this.A03 = r5.getTop();
        this.A02 = r5.getRight();
        this.A00 = r5.getBottom();
        return this;
    }

    public final C1957ir A01(AbstractC1980jE r3) {
        return A00(r3, 0);
    }
}
