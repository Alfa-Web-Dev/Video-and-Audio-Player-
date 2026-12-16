package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class UQ implements InterfaceC1018Jt {
    public static byte[] A03;
    public static final InterfaceC1017Js<UQ> A04 = null;
    public static final UQ A05 = null;
    public static final String A06 = null;
    public static final String A07 = null;
    public final float A00;
    public final float A01;
    public final int A02;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 94);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A03 = new byte[]{21, 41, 36, 60, 39, 36, 38, 46, 21, 36, 55, 36, 40, 32, 49, 32, 55, 54, 109, 54, 53, 32, 32, 33, 120, 96, 107, 119, 35, 105, 101, 53, 44, 49, 38, 45, 120, 96, 107, 119, 35, 108};
    }

    static {
        A02();
        A05 = new UQ(1.0f);
        A07 = N1.A0h(0);
        A06 = N1.A0h(1);
        A04 = new UR();
    }

    public UQ(float r3) {
        this(r3, 1.0f);
    }

    public UQ(float r4, float r5) {
        boolean r3 = true;
        if (r4 <= 0.0f) goto L10;
        boolean r6 = true;
    L5:
        AbstractC1062Ln.A07(r6);
        if (r5 <= 0.0f) goto L9;
    L7:
        AbstractC1062Ln.A07(r3);
        this.A01 = r4;
        this.A00 = r5;
        this.A02 = Math.round(1000.0f * r4);
        return;
    L9:
        r3 = false;
        goto L7
    L10:
        r6 = false;
        goto L5
    }

    public static /* synthetic */ UQ A00(Bundle r3) {
        float r4 = r3.getFloat(A07, 1.0f);
        float pitch = r3.getFloat(A06, 1.0f);
        return new UQ(r4, pitch);
    }

    public final long A03(long r3) {
        return ((long) this.A02) * r3;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L9;
        UQ r6 = (UQ) r5;
        if (this.A01 == r6.A01) goto L13;
    L15:
        return false;
    L13:
        if (this.A00 != r6.A00) goto L15;
        return true;
    }

    public final int hashCode() {
        int result = Float.floatToRawIntBits(this.A01);
        return (((17 * 31) + result) * 31) + Float.floatToRawIntBits(this.A00);
    }

    public final String toString() {
        return N1.A0n(A01(0, 42, 27), new Object[]{Float.valueOf(this.A01), Float.valueOf(this.A00)});
    }
}
