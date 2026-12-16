package com.google.android.gms.internal.ads_identifier;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzd extends zza implements zzf {
    zzd(IBinder r3) {
        super(r3, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // com.google.android.gms.internal.ads_identifier.zzf
    public final String zzc() throws RemoteException {
        Parcel r3 = zzb(1, zza());
        String r4 = r3.readString();
        r3.recycle();
        return r4;
    }

    @Override // com.google.android.gms.internal.ads_identifier.zzf
    public final boolean zzd() throws RemoteException {
        Parcel r3 = zzb(6, zza());
        boolean r4 = zzc.zzb(r3);
        r3.recycle();
        return r4;
    }

    @Override // com.google.android.gms.internal.ads_identifier.zzf
    public final boolean zze(boolean r3) throws RemoteException {
        Parcel r4 = zza();
        zzc.zza(r4, true);
        Parcel r5 = zzb(2, r4);
        boolean r6 = zzc.zzb(r5);
        r5.recycle();
        return r6;
    }
}
