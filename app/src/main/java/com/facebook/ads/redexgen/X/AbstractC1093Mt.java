package com.facebook.ads.redexgen.X;

import android.os.Trace;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1093Mt {
    public static void A00() {
        if (C1045Ku.A00 == true) goto L5;
        return;
    L5:
        if (N1.A02 < 18) goto L9;
        A01();
        return;
    }

    public static void A01() {
        Trace.endSection();
    }

    public static void A02(String r3) {
        if (C1045Ku.A00 == true) goto L5;
        return;
    L5:
        if (N1.A02 < 18) goto L9;
        A03(r3);
        return;
    }

    public static void A03(String r3) {
        Trace.beginSection(r3);
    }
}
