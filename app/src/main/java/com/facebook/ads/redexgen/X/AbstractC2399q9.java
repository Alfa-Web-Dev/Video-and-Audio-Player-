package com.facebook.ads.redexgen.X;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.q9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2399q9 {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A00 = new byte[]{38, 42, 40, 107, 35, 36, 38, 32, 39, 42, 42, 46, 107, 46, 36, 49, 36, 43, 36};
    }

    public static PackageInfo A00(C2097lA r3) {
        return A01(r3, A02(0, 19, 59));
    }

    public static PackageInfo A01(C2097lA r3, String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return null;
    L5:
        PackageManager r5 = r3.getPackageManager();
        if (r5 != null) goto L13;
        return null;
    L13:
        return r5.getPackageInfo(r4, 1);
    L12:
        return null;
    L11:
        return null;
    }

    public static boolean A04(C2097lA r3, String r4) {
        PackageInfo packageInfo = A01(r3, r4);
        if (packageInfo == null) goto L6;
        return true;
    L6:
        return false;
    }
}
