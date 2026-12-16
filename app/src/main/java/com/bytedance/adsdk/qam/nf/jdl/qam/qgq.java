package com.bytedance.adsdk.qam.nf.jdl.qam;

/* JADX INFO: loaded from: classes2.dex */
public class qgq {
    private static Object qam(int r3, Number r4) {
        if ((r4 instanceof Integer) == true) goto L24;
        if ((r4 instanceof Short) == true) goto L24;
        if ((r4 instanceof Byte) == true) goto L24;
        if ((r4 instanceof Long) == false) goto L14;
        return Long.valueOf(((long) r3) + r4.longValue());
    L14:
        if ((r4 instanceof Float) == false) goto L18;
        return Float.valueOf(r3 + r4.floatValue());
    L18:
        if ((r4 instanceof Double) == false) goto L22;
        return Double.valueOf(((double) r3) + r4.doubleValue());
    L22:
        throw new UnsupportedOperationException(r4.getClass().getName() + "This type of addition operation is not supported");
    L24:
        return Integer.valueOf(r3 + r4.intValue());
    }

    private static Object qam(long r3, Number r4) {
        if ((r4 instanceof Integer) == true) goto L24;
        if ((r4 instanceof Short) == true) goto L24;
        if ((r4 instanceof Byte) == true) goto L24;
        if ((r4 instanceof Long) == false) goto L14;
        return Long.valueOf(r3 + r4.longValue());
    L14:
        if ((r4 instanceof Float) == false) goto L18;
        return Float.valueOf(r3 + r4.floatValue());
    L18:
        if ((r4 instanceof Double) == false) goto L22;
        return Double.valueOf(r3 + r4.doubleValue());
    L22:
        throw new UnsupportedOperationException(r4.getClass().getName() + "This type of addition operation is not supported");
    L24:
        return Long.valueOf(r3 + ((long) r4.intValue()));
    }

    private static Object qam(float r3, Number r4) {
        if ((r4 instanceof Integer) == true) goto L24;
        if ((r4 instanceof Short) == true) goto L24;
        if ((r4 instanceof Byte) == true) goto L24;
        if ((r4 instanceof Long) == false) goto L14;
        return Float.valueOf(r3 + r4.longValue());
    L14:
        if ((r4 instanceof Float) == false) goto L18;
        return Float.valueOf(r3 + r4.floatValue());
    L18:
        if ((r4 instanceof Double) == false) goto L22;
        return Double.valueOf(((double) r3) + r4.doubleValue());
    L22:
        throw new UnsupportedOperationException(r4.getClass().getName() + "This type of addition operation is not supported");
    L24:
        return Float.valueOf(r3 + r4.intValue());
    }

    private static Object qam(double r3, Number r4) {
        if ((r4 instanceof Integer) == true) goto L24;
        if ((r4 instanceof Short) == true) goto L24;
        if ((r4 instanceof Byte) == true) goto L24;
        if ((r4 instanceof Long) == false) goto L14;
        return Double.valueOf(r3 + r4.longValue());
    L14:
        if ((r4 instanceof Float) == false) goto L18;
        return Double.valueOf(r3 + ((double) r4.floatValue()));
    L18:
        if ((r4 instanceof Double) == false) goto L22;
        return Double.valueOf(r3 + r4.doubleValue());
    L22:
        throw new UnsupportedOperationException(r4.getClass().getName() + "This type of addition operation is not supported");
    L24:
        return Double.valueOf(r3 + ((double) r4.intValue()));
    }

    public static Object qam(Number r3, Number r4) {
        if ((r3 instanceof Integer) == true) goto L24;
        if ((r3 instanceof Short) == true) goto L24;
        if ((r3 instanceof Byte) == true) goto L24;
        if ((r3 instanceof Long) == false) goto L14;
        return qam(r3.longValue(), r4);
    L14:
        if ((r3 instanceof Float) == false) goto L18;
        return qam(r3.floatValue(), r4);
    L18:
        if ((r3 instanceof Double) == false) goto L22;
        return qam(r3.doubleValue(), r4);
    L22:
        throw new UnsupportedOperationException(r3.getClass().getName() + "This type of addition operation is not supported");
    L24:
        return qam(r3.intValue(), r4);
    }
}
