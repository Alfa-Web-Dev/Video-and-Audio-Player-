package com.bytedance.adsdk.qam.nf.jdl.qam;

/* JADX INFO: loaded from: classes2.dex */
public class nf {
    private static boolean qam(int r5, Number r6) {
        if ((r6 instanceof Integer) == true) goto L30;
        if ((r6 instanceof Short) == true) goto L30;
        if ((r6 instanceof Byte) == true) goto L30;
        if ((r6 instanceof Long) == false) goto L16;
        if (r5 != r6.longValue()) goto L14;
        return true;
    L14:
        return false;
    L16:
        if ((r6 instanceof Float) == false) goto L22;
        if (r5 != r6.floatValue()) goto L20;
        return true;
    L20:
        return false;
    L22:
        if ((r6 instanceof Double) == false) goto L28;
        if (r5 != r6.doubleValue()) goto L26;
        return true;
    L26:
        return false;
    L28:
        throw new UnsupportedOperationException(r6.getClass().getName() + "This type of addition operation is not supported");
    L30:
        if (r5 != r6.intValue()) goto L32;
        return true;
    L32:
        return false;
    }

    private static boolean qam(long r5, Number r7) {
        if ((r7 instanceof Integer) == true) goto L30;
        if ((r7 instanceof Short) == true) goto L30;
        if ((r7 instanceof Byte) == true) goto L30;
        if ((r7 instanceof Long) == false) goto L16;
        if (r5 != r7.longValue()) goto L14;
        return true;
    L14:
        return false;
    L16:
        if ((r7 instanceof Float) == false) goto L22;
        if (r5 != r7.floatValue()) goto L20;
        return true;
    L20:
        return false;
    L22:
        if ((r7 instanceof Double) == false) goto L28;
        if (r5 != r7.doubleValue()) goto L26;
        return true;
    L26:
        return false;
    L28:
        throw new UnsupportedOperationException(r7.getClass().getName() + "This type of addition operation is not supported");
    L30:
        if (r5 != r7.intValue()) goto L32;
        return true;
    L32:
        return false;
    }

    private static boolean qam(float r5, Number r6) {
        if ((r6 instanceof Integer) == true) goto L30;
        if ((r6 instanceof Short) == true) goto L30;
        if ((r6 instanceof Byte) == true) goto L30;
        if ((r6 instanceof Long) == false) goto L16;
        if (r5 != r6.longValue()) goto L14;
        return true;
    L14:
        return false;
    L16:
        if ((r6 instanceof Float) == false) goto L22;
        if (r5 != r6.floatValue()) goto L20;
        return true;
    L20:
        return false;
    L22:
        if ((r6 instanceof Double) == false) goto L28;
        if (r5 != r6.doubleValue()) goto L26;
        return true;
    L26:
        return false;
    L28:
        throw new UnsupportedOperationException(r6.getClass().getName() + "This type of addition operation is not supported");
    L30:
        if (r5 != r6.intValue()) goto L32;
        return true;
    L32:
        return false;
    }

    private static boolean qam(double r5, Number r7) {
        if ((r7 instanceof Integer) == true) goto L30;
        if ((r7 instanceof Short) == true) goto L30;
        if ((r7 instanceof Byte) == true) goto L30;
        if ((r7 instanceof Long) == false) goto L16;
        if (r5 != r7.longValue()) goto L14;
        return true;
    L14:
        return false;
    L16:
        if ((r7 instanceof Float) == false) goto L22;
        if (r5 != r7.floatValue()) goto L20;
        return true;
    L20:
        return false;
    L22:
        if ((r7 instanceof Double) == false) goto L28;
        if (r5 != r7.doubleValue()) goto L26;
        return true;
    L26:
        return false;
    L28:
        throw new UnsupportedOperationException(r7.getClass().getName() + "This type of addition operation is not supported");
    L30:
        if (r5 != r7.intValue()) goto L32;
        return true;
    L32:
        return false;
    }

    public static boolean qam(Number r3, Number r4) {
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
