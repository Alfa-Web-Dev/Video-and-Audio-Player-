package com.fasterxml.jackson.core.io;

import cz.msebera.android.httpclient.message.TokenParser;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class CharTypes {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f31889a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f31890b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int[] f31891c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int[] f31892d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int[] f31893e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int[] f31894f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int[] f31895g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int[] f31896h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int[] f31897i = null;

    static {
        char[] r3 = "0123456789ABCDEF".toCharArray();
        f31889a = r3;
        int r4 = r3.length;
        f31890b = new byte[r4];
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L5;
        f31890b[r6] = (byte) f31889a[r6];
        r6 = r6 + 1;
        goto L3
    L5:
        int[] r7 = new int[256];
        int r8 = 0;
    L7:
        if (r8 >= 32) goto L9;
        r7[r8] = -1;
        r8 = r8 + 1;
        goto L7
    L9:
        r7[34] = 1;
        r7[92] = 1;
        f31891c = r7;
        int[] r9 = new int[r7.length];
        System.arraycopy(r7, 0, r9, 0, r7.length);
        int r10 = 128;
    L10:
        if (r10 >= 256) goto L22;
        if ((r10 & 224) != 192) goto L15;
        int r11 = 2;
    L21:
        r9[r10] = r11;
        r10 = r10 + 1;
        goto L10
    L15:
        if ((r10 & 240) != 224) goto L18;
        r11 = 3;
        goto L21
    L18:
        if ((r10 & 248) != 240) goto L20;
        r11 = 4;
        goto L21
    L20:
        r11 = -1;
        goto L21
    L22:
        f31892d = r9;
        int[] r12 = new int[256];
        Arrays.fill(r12, -1);
        int r13 = 33;
    L23:
        if (r13 >= 256) goto L28;
        if (Character.isJavaIdentifierPart((char) r13) == false) goto L27;
        r12[r13] = 0;
    L27:
        r13 = r13 + 1;
        goto L23
    L28:
        r12[64] = 0;
        r12[35] = 0;
        r12[42] = 0;
        r12[45] = 0;
        r12[43] = 0;
        f31893e = r12;
        int[] r14 = new int[256];
        System.arraycopy(r12, 0, r14, 0, r12.length);
        Arrays.fill(r14, 128, 128, 0);
        f31894f = r14;
        int[] r15 = new int[256];
        f31895g = r15;
        System.arraycopy(f31892d, 128, r15, 128, 128);
        Arrays.fill(r15, 0, 32, -1);
        r15[9] = 0;
        r15[10] = 10;
        r15[13] = 13;
        r15[42] = 42;
        int[] r16 = new int[128];
        int r17 = 0;
    L29:
        if (r17 >= 32) goto L31;
        r16[r17] = -1;
        r17 = r17 + 1;
        goto L29
    L31:
        r16[34] = 34;
        r16[92] = 92;
        r16[8] = 98;
        r16[9] = 116;
        r16[12] = 102;
        r16[10] = 110;
        r16[13] = 114;
        f31896h = r16;
        int[] r18 = new int[128];
        f31897i = r18;
        Arrays.fill(r18, -1);
        int r19 = 0;
    L32:
        if (r19 >= 10) goto L35;
        f31897i[r19 + 48] = r19;
        r19 = r19 + 1;
    L35:
        if (r5 >= 6) goto L37;
        int[] r20 = f31897i;
        int r21 = r5 + 10;
        r20[r5 + 97] = r21;
        r20[r5 + 65] = r21;
        r5 = r5 + 1;
        goto L35
    }

    public static void a(StringBuilder r7, String r8) {
        int[] r3 = f31896h;
        int r4 = r3.length;
        int r5 = r8.length();
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L15;
        char r9 = r8.charAt(r6);
        if (r9 < r4) goto L7;
    L13:
        r7.append(r9);
    L14:
        r6 = r6 + 1;
        goto L3
    L7:
        if (r3[r9] == 0) goto L13;
        r7.append(TokenParser.ESCAPE);
        int r10 = r3[r9];
        if (r10 >= 0) goto L12;
        r7.append('u');
        r7.append('0');
        r7.append('0');
        int r11 = -(r10 + 1);
        char[] r12 = f31889a;
        r7.append(r12[r11 >> 4]);
        r7.append(r12[r11 & 15]);
        goto L14
    L12:
        r7.append((char) r10);
        goto L14
    }

    public static int b(int r3) {
        if (r3 <= 127) goto L7;
        return -1;
    L7:
        return f31897i[r3];
    }

    public static byte[] c() {
        return (byte[]) f31890b.clone();
    }

    public static char[] d() {
        return (char[]) f31889a.clone();
    }

    public static int[] e() {
        return f31896h;
    }

    public static int[] f() {
        return f31895g;
    }

    public static int[] g() {
        return f31891c;
    }

    public static int[] h() {
        return f31893e;
    }

    public static int[] i() {
        return f31892d;
    }

    public static int[] j() {
        return f31894f;
    }
}
