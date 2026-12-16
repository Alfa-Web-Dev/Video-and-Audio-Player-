package com.google.android.gms.internal.p001authapiphone;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.IStatusCallback;

/* JADX INFO: loaded from: classes3.dex */
public final class zzh extends zza implements IInterface {
    zzh(IBinder r3) {
        super(r3, "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
    }

    public final void zzc(zze r3) throws RemoteException {
        Parcel r4 = zza();
        zzc.zzc(r4, r3);
        zzb(4, r4);
    }

    public final void zzd(String r3, zzg r4) throws RemoteException {
        Parcel r5 = zza();
        r5.writeString(r3);
        zzc.zzc(r5, r4);
        zzb(5, r5);
    }

    public final void zze(IStatusCallback r3) throws RemoteException {
        Parcel r4 = zza();
        zzc.zzc(r4, r3);
        zzb(3, r4);
    }

    public final void zzf(IStatusCallback r3) throws RemoteException {
        Parcel r4 = zza();
        zzc.zzc(r4, r3);
        zzb(6, r4);
    }

    public final void zzg(zzj r3) throws RemoteException {
        Parcel r4 = zza();
        zzc.zzc(r4, r3);
        zzb(1, r4);
    }

    public final void zzh(String r3, zzj r4) throws RemoteException {
        Parcel r5 = zza();
        r5.writeString(r3);
        zzc.zzc(r5, r4);
        zzb(2, r5);
    }
}
