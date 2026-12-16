package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import com.facebook.ads.internal.settings.AdInternalSettings;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2361pW {
    public static byte[] A00;
    public static final Handler A01 = null;
    public static final Set<String> A02 = null;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_CONNECTION_TIMED_OUT);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A00 = new byte[]{-60, -52, 8, 13, 23, 20, 16, 5, 29, 9, 8, -60, 10, 19, 22, -60, 24, 9, 23, 24, -60, 5, 8, 23, -60, 19, 18, 16, 29, -51, -4, 8, 6, -57, -1, -6, -4, -2, -5, 8, 8, 4, -57, 4, -6, 13, -6, 7, -6, 61, 73, 71, 8, 64, 59, 61, 63, 60, 73, 73, 69, 8, 81, 59, 69, 67, 84, 59, 77, 66, 67};
    }

    static {
        A03();
        A02 = new HashSet();
        A01 = new Handler(Looper.getMainLooper());
    }

    public static /* synthetic */ Handler A00() {
        return A01;
    }

    public static /* synthetic */ Set A02() {
        return A02;
    }

    public static void A04(Context r3, String r4) {
        if (AdInternalSettings.isTestMode(r3) == false) goto L6;
        String r5 = r4 + A01(0, 30, 46);
        return;
    }

    public static void A05(C0951Hb r4, InterfaceC2398q8 r5, String r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (A02.contains(r6) == true) goto L11;
        boolean isPackageInstalled = A08(r4.getPackageManager(), r6);
        if (isPackageInstalled == false) goto L10;
        r5.AGB(r6);
        return;
    L10:
        A02.add(r6);
        A01.removeCallbacksAndMessages(null);
        RunnableC2360pV r3 = new RunnableC2360pV(new int[]{0}, r6, r4, r5);
        A01.postDelayed(r3, 1000);
        return;
    }

    public static void A06(C0951Hb r4, String r5) {
        if (r4.getPackageName().equals(A01(30, 19, 35)) == false) goto L5;
    L6:
        boolean isWithinFB = true;
    L8:
        if (isWithinFB == false) goto L11;
        A01.removeCallbacksAndMessages(null);
        A02.remove(r5);
        return;
    L11:
        AbstractC1803gJ.A00(r4).A0K(r5, null, 5);
        return;
    L5:
        if (r4.getPackageName().equals(A01(49, 22, 100)) == true) goto L6;
        isWithinFB = false;
        goto L8
    }

    public static void A07(C0951Hb r4, String r5, InterfaceC2398q8 r6) {
        if (r4.getPackageName().equals(A01(30, 19, 35)) == false) goto L5;
    L6:
        boolean isWithinFB = true;
    L7:
        if (isWithinFB == false) goto L10;
        A05(r4, r6, r5);
        return;
    L10:
        AbstractC1803gJ.A00(r4).A0K(r5, r6, 4);
        return;
    L5:
        if (r4.getPackageName().equals(A01(49, 22, 100)) == true) goto L6;
        isWithinFB = false;
        goto L7
    }

    public static boolean A08(PackageManager r3, String r4) {
        if (r3 != null) goto L9;
        return false;
    L9:
        r3.getPackageGids(r4);     // Catch: PackageManager.NameNotFoundException -> L6
        return true;
    L6:
        return false;
    }

    public static /* synthetic */ boolean A09(PackageManager r3, String r4) {
        return A08(r3, r4);
    }
}
