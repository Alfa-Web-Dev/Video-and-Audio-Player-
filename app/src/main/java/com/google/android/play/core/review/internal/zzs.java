package com.google.android.play.core.review.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: classes4.dex */
final class zzs implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzt f34609a;

    /* synthetic */ zzs(zzt r3, zzr r4) {
        this.f34609a = r3;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName r3, IBinder r4) {
        zzt.f(this.f34609a).d("ServiceConnectionImpl.onServiceConnected(%s)", new Object[]{r3});
        zzt r5 = this.f34609a;
        zzp r6 = new zzp(this, r4);
        r5.c().post(r6);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName r3) {
        zzt.f(this.f34609a).d("ServiceConnectionImpl.onServiceDisconnected(%s)", new Object[]{r3});
        zzt r4 = this.f34609a;
        zzq r5 = new zzq(this);
        r4.c().post(r5);
    }
}
