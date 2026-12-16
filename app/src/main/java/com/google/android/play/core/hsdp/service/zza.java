package com.google.android.play.core.hsdp.service;

import android.app.Activity;

/* JADX INFO: loaded from: classes4.dex */
final class zza {
    public static int a(Activity r3, int r4) {
        return (int) ((r4 * r3.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int b(Activity r3) {
        return a(r3, r3.getResources().getConfiguration().screenHeightDp);
    }

    public static int c(Activity r3) {
        return a(r3, r3.getResources().getConfiguration().screenWidthDp);
    }
}
