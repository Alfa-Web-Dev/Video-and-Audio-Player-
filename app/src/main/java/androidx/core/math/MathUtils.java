package androidx.core.math;

/* JADX INFO: loaded from: classes.dex */
public class MathUtils {
    private MathUtils() {
    }

    public static int addExact(int r4, int r5) {
        int r3 = r4 + r5;
        boolean r6 = false;
        if (r4 < 0) goto L5;
        boolean r7 = true;
    L6:
        if (r5 < 0) goto L8;
        boolean r8 = true;
    L9:
        if (r7 != r8) goto L19;
        if (r4 < 0) goto L12;
        boolean r9 = true;
    L13:
        if (r3 < 0) goto L15;
        r6 = true;
    L15:
        if (r9 == r6) goto L19;
        throw new ArithmeticException("integer overflow");
    L12:
        r9 = false;
    L19:
        return r3;
    L8:
        r8 = false;
        goto L9
    L5:
        r7 = false;
        goto L6
    }

    public static double clamp(double r3, double r4, double r5) {
        if (r3 >= r4) goto L6;
        return r4;
    L6:
        if (r3 <= r5) goto L8;
        return r5;
    L8:
        return r3;
    }

    public static int decrementExact(int r3) {
        if (r3 == Integer.MIN_VALUE) goto L7;
        return r3 - 1;
    L7:
        throw new ArithmeticException("integer overflow");
    }

    public static int incrementExact(int r3) {
        if (r3 == Integer.MAX_VALUE) goto L7;
        return r3 + 1;
    L7:
        throw new ArithmeticException("integer overflow");
    }

    public static int multiplyExact(int r3, int r4) {
        int r5 = r3 * r4;
        if (r3 == 0) goto L12;
        if (r4 == 0) goto L12;
        if ((r5 / r3) != r4) goto L11;
        if ((r5 / r4) == r3) goto L12;
    L11:
        throw new ArithmeticException("integer overflow");
    L12:
        return r5;
    }

    public static int negateExact(int r3) {
        if (r3 == Integer.MIN_VALUE) goto L7;
        return -r3;
    L7:
        throw new ArithmeticException("integer overflow");
    }

    public static int subtractExact(int r4, int r5) {
        int r3 = r4 - r5;
        boolean r6 = false;
        if (r4 >= 0) goto L5;
        boolean r7 = true;
    L6:
        if (r5 >= 0) goto L8;
        boolean r8 = true;
    L9:
        if (r7 == r8) goto L19;
        if (r4 >= 0) goto L12;
        boolean r9 = true;
    L13:
        if (r3 >= 0) goto L15;
        r6 = true;
    L15:
        if (r9 == r6) goto L19;
        throw new ArithmeticException("integer overflow");
    L12:
        r9 = false;
    L19:
        return r3;
    L8:
        r8 = false;
        goto L9
    L5:
        r7 = false;
        goto L6
    }

    public static int toIntExact(long r3) {
        if (r3 > 2147483647L) goto L9;
        if (r3 < (-2147483648L)) goto L9;
        return (int) r3;
    L9:
        throw new ArithmeticException("integer overflow");
    }

    public static long addExact(long r6, long r8) {
        long r3 = r6 + r8;
        boolean r7 = false;
        if (r6 < 0) goto L5;
        boolean r5 = true;
    L7:
        if (r8 < 0) goto L9;
        boolean r9 = true;
    L10:
        if (r5 != r9) goto L21;
        if (r6 < 0) goto L13;
        boolean r10 = true;
    L15:
        if (r3 < 0) goto L17;
        r7 = true;
    L17:
        if (r10 == r7) goto L21;
        throw new ArithmeticException("integer overflow");
    L13:
        r10 = false;
    L21:
        return r3;
    L9:
        r9 = false;
        goto L10
    L5:
        r5 = false;
        goto L7
    }

    public static float clamp(float r3, float r4, float r5) {
        if (r3 >= r4) goto L6;
        return r4;
    L6:
        if (r3 <= r5) goto L8;
        return r5;
    L8:
        return r3;
    }

    public static long decrementExact(long r3) {
        if (r3 == Long.MIN_VALUE) goto L7;
        return r3 - 1;
    L7:
        throw new ArithmeticException("integer overflow");
    }

    public static long incrementExact(long r3) {
        if (r3 == Long.MAX_VALUE) goto L7;
        return r3 + 1;
    L7:
        throw new ArithmeticException("integer overflow");
    }

    public static long negateExact(long r3) {
        if (r3 == Long.MIN_VALUE) goto L7;
        return -r3;
    L7:
        throw new ArithmeticException("integer overflow");
    }

    public static long subtractExact(long r6, long r8) {
        long r3 = r6 - r8;
        boolean r7 = false;
        if (r6 >= 0) goto L5;
        boolean r5 = true;
    L7:
        if (r8 >= 0) goto L9;
        boolean r9 = true;
    L10:
        if (r5 == r9) goto L21;
        if (r6 >= 0) goto L13;
        boolean r10 = true;
    L15:
        if (r3 >= 0) goto L17;
        r7 = true;
    L17:
        if (r10 == r7) goto L21;
        throw new ArithmeticException("integer overflow");
    L13:
        r10 = false;
    L21:
        return r3;
    L9:
        r9 = false;
        goto L10
    L5:
        r5 = false;
        goto L7
    }

    public static int clamp(int r3, int r4, int r5) {
        if (r3 >= r4) goto L4;
        return r4;
    L4:
        if (r3 <= r5) goto L6;
        return r5;
    L6:
        return r3;
    }

    public static long multiplyExact(long r5, long r7) {
        long r3 = r5 * r7;
        if (r5 != 0) goto L5;
    L13:
        return r3;
    L5:
        if (r7 == 0) goto L13;
        if ((r3 / r5) != r7) goto L12;
        if ((r3 / r7) == r5) goto L13;
    L12:
        throw new ArithmeticException("integer overflow");
    }

    public static long clamp(long r3, long r4, long r5) {
        if (r3 >= r4) goto L6;
        return r4;
    L6:
        if (r3 <= r5) goto L8;
        return r5;
    L8:
        return r3;
    }
}
