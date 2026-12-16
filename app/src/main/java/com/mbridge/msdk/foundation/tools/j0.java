package com.mbridge.msdk.foundation.tools;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f54178a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f54179b = null;

    static {
        char[] r3 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
        f54178a = r3;
        int[] r4 = new int[256];
        f54179b = r4;
        Arrays.fill(r4, -1);
        int r5 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        f54179b[f54178a[r6]] = r6;
        r6 = r6 + 1;
        goto L3
    L5:
        f54179b[61] = 0;
    }

    public static String a(String r3) {
        byte[] r4 = b(r3);
        if (r4 != null) goto L5;
        return "";
    L5:
        if (r4.length != 0) goto L8;
        return "";
    L8:
        return new String(r4, StandardCharsets.UTF_8);
    }

    public static byte[] b(String r17) {
        int r3 = r17.length();
        if (r3 == 0) goto L5;
        int r4 = r3 - 1;
        int r5 = 0;
    L7:
        if (r5 >= r4) goto L11;
        if (f54179b[r17.charAt(r5) & 255] >= 0) goto L11;
        r5 = r5 + 1;
    L11:
        if (r4 <= 0) goto L16;
        if (f54179b[r17.charAt(r4) & 255] >= 0) goto L16;
        r4 = r4 - 1;
    L16:
        if (r17.charAt(r4) == '=') goto L18;
        int r6 = 0;
    L22:
        int r7 = (r4 - r5) + 1;
        if (r3 > 76) goto L25;
        int r8 = 0;
    L30:
        int r9 = (((r7 - r8) * 6) >> 3) - r6;
        byte[] r10 = new byte[r9];
        int r11 = (r9 / 3) * 3;
        int r12 = 0;
        int r13 = 0;
    L31:
        if (r12 >= r11) goto L38;
        int[] r14 = f54179b;
        int r15 = r5 + 4;
        int r16 = r14[r17.charAt(r5 + 3)] | (((r14[r17.charAt(r5 + 1)] << 12) | (r14[r17.charAt(r5)] << 18)) | (r14[r17.charAt(r5 + 2)] << 6));
        r10[r12] = (byte) (r16 >> 16);
        int r18 = r12 + 2;
        r10[r12 + 1] = (byte) (r16 >> 8);
        r12 = r12 + 3;
        r10[r18] = (byte) r16;
        if (r8 <= 0) goto L37;
        r13 = r13 + 1;
        if (r13 != 19) goto L37;
        r5 = r5 + 6;
        r13 = 0;
    L37:
        r5 = r15;
        goto L31
    L38:
        if (r12 >= r9) goto L46;
        int r19 = 0;
        int r110 = 0;
    L41:
        if (r5 > (r4 - r6)) goto L43;
        r19 = r19 | (f54179b[r17.charAt(r5)] << (18 - (r110 * 6)));
        r110 = r110 + 1;
        r5 = r5 + 1;
        goto L41
    L43:
        int r20 = 16;
    L44:
        if (r12 >= r9) goto L46;
        r10[r12] = (byte) (r19 >> r20);
        r20 = r20 - 8;
        r12 = r12 + 1;
    L46:
        return r10;
    L25:
        if (r17.charAt(76) != '\r') goto L27;
        int r21 = r7 / 78;
    L28:
        r8 = r21 << 1;
        goto L30
    L27:
        r21 = 0;
        goto L28
    L18:
        if (r17.charAt(r4 - 1) != '=') goto L20;
        r6 = 2;
        goto L22
    L20:
        r6 = 1;
        goto L22
    L5:
        return new byte[0];
    }
}
