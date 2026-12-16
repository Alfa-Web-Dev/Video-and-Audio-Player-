package com.google.android.gms.common.internal.service;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.TelemetryData;

/* JADX INFO: loaded from: classes3.dex */
public final class zak extends com.google.android.gms.internal.base.zaa implements IInterface {
    zak(IBinder r3) {
        super(r3, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    public final void zae(TelemetryData r3) throws RemoteException {
        Parcel r4 = zaa();
        com.google.android.gms.internal.base.zac.zab(r4, r3);
        zad(1, r4);
    }
}
