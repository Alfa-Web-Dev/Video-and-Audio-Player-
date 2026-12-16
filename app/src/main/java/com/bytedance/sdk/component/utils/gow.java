package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class gow {
    private static volatile String qam;

    public static String qam() {
        if (TextUtils.isEmpty(qam) == false) goto L5;
        String r3 = Build.MODEL;
        qam = r3;
        return r3;
    L5:
        return qam;
    }

    public static int qam(Context r5) {
        if (r5 != null) goto L10;
        return 0;
    L10:
        return r5.getApplicationInfo().icon;
    L7:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "b9oMhROVZ8GPf8NUgAI=", "XOs5tBOsZc6DS8NUgx+JK1Tg", 36);
        return 0;
    }
}
