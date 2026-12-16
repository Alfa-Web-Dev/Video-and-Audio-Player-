package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzab extends com.google.android.gms.internal.common.zza implements zzad {
    zzab(IBinder r3) {
        super(r3, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // com.google.android.gms.common.internal.zzad
    public final boolean zze(com.google.android.gms.common.zzt r3, IObjectWrapper r4) throws RemoteException {
        Parcel r5 = zza();
        com.google.android.gms.internal.common.zzc.zzc(r5, r3);
        com.google.android.gms.internal.common.zzc.zze(r5, r4);
        Parcel r6 = zzB(5, r5);
        boolean r7 = com.google.android.gms.internal.common.zzc.zza(r6);
        r6.recycle();
        return r7;
    }

    @Override // com.google.android.gms.common.internal.zzad
    public final com.google.android.gms.common.zzr zzf(com.google.android.gms.common.zzp r3) throws RemoteException {
        Parcel r4 = zza();
        com.google.android.gms.internal.common.zzc.zzc(r4, r3);
        Parcel r5 = zzB(6, r4);
        com.google.android.gms.common.zzr r6 = (com.google.android.gms.common.zzr) com.google.android.gms.internal.common.zzc.zzb(r5, com.google.android.gms.common.zzr.CREATOR);
        r5.recycle();
        return r6;
    }

    @Override // com.google.android.gms.common.internal.zzad
    public final boolean zzg() throws RemoteException {
        Parcel r3 = zzB(7, zza());
        boolean r4 = com.google.android.gms.internal.common.zzc.zza(r3);
        r3.recycle();
        return r4;
    }

    @Override // com.google.android.gms.common.internal.zzad
    public final com.google.android.gms.common.zzr zzh(com.google.android.gms.common.zzp r3) throws RemoteException {
        Parcel r4 = zza();
        com.google.android.gms.internal.common.zzc.zzc(r4, r3);
        Parcel r5 = zzB(8, r4);
        com.google.android.gms.common.zzr r6 = (com.google.android.gms.common.zzr) com.google.android.gms.internal.common.zzc.zzb(r5, com.google.android.gms.common.zzr.CREATOR);
        r5.recycle();
        return r6;
    }

    @Override // com.google.android.gms.common.internal.zzad
    public final boolean zzi() throws RemoteException {
        Parcel r3 = zzB(9, zza());
        boolean r4 = com.google.android.gms.internal.common.zzc.zza(r3);
        r3.recycle();
        return r4;
    }
}
