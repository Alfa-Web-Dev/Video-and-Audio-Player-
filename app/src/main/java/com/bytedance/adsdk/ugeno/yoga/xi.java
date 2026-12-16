package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: classes2.dex */
public class xi {
    public static long qam(float r3, float r4) {
        int r5 = Float.floatToRawIntBits(r3);
        long r6 = ((long) r5) << 32;
        return ((long) Float.floatToRawIntBits(r4)) | r6;
    }

    public static long qam(int r3, int r4) {
        return qam(r3, r4);
    }
}
