package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public class oe {
    private static String nf(String r4, String r5) {
        if (TextUtils.isEmpty(r4) == false) goto L12;
        return "";
    L12:
        return com.bytedance.sdk.openadsdk.bb.sh.qam.nf(null, r4, r5);
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "fvY5kBGyaMuzWuJJhR2z", "XOs5pheuYMmHbMVSgSKw", 37);
        return r5;
    }

    public static void qam(String r3) {
        qam("any_door_id", r3);
    }

    public static String qam() {
        return nf("any_door_id", null);
    }

    private static void qam(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == false) goto L11;
        return;
    L11:
        com.bytedance.sdk.openadsdk.bb.sh.qam.qam(null, r3, r4);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "fvY5kBGyaMuzWuJJhR2z", "S/s5pheuYMmHfthunA==", 25);
    }
}
