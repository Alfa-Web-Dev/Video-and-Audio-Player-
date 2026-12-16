package com.bytedance.sdk.openadsdk.qz.sh;

/* JADX INFO: loaded from: classes3.dex */
public class qam {
    public static long qam() {
        long r3 = System.currentTimeMillis();
        return r3 - (r3 % 86400000);
    }

    public static boolean qam(long r3) {
        if ((r3 - (r3 % 86400000)) != qam()) goto L6;
        return true;
    L6:
        return false;
    }
}
