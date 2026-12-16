package com.google.android.gms.internal.appset;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzg extends zza implements IInterface {
    zzg(IBinder r3) {
        super(r3, "com.google.android.gms.appset.internal.IAppSetService");
    }

    public final void zzc(com.google.android.gms.appset.zza r3, zzf r4) throws RemoteException {
        Parcel r5 = zza();
        zzc.zzb(r5, r3);
        zzc.zzc(r5, r4);
        zzb(1, r5);
    }
}
