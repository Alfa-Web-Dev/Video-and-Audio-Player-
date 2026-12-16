package com.facebook.ads.redexgen.X;

import android.os.Bundle;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class UZ implements InterfaceC1018Jt {
    public static String[] A05;
    public static final InterfaceC1017Js<UZ> A06 = null;
    public static final UZ A07 = null;
    public final float A00;
    public final float A01;
    public final long A02;
    public final long A03;
    public final long A04;

    static {
        A05 = new String[]{"qnKsSHhqap", "", "cUTdyaGGiVWkS4mAAsRuvFYFZTmOUWHx", "d9PN3P609LWiHZ4WaJEEigU3Xw52boud", "3Bzj", "t441T8WV9LQC3wNFQfuXYmVulfNtQcUh", "XmSRzun0SVrlpg5CvKpTiSL6VD9nKWrE", "GsIwkPFPk5Xbti76ybE"};
        A07 = new C1040Kp().A05();
        A06 = new C1269Ua();
    }

    @Deprecated
    public UZ(long r3, long r4, long r5, float r7, float r8) {
        this.A04 = r3;
        this.A03 = r4;
        this.A02 = r5;
        this.A01 = r7;
        this.A00 = r8;
    }

    public UZ(C1040Kp r10) {
        this(C1040Kp.A02(r10), C1040Kp.A03(r10), C1040Kp.A04(r10), C1040Kp.A00(r10), C1040Kp.A01(r10));
    }

    public /* synthetic */ UZ(C1040Kp r3, C1031Kg r4) {
        this(r3);
    }

    public static /* synthetic */ UZ A00(Bundle r11) {
        return new UZ(r11.getLong(A01(0), -9223372036854775807L), r11.getLong(A01(1), -9223372036854775807L), r11.getLong(A01(2), -9223372036854775807L), r11.getFloat(A01(3), -3.4028235E38f), r11.getFloat(A01(4), -3.4028235E38f));
    }

    public static String A01(int r3) {
        return Integer.toString(r3, 36);
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L5;
        return true;
    L5:
        boolean r4 = r7 instanceof UZ;
        if (A05[7].length() == 24) goto L23;
        String[] r3 = A05;
        r3[4] = "Jm74";
        r3[0] = "dTDU5I0i2H";
        if (r4 == true) goto L10;
        return false;
    L10:
        UZ r8 = (UZ) r7;
        if (this.A04 == r8.A04) goto L13;
    L21:
        return false;
    L13:
        if (this.A03 != r8.A03) goto L21;
        if (this.A02 != r8.A02) goto L21;
        if (this.A01 != r8.A01) goto L21;
        if (this.A00 != r8.A00) goto L21;
        return true;
    L23:
        throw new RuntimeException();
    }

    public final int hashCode() {
        int r4 = ((((int) (this.A04 ^ (this.A04 >>> 32))) * 31) + ((int) (this.A03 ^ (this.A03 >>> 32)))) * 31;
        int result = (int) (this.A02 ^ (this.A02 >>> 32));
        int result2 = (r4 + result) * 31;
        int r3 = 0;
        if (this.A01 == 0.0f) goto L10;
        int r5 = Float.floatToIntBits(this.A01);
    L5:
        int result3 = (result2 + r5) * 31;
        if (this.A00 == 0.0f) goto L9;
        r3 = Float.floatToIntBits(this.A00);
    L9:
        return result3 + r3;
    L10:
        r5 = 0;
        goto L5
    }
}
