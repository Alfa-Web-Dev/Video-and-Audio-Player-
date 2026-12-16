package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class L9 extends IOException {
    public int A00;
    public boolean A01;

    @Deprecated
    public L9() {
    }

    @Deprecated
    public L9(String r3) {
        super(r3);
    }

    public L9(String r3, Throwable r4, boolean r5, int r6) {
        if (r3 == null) goto L5;
    L3:
        super(r3, r4);
        this.A01 = r5;
        this.A00 = r6;
        return;
    L5:
        r3 = "";
        goto L3
    }

    public static L9 A00(String r4) {
        return new L9(r4, null, false, 1);
    }

    public static L9 A01(String r3, Throwable r4) {
        return new L9(r3, r4, true, 1);
    }

    public static L9 A02(String r3, Throwable r4) {
        return new L9(r3, r4, true, 0);
    }
}
