package com.facebook.ads.redexgen.X;

import android.content.SharedPreferences;
import com.facebook.ads.internal.util.process.ProcessUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.oy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2329oy {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 82);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A00 = new byte[]{-60, -48, -50, -113, -57, -62, -60, -58, -61, -48, -48, -52, -113, -62, -59, -44, -113, -54, -49, -43, -58, -45, -49, -62, -51, -113, -62, -59, -44, -64, -44, -47, -64, -44, -43, -48, -45, -62, -56, -58};
    }

    public C2329oy() {
    }

    public static SharedPreferences A00(C2097lA r3) {
        return r3.getSharedPreferences(ProcessUtils.getProcessSpecificName(A01(0, 40, 15), r3), 0);
    }

    public final int A03(C2097lA r3, String r4, int r5) {
        return A00(r3).getInt(r4, r5);
    }

    public final String A04(C2097lA r3, String r4, String r5) {
        return A00(r3).getString(r4, r5);
    }

    public final void A05(C2097lA r3, String r4, int r5) {
        SharedPreferences btSP = A00(r3);
        btSP.edit().putInt(r4, r5).apply();
    }

    public final void A06(C2097lA r3, String r4, String r5) {
        SharedPreferences btSP = A00(r3);
        btSP.edit().putString(r4, r5).apply();
    }
}
