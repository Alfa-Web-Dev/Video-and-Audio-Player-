package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.webkit.WebView;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.td, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2615td {
    public static byte[] A00;
    public static String[] A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r9 = A01;
        if (r9[2].charAt(11) == r9[3].charAt(11)) goto L11;
        A01[0] = "y3Jx6HlNhV60F8H6sy5VNq1urpo6ww";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] - r6) - 46);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A02() {
        A00 = new byte[]{-4, -3, 10, 16, 15, -43, -3, 7, -4, 9, 6, -81, -69, -69, -73, -70, -127, 118, 118, -66, -66, -66, 117, 108, -70, 117, -83, -88, -86, -84, -87, -74, -74, -78, 117, -86, -74, -76, -70, -58, -58, -62, -59, -116, -127, -127, -55, -55, -55, -128, -72, -77, -75, -73, -76, -63, -63, -67, -128, -75, -63, -65, -127};
    }

    static {
        A01 = new String[]{"y0bG", "5JZfgaaWSogkW6CLjfjWUpC4SZDBnyft", "n2Gy4uoDZ6R42oJOJFciNGvUDpuCFsrY", "5ngtkuzSlt3rkDwwAmiTxWGxDtSc3Osy", "THEbbJWzjj3eFDlXZnSzsYrmSmbq8w3u", "z1FkhoLSx5iYuLnsFM", "3teRnM8c4jgHocWnqrQSqB4Xqv7CtSGf", "kWJrKkGk49E8x2kcQZmrso6J6ECpLyYL"};
        A02();
    }

    public static String A01(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L7;
        return A00(38, 25, 36);
    L7:
        return String.format(Locale.US, A00(11, 27, 25), new Object[]{r5});
    }

    public static void A03(WebView r3) {
        r3.loadUrl(A00(0, 11, 109));
        r3.clearCache(true);
    }

    public static void A04(WebView r3) {
        r3.getSettings().setMixedContentMode(0);
    }
}
