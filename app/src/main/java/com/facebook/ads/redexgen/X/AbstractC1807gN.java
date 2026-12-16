package com.facebook.ads.redexgen.X;

import com.facebook.ads.CacheFlag;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1807gN {
    public static byte[] A00;
    public static String[] A01;
    public static final HashMap<String, CacheFlag> A02 = null;
    public static final HashMap<CacheFlag, String> A03 = null;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r9 = A01;
        String r10 = r9[1];
        String r11 = r9[0];
        if (r10.charAt(22) != r11.charAt(22)) goto L6;
        A01[2] = "1oiMVSRbwOeIa0T6GP6G0j2MJvvTCWpD";
        if (r7 >= r8) goto L15;
        byte r12 = r3[r7];
        if (A01[2].charAt(29) != 'W') goto L12;
        String[] r13 = A01;
        r13[6] = "8xJh4rvE5fTdL3M0ChyhXfTHjjF";
        r13[7] = "i0rIhT0UpCtxGl53MOF2Fd5nLBk";
        r3[r7] = (byte) ((r12 ^ r6) ^ 96);
        r7 = r7 + 1;
        goto L3
    L12:
        throw new RuntimeException();
    L15:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A03() {
        A00 = new byte[]{61, 54, 60, 48, 49, 116, 112, 124, 122, 120, 70, 71, 70, 77, 7, 28, 25, 28, 29, 5, 28, 122, 101, 104, 105, 99};
    }

    static {
        A01 = new String[]{"clLZYsvE0tPy51tUZC4MogQduYykR52c", "lIEzMI1Fonr4PelfwTzyztQFsyVhf9Ip", "TKGJLfPNKEz49BEpN0NSVjcPCCgCyWSJ", "cZEnp34x0miDoRW1lF5qB", "MYtk66WDjwYbBfGksqsyV", "MltLsCEnY2PnyXwzhPgr0Wnj1nnS0bJG", "gkTktSSw1X1Dow6kMgw10RcVXUs", "ZuSWLm64POnoRfEkuKjWr8AtWtL"};
        A03();
        A03 = new HashMap();
        A02 = new HashMap();
        A04(CacheFlag.NONE, A00(10, 4, 72));
        A04(CacheFlag.ICON, A00(1, 4, 63));
        A04(CacheFlag.IMAGE, A00(5, 5, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE));
        A04(CacheFlag.VIDEO, A00(21, 5, 108));
    }

    public static String A01(EnumSet<CacheFlag> cacheFlags) {
        if (cacheFlags != null) goto L5;
        return null;
    L5:
        StringBuilder r5 = new StringBuilder();
        Iterator r4 = cacheFlags.iterator();
    L7:
        if (r4.hasNext() == false) goto L13;
        CacheFlag r3 = (CacheFlag) r4.next();
        String r6 = A03.get(r3);
        if (r6 != null) goto L11;
        r6 = A00(14, 7, 18);
    L11:
        r5.append(r6).append(A00(0, 1, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE));
        goto L7
    L13:
        return r5.toString();
    }

    public static EnumSet<CacheFlag> A02(String r6) {
        if (r6 != null) goto L5;
        return null;
    L5:
        EnumSet<CacheFlag> r5 = EnumSet.noneOf(CacheFlag.class);
        String[] r4 = r6.split(A00(0, 1, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE));
        int r3 = r4.length;
        int r7 = 0;
    L6:
        if (r7 >= r3) goto L8;
        String r8 = r4[r7];
        r5.add(A02.get(r8));
        r7 = r7 + 1;
        goto L6
    L8:
        return r5;
    }

    public static void A04(CacheFlag r3, String r4) {
        A03.put(r3, r4);
        A02.put(r4, r3);
    }
}
