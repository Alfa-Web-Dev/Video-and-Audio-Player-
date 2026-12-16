package com.bytedance.sdk.openadsdk.core.xi.nf;

import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class nf {
    public static long[] qam(String r18, long r19) {
        if (r18 == null) goto L32;
        if (r18.isEmpty() == true) goto L32;
        if (r19 <= 0) goto L32;
        Matcher r3 = Pattern.compile("bytes\\s*=\\s*(\\d*)\\s*-\\s*(\\d*)", 2).matcher(r18);
        if (r3.matches() == false) goto L12;
        String r8 = r3.group(1);     // Catch: Throwable -> L18
        String r4 = r3.group(2);     // Catch: Throwable -> L18
        boolean r9 = TextUtils.isEmpty(r8);     // Catch: Throwable -> L18
        boolean r10 = TextUtils.isEmpty(r4);     // Catch: Throwable -> L18
        if (r9 == true) goto L20;
        if (r10 == true) goto L20;
        long r11 = Long.parseLong(r8);     // Catch: Throwable -> L18
        long r12 = Long.parseLong(r4);     // Catch: Throwable -> L18
    L26:
        return qam(r11, r12, r19);
    L20:
        if (r9 == true) goto L23;
        r11 = Long.parseLong(r8);     // Catch: Throwable -> L18
    L22:
        r12 = r19 - 1;     // Catch: Throwable -> L18
        goto L26
    L23:
        if (r10 == true) goto L28;
        r11 = r19 - Long.parseLong(r4);     // Catch: Throwable -> L18
        goto L22
    L28:
        return new long[]{0, r19 - 1};
    L18:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAu49T+chhg==", "ae8jkgaUbMaET8VomBisOw==", "S+8/hgaOaMmHTw==", 56);
        return new long[]{0, r19 - 1};
    L12:
        return new long[]{0, r19 - 1};
    L32:
        return new long[]{0, r19 - 1};
    }

    private static long[] qam(long r3, long r5, long r7) {
        if (r3 >= 0) goto L6;
        r3 = 0;
    L6:
        if (r5 < r7) goto L9;
        r5 = r7 - 1;
    L9:
        if (r3 <= r5) goto L11;
        return null;
    L11:
        if (r3 < r7) goto L14;
        return null;
    L14:
        return new long[]{r3, r5};
    }
}
