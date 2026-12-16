package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzq extends com.google.android.gms.internal.common.zza implements IInterface {
    zzq(IBinder r3) {
        super(r3, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    public final IObjectWrapper zze(IObjectWrapper r3, String r4, int r5, IObjectWrapper r6) throws RemoteException {
        Parcel r7 = zza();
        com.google.android.gms.internal.common.zzc.zze(r7, r3);
        r7.writeString(r4);
        r7.writeInt(r5);
        com.google.android.gms.internal.common.zzc.zze(r7, r6);
        Parcel r8 = zzB(2, r7);
        IObjectWrapper r9 = IObjectWrapper.Stub.asInterface(r8.readStrongBinder());
        r8.recycle();
        return r9;
    }

    public final IObjectWrapper zzf(IObjectWrapper r3, String r4, int r5, IObjectWrapper r6) throws RemoteException {
        Parcel r7 = zza();
        com.google.android.gms.internal.common.zzc.zze(r7, r3);
        r7.writeString(r4);
        r7.writeInt(r5);
        com.google.android.gms.internal.common.zzc.zze(r7, r6);
        Parcel r8 = zzB(3, r7);
        IObjectWrapper r9 = IObjectWrapper.Stub.asInterface(r8.readStrongBinder());
        r8.recycle();
        return r9;
    }
}
