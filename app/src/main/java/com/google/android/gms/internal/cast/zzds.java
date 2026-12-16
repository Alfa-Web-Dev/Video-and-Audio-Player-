package com.google.android.gms.internal.cast;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzds extends zza implements IInterface {
    zzds(IBinder r3) {
        super(r3, "com.google.android.gms.cast.remote_display.ICastRemoteDisplayService");
    }

    public final void zze() throws RemoteException {
        zzd(3, zza());
    }

    public final void zzf(zzdr r3, int r4) throws RemoteException {
        Parcel r5 = zza();
        zzc.zze(r5, r3);
        r5.writeInt(r4);
        zzd(5, r5);
    }

    public final void zzg(zzdr r3, zzdu r4, String r5, String r6, Bundle r7) throws RemoteException {
        Parcel r8 = zza();
        zzc.zze(r8, r3);
        zzc.zze(r8, r4);
        r8.writeString(r5);
        r8.writeString(r6);
        zzc.zzc(r8, r7);
        zzd(7, r8);
    }

    public final void zzh(zzdr r3, PendingIntent r4, String r5, String r6, Bundle r7) throws RemoteException {
        Parcel r8 = zza();
        zzc.zze(r8, r3);
        zzc.zzc(r8, r4);
        r8.writeString(r5);
        r8.writeString(r6);
        zzc.zzc(r8, r7);
        zzd(8, r8);
    }

    public final void zzi(zzdr r3) throws RemoteException {
        Parcel r4 = zza();
        zzc.zze(r4, r3);
        zzd(6, r4);
    }
}
