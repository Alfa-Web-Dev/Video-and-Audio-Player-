package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class ZX {
    public static int A00(int r3, int r4) {
        switch(r3) {
            case 1: goto L10;
            case 3: goto L6;
            case 65534: goto L10;
            default: goto L4;
        };
    L4:
        return 0;
    L6:
        if (r4 != 32) goto L11;
        return 4;
    L11:
        return 0;
    L10:
        return N1.A03(r4);
    }
}
