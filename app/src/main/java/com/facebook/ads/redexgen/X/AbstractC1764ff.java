package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ff, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1764ff {
    public static byte[] A00;
    public static final LinkedHashMap<String, C1762fd> A01 = null;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 109);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A00 = new byte[]{-14, 3, 41, 43, 40, 38, 40, 24, 28, 40, 29, 30, 59, 61, 58, 56, 58, 42, 46, 58, 47, 48, 42, 55, 44, 45, 48, 55, 42, 62, 64, 45, 63, 52, 63, 55, 48, 3, 5, 2, 0, 2, -14, -10, 2, -9, -8, -14, -1, -12, -11, -8, -1, -14, 7, -4, 7, -1, -8};
    }

    static {
        A02();
        A01 = new C1763fe(10, 0.75f, true);
    }

    public static C1762fd A00(String r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        LinkedHashMap<String, C1762fd> r4 = A01;
        monitor-enter(r4);
        C1762fd r5 = A01.get(r3);     // Catch: Throwable -> L10
        monitor-exit(r4);     // Catch: Throwable -> L10
        return r5;
    L10:
        th = move-exception;
        throw th;
    }

    public static void A03(String r3, C1762fd r4) {
        if (r3.isEmpty() == false) goto L5;
        return;
    L5:
        LinkedHashMap<String, C1762fd> r5 = A01;
        monitor-enter(r5);
        A01.put(r3, r4);     // Catch: Throwable -> L10
        monitor-exit(r5);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public static void A04(JSONObject r10, C1758fZ r11) {
        String brandName = r10.optString(A01(2, 10, 76));
        if (brandName.isEmpty() == false) goto L5;
        return;
    L5:
        String code = A01(37, 22, 38);
        String brandIconUrl = r10.optString(code);
        String code2 = A01(12, 25, 94);
        String r3 = r10.optString(code2);
        String labelTitle = null;
        if (r11 == null) goto L19;
        String labelSubtitle = r11.A02();
    L8:
        if (r11 == null) goto L18;
        String r9 = r11.A01();
    L10:
        String code3 = A01(0, 2, 34);
        String r4 = r10.optString(code3);
        if (brandIconUrl.isEmpty() == false) goto L14;
        brandIconUrl = null;
    L14:
        if (r3.isEmpty() == false) goto L17;
    L15:
        A03(r4, new C1762fd(brandName, brandIconUrl, labelTitle, labelSubtitle, r9));
        return;
    L17:
        labelTitle = r3;
        goto L15
    L18:
        r9 = null;
        goto L10
    L19:
        labelSubtitle = null;
        goto L8
    }
}
