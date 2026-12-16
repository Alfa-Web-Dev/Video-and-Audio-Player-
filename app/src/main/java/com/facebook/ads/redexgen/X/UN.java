package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class UN implements InterfaceC1018Jt {
    public static final InterfaceC1017Js<UN> A01 = null;
    public static final UN A02 = null;
    public static final String A03 = null;
    public final C1027Kc A00;

    public static /* synthetic */ UN A02(Bundle r3) {
        return A01(r3);
    }

    static {
        A02 = new LE().A04();
        A03 = N1.A0h(0);
        A01 = new UP();
    }

    public UN(C1027Kc r3) {
        this.A00 = r3;
    }

    public /* synthetic */ UN(C1027Kc r3, LC r4) {
        this(r3);
    }

    public static /* synthetic */ C1027Kc A00(UN r3) {
        return r3.A00;
    }

    public static UN A01(Bundle r3) {
        ArrayList<Integer> r4 = r3.getIntegerArrayList(A03);
        if (r4 == null) goto L5;
        LE r5 = new LE();
        int r6 = 0;
    L8:
        if (r6 >= r4.size()) goto L11;
        r5.A00(r4.get(r6).intValue());
        r6 = r6 + 1;
        goto L8
    L11:
        return r5.A04();
    L5:
        return A02;
    }

    public final boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof UN) == true) goto L10;
        return false;
    L10:
        return this.A00.equals(((UN) r3).A00);
    }

    public final int hashCode() {
        return this.A00.hashCode();
    }
}
