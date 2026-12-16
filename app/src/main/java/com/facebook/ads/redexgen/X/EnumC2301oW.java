package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.oW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final enum EnumC2301oW extends Enum<EnumC2301oW> {
    public static byte[] A00;
    public static final /* synthetic */ InterfaceC05640p A01 = null;
    public static final /* synthetic */ EnumC2301oW[] A02 = null;
    public static final EnumC2301oW A03 = null;
    public static final EnumC2301oW A04 = null;
    public static final EnumC2301oW A05 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 23);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{53, 35, 37, 34, 57, 59, 41, 53, 62, 36, 57, 59, 51, 41, 34, 55, 52, 107, 97, 107, 108, 125, 117, 103, 122, 106, 119, 111, 107, 125, 106, 35, 49, 54, 34, 61, 49, 35};
    }

    public static final /* synthetic */ EnumC2301oW[] A02() {
        return new EnumC2301oW[]{A05, A03, A04};
    }

    public static EnumC2301oW valueOf(String r3) {
        return (EnumC2301oW) Enum.valueOf(EnumC2301oW.class, r3);
    }

    public static EnumC2301oW[] values() {
        return (EnumC2301oW[]) A02.clone();
    }

    static {
        A01();
        A05 = new EnumC2301oW(A00(31, 7, 99), 0);
        A03 = new EnumC2301oW(A00(0, 17, 97), 1);
        A04 = new EnumC2301oW(A00(17, 14, 47), 2);
        A02 = A02();
        A01 = C1p.A01(A02);
    }

    public EnumC2301oW(String r3, int r4) {
        super(r3, r4);
    }
}
