package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ec, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC1700ec extends Enum<EnumC1700ec> {
    public static byte[] A00;
    public static final /* synthetic */ EnumC1700ec[] A01 = null;
    public static final EnumC1700ec A02 = null;
    public static final EnumC1700ec A03 = null;
    public static final EnumC1700ec A04 = null;
    public static final EnumC1700ec A05 = null;
    public static final EnumC1700ec A06 = null;
    public static final EnumC1700ec A07 = null;
    public static final EnumC1700ec A08 = null;
    public static final EnumC1700ec A09 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_CONNECTION_RESET);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{-27, -12, -12, 3, -9, -8, -13, -10, -23, -6, -8, 5, 5, 6, 11, 22, 6, 7, -4, 5, -7, -9, 4, 4, 5, 10, 21, 10, 8, -9, -7, 1, -60, -46, -49, -48, -48, -59, -60, 7, 26, 22, 7, 20, 16, 3, 14, 33, 4, 20, 17, 25, 21, 7, 20, 16, 8, 9, 5, 6, 5, -4, -56, -69, -70, -65, -56, -69, -71, -54, -43, -54, -59, -43, -73, -58, -58};
    }

    static {
        A01();
        A08 = new EnumC1700ec(A00(58, 4, 82), 0);
        A03 = new EnumC1700ec(A00(9, 11, 82), 1);
        A04 = new EnumC1700ec(A00(20, 12, 81), 2);
        A09 = new EnumC1700ec(A00(62, 15, 17), 3);
        A02 = new EnumC1700ec(A00(0, 9, 63), 4);
        A07 = new EnumC1700ec(A00(55, 3, 98), 5);
        A06 = new EnumC1700ec(A00(39, 16, 93), 6);
        A05 = new EnumC1700ec(A00(32, 7, 27), 7);
        A01 = A03();
    }

    public EnumC1700ec(String r3, int r4) {
        super(r3, r4);
    }

    public static boolean A02(EnumC1700ec r3) {
        if (A03.equals(r3) == false) goto L5;
    L6:
        return true;
    L5:
        if (A04.equals(r3) == true) goto L6;
        return false;
    }

    public static /* synthetic */ EnumC1700ec[] A03() {
        return new EnumC1700ec[]{A08, A03, A04, A09, A02, A07, A06, A05};
    }

    public static EnumC1700ec valueOf(String r3) {
        return (EnumC1700ec) Enum.valueOf(EnumC1700ec.class, r3);
    }

    public static EnumC1700ec[] values() {
        return (EnumC1700ec[]) A01.clone();
    }
}
