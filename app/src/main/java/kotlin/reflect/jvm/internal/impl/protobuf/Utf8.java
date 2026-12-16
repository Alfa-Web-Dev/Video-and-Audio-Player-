package kotlin.reflect.jvm.internal.impl.protobuf;

/* JADX INFO: loaded from: classes7.dex */
final class Utf8 {
    private static int a(int r3) {
        if (r3 <= (-12)) goto L6;
        return -1;
    L6:
        return r3;
    }

    private static int b(int r3, int r4) {
        if (r3 <= (-12)) goto L5;
        return -1;
    L5:
        if (r4 <= (-65)) goto L8;
        return -1;
    L8:
        return r3 ^ (r4 << 8);
    }

    private static int c(int r3, int r4, int r5) {
        if (r3 <= (-12)) goto L5;
        return -1;
    L5:
        if (r4 > (-65)) goto L12;
        if (r5 <= (-65)) goto L9;
        return -1;
    L9:
        return (r3 ^ (r4 << 8)) ^ (r5 << 16);
    L12:
        return -1;
    }

    private static int d(byte[] r3, int r4, int r5) {
        byte r6 = r3[r4 - 1];
        int r7 = r5 - r4;
        if (r7 == 0) goto L15;
        if (r7 == 1) goto L13;
        if (r7 != 2) goto L11;
        return c(r6, r3[r4], r3[r4 + 1]);
    L11:
        throw new AssertionError();
    L13:
        return b(r6, r3[r4]);
    L15:
        return a(r6);
    }

    public static boolean e(byte[] r3) {
        return f(r3, 0, r3.length);
    }

    public static boolean f(byte[] r3, int r4, int r5) {
        if (h(r3, r4, r5) != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static int g(int r6, byte[] r7, int r8, int r9) {
        if (r6 == 0) goto L55;
        if (r8 < r9) goto L5;
        return r6;
    L5:
        byte r3 = (byte) r6;
        if (r3 >= (-32)) goto L15;
        if (r3 < (-62)) goto L13;
        int r10 = r8 + 1;
        if (r7[r8] > (-65)) goto L13;
    L12:
        r8 = r10;
    L13:
        return -1;
    L15:
        if (r3 >= (-16)) goto L33;
        byte r11 = (byte) (~(r6 >> 8));
        if (r11 != 0) goto L23;
        int r12 = r8 + 1;
        byte r13 = r7[r8];
        if (r12 >= r9) goto L21;
        r8 = r12;
        r11 = r13;
        goto L23
    L21:
        return b(r3, r13);
    L23:
        if (r11 <= (-65)) goto L25;
    L32:
        return -1;
    L25:
        if (r3 != (-32)) goto L28;
        if (r11 < (-96)) goto L32;
    L28:
        if (r3 != (-19)) goto L30;
        if (r11 >= (-96)) goto L32;
    L30:
        r10 = r8 + 1;
        if (r7[r8] <= (-65)) goto L12;
    L33:
        byte r4 = (byte) (~(r6 >> 8));
        if (r4 != 0) goto L40;
        int r14 = r8 + 1;
        r4 = r7[r8];
        if (r14 >= r9) goto L38;
        byte r15 = 0;
    L41:
        if (r15 != 0) goto L47;
        int r16 = r14 + 1;
        byte r17 = r7[r14];
        if (r16 >= r9) goto L45;
        r15 = r17;
        r14 = r16;
        goto L47
    L45:
        return c(r3, r4, r17);
    L47:
        if (r4 <= (-65)) goto L49;
    L53:
        return -1;
    L49:
        if ((((r3 << 28) + (r4 + 112)) >> 30) != 0) goto L53;
        if (r15 > (-65)) goto L53;
        r8 = r14 + 1;
        if (r7[r14] <= (-65)) goto L55;
    L38:
        return b(r3, r4);
    L40:
        r15 = (byte) (r6 >> 16);
        r14 = r8;
    L55:
        return h(r7, r8, r9);
    }

    public static int h(byte[] r3, int r4, int r5) {
    L2:
        if (r4 >= r5) goto L6;
        if (r3[r4] < 0) goto L6;
        r4 = r4 + 1;
    L6:
        if (r4 < r5) goto L10;
        return 0;
    L10:
        return i(r3, r4, r5);
    }

    private static int i(byte[] r7, int r8, int r9) {
    L2:
        if (r8 >= r9) goto L3;
        int r3 = r8 + 1;
        byte r4 = r7[r8];
        if (r4 < 0) goto L8;
        r8 = r3;
        goto L2
    L8:
        if (r4 < (-32)) goto L9;
        if (r4 < (-16)) goto L19;
        if (r3 >= (r9 - 2)) goto L36;
        int r5 = r8 + 2;
        byte r6 = r7[r3];
        if (r6 > (-65)) goto L45;
        if ((((r4 << 28) + (r6 + 112)) >> 30) != 0) goto L45;
        int r10 = r8 + 3;
        if (r7[r5] > (-65)) goto L45;
        r8 = r8 + 4;
        if (r7[r10] <= (-65)) goto L2;
    L45:
        return -1;
    L36:
        return d(r7, r3, r9);
    L19:
        if (r3 >= (r9 - 1)) goto L21;
        int r11 = r8 + 2;
        byte r12 = r7[r3];
        if (r12 > (-65)) goto L32;
        if (r4 != (-32)) goto L28;
        if (r12 < (-96)) goto L32;
    L28:
        if (r4 != (-19)) goto L30;
        if (r12 >= (-96)) goto L32;
    L30:
        r8 = r8 + 3;
        if (r7[r11] <= (-65)) goto L2;
    L32:
        return -1;
    L21:
        return d(r7, r3, r9);
    L9:
        if (r3 >= r9) goto L10;
        if (r4 < (-62)) goto L15;
        r8 = r8 + 2;
        if (r7[r3] <= (-65)) goto L2;
    L15:
        return -1;
    L10:
        return r4;
    L3:
        return 0;
    }
}
