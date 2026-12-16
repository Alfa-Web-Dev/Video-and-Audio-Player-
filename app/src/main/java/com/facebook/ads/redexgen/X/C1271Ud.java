package com.facebook.ads.redexgen.X;

import android.os.Bundle;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ud, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1271Ud implements InterfaceC1018Jt {
    public static final InterfaceC1017Js<C9O> A05 = null;
    public static final C1271Ud A06 = null;
    public final long A00;
    public final long A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;

    static {
        A06 = new C1035Kk().A0A();
        A05 = new C1273Uf();
    }

    public C1271Ud(C1035Kk r3) {
        this.A01 = C1035Kk.A00(r3);
        this.A00 = C1035Kk.A01(r3);
        this.A03 = C1035Kk.A02(r3);
        this.A02 = C1035Kk.A03(r3);
        this.A04 = C1035Kk.A04(r3);
    }

    public /* synthetic */ C1271Ud(C1035Kk r3, C1031Kg r4) {
        this(r3);
    }

    public static /* synthetic */ C9O A00(Bundle r5) {
        return new C1035Kk().A06(r5.getLong(A01(0), 0)).A05(r5.getLong(A01(1), Long.MIN_VALUE)).A08(r5.getBoolean(A01(2), false)).A07(r5.getBoolean(A01(3), false)).A09(r5.getBoolean(A01(4), false)).A0B();
    }

    public static String A01(int r3) {
        return Integer.toString(r3, 36);
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if ((r7 instanceof C1271Ud) == true) goto L8;
        return false;
    L8:
        C1271Ud r8 = (C1271Ud) r7;
        if (this.A01 == r8.A01) goto L11;
    L19:
        return false;
    L11:
        if (this.A00 != r8.A00) goto L19;
        if (this.A03 != r8.A03) goto L19;
        if (this.A02 != r8.A02) goto L19;
        if (this.A04 != r8.A04) goto L19;
        return true;
    }

    public final int hashCode() {
        return (((((((((int) (this.A01 ^ (this.A01 >>> 32))) * 31) + ((int) (this.A00 ^ (this.A00 >>> 32)))) * 31) + (this.A03 ? 1 : 0)) * 31) + (this.A02 ? 1 : 0)) * 31) + (this.A04 ? 1 : 0);
    }
}
