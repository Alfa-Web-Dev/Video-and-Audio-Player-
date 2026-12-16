package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class IO {
    public static byte[] A00;
    public static final String[] A01 = null;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 65);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A00 = new byte[]{116, 123, 113, 103, 122, 124, 113, 59, 124, 123, 97, 112, 123, 97, 59, 116, 118, 97, 124, 122, 123, 59, 67, 92, 80, 66, 56, 55, 61, 43, 54, 48, 61, 119, 42, 44, 41, 41, 54, 43, 45, 119, 58, 44, 42, 45, 54, 52, 45, 56, 59, 42, 119, 16, 26, 44, 42, 45, 54, 52, 13, 56, 59, 42, 26, 56, 53, 53, 59, 56, 58, 50, 99, 108, 102, 112, 109, 107, 102, 44, 113, 119, 114, 114, 109, 112, 118, 44, 97, 119, 113, 118, 109, 111, 118, 99, 96, 113, 44, 75, 65, 119, 113, 118, 109, 111, 86, 99, 96, 113, 81, 103, 112, 116, 107, 97, 103, 24, 4, 4, 0, 74, 95, 95};
    }

    static {
        A02();
        A01 = new String[]{A01(72, 45, 67), A01(26, 46, 24)};
    }

    public IO() {
    }

    public static int A00(Context r3) {
        if (A03() == true) goto L17;
        return 2;
    L17:
        String packageName = AbstractC0990Io.A03(r3.getApplicationContext(), null);     // Catch: Throwable -> L15
        if (packageName != null) goto L11;
        return 1;
    L11:
        if (A04(r3, packageName) == false) goto L14;
        return 0;
    L14:
        return 4;
    L15:
        return 3;
    }

    public static boolean A03() {
        ClassLoader r5 = IO.class.getClassLoader();
        String[] r4 = A01;
        int r3 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L7;
        Class.forName(r4[r6], false, r5);     // Catch: Throwable -> L6
        r6 = r6 + 1;     // Catch: Throwable -> L6
    L6:
        return false;
    L7:
        return true;
    }

    public static boolean A04(Context r5, String r6) {
        Intent probeIntent = new Intent(A01(0, 26, 84), Uri.parse(A01(Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, 7, 49))).setPackage(r6);     // Catch: Throwable -> L7
        if (probeIntent.resolveActivity(r5.getPackageManager()) == null) goto L10;
        return true;
    L10:
        return false;
    L7:
        return false;
    }
}
