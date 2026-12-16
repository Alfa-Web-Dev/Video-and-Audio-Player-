package com.facebook.ads.redexgen.X;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2266nw extends Enum<EnumC2266nw> implements Serializable {
    public static byte[] A02 = null;
    public static final /* synthetic */ EnumC2266nw[] A03 = null;

    @Deprecated
    public static final EnumC2266nw A04 = null;
    public static final EnumC2266nw A05 = null;
    public static final EnumC2266nw A06 = null;
    public static final EnumC2266nw A07 = null;
    public static final EnumC2266nw A08 = null;
    public static final long serialVersionUID = 42;
    public final int A00;
    public final int A01;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 61);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A02 = new byte[]{-31, -32, -19, -19, -28, -15, -2, -46, -47, -49, -2, -44, -49, -54, -55, -42, -42, -51, -38, -25, -48, -51, -47, -49, -48, -36, -25, -67, -72, -78, -79, -66, -66, -75, -62, -49, -72, -75, -71, -73, -72, -60, -49, -87, -96, -40, -35, -29, -44, -31, -30, -29, -40, -29, -40, -48, -37, -94, -107, -109, -92, -111, -98, -105, -100, -107, -81, -104, -107, -103, -105, -104, -92, -81, -126, -123, -128};
    }

    static {
        A01();
        A04 = new EnumC2266nw(A00(0, 13, 98), 0, 320, 50);
        A07 = new EnumC2266nw(A00(45, 12, 82), 1, 0, 0);
        A05 = new EnumC2266nw(A00(13, 16, 75), 2, -1, 50);
        A06 = new EnumC2266nw(A00(29, 16, 51), 3, -1, 90);
        A08 = new EnumC2266nw(A00(57, 20, 19), 4, -1, 250);
        A03 = A02();
    }

    public EnumC2266nw(String r3, int r4, int r5, int r6) {
        super(r3, r4);
        this.A01 = r5;
        this.A00 = r6;
    }

    public static /* synthetic */ EnumC2266nw[] A02() {
        return new EnumC2266nw[]{A04, A07, A05, A06, A08};
    }

    public final int A03() {
        return this.A00;
    }

    public final int A04() {
        return this.A01;
    }

    public static EnumC2266nw valueOf(String r3) {
        return (EnumC2266nw) Enum.valueOf(EnumC2266nw.class, r3);
    }

    public static EnumC2266nw[] values() {
        return (EnumC2266nw[]) A03.clone();
    }
}
