package com.facebook.ads.redexgen.X;

import android.content.SharedPreferences;
import com.facebook.ads.internal.util.process.ProcessUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ka, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2064ka {
    public static byte[] A01;
    public SharedPreferences A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 78);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{-41, -38, -20, -37, -24, -22, -33, -23, -33, -28, -35, -65, -38, -32, -13, -13, -15, -24, -31, -12, -13, -24, -18, -19, -56, -29, 1, -1, 1, 6, 3, -14, -15, -16, -4, -6, -69, -13, -18, -16, -14, -17, -4, -4, -8, -69, -18, -15, 0, -69, -10, -15, -13, -18, -39, -42, -38, -42, -31, -82, -47, -63, -33, -50, -48, -40, -42, -37, -44};
    }

    public C2064ka(C2097lA r4) {
        this.A00 = r4.getSharedPreferences(ProcessUtils.getProcessSpecificName(A00(33, 21, 63), r4), 0);
    }

    public final C2063kZ A02() {
        SharedPreferences r3 = this.A00;
        String r4 = A00(0, 13, 40);
        if (r3.contains(r4) == false) goto L7;
        String r5 = this.A00.getString(r4, A00(0, 0, 80));
        boolean r6 = this.A00.getBoolean(A00(54, 15, 31), false);
        long r7 = this.A00.getLong(A00(26, 7, 80), -1);
        return new C2063kZ(r5, r6, EnumC2062kY.A09, r7);
    L7:
        return C2063kZ.A00();
    }

    public final String A03() {
        return this.A00.getString(A00(13, 13, 49), A00(0, 0, 80));
    }

    public final void A04(C2063kZ r5) {
        SharedPreferences.Editor r3 = this.A00.edit();
        r3.putString(A00(0, 13, 40), r5.A03());
        r3.putBoolean(A00(54, 15, 31), r5.A04());
        r3.putLong(A00(26, 7, 80), r5.A01());
        r3.apply();
    }

    public final void A05(String r5) {
        SharedPreferences.Editor r3 = this.A00.edit();
        r3.putString(A00(13, 13, 49), r5);
        r3.apply();
    }
}
