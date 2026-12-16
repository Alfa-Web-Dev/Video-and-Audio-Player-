package com.mbridge.msdk.dycreator.utils;

import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f53325a = false;

    static {
    }

    public static void a(String r3) {
        if (f53325a == false) goto L6;
        new SecurityManager();
        Log.e(new Throwable().getStackTrace()[1].getFileName(), r3);
        return;
    }
}
