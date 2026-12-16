package com.google.android.play.core.appupdate.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: classes4.dex */
final class zzw implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzx f34227a;

    /* synthetic */ zzw(zzx r3, zzv r4) {
        this.f34227a = r3;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName r3, IBinder r4) {
        zzx.f(this.f34227a).d("ServiceConnectionImpl.onServiceConnected(%s)", new Object[]{r3});
        zzx r5 = this.f34227a;
        zzt r6 = new zzt(this, r4);
        r5.c().post(r6);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName r3) {
        zzx.f(this.f34227a).d("ServiceConnectionImpl.onServiceDisconnected(%s)", new Object[]{r3});
        zzx r4 = this.f34227a;
        zzu r5 = new zzu(this);
        r4.c().post(r5);
    }
}
