package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.uW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2669uW {
    public static final int A00 = 0;

    static {
        A00 = AbstractC2428qc.A00();
    }

    public static void A00(C0952Hc r3, ViewGroup r4, String r5) {
        new AsyncTaskC0886En(r4, r3).A07(r5);
        View r6 = new View(r3);
        r6.setId(A00);
        r6.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        AbstractC2428qc.A0V(r6, r3);
        r4.addView(r6, 0);
    }

    public static void A01(C0952Hc r3, ViewGroup r4, String r5, int r6) {
        new AsyncTaskC0886En(r4, r3).A07(r5);
        View r7 = new View(r3);
        r7.setId(A00);
        r7.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        r7.setBackgroundColor(r6);
        r4.addView(r7, 0);
    }
}
