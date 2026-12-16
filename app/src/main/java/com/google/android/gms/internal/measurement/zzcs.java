package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcs extends zzbl implements zzcu {
    zzcs(IBinder r3) {
        super(r3, "com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // com.google.android.gms.internal.measurement.zzcu
    public final void zzb(Bundle r3) throws RemoteException {
        Parcel r4 = zza();
        zzbn.zzc(r4, r3);
        zzc(1, r4);
    }
}
