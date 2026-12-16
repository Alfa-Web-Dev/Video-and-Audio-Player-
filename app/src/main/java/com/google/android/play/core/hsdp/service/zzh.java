package com.google.android.play.core.hsdp.service;

import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zzh implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zzp f34517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f34518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.play.core.hsdp.protocol.zzd f34519c;

    @Override // java.lang.Runnable
    public final void run() {
        Bundle r3 = this.f34518b;
        zzp r4 = this.f34517a;
        com.google.android.play.core.hsdp.protocol.zzd r5 = this.f34519c;
        zzbs r6 = r4.f34535a;     // Catch: RemoteException -> L10
        if (r6 == null) goto L13;
        com.google.android.play.core.hsdp.protocol.zzc r7 = (com.google.android.play.core.hsdp.protocol.zzc) r6.zzb();     // Catch: RemoteException -> L10
        if (r7 != null) goto L8;
        return;
    L8:
        r7.e(r3, r5);     // Catch: RemoteException -> L10
        return;
    L13:
        throw null;     // Catch: RemoteException -> L10
    L10:
        e = move-exception;
        Log.e("HpoaClientImpl", "Failed to call hpoaService.endSessionWithCallback", e);
    }
}
