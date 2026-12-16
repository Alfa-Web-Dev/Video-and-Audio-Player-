package com.facebook.ads.redexgen.X;

import android.os.Bundle;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9L, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C9L extends UL {
    public static final InterfaceC1017Js<C9L> A02 = null;
    public static final String A03 = null;
    public static final String A04 = null;
    public final boolean A00;
    public final boolean A01;

    public static /* synthetic */ C9L A01(Bundle r3) {
        return A00(r3);
    }

    static {
        A04 = N1.A0h(1);
        A03 = N1.A0h(2);
        A02 = new UB();
    }

    public C9L() {
        this.A01 = false;
        this.A00 = false;
    }

    public C9L(boolean r3) {
        this.A01 = true;
        this.A00 = r3;
    }

    public static C9L A00(Bundle r3) {
        if (r3.getInt(UL.A02, -1) != 3) goto L10;
        boolean rated = true;
    L5:
        AbstractC1062Ln.A07(rated);
        boolean rated2 = r3.getBoolean(A04, false);
        if (rated2 == false) goto L11;
        return new C9L(r3.getBoolean(A03, false));
    L11:
        return new C9L();
    L10:
        rated = false;
        goto L5
    }

    public final boolean equals(Object r4) {
        if ((r4 instanceof C9L) == true) goto L5;
        return false;
    L5:
        C9L r5 = (C9L) r4;
        if (this.A00 == r5.A00) goto L8;
        return false;
    L8:
        if (this.A01 != r5.A01) goto L12;
        return true;
    L12:
        return false;
    }

    public final int hashCode() {
        return A5.A00(new Object[]{Boolean.valueOf(this.A01), Boolean.valueOf(this.A00)});
    }
}
