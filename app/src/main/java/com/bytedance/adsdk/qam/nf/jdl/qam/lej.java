package com.bytedance.adsdk.qam.nf.jdl.qam;

/* JADX INFO: loaded from: classes2.dex */
public class lej {
    private static Object qam(int r5, Number r6) {
        boolean r3 = false;
        if ((r6 instanceof Integer) == true) goto L33;
        if ((r6 instanceof Short) == true) goto L33;
        if ((r6 instanceof Byte) == true) goto L33;
        if ((r6 instanceof Long) == false) goto L17;
        if (r5 <= r6.longValue()) goto L15;
        r3 = true;
    L15:
        return Boolean.valueOf(r3);
    L17:
        if ((r6 instanceof Float) == false) goto L24;
        if (r5 <= r6.floatValue()) goto L22;
        r3 = true;
    L22:
        return Boolean.valueOf(r3);
    L24:
        if ((r6 instanceof Double) == false) goto L31;
        if (r5 <= r6.doubleValue()) goto L29;
        r3 = true;
    L29:
        return Boolean.valueOf(r3);
    L31:
        throw new UnsupportedOperationException(r6.getClass().getName() + "This type of addition operation is not supported");
    L33:
        if (r5 <= r6.intValue()) goto L36;
        r3 = true;
    L36:
        return Boolean.valueOf(r3);
    }

    private static Object qam(long r5, Number r7) {
        boolean r3 = false;
        if ((r7 instanceof Integer) == true) goto L33;
        if ((r7 instanceof Short) == true) goto L33;
        if ((r7 instanceof Byte) == true) goto L33;
        if ((r7 instanceof Long) == false) goto L17;
        if (r5 <= r7.longValue()) goto L15;
        r3 = true;
    L15:
        return Boolean.valueOf(r3);
    L17:
        if ((r7 instanceof Float) == false) goto L24;
        if (r5 <= r7.floatValue()) goto L22;
        r3 = true;
    L22:
        return Boolean.valueOf(r3);
    L24:
        if ((r7 instanceof Double) == false) goto L31;
        if (r5 <= r7.doubleValue()) goto L29;
        r3 = true;
    L29:
        return Boolean.valueOf(r3);
    L31:
        throw new UnsupportedOperationException(r7.getClass().getName() + "This type of addition operation is not supported");
    L33:
        if (r5 <= r7.intValue()) goto L36;
        r3 = true;
    L36:
        return Boolean.valueOf(r3);
    }

    private static Object qam(float r5, Number r6) {
        boolean r3 = false;
        if ((r6 instanceof Integer) == true) goto L33;
        if ((r6 instanceof Short) == true) goto L33;
        if ((r6 instanceof Byte) == true) goto L33;
        if ((r6 instanceof Long) == false) goto L17;
        if (r5 <= r6.longValue()) goto L15;
        r3 = true;
    L15:
        return Boolean.valueOf(r3);
    L17:
        if ((r6 instanceof Float) == false) goto L24;
        if (r5 <= r6.floatValue()) goto L22;
        r3 = true;
    L22:
        return Boolean.valueOf(r3);
    L24:
        if ((r6 instanceof Double) == false) goto L31;
        if (r5 <= r6.doubleValue()) goto L29;
        r3 = true;
    L29:
        return Boolean.valueOf(r3);
    L31:
        throw new UnsupportedOperationException(r6.getClass().getName() + "This type of addition operation is not supported");
    L33:
        if (r5 <= r6.intValue()) goto L36;
        r3 = true;
    L36:
        return Boolean.valueOf(r3);
    }

    private static Object qam(double r5, Number r7) {
        boolean r3 = false;
        if ((r7 instanceof Integer) == true) goto L33;
        if ((r7 instanceof Short) == true) goto L33;
        if ((r7 instanceof Byte) == true) goto L33;
        if ((r7 instanceof Long) == false) goto L17;
        if (r5 <= r7.longValue()) goto L15;
        r3 = true;
    L15:
        return Boolean.valueOf(r3);
    L17:
        if ((r7 instanceof Float) == false) goto L24;
        if (r5 <= r7.floatValue()) goto L22;
        r3 = true;
    L22:
        return Boolean.valueOf(r3);
    L24:
        if ((r7 instanceof Double) == false) goto L31;
        if (r5 <= r7.doubleValue()) goto L29;
        r3 = true;
    L29:
        return Boolean.valueOf(r3);
    L31:
        throw new UnsupportedOperationException(r7.getClass().getName() + "This type of addition operation is not supported");
    L33:
        if (r5 <= r7.intValue()) goto L36;
        r3 = true;
    L36:
        return Boolean.valueOf(r3);
    }

    public static Object qam(Object r3, Number r4) {
        if ((r3 instanceof Integer) == true) goto L30;
        if ((r3 instanceof Short) == true) goto L30;
        if ((r3 instanceof Byte) == true) goto L30;
        if ((r3 instanceof Long) == false) goto L14;
        return qam(((Long) r3).longValue(), r4);
    L14:
        if ((r3 instanceof Float) == false) goto L18;
        return qam(((Float) r3).floatValue(), r4);
    L18:
        if ((r3 instanceof Double) == false) goto L22;
        return qam(((Double) r3).doubleValue(), r4);
    L22:
        if ((r3 instanceof String) == false) goto L28;
        return qam(Float.parseFloat((String) r3), r4);
    L26:
        throw new UnsupportedOperationException(r3.getClass().getName() + "This type of addition operation is not supported");
    L28:
        throw new UnsupportedOperationException(r3.getClass().getName() + "This type of addition operation is not supported");
    L30:
        return qam(((Number) r3).intValue(), r4);
    }
}
