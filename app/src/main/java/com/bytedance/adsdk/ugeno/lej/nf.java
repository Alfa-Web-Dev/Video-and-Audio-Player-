package com.bytedance.adsdk.ugeno.lej;

import android.os.Build;
import android.text.TextUtils;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class nf {
    public static List<lej> nf(BigDecimal r7, String r8, Locale r9, int r10, int r11, int r12) {
        if (r7 == null) goto L22;
        if (TextUtils.isEmpty(r8) == true) goto L22;
        if (r9 == null) goto L22;
        String r3 = r8.trim().toUpperCase(Locale.ROOT);
        if (Build.VERSION.SDK_INT < 30) goto L10;
        Locale r4 = r9;
        List<lej> r13 = sh.nf(r7, r3, r4, r10, r11, r12);
    L12:
        if (qam(r4) == false) goto L20;
        int r14 = 0;
    L15:
        if (r14 >= r13.size()) goto L20;
        lej r15 = r13.get(r14);
        String r16 = qam(r15.nf());
        if (r16.equals(r15.nf()) == true) goto L19;
        r13.set(r14, new lej(r15.qam(), r16, r15.lej(), r15.sh()));
    L19:
        r14 = r14 + 1;
    L20:
        return r13;
    L10:
        r4 = r9;
        r13 = qam.nf(r7, r3, r4, r10, r11, r12);
    L22:
        return Collections.EMPTY_LIST;
    }

    public static String qam(BigDecimal r7, String r8, Locale r9, int r10, int r11, int r12) {
        if (r7 != null) goto L4;
        return "";
    L4:
        if (TextUtils.isEmpty(r8) == true) goto L18;
        if (r9 == null) goto L19;
        String r3 = r8.trim().toUpperCase(Locale.ROOT);
        if (Build.VERSION.SDK_INT < 30) goto L10;
        Locale r4 = r9;
        String r13 = sh.qam(r7, r3, r4, r10, r11, r12);
    L12:
        if (qam(r4) == true) goto L14;
        return r13;
    L14:
        return qam(r13);
    L10:
        r4 = r9;
        r13 = qam.qam(r7, r3, r4, r10, r11, r12);
        goto L12
    L19:
        return "";
    L18:
        return "";
    }

    private static boolean qam(Locale r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        return "ar".equalsIgnoreCase(r3.getLanguage());
    }

    private static String qam(String r6) {
        if (r6 != null) goto L4;
        return r6;
    L4:
        if (r6.isEmpty() == true) goto L31;
        StringBuilder r3 = new StringBuilder();
        char[] r7 = r6.toCharArray();
        int r4 = r7.length;
        int r5 = 0;
    L7:
        if (r5 >= r4) goto L24;
        char r8 = r7[r5];
        if (Character.isDigit(r8) == false) goto L16;
        int r9 = Character.getNumericValue(r8);
        if (r9 >= 0) goto L13;
    L21:
        r3.append(r8);
    L22:
        r5 = r5 + 1;
        goto L7
    L13:
        if (r9 > 9) goto L21;
        r3.append((char) (r9 + 48));
        goto L22
    L16:
        if (r8 != 1644) goto L19;
        r3.append(',');
        goto L22
    L19:
        if (r8 != 1643) goto L21;
        r3.append('.');
        goto L22
    L24:
        return r3.toString();
    L31:
        return r6;
    }
}
