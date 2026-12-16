package org.chromium.net.impl;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public final class zzes {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f98279a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f98280b;

    static {
        f98279a = new Object();
    }

    public static String a(Context r3, CronetLogger.CronetSource r4, String r5) {
        StringBuilder r6 = new StringBuilder();
        if (r4 == CronetLogger.CronetSource.f97818f) goto L5;
    L7:
        r6.append(r3.getPackageName());
        r6.append('/');
        Object r7 = f98279a;
        monitor-enter(r7);
        int r8 = f98280b;     // Catch: Throwable -> L15
        if (r8 == 0) goto L32;
    L19:
        monitor-exit(r7);     // Catch: Throwable -> L15
        r6.append(r8);
    L21:
        r6.append(" (Linux; U; Android ");
        r6.append(Build.VERSION.RELEASE);
        r6.append("; ");
        r6.append(Locale.getDefault().toString());
        String r9 = Build.MODEL;
        if (r9.length() <= 0) goto L24;
        r6.append("; ");
        r6.append(r9);
    L24:
        String r10 = Build.ID;
        if (r10.length() <= 0) goto L27;
        r6.append("; Build/");
        r6.append(r10);
    L27:
        r6.append(';');
        c(r6, r5);
        r6.append(')');
        return r6.toString();
    L32:
        r8 = r3.getPackageManager().getPackageInfo(r3.getPackageName(), 0).versionCode;     // Catch: Throwable -> L15 PackageManager.NameNotFoundException -> L17
        f98280b = r8;     // Catch: Throwable -> L15 PackageManager.NameNotFoundException -> L17
    L18:
        throw new IllegalStateException("Cannot determine package version");     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    L5:
        if (zzbe.d(r3) == true) goto L7;
        r6.append("AndroidHttpClient");
        goto L21
    }

    static String b(Context r3, String r4) {
        StringBuilder r5 = new StringBuilder();
        r5.append(r3.getPackageName());
        c(r5, "155.0.8059.16");
        return r5.toString();
    }

    private static void c(StringBuilder r3, String r4) {
        r3.append(" Cronet/");
        r3.append(r4);
    }
}
