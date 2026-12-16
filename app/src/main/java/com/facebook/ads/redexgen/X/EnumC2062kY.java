package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2062kY extends Enum<EnumC2062kY> {
    public static byte[] A00;
    public static String[] A01;
    public static final /* synthetic */ EnumC2062kY[] A02 = null;
    public static final EnumC2062kY A03 = null;
    public static final EnumC2062kY A04 = null;
    public static final EnumC2062kY A05 = null;
    public static final EnumC2062kY A06 = null;
    public static final EnumC2062kY A07 = null;
    public static final EnumC2062kY A08 = null;
    public static final EnumC2062kY A09 = null;
    public static final EnumC2062kY A0A = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_PROXY_AUTH_REQUESTED);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{-32, -27, -18, -31, -33, -16, 33, 14, 33, 59, 48, 33, 47, 48, 38, 34, 20, 33, -40, -39, -23, -47, -41, -35, 51, 38, 39, 45, 38, 36, 53, 42, 48, 47, 17, 3, 16, 20, 7, 1, 3, -45, -56, -63, -46, -59, -60, -33, -48, -46, -59, -58, -45, -20, -35, -21, -20};
        if (A01[2].length() == 8) goto L7;
        String[] r3 = A01;
        r3[0] = "DvjmlCDZrG7ugg1eBxWx0Q";
        r3[5] = "Ich4sOWHv";
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"BGUY0sC2OmxA2doDHn0327", "P6odxXFdazI3wRxxaautCDOJnE5IXOEL", "YpgtdpkYY", "Rp0aJS5Umkn5PDWDdKEfRtTObnscQr7T", "72Qmn9vtGlfGU4IOG4pO1VGPznnZLp8H", "vlDJQFOxj", "KU9ywI5o6izvQy", "g1Go6XqGfOZw81oZCaqZo9FmGWFOGKat"};
        A01();
        A09 = new EnumC2062kY(A00(41, 12, 1), 0);
        A05 = new EnumC2062kY(A00(14, 4, 97), 1);
        A03 = new EnumC2062kY(A00(0, 6, 29), 2);
        A07 = new EnumC2062kY(A00(24, 10, 98), 3);
        A08 = new EnumC2062kY(A00(34, 7, 63), 4);
        A06 = new EnumC2062kY(A00(18, 6, 11), 5);
        A04 = new EnumC2062kY(A00(6, 8, 93), 6);
        A0A = new EnumC2062kY(A00(53, 4, 25), 7);
        A02 = A02();
    }

    public EnumC2062kY(String r3, int r4) {
        super(r3, r4);
    }

    public static /* synthetic */ EnumC2062kY[] A02() {
        return new EnumC2062kY[]{A09, A05, A03, A07, A08, A06, A04, A0A};
    }

    public static EnumC2062kY valueOf(String r3) {
        return (EnumC2062kY) Enum.valueOf(EnumC2062kY.class, r3);
    }

    public static EnumC2062kY[] values() {
        return (EnumC2062kY[]) A02.clone();
    }
}
