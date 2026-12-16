package com.google.firebase.crashlytics.internal.common;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
class InstallerPackageNameProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f42157a;

    InstallerPackageNameProvider() {
    }

    private static String b(Context r3) {
        String r4 = r3.getPackageManager().getInstallerPackageName(r3.getPackageName());
        if (r4 != null) goto L6;
        return "";
    L6:
        return r4;
    }

    synchronized String a(Context r3) {
        monitor-enter(this);
    L6:
        th = move-exception;
        throw th;
    L4:
        if (this.f42157a != null) goto L9;
        this.f42157a = b(r3);     // Catch: Throwable -> L6
    L9:
        if ("".equals(this.f42157a) == false) goto L11;
        String r4 = null;
    L12:
        monitor-exit(this);
        return r4;
    L11:
        r4 = this.f42157a;     // Catch: Throwable -> L6
        goto L12
    }
}
