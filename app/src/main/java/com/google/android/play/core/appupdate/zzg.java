package com.google.android.play.core.appupdate;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.common.IntentSenderForResultStarter;
import com.google.android.play.core.install.InstallStateUpdatedListener;

/* JADX INFO: loaded from: classes4.dex */
final class zzg implements AppUpdateManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzr f34263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zzc f34264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f34265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f34266d;

    zzg(zzr r3, zzc r4, Context r5) {
        this.f34266d = new Handler(Looper.getMainLooper());
        this.f34263a = r3;
        this.f34264b = r4;
        this.f34265c = r5;
    }

    @Override // com.google.android.play.core.appupdate.AppUpdateManager
    public final Task a() {
        return this.f34263a.e(this.f34265c.getPackageName());
    }

    @Override // com.google.android.play.core.appupdate.AppUpdateManager
    public final boolean b(AppUpdateInfo r3, int r4, Activity r5, int r6) {
        AppUpdateOptions r7 = AppUpdateOptions.c(r4);
        if (r5 != null) goto L7;
        return false;
    L7:
        return f(r3, new zzf(this, r5), r7, r6);
    }

    @Override // com.google.android.play.core.appupdate.AppUpdateManager
    public final Task c() {
        return this.f34263a.d(this.f34265c.getPackageName());
    }

    @Override // com.google.android.play.core.appupdate.AppUpdateManager
    public final synchronized void d(InstallStateUpdatedListener r3) {
        monitor-enter(this);
        this.f34264b.b(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.play.core.appupdate.AppUpdateManager
    public final synchronized void e(InstallStateUpdatedListener r3) {
        monitor-enter(this);
        this.f34264b.c(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final boolean f(AppUpdateInfo r9, IntentSenderForResultStarter r10, AppUpdateOptions r11, int r12) {
        if (r9 == null) goto L12;
        if (r10 == null) goto L14;
        if (r11 != null) goto L6;
        return false;
    L6:
        if (r9.c(r11) == true) goto L8;
        return false;
    L8:
        if (r9.h() == true) goto L17;
        r9.g();
        r10.a(r9.e(r11).getIntentSender(), r12, null, 0, 0, 0, null);
        return true;
    L17:
        return false;
    L14:
        return false;
    L12:
        return false;
    }
}
