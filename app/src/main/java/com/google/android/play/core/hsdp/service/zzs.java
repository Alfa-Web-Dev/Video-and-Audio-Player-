package com.google.android.play.core.hsdp.service;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
final class zzs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static zzr f34537a;

    public static synchronized zzr a(Intent r3, Context r4) {
        monitor-enter(zzs.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (f34537a != null) goto L9;
        zzan r5 = new zzan(r3, r4.getApplicationContext());     // Catch: Throwable -> L7
        r5.f34381b.b(r5);     // Catch: Throwable -> L7
        f34537a = r5;     // Catch: Throwable -> L7
    L9:
        zzr r6 = f34537a;     // Catch: Throwable -> L7
        monitor-exit(zzs.class);
        return r6;
    }
}
