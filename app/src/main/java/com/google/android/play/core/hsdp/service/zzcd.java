package com.google.android.play.core.hsdp.service;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzcd implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzcf f34495a;

    /* synthetic */ zzcd(zzcf r3, zzce r4) {
        Objects.requireNonNull(r3);
        this.f34495a = r3;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName r3) {
        if (Log.isLoggable("ServiceConnMgrImpl", 4) == false) goto L5;
        Log.i("ServiceConnMgrImpl", "onBindingDied: ".concat(String.valueOf(r3)));
    L5:
        zzcf.w(this.f34495a, new zzcc(this));
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName r3) {
        if (Log.isLoggable("ServiceConnMgrImpl", 4) == false) goto L5;
        Log.i("ServiceConnMgrImpl", "onNullBinding: ".concat(String.valueOf(r3)));
    L5:
        zzcf.w(this.f34495a, new zzca(this));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName r3, final IBinder r4) {
        if (Log.isLoggable("ServiceConnMgrImpl", 4) == false) goto L5;
        Log.i("ServiceConnMgrImpl", "onServiceConnected: ".concat(String.valueOf(r3)));
    L5:
        zzcf.w(this.f34495a, new zzbz(this, r4));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName r3) {
        if (Log.isLoggable("ServiceConnMgrImpl", 4) == false) goto L5;
        Log.i("ServiceConnMgrImpl", "onServiceDisconnected: ".concat(String.valueOf(r3)));
    L5:
        zzcf.w(this.f34495a, new zzcb(this));
    }
}
