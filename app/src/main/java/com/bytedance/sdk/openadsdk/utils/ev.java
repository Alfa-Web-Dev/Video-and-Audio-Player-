package com.bytedance.sdk.openadsdk.utils;

/* JADX INFO: loaded from: classes3.dex */
public class ev {
    public static int qam() {
        int r3 = (int) (Runtime.getRuntime().maxMemory() / 33554432);
        if (r3 > 2) goto L8;
        return 2;
    L8:
        if (r3 < 5) goto L10;
        return 5;
    L10:
        return r3;
    L11:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "dusgmhGlXNOJRsQ=", "XOs5uAKkSsaDQtI=", 31);
        return 2;
    }
}
