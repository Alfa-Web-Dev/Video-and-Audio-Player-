package com.fasterxml.jackson.core.io;

import androidx.exifinterface.media.ExifInterface;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes3.dex */
public final class NumberOutput {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f31920a = 1000000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f31921b = 1000000000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static long f31922c = 10000000000L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static long f31923d = 1000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static long f31924e = -2147483648L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static long f31925f = 2147483647L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final String f31926g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final char[] f31927h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final char[] f31928i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final byte[] f31929j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final String[] f31930k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final String[] f31931l = null;

    static {
        f31926g = String.valueOf(Long.MIN_VALUE);
        f31927h = new char[4000];
        f31928i = new char[4000];
        int r3 = 0;
        int r4 = 0;
        int r5 = 0;
    L4:
        if (r4 >= 10) goto L21;
        char r6 = (char) (r4 + 48);
        if (r4 != 0) goto L8;
        char r7 = 0;
    L9:
        int r8 = 0;
    L10:
        if (r8 >= 10) goto L20;
        char r9 = (char) (r8 + 48);
        if (r4 != 0) goto L15;
        if (r8 != 0) goto L15;
        char r10 = 0;
    L16:
        int r11 = 0;
    L17:
        if (r11 >= 10) goto L19;
        char r12 = (char) (r11 + 48);
        char[] r13 = f31927h;
        r13[r5] = r7;
        int r14 = r5 + 1;
        r13[r14] = r10;
        int r15 = r5 + 2;
        r13[r15] = r12;
        char[] r16 = f31928i;
        r16[r5] = r6;
        r16[r14] = r9;
        r16[r15] = r12;
        r5 = r5 + 4;
        r11 = r11 + 1;
        goto L17
    L19:
        r8 = r8 + 1;
    L15:
        r10 = r9;
        goto L16
    L20:
        r4 = r4 + 1;
        goto L4
    L8:
        r7 = r6;
        goto L9
    L21:
        f31929j = new byte[4000];
    L22:
        if (r3 >= 4000) goto L24;
        f31929j[r3] = (byte) f31928i[r3];
        r3 = r3 + 1;
        goto L22
    L24:
        f31930k = new String[]{"0", "1", "2", ExifInterface.GPS_MEASUREMENT_3D, "4", CampaignEx.CLICKMODE_ON, "6", "7", "8", "9", "10"};
        f31931l = new String[]{"-1", "-2", "-3", "-4", "-5", "-6", "-7", "-8", "-9", "-10"};
    }

    private static int a(long r6) {
        long r3 = f31922c;
        int r4 = 10;
    L4:
        if (r6 < r3) goto L9;
        if (r4 == 19) goto L9;
        r4 = r4 + 1;
        long r5 = r3 << 3;
        r3 = (r3 << 1) + r5;
    L9:
        return r4;
    }

    private static int b(int r4, byte[] r5, int r6) {
        int r7 = r4 << 2;
        byte[] r3 = f31929j;
        int r8 = r7 + 1;
        r5[r6] = r3[r7];
        int r9 = r6 + 2;
        r5[r6 + 1] = r3[r8];
        int r10 = r6 + 3;
        r5[r9] = r3[r7 + 2];
        return r10;
    }

    private static int c(int r4, char[] r5, int r6) {
        int r7 = r4 << 2;
        char[] r3 = f31928i;
        int r8 = r7 + 1;
        r5[r6] = r3[r7];
        int r9 = r6 + 2;
        r5[r6 + 1] = r3[r8];
        int r10 = r6 + 3;
        r5[r9] = r3[r7 + 2];
        return r10;
    }

    public static int d(int r4, byte[] r5, int r6) {
        if (r4 >= 0) goto L9;
        if (r4 == Integer.MIN_VALUE) goto L6;
        r5[r6] = 45;
        r4 = -r4;
        r6 = r6 + 1;
        goto L9
    L6:
        return h(r4, r5, r6);
    L9:
        if (r4 < f31920a) goto L11;
        int r3 = f31921b;
        if (r4 < r3) goto L23;
        boolean r7 = true;
    L24:
        if (r7 == false) goto L30;
        r4 = r4 - r3;
        if (r4 < r3) goto L29;
        r4 = r4 - r3;
        int r8 = r6 + 1;
        r5[r6] = 50;
    L28:
        r6 = r8;
        goto L30
    L29:
        r8 = r6 + 1;
        r5[r6] = 49;
    L30:
        int r9 = r4 / 1000;
        int r10 = r4 - (r9 * 1000);
        int r11 = r9 / 1000;
        int r12 = r9 - (r11 * 1000);
        if (r7 == false) goto L33;
        int r13 = b(r11, r5, r6);
    L35:
        return b(r10, r5, b(r12, r5, r13));
    L33:
        r13 = f(r11, r5, r6);
        goto L35
    L23:
        r7 = false;
        goto L24
    L11:
        if (r4 < 1000) goto L13;
        int r14 = r4 / 1000;
        return b(r4 - (r14 * 1000), r5, f(r14, r5, r6));
    L13:
        if (r4 >= 10) goto L17;
        int r15 = r6 + 1;
        r5[r6] = (byte) (r4 + 48);
        return r15;
    L17:
        return f(r4, r5, r6);
    }

