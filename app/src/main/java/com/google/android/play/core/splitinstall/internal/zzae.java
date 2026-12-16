package com.google.android.play.core.splitinstall.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: classes4.dex */
final class zzae implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzaf f34690a;

    /* synthetic */ zzae(zzaf r3, zzad r4) {
        this.f34690a = r3;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName r3, IBinder r4) {
        zzaf.f(this.f34690a).d("ServiceConnectionImpl.onServiceConnected(%s)", new Object[]{r3});
        zzaf r5 = this.f34690a;
        zzab r6 = new zzab(this, r4);
        r5.c().post(r6);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName r3) {
        zzaf.f(this.f34690a).d("ServiceConnectionImpl.onServiceDisconnected(%s)", new Object[]{r3});
        zzaf r4 = this.f34690a;
        zzac r5 = new zzac(this);
        r4.c().post(r5);
    }
}
