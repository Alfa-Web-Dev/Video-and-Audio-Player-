package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzv extends com.google.android.gms.internal.common.zza implements zzx {
    zzv(IBinder r3) {
        super(r3, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // com.google.android.gms.common.internal.zzx
    public final IObjectWrapper zzd() throws RemoteException {
        Parcel r3 = zzB(1, zza());
        IObjectWrapper r4 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        r3.recycle();
        return r4;
    }

    @Override // com.google.android.gms.common.internal.zzx
    public final int zze() throws RemoteException {
        Parcel r3 = zzB(2, zza());
        int r4 = r3.readInt();
        r3.recycle();
        return r4;
    }
}
