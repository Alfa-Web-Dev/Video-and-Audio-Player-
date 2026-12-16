package com.android.installreferrer.commons;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class InstallReferrerCommons {
    public InstallReferrerCommons() {
    }

    public static void logVerbose(String r3, String r4) {
        if (Log.isLoggable(r3, 2) == false) goto L6;
        Log.v(r3, r4);
        return;
    }

    public static void logWarn(String r3, String r4) {
        if (Log.isLoggable(r3, 5) == false) goto L6;
        Log.w(r3, r4);
        return;
    }
}