    public static int e(int r4, char[] r5, int r6) {
        if (r4 >= 0) goto L9;
        if (r4 == Integer.MIN_VALUE) goto L6;
        r5[r6] = '-';
        r4 = -r4;
        r6 = r6 + 1;
        goto L9
    L6:
        return i(r4, r5, r6);
    L9:
        if (r4 < f31920a) goto L11;
        int r3 = f31921b;
        if (r4 < r3) goto L23;
        boolean r7 = true;
    L24:
        if (r7 == false) goto L30;
        r4 = r4 - r3;
        if (r4 < r3) goto L29;
        r4 = r4 - r3;
        int r8 = r6 + 1;
        r5[r6] = '2';
    L28:
        r6 = r8;
        goto L30
    L29:
        r8 = r6 + 1;
        r5[r6] = '1';
    L30:
        int r9 = r4 / 1000;
        int r10 = r4 - (r9 * 1000);
        int r11 = r9 / 1000;
        int r12 = r9 - (r11 * 1000);
        if (r7 == false) goto L33;
        int r13 = c(r11, r5, r6);
    L35:
        return c(r10, r5, c(r12, r5, r13));
    L33:
        r13 = g(r11, r5, r6);
        goto L35
    L23:
        r7 = false;
        goto L24
    L11:
        if (r4 < 1000) goto L13;
        int r14 = r4 / 1000;
        return c(r4 - (r14 * 1000), r5, g(r14, r5, r6));
    L13:
        if (r4 >= 10) goto L17;
        int r15 = r6 + 1;
        r5[r6] = (char) (r4 + 48);
        return r15;
    L17:
        return g(r4, r5, r6);
    }

    private static int f(int r4, byte[] r5, int r6) {
        int r7 = r4 << 2;
        char[] r3 = f31927h;
        int r8 = r7 + 1;
        char r9 = r3[r7];
        if (r9 == 0) goto L5;
        r5[r6] = (byte) r9;
        r6 = r6 + 1;
    L5:
        int r10 = r7 + 2;
        char r11 = r3[r8];
        if (r11 == 0) goto L8;
        r5[r6] = (byte) r11;
        r6 = r6 + 1;
    L8:
        int r12 = r6 + 1;
        r5[r6] = (byte) r3[r10];
        return r12;
    }

    private static int g(int r4, char[] r5, int r6) {
        int r7 = r4 << 2;
        char[] r3 = f31927h;
        int r8 = r7 + 1;
        char r9 = r3[r7];
        if (r9 == 0) goto L5;
        r5[r6] = r9;
        r6 = r6 + 1;
    L5:
        int r10 = r7 + 2;
        char r11 = r3[r8];
        if (r11 == 0) goto L8;
        r5[r6] = r11;
        r6 = r6 + 1;
    L8:
        int r12 = r6 + 1;
        r5[r6] = r3[r10];
        return r12;
    }

    public static int h(long r6, byte[] r8, int r9) {
        if (r6 >= 0) goto L16;
        if (r6 <= f31924e) goto L9;
        return d((int) r6, r8, r9);
    L9:
        if (r6 != Long.MIN_VALUE) goto L14;
        int r7 = f31926g.length();
        int r10 = 0;
    L11:
        if (r10 >= r7) goto L13;
        r8[r9] = (byte) f31926g.charAt(r10);
        r10 = r10 + 1;
        r9 = r9 + 1;
        goto L11
    L13:
        return r9;
    L14:
        r8[r9] = 45;
        r6 = -r6;
        r9 = r9 + 1;
    L19:
        int r3 = a(r6) + r9;
        int r4 = r3;
    L21:
        if (r6 <= f31925f) goto L23;
        r4 = r4 - 3;
        long r5 = f31923d;
        long r11 = r6 / r5;
        b((int) (r6 - (r5 * r11)), r8, r4);
        r6 = r11;
        goto L21
    L23:
        int r12 = (int) r6;
    L25:
        if (r12 < 1000) goto L27;
        r4 = r4 - 3;
        int r13 = r12 / 1000;
        b(r12 - (r13 * 1000), r8, r4);
        r12 = r13;
        goto L25
    L27:
        f(r12, r8, r9);
        return r3;
    L16:
        if (r6 > f31925f) goto L19;
        return d((int) r6, r8, r9);
    }

    public static int i(long r6, char[] r8, int r9) {
        if (r6 >= 0) goto L14;
        if (r6 <= f31924e) goto L9;
        return e((int) r6, r8, r9);
    L9:
        if (r6 != Long.MIN_VALUE) goto L12;
        String r7 = f31926g;
        int r10 = r7.length();
        r7.getChars(0, r10, r8, r9);
        return r9 + r10;
    L12:
        r8[r9] = '-';
        r6 = -r6;
        r9 = r9 + 1;
    L17:
        int r3 = a(r6) + r9;
        int r4 = r3;
    L19:
        if (r6 <= f31925f) goto L21;
        r4 = r4 - 3;
        long r5 = f31923d;
        long r11 = r6 / r5;
        c((int) (r6 - (r5 * r11)), r8, r4);
        r6 = r11;
        goto L19
    L21:
        int r12 = (int) r6;
    L23:
        if (r12 < 1000) goto L25;
        r4 = r4 - 3;
        int r13 = r12 / 1000;
        c(r12 - (r13 * 1000), r8, r4);
        r12 = r13;
        goto L23
    L25:
        g(r12, r8, r9);
        return r3;
    L14:
        if (r6 > f31925f) goto L17;
        return e((int) r6, r8, r9);
    }
}
