package com.fasterxml.jackson.core.io;

/* JADX INFO: loaded from: classes3.dex */
public final class NumberInput {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f31918a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String f31919b = null;

    static {
        f31918a = String.valueOf(Long.MIN_VALUE).substring(1);
        f31919b = String.valueOf(Long.MAX_VALUE);
    }

    public static boolean a(char[] r5, int r6, int r7, boolean r8) {
        if (r8 == false) goto L4;
        String r9 = f31918a;
    L5:
        int r3 = r9.length();
        if (r7 >= r3) goto L9;
        return true;
    L9:
        if (r7 <= r3) goto L11;
        return false;
    L11:
        int r10 = 0;
    L12:
        if (r10 >= r3) goto L19;
        int r4 = r5[r6 + r10] - r9.charAt(r10);
        if (r4 != 0) goto L15;
        r10 = r10 + 1;
        goto L12
    L15:
        if (r4 >= 0) goto L17;
        return true;
    L17:
        return false;
    L19:
        return true;
    L4:
        r9 = f31919b;
        goto L5
    }

    public static double b(String r3) {
        if ("2.2250738585072012e-308".equals(r3) == false) goto L7;
        return Double.MIN_VALUE;
    L7:
        return Double.parseDouble(r3);
    }

    public static int c(char[] r3, int r4, int r5) {
        int r6 = r3[r4] - '0';
        int r7 = r5 + r4;
        int r8 = r4 + 1;
        if (r8 >= r7) goto L20;
        int r9 = (r6 * 10) + (r3[r8] - '0');
        int r10 = r4 + 2;
        if (r10 >= r7) goto L21;
        int r11 = (r9 * 10) + (r3[r10] - '0');
        int r12 = r4 + 3;
        if (r12 >= r7) goto L22;
        int r13 = (r11 * 10) + (r3[r12] - '0');
        int r14 = r4 + 4;
        if (r14 >= r7) goto L23;
        int r15 = (r13 * 10) + (r3[r14] - '0');
        int r16 = r4 + 5;
        if (r16 >= r7) goto L24;
        int r17 = (r15 * 10) + (r3[r16] - '0');
        int r18 = r4 + 6;
        if (r18 >= r7) goto L25;
        int r19 = (r17 * 10) + (r3[r18] - '0');
        int r20 = r4 + 7;
        if (r20 >= r7) goto L26;
        int r21 = (r19 * 10) + (r3[r20] - '0');
        int r22 = r4 + 8;
        if (r22 < r7) goto L19;
        return r21;
    L19:
        return (r21 * 10) + (r3[r22] - '0');
    L26:
        return r19;
    L25:
        return r17;
    L24:
        return r15;
    L23:
        return r13;
    L22:
        return r11;
    L21:
        return r9;
    L20:
        return r6;
    }

    public static long d(char[] r5, int r6, int r7) {
        int r8 = r7 - 9;
        return (((long) c(r5, r6, r8)) * 1000000000) + ((long) c(r5, r6 + r8, 9));
    }
}
