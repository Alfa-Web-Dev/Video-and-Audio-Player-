package com.google.android.gms.cast.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.cast.LaunchOptions;
import com.google.android.gms.cast.zzbu;

/* JADX INFO: loaded from: classes3.dex */
public final class zzag extends com.google.android.gms.internal.cast.zza implements IInterface {
    zzag(IBinder r3) {
        super(r3, "com.google.android.gms.cast.internal.ICastDeviceController");
    }

    public final void zze() throws RemoteException {
        zzd(17, zza());
    }

    public final void zzf() throws RemoteException {
        zzd(1, zza());
    }

    public final void zzg(String r3, String r4, zzbu r5) throws RemoteException {
        Parcel r6 = zza();
        r6.writeString(r3);
        r6.writeString(r4);
        com.google.android.gms.internal.cast.zzc.zzc(r6, r5);
        zzd(14, r6);
    }

    public final void zzh(String r3, LaunchOptions r4) throws RemoteException {
        Parcel r5 = zza();
        r5.writeString(r3);
        com.google.android.gms.internal.cast.zzc.zzc(r5, r4);
        zzd(13, r5);
    }

    public final void zzi() throws RemoteException {
        zzd(4, zza());
    }

    public final void zzj(zzai r3) throws RemoteException {
        Parcel r4 = zza();
        com.google.android.gms.internal.cast.zzc.zze(r4, r3);
        zzd(18, r4);
    }

    public final void zzk(String r3) throws RemoteException {
        Parcel r4 = zza();
        r4.writeString(r3);
        zzd(11, r4);
    }

    public final void zzl() throws RemoteException {
        zzd(6, zza());
    }

    public final void zzm(String r3, String r4, long r5) throws RemoteException {
        Parcel r6 = zza();
        r6.writeString(r3);
        r6.writeString(r4);
        r6.writeLong(r5);
        zzd(9, r6);
    }

    public final void zzn(boolean r3, double r4, boolean r6) throws RemoteException {
        Parcel r5 = zza();
        int r7 = com.google.android.gms.internal.cast.zzc.zza;
        r5.writeInt(r3 ? 1 : 0);
        r5.writeDouble(r4);
        r5.writeInt(r6 ? 1 : 0);
        zzd(8, r5);
    }

    public final void zzo(double r3, double r4, boolean r6) throws RemoteException {
        Parcel r5 = zza();
        r5.writeDouble(r3);
        r5.writeDouble(r4);
        int r7 = com.google.android.gms.internal.cast.zzc.zza;
        r5.writeInt(r6 ? 1 : 0);
        zzd(7, r5);
    }

    public final void zzp(String r3) throws RemoteException {
        Parcel r4 = zza();
        r4.writeString(r3);
        zzd(5, r4);
    }

    public final void zzq() throws RemoteException {
        zzd(19, zza());
    }

    public final void zzr(String r3) throws RemoteException {
        Parcel r4 = zza();
        r4.writeString(r3);
        zzd(12, r4);
    }
}
