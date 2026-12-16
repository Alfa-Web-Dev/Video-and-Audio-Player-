package com.google.android.gms.common.internal.service;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zaj extends com.google.android.gms.internal.base.zaa implements IInterface {
    zaj(IBinder r3) {
        super(r3, "com.google.android.gms.common.internal.service.IClientNotificationTelemetryService");
    }

    public final void zae(com.google.android.gms.common.internal.zab r3) throws RemoteException {
        Parcel r4 = zaa();
        com.google.android.gms.internal.base.zac.zab(r4, r3);
        zad(1, r4);
    }
}
