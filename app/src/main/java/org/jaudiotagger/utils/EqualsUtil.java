package org.jaudiotagger.utils;

/* JADX INFO: loaded from: classes6.dex */
public final class EqualsUtil {
    public EqualsUtil() {
    }

    public static boolean areEqual(char r3, char r4) {
        if (r3 != r4) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean areEqual(long r3, long r4) {
        if (r3 != r4) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean areEqual(boolean r3, boolean r4) {
        if (r3 != r4) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean areEqual(float r3, float r4) {
        if (Float.floatToIntBits(r3) != Float.floatToIntBits(r4)) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean areEqual(double r3, double r4) {
        if (Double.doubleToLongBits(r3) != Double.doubleToLongBits(r4)) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean areEqual(Object r3, Object r4) {
        if (r3 != null) goto L9;
        if (r4 != null) goto L6;
        return true;
    L6:
        return false;
    L9:
        return r3.equals(r4);
    }
}
