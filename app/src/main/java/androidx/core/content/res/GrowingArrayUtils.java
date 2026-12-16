package androidx.core.content.res;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes.dex */
final class GrowingArrayUtils {
    private GrowingArrayUtils() {
    }

    public static <T> T[] append(T[] r3, int r4, T r5) {
        if ((r4 + 1) <= r3.length) goto L5;
        Object[] r6 = (Object[]) Array.newInstance(r3.getClass().getComponentType(), growSize(r4));
        System.arraycopy(r3, 0, r6, 0, r4);
        r3 = (T[]) r6;
    L5:
        r3[r4] = r5;
        return r3;
    }

    public static int growSize(int r3) {
        if (r3 > 4) goto L7;
        return 8;
    L7:
        return r3 * 2;
    }

    public static <T> T[] insert(T[] r3, int r4, int r5, T r6) {
        if ((r4 + 1) > r3.length) goto L6;
        System.arraycopy(r3, r5, r3, r5 + 1, r4 - r5);
        r3[r5] = r6;
        return r3;
    L6:
        T[] r7 = (T[]) ((Object[]) Array.newInstance(r3.getClass().getComponentType(), growSize(r4)));
        System.arraycopy(r3, 0, r7, 0, r5);
        r7[r5] = r6;
        System.arraycopy(r3, r5, r7, r5 + 1, r3.length - r5);
        return r7;
    }

    public static int[] append(int[] r3, int r4, int r5) {
        if ((r4 + 1) <= r3.length) goto L5;
        int[] r6 = new int[growSize(r4)];
        System.arraycopy(r3, 0, r6, 0, r4);
        r3 = r6;
    L5:
        r3[r4] = r5;
        return r3;
    }

    public static int[] insert(int[] r3, int r4, int r5, int r6) {
        if ((r4 + 1) > r3.length) goto L6;
        System.arraycopy(r3, r5, r3, r5 + 1, r4 - r5);
        r3[r5] = r6;
        return r3;
    L6:
        int[] r7 = new int[growSize(r4)];
        System.arraycopy(r3, 0, r7, 0, r5);
        r7[r5] = r6;
        System.arraycopy(r3, r5, r7, r5 + 1, r3.length - r5);
        return r7;
    }

    public static long[] append(long[] r3, int r4, long r5) {
        if ((r4 + 1) <= r3.length) goto L5;
        long[] r6 = new long[growSize(r4)];
        System.arraycopy(r3, 0, r6, 0, r4);
        r3 = r6;
    L5:
        r3[r4] = r5;
        return r3;
    }

    public static boolean[] append(boolean[] r3, int r4, boolean r5) {
        if ((r4 + 1) <= r3.length) goto L5;
        boolean[] r6 = new boolean[growSize(r4)];
        System.arraycopy(r3, 0, r6, 0, r4);
        r3 = r6;
    L5:
        r3[r4] = r5;
        return r3;
    }

    public static long[] insert(long[] r3, int r4, int r5, long r6) {
        if ((r4 + 1) > r3.length) goto L6;
        System.arraycopy(r3, r5, r3, r5 + 1, r4 - r5);
        r3[r5] = r6;
        return r3;
    L6:
        long[] r7 = new long[growSize(r4)];
        System.arraycopy(r3, 0, r7, 0, r5);
        r7[r5] = r6;
        System.arraycopy(r3, r5, r7, r5 + 1, r3.length - r5);
        return r7;
    }

    public static boolean[] insert(boolean[] r3, int r4, int r5, boolean r6) {
        if ((r4 + 1) > r3.length) goto L6;
        System.arraycopy(r3, r5, r3, r5 + 1, r4 - r5);
        r3[r5] = r6;
        return r3;
    L6:
        boolean[] r7 = new boolean[growSize(r4)];
        System.arraycopy(r3, 0, r7, 0, r5);
        r7[r5] = r6;
        System.arraycopy(r3, r5, r7, r5 + 1, r3.length - r5);
        return r7;
    }
}
