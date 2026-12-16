package com.bytedance.qam.qam;

/* JADX INFO: loaded from: classes2.dex */
public class wc {
    public static float a(boolean r3) {
        int r4 = b();
        if (r4 >= 0) goto L6;
        return 1.0f;
    L6:
        if (r4 >= 30) goto L13;
        if (r3 == false) goto L10;
        return 0.1f;
    L10:
        return 2.0f;
    L13:
        if (r4 >= 60) goto L19;
        if (r3 == false) goto L17;
        return 0.5f;
    L17:
        return 1.5f;
    L19:
        return 1.0f;
    }

    public static int b() {
        long r3 = Runtime.getRuntime().maxMemory();
        long r4 = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        if (r3 != 0) goto L7;
        return -1;
    L7:
        return 100 - ((int) ((r4 * 100.0f) / r3));
    }
}
