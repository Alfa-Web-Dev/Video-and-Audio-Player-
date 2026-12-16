package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum YL extends Enum<YL> {
    public static byte[] A01;
    public static final /* synthetic */ YL[] A02 = null;
    public static final YL A03 = null;
    public static final YL A04 = null;
    public String A00;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 86);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A01 = new byte[]{-99, -84, -93, -93, -22, 15, 23, 2, 13, 10, 5, -63, 20, 6, 19, 23, 6, 19, -63, 19, 6, 20, 17, 16, 15, 20, 6, -37, -63, -58, 20, -34, -40, -40, -29, 36, 51, 42, 42, 50, 44, 44, 55};
    }

    static {
        A02();
        String r3 = A01(35, 4, 104);
        A03 = new YL(A01(0, 4, 1), 0, r3);
        String r4 = A01(39, 4, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE);
        A04 = new YL(A01(31, 4, 61), 1, r4);
        A02 = A03();
    }

    public YL(String r3, int r4, String r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    public static YL A00(String r6) {
        YL[] r4 = values();
        int r3 = r4.length;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L9;
        YL r7 = r4[r5];
        if (r7.A00.equals(r6) == true) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        return r7;
    L9:
        throw new IllegalArgumentException(String.format(Locale.US, A01(4, 27, 75), new Object[]{r6}));
    }

    public static /* synthetic */ YL[] A03() {
        return new YL[]{A03, A04};
    }

    public static YL valueOf(String r3) {
        return (YL) Enum.valueOf(YL.class, r3);
    }

    public static YL[] values() {
        return (YL[]) A02.clone();
    }
}
