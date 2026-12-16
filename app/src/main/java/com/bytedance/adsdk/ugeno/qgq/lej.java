package com.bytedance.adsdk.ugeno.qgq;

/* JADX INFO: loaded from: classes2.dex */
public final class lej {
    public static float qam(String r3, float r4) {
        if (r3 != null) goto L7;
        return r4;
    L7:
        return Float.parseFloat(r3);
    L6:
        return r4;
    }

    public static int qam(String r3, int r4) {
        if (r3 != null) goto L8;
        return r4;
    L8:
        return (int) Float.parseFloat(r3);
    L7:
        return r4;
    }

    public static long qam(String r3, long r4) {
        if (r3 != null) goto L7;
        return r4;
    L7:
        return Long.parseLong(r3);
    L6:
        return r4;
    }

    public static double qam(String r3, double r4) {
        if (r3 != null) goto L7;
        return r4;
    L7:
        return Double.parseDouble(r3);
    L6:
        return r4;
    }

    public static boolean qam(String r3, boolean r4) {
        if (r3 != null) goto L7;
        return r4;
    L7:
        return Boolean.parseBoolean(r3);
    L6:
        return r4;
    }
}
