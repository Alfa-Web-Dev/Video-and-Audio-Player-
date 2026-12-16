package com.bytedance.sdk.openadsdk.as;

/* JADX INFO: loaded from: classes3.dex */
final class dvi {
    static int lej(lej r10) {
        byte[][] r3 = r10.lej();
        int r4 = r10.nf();
        int r11 = r10.qam();
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r5 >= r11) goto L51;
        int r7 = 0;
    L5:
        if (r7 >= r4) goto L49;
        byte[] r8 = r3[r5];
        int r9 = r7 + 6;
        if (r9 < r4) goto L9;
    L27:
        int r12 = r5 + 6;
        if (r12 >= r11) goto L48;
        if (r3[r5][r7] != 1) goto L48;
        if (r3[r5 + 1][r7] != 0) goto L48;
        if (r3[r5 + 2][r7] != 1) goto L48;
        if (r3[r5 + 3][r7] != 1) goto L48;
        if (r3[r5 + 4][r7] != 1) goto L48;
        if (r3[r5 + 5][r7] != 0) goto L48;
        if (r3[r12][r7] != 1) goto L48;
        if (qam(r3, r7, r5 - 4, r5) == false) goto L46;
    L47:
        r6 = r6 + 1;
        goto L48
    L46:
        if (qam(r3, r7, r5 + 7, r5 + 11) == true) goto L47;
    L48:
        r7 = r7 + 1;
        goto L5
    L9:
        if (r8[r7] != 1) goto L27;
        if (r8[r7 + 1] != 0) goto L27;
        if (r8[r7 + 2] != 1) goto L27;
        if (r8[r7 + 3] != 1) goto L27;
        if (r8[r7 + 4] != 1) goto L27;
        if (r8[r7 + 5] != 0) goto L27;
        if (r8[r9] != 1) goto L27;
        if (qam(r8, r7 - 4, r7) == false) goto L25;
    L26:
        r6 = r6 + 1;
        goto L27
    L25:
        if (qam(r8, r7 + 7, r7 + 11) == false) goto L27;
    L49:
        r5 = r5 + 1;
        goto L3
    L51:
        return r6 * 40;
    }

    static int nf(lej r10) {
        byte[][] r3 = r10.lej();
        int r4 = r10.nf();
        int r11 = r10.qam();
        int r5 = 0;
        int r6 = 0;
    L4:
        if (r5 >= (r11 - 1)) goto L18;
        byte[] r7 = r3[r5];
        int r8 = 0;
    L7:
        if (r8 >= (r4 - 1)) goto L16;
        byte r9 = r7[r8];
        int r12 = r8 + 1;
        if (r9 != r7[r12]) goto L15;
        byte[] r13 = r3[r5 + 1];
        if (r9 != r13[r8]) goto L15;
        if (r9 != r13[r12]) goto L15;
        r6 = r6 + 1;
    L15:
        r8 = r12;
        goto L7
    L16:
        r5 = r5 + 1;
        goto L4
    L18:
        return r6 * 3;
    }

    static int qam(lej r3) {
        return qam(r3, true) + qam(r3, false);
    }

    static int sh(lej r10) {
        byte[][] r3 = r10.lej();
        int r4 = r10.nf();
        int r5 = r10.qam();
        int r6 = 0;
        int r7 = 0;
    L3:
        if (r6 >= r5) goto L11;
        byte[] r8 = r3[r6];
        int r9 = 0;
    L5:
        if (r9 >= r4) goto L10;
        if (r8[r9] != 1) goto L9;
        r7 = r7 + 1;
    L9:
        r9 = r9 + 1;
        goto L5
    L10:
        r6 = r6 + 1;
        goto L3
    L11:
        int r11 = r10.qam() * r10.nf();
        return ((Math.abs((r7 * 2) - r11) * 10) / r11) * 10;
    }

    private static boolean qam(byte[] r3, int r4, int r5) {
        if (r4 >= 0) goto L5;
    L14:
        return false;
    L5:
        if (r3.length < r5) goto L14;
    L8:
        if (r4 >= r5) goto L13;
        if (r3[r4] == 1) goto L11;
        r4 = r4 + 1;
        goto L8
    L11:
        return false;
    L13:
        return true;
    }

    private static boolean qam(byte[][] r3, int r4, int r5, int r6) {
        if (r5 >= 0) goto L5;
    L14:
        return false;
    L5:
        if (r3.length < r6) goto L14;
    L8:
        if (r5 >= r6) goto L13;
        if (r3[r5][r4] == 1) goto L11;
        r5 = r5 + 1;
        goto L8
    L11:
        return false;
    L13:
        return true;
    }

    static boolean qam(int r3, int r4, int r5) {
        switch(r3) {
            case 0: goto L11;
            case 1: goto L12;
            case 2: goto L14;
            case 3: goto L13;
            case 4: goto L10;
            case 5: goto L9;
            case 6: goto L8;
            case 7: goto L6;
            default: goto L5;
        };
    L6:
        int r6 = ((r5 * r4) % 3) + ((r5 + r4) & 1);
    L7:
        int r7 = r6 & 1;
    L15:
        if (r7 != 0) goto L17;
        return true;
    L17:
        return false;
    L8:
        int r8 = r5 * r4;
        r6 = (r8 & 1) + (r8 % 3);
        goto L7
    L9:
        int r9 = r5 * r4;
        r7 = (r9 & 1) + (r9 % 3);
        goto L15
    L10:
        r5 = r5 / 2;
        r4 = r4 / 3;
    L11:
        r5 = r5 + r4;
    L12:
        r7 = r5 & 1;
        goto L15
    L13:
        r7 = (r5 + r4) % 3;
        goto L15
    L14:
        r7 = r4 % 3;
        goto L15
    L5:
        throw new IllegalArgumentException("Invalid mask pattern: ".concat(String.valueOf(r3)));
    }

    private static int qam(lej r10, boolean r11) {
        if (r11 == false) goto L4;
        int r3 = r10.qam();
    L5:
        if (r11 == false) goto L7;
        int r4 = r10.nf();
    L8:
        byte[][] r12 = r10.lej();
        int r5 = 0;
        int r6 = 0;
    L9:
        if (r5 >= r3) goto L25;
        byte r7 = -1;
        int r8 = 0;
        int r9 = 0;
    L12:
        if (r8 >= r4) goto L22;
        if (r11 == false) goto L15;
        byte r13 = r12[r5][r8];
    L16:
        if (r13 != r7) goto L18;
        r9 = r9 + 1;
    L21:
        r8 = r8 + 1;
        goto L12
    L18:
        if (r9 < 5) goto L20;
        r6 = r6 + (r9 - 2);
    L20:
        r9 = 1;
        r7 = r13;
        goto L21
    L15:
        r13 = r12[r8][r5];
        goto L16
    L22:
        if (r9 < 5) goto L24;
        r6 = r6 + (r9 - 2);
    L24:
        r5 = r5 + 1;
        goto L9
    L25:
        return r6;
    L7:
        r4 = r10.qam();
        goto L8
    L4:
        r3 = r10.nf();
        goto L5
    }
}
