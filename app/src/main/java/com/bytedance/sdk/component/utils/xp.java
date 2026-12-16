package com.bytedance.sdk.component.utils;

import android.os.Environment;
import android.os.StatFs;

/* JADX INFO: loaded from: classes2.dex */
public class xp {
    public static long qam() {
        StatFs r3 = new StatFs(Environment.getDataDirectory().getPath());     // Catch: Throwable -> L5
        return ((long) r3.getAvailableBlocks()) * r3.getBlockSize();
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "dusgmhGlWs6aTw==", "XOs5tBW9YMuBSNtYpR+0LUngLJkuuWTIklPkVJYU", 43);
        return 0;
    }
}
