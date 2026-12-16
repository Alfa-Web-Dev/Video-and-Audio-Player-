package com.google.android.gms.cast.framework;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzah extends com.google.android.gms.internal.cast.zza implements zzaj {
    zzah(IBinder r3) {
        super(r3, "com.google.android.gms.cast.framework.IReconnectionService");
    }

    @Override // com.google.android.gms.cast.framework.zzaj
    public final int zze(Intent r3, int r4, int r5) throws RemoteException {
        Parcel r6 = zza();
        com.google.android.gms.internal.cast.zzc.zzc(r6, r3);
        r6.writeInt(r4);
        r6.writeInt(r5);
        Parcel r7 = zzb(2, r6);
        int r8 = r7.readInt();
        r7.recycle();
        return r8;
    }

    @Override // com.google.android.gms.cast.framework.zzaj
    public final IBinder zzf(Intent r3) throws RemoteException {
        Parcel r4 = zza();
        com.google.android.gms.internal.cast.zzc.zzc(r4, r3);
        Parcel r5 = zzb(3, r4);
        IBinder r6 = r5.readStrongBinder();
        r5.recycle();
        return r6;
    }

    @Override // com.google.android.gms.cast.framework.zzaj
    public final void zzg() throws RemoteException {
        zzc(1, zza());
    }

    @Override // com.google.android.gms.cast.framework.zzaj
    public final void zzh() throws RemoteException {
        zzc(4, zza());
    }
}
