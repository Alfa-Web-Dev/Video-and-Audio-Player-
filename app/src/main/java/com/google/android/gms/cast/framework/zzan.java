package com.google.android.gms.cast.framework;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzan extends com.google.android.gms.internal.cast.zza implements zzao {
    zzan(IBinder r3) {
        super(r3, "com.google.android.gms.cast.framework.ISessionManager");
    }

    @Override // com.google.android.gms.cast.framework.zzao
    public final int zze() throws RemoteException {
        Parcel r3 = zzb(8, zza());
        int r4 = r3.readInt();
        r3.recycle();
        return r4;
    }

    @Override // com.google.android.gms.cast.framework.zzao
    public final IObjectWrapper zzf() throws RemoteException {
        Parcel r3 = zzb(1, zza());
        IObjectWrapper r4 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        r3.recycle();
        return r4;
    }

    @Override // com.google.android.gms.cast.framework.zzao
    public final IObjectWrapper zzg() throws RemoteException {
        Parcel r3 = zzb(7, zza());
        IObjectWrapper r4 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        r3.recycle();
        return r4;
    }

    @Override // com.google.android.gms.cast.framework.zzao
    public final void zzh(zzae r3) throws RemoteException {
        Parcel r4 = zza();
        com.google.android.gms.internal.cast.zzc.zze(r4, r3);
        zzc(4, r4);
    }

    @Override // com.google.android.gms.cast.framework.zzao
    public final void zzi(zzaq r3) throws RemoteException {
        Parcel r4 = zza();
        com.google.android.gms.internal.cast.zzc.zze(r4, r3);
        zzc(2, r4);
    }

    @Override // com.google.android.gms.cast.framework.zzao
    public final void zzj(boolean r3, boolean r4) throws RemoteException {
        Parcel r5 = zza();
        int r6 = com.google.android.gms.internal.cast.zzc.zza;
        r5.writeInt(1);
        r5.writeInt(r4 ? 1 : 0);
        zzc(6, r5);
    }

    @Override // com.google.android.gms.cast.framework.zzao
    public final void zzk(zzae r3) throws RemoteException {
        Parcel r4 = zza();
        com.google.android.gms.internal.cast.zzc.zze(r4, r3);
        zzc(5, r4);
    }

    @Override // com.google.android.gms.cast.framework.zzao
    public final void zzl(zzaq r3) throws RemoteException {
        Parcel r4 = zza();
        com.google.android.gms.internal.cast.zzc.zze(r4, r3);
        zzc(3, r4);
    }

    @Override // com.google.android.gms.cast.framework.zzao
    public final void zzm(Bundle r3) throws RemoteException {
        Parcel r4 = zza();
        com.google.android.gms.internal.cast.zzc.zzc(r4, r3);
        zzc(9, r4);
    }
}
