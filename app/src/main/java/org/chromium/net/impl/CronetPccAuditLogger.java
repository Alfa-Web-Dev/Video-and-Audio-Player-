package org.chromium.net.impl;

import android.os.Build;
import android.os.Process;
import android.os.Trace;

/* JADX INFO: loaded from: classes7.dex */
final class CronetPccAuditLogger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Boolean f97878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile zzbf f97879b;

    static {
        f97879b = new zzbf();
    }

    public static void a() {
        if (Build.VERSION.SDK_INT >= 37) goto L5;
        return;
    L5:
        if (f97878a != null) goto L28;
        org.chromium.net.internal.zzd.b("CronetPccAuditLogger#initialize");
        int r3 = Process.myUid();     // Catch: Throwable -> L17
        boolean r4 = true;
        if (Process.isPrivateComputeCoreUid(r3) == false) goto L11;
    L14:
        f97878a = Boolean.valueOf(r4);     // Catch: Throwable -> L17
        Trace.endSection();
        return;
    L11:
        if (zzbf.a(r3) == true) goto L14;
        r4 = false;
    L17:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L20
    L22:
        throw th;
    L20:
        th = move-exception;
        th.addSuppressed(th);
        goto L22
    }
}
