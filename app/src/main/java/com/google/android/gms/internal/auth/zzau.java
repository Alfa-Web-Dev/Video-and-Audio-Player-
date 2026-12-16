package com.google.android.gms.internal.auth;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzau extends zza implements IInterface {
    zzau(IBinder r3) {
        super(r3, "com.google.android.gms.auth.api.accounttransfer.internal.IAccountTransferService");
    }

    public final void zzd(zzat r3, zzaq r4) throws RemoteException {
        Parcel r5 = zza();
        zzc.zzd(r5, r3);
        zzc.zzc(r5, r4);
        zzc(7, r5);
    }

    public final void zze(zzat r3, zzbb r4) throws RemoteException {
        Parcel r5 = zza();
        zzc.zzd(r5, r3);
        zzc.zzc(r5, r4);
        zzc(8, r5);
    }

    public final void zzf(zzat r3, zzav r4) throws RemoteException {
        Parcel r5 = zza();
        zzc.zzd(r5, r3);
        zzc.zzc(r5, r4);
        zzc(9, r5);
    }

    public final void zzg(zzat r3, zzax r4) throws RemoteException {
        Parcel r5 = zza();
        zzc.zzd(r5, r3);
        zzc.zzc(r5, r4);
        zzc(6, r5);
    }

    public final void zzh(zzat r3, zzaz r4) throws RemoteException {
        Parcel r5 = zza();
        zzc.zzd(r5, r3);
        zzc.zzc(r5, r4);
        zzc(5, r5);
    }
}
