package com.bytedance.sdk.component.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class oe {

    @SuppressLint({"StaticFieldLeak"})
    private static Context qam;

    private static Configuration nf(Context r3, String r4, String r5) {
        Configuration r6 = new Configuration(r3.getResources().getConfiguration());
        r6.setLocale(new Locale(r4, r5));
        return r6;
    }

    public static void qam(Context r3, String r4, String r5) {
        if (r4 != null) goto L5;
        r4 = "";
    L5:
        if (r5 != null) goto L13;
        r5 = "";
    L13:
        qam = r3.createConfigurationContext(nf(r3, r4, r5));     // Catch: Throwable -> L9
    L11:
        ev.qam(qam);
        return;
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "d+8jkha9bsK1Xt5Rnw==", "SOs5tgyyfcKYXg==", 37);
        th.getMessage();
        goto L11
    }
}
