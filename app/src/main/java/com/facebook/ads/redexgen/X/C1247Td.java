package com.facebook.ads.redexgen.X;

import android.os.Bundle;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Td, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1247Td implements InterfaceC1018Jt {
    public static final InterfaceC1017Js<C1247Td> A04 = null;
    public static final C1247Td A05 = null;
    public static final String A06 = null;
    public static final String A07 = null;
    public static final String A08 = null;
    public static final String A09 = null;
    public final float A00;
    public final int A01;
    public final int A02;
    public final int A03;

    static {
        A05 = new C1247Td(0, 0);
        A09 = N1.A0h(0);
        A06 = N1.A0h(1);
        A08 = N1.A0h(2);
        A07 = N1.A0h(3);
        A04 = new C1248Te();
    }

    public C1247Td(int r3, int r4) {
        this(r3, r4, 0, 1.0f);
    }

    public C1247Td(int r3, int r4, int r5, float r6) {
        this.A03 = r3;
        this.A01 = r4;
        this.A02 = r5;
        this.A00 = r6;
    }

    public static /* synthetic */ C1247Td A00(Bundle r5) {
        int r4 = r5.getInt(A09, 0);
        int r3 = r5.getInt(A06, 0);
        int height = r5.getInt(A08, 0);
        return new C1247Td(r4, r3, height, r5.getFloat(A07, 1.0f));
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof C1247Td) == false) goto L17;
        C1247Td r5 = (C1247Td) r4;
        if (this.A03 == r5.A03) goto L10;
    L16:
        return false;
    L10:
        if (this.A01 != r5.A01) goto L16;
        if (this.A02 != r5.A02) goto L16;
        if (this.A00 != r5.A00) goto L16;
        return true;
    L17:
        return false;
    }

    public final int hashCode() {
        int result = this.A03;
        int result2 = ((((7 * 31) + result) * 31) + this.A01) * 31;
        int result3 = this.A02;
        return ((result2 + result3) * 31) + Float.floatToRawIntBits(this.A00);
    }
}
