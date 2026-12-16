package com.google.android.gms.cast.framework;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzak extends com.google.android.gms.internal.cast.zza implements zzam {
    zzak(IBinder r3) {
        super(r3, "com.google.android.gms.cast.framework.ISession");
    }

    @Override // com.google.android.gms.cast.framework.zzam
    public final int zze() throws RemoteException {
        Parcel r3 = zzb(17, zza());
        int r4 = r3.readInt();
        r3.recycle();
        return r4;
    }

    @Override // com.google.android.gms.cast.framework.zzam
    public final int zzf() throws RemoteException {
        Parcel r3 = zzb(18, zza());
        int r4 = r3.readInt();
        r3.recycle();
        return r4;
    }

    @Override // com.google.android.gms.cast.framework.zzam
    public final IObjectWrapper zzg() throws RemoteException {
        Parcel r3 = zzb(1, zza());
        IObjectWrapper r4 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        r3.recycle();
        return r4;
    }

    @Override // com.google.android.gms.cast.framework.zzam
    public final String zzh() throws RemoteException {
        Parcel r3 = zzb(2, zza());
        String r4 = r3.readString();
        r3.recycle();
        return r4;
    }

    @Override // com.google.android.gms.cast.framework.zzam
    public final String zzi() throws RemoteException {
        Parcel r3 = zzb(3, zza());
        String r4 = r3.readString();
        r3.recycle();
        return r4;
    }

    @Override // com.google.android.gms.cast.framework.zzam
    public final void zzj(int r3) throws RemoteException {
        Parcel r4 = zza();
        r4.writeInt(r3);
        zzc(15, r4);
    }

    @Override // com.google.android.gms.cast.framework.zzam
    public final void zzk(int r3) throws RemoteException {
        Parcel r4 = zza();
        r4.writeInt(r3);
        zzc(12, r4);
    }

    @Override // com.google.android.gms.cast.framework.zzam
    public final void zzl(int r3) throws RemoteException {
        Parcel r4 = zza();
        r4.writeInt(r3);
        zzc(13, r4);
    }

    @Override // com.google.android.gms.cast.framework.zzam
    public final void zzm(boolean r3) throws RemoteException {
        Parcel r4 = zza();
        int r5 = com.google.android.gms.internal.cast.zzc.zza;
        r4.writeInt(r3 ? 1 : 0);
        zzc(14, r4);
    }

    @Override // com.google.android.gms.cast.framework.zzam
    public final void zzn(String r3) throws RemoteException {
        Parcel r4 = zza();
        r4.writeString(r3);
        zzc(11, r4);
    }

    @Override // com.google.android.gms.cast.framework.zzam
    public final void zzo(int r3) throws RemoteException {
        Parcel r4 = zza();
        r4.writeInt(r3);
        zzc(16, r4);
    }

    @Override // com.google.android.gms.cast.framework.zzam
    public final boolean zzp() throws RemoteException {
        Parcel r3 = zzb(5, zza());
        boolean r4 = com.google.android.gms.internal.cast.zzc.zzf(r3);
        r3.recycle();
        return r4;
    }

    @Override // com.google.android.gms.cast.framework.zzam
    public final boolean zzq() throws RemoteException {
        Parcel r3 = zzb(6, zza());
        boolean r4 = com.google.android.gms.internal.cast.zzc.zzf(r3);
        r3.recycle();
        return r4;
    }

    @Override // com.google.android.gms.cast.framework.zzam
    public final boolean zzr() throws RemoteException {
        Parcel r3 = zzb(8, zza());
        boolean r4 = com.google.android.gms.internal.cast.zzc.zzf(r3);
        r3.recycle();
        return r4;
    }

    @Override // com.google.android.gms.cast.framework.zzam
    public final boolean zzs() throws RemoteException {
        Parcel r3 = zzb(7, zza());
        boolean r4 = com.google.android.gms.internal.cast.zzc.zzf(r3);
        r3.recycle();
        return r4;
    }

    @Override // com.google.android.gms.cast.framework.zzam
    public final boolean zzt() throws RemoteException {
        Parcel r3 = zzb(9, zza());
        boolean r4 = com.google.android.gms.internal.cast.zzc.zzf(r3);
        r3.recycle();
        return r4;
    }

    @Override // com.google.android.gms.cast.framework.zzam
    public final boolean zzu() throws RemoteException {
        Parcel r3 = zzb(10, zza());
        boolean r4 = com.google.android.gms.internal.cast.zzc.zzf(r3);
        r3.recycle();
        return r4;
    }
}
