package com.google.android.gms.internal.cast;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzam extends zza implements zzan {
    zzam(IBinder r3) {
        super(r3, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
    }

    @Override // com.google.android.gms.internal.cast.zzan
    public final int zze() throws RemoteException {
        Parcel r3 = zzb(7, zza());
        int r4 = r3.readInt();
        r3.recycle();
        return r4;
    }

    @Override // com.google.android.gms.internal.cast.zzan
    public final void zzf(String r3, Bundle r4) throws RemoteException {
        Parcel r5 = zza();
        r5.writeString(r3);
        zzc.zzc(r5, r4);
        zzc(1, r5);
    }

    @Override // com.google.android.gms.internal.cast.zzan
    public final void zzg(String r3, Bundle r4) throws RemoteException {
        Parcel r5 = zza();
        r5.writeString(r3);
        zzc.zzc(r5, r4);
        zzc(2, r5);
    }

    @Override // com.google.android.gms.internal.cast.zzan
    public final void zzh(String r3, Bundle r4) throws RemoteException {
        Parcel r5 = zza();
        r5.writeString(r3);
        zzc.zzc(r5, r4);
        zzc(3, r5);
    }

    @Override // com.google.android.gms.internal.cast.zzan
    public final void zzi(String r3, Bundle r4) throws RemoteException {
        Parcel r5 = zza();
        r5.writeString(r3);
        zzc.zzc(r5, r4);
        zzc(4, r5);
    }

    @Override // com.google.android.gms.internal.cast.zzan
    public final void zzj(String r3, String r4, Bundle r5) throws RemoteException {
        Parcel r6 = zza();
        r6.writeString(r3);
        r6.writeString(r4);
        zzc.zzc(r6, r5);
        zzc(8, r6);
    }

    @Override // com.google.android.gms.internal.cast.zzan
    public final void zzk(String r3, Bundle r4, int r5) throws RemoteException {
        Parcel r6 = zza();
        r6.writeString(r3);
        zzc.zzc(r6, r4);
        r6.writeInt(r5);
        zzc(6, r6);
    }
}
