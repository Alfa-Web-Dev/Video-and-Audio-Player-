package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2416qQ {
    public static byte[] A00;
    public static String[] A01;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 90);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A00 = new byte[]{-47, -34, -44, -30, -33, -39, -44, -98, -32, -43, -30, -35, -39, -29, -29, -39, -33, -34, -98, -79, -77, -77, -75, -61, -61, -49, -66, -75, -60, -57, -65, -62, -69, -49, -61, -60, -79, -60, -75, 41, 53, 52, 52, 43, 41, 58, 47, 60, 47, 58, 63};
    }

    static {
        A01 = new String[]{"jOafuIGjbmGqGJCoIRCXQtou", "4aVS6XGMEh0UEp1LrL0", "WT7BdI1qWTWyKDUxoAWdDMpw07Ptfw8", "q0ourOn8MOENNWhqaGRKGcv5B4gp2pTE", "Hqz5MCTyQHD2ORxnmIkx6S6it7H3yU", "Fz45vwCH8U7UwOfOH", "", "zqPhk"};
        A02();
    }

    public static EnumC2415qP A00(Context r3) {
        int result = r3.checkCallingOrSelfPermission(A01(0, 39, 22));
        if (result != 0) goto L5;
        NetworkInfo r4 = ((ConnectivityManager) r3.getSystemService(A01(39, 12, 108))).getActiveNetworkInfo();
        if (r4 == null) goto L11;
        if (r4.isConnected() == false) goto L11;
        int result2 = r4.getType();
        if (result2 != 0) goto L29;
        int result3 = r4.getSubtype();
        switch(result3) {
            case 1: goto L27;
            case 2: goto L27;
            case 3: goto L20;
            case 4: goto L27;
            case 5: goto L20;
            case 6: goto L20;
            case 7: goto L27;
            case 8: goto L20;
            case 9: goto L20;
            case 10: goto L20;
            case 11: goto L27;
            case 12: goto L20;
            case 13: goto L19;
            case 14: goto L20;
            case 15: goto L20;
            default: goto L17;
        };
    L20:
        EnumC2415qP r5 = EnumC2415qP.A04;
        String[] r6 = A01;
        String r7 = r6[7];
        String r8 = r6[1];
        int r9 = r7.length();
        int result4 = r8.length();
        if (r9 == result4) goto L25;
        String[] r10 = A01;
        r10[5] = "oOnk32K9Wq3P4PSiK";
        r10[2] = "1DJY3gVRyF4DGenl9OyLPgUFJXOtxby";
        return r5;
    L25:
        throw new RuntimeException();
    L17:
        return EnumC2415qP.A08;
    L19:
        return EnumC2415qP.A05;
    L27:
        return EnumC2415qP.A03;
    L29:
        return EnumC2415qP.A06;
    L11:
        return EnumC2415qP.A07;
    L5:
        return EnumC2415qP.A08;
    }
}
