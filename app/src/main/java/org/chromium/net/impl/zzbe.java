package org.chromium.net.impl;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Trace;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes7.dex */
@VisibleForTesting
public final class zzbe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f98048a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f98049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Bundle f98050c;

    static {
        f98048a = new Object();
    }

    public static boolean a(Context r4) {
        boolean r3 = false;
        Class.forName("org.chromium.net.impl.zzei", false, zzbe.class.getClassLoader());     // Catch: ClassNotFoundException -> L7
        r3 = true;
    L6:
        return f(r4).getBoolean("android.net.http.EnableTelemetry", true ^ r3);
    }

    public static boolean b(Context r3, CronetLogger.CronetSource r4) {
        boolean r5 = true;
        if (r4 == CronetLogger.CronetSource.f97818f) goto L9;
        if (r4 == CronetLogger.CronetSource.f97816d) goto L9;
        r5 = false;
    L9:
        return f(r3).getBoolean("android.net.http.EnableTelemetry", r5);
    }

    public static boolean c(Context r3) {
        return f(r3).getBoolean("android.net.http.ReadHttpFlags", true);
    }

    public static boolean d(Context r3) {
        return f(r3).getBoolean("android.net.http.UseLegacyDefaultUserAgent", false);
    }

    public static boolean e(Context r3) {
        return f(r3).getBoolean("android.net.http.UsePerfetto", true);
    }

    private static Bundle f(Context r4) {
        Context r5 = r4.getApplicationContext();
        Object r3 = f98048a;
        monitor-enter(r3);
    L20:
        th = move-exception;
        throw th;
    L5:
        if (r5 == f98049b) goto L27;
        org.chromium.net.internal.zzd.b("CronetManifest#getMetaData fetching info");     // Catch: Throwable -> L20
        ServiceInfo r6 = r5.getPackageManager().getServiceInfo(new ComponentName(r5, "android.net.http.MetaDataHolder"), 787072);     // Catch: Throwable -> L9 Throwable -> L11
    L12:
        if (r6 == null) goto L16;
        Bundle r7 = r6.metaData;     // Catch: Throwable -> L9
        if (r7 == null) goto L16;
    L17:
        f98050c = r7;     // Catch: Throwable -> L9
        f98049b = r5;     // Catch: Throwable -> L9
        Trace.endSection();     // Catch: Throwable -> L20
        goto L27
    L16:
        r7 = new Bundle();     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L24
    L26:
        throw th;     // Catch: Throwable -> L20
    L24:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L20
    L11:
        r6 = null;
    L27:
        Bundle r8 = f98050c;     // Catch: Throwable -> L20
        monitor-exit(r3);     // Catch: Throwable -> L20
        return r8;
    }
}
