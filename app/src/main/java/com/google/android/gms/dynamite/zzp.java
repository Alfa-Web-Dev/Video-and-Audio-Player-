package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzp extends com.google.android.gms.internal.common.zza implements IInterface {
    zzp(IBinder r3) {
        super(r3, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final IObjectWrapper zze(IObjectWrapper r3, String r4, int r5) throws RemoteException {
        Parcel r6 = zza();
        com.google.android.gms.internal.common.zzc.zze(r6, r3);
        r6.writeString(r4);
        r6.writeInt(r5);
        Parcel r7 = zzB(2, r6);
        IObjectWrapper r8 = IObjectWrapper.Stub.asInterface(r7.readStrongBinder());
        r7.recycle();
        return r8;
    }

    public final int zzf(IObjectWrapper r3, String r4, boolean r5) throws RemoteException {
        Parcel r6 = zza();
        com.google.android.gms.internal.common.zzc.zze(r6, r3);
        r6.writeString(r4);
        r6.writeInt(r5 ? 1 : 0);
        Parcel r7 = zzB(3, r6);
        int r8 = r7.readInt();
        r7.recycle();
        return r8;
    }

    public final IObjectWrapper zzg(IObjectWrapper r3, String r4, int r5) throws RemoteException {
        Parcel r6 = zza();
        com.google.android.gms.internal.common.zzc.zze(r6, r3);
        r6.writeString(r4);
        r6.writeInt(r5);
        Parcel r7 = zzB(4, r6);
        IObjectWrapper r8 = IObjectWrapper.Stub.asInterface(r7.readStrongBinder());
        r7.recycle();
        return r8;
    }

    public final int zzh(IObjectWrapper r3, String r4, boolean r5) throws RemoteException {
        Parcel r6 = zza();
        com.google.android.gms.internal.common.zzc.zze(r6, r3);
        r6.writeString(r4);
        r6.writeInt(r5 ? 1 : 0);
        Parcel r7 = zzB(5, r6);
        int r8 = r7.readInt();
        r7.recycle();
        return r8;
    }

    public final int zzi() throws RemoteException {
        Parcel r3 = zzB(6, zza());
        int r4 = r3.readInt();
        r3.recycle();
        return r4;
    }

    public final IObjectWrapper zzj(IObjectWrapper r3, String r4, boolean r5, long r6) throws RemoteException {
        Parcel r7 = zza();
        com.google.android.gms.internal.common.zzc.zze(r7, r3);
        r7.writeString(r4);
        r7.writeInt(r5 ? 1 : 0);
        r7.writeLong(r6);
        Parcel r8 = zzB(7, r7);
        IObjectWrapper r9 = IObjectWrapper.Stub.asInterface(r8.readStrongBinder());
        r8.recycle();
        return r9;
    }

    public final IObjectWrapper zzk(IObjectWrapper r3, String r4, int r5, IObjectWrapper r6) throws RemoteException {
        Parcel r7 = zza();
        com.google.android.gms.internal.common.zzc.zze(r7, r3);
        r7.writeString(r4);
        r7.writeInt(r5);
        com.google.android.gms.internal.common.zzc.zze(r7, r6);
        Parcel r8 = zzB(8, r7);
        IObjectWrapper r9 = IObjectWrapper.Stub.asInterface(r8.readStrongBinder());
        r8.recycle();
        return r9;
    }
}
