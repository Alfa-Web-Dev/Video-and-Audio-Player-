package com.google.android.gms.cast.framework;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaf extends com.google.android.gms.internal.cast.zza implements zzag {
    zzaf(IBinder r3) {
        super(r3, "com.google.android.gms.cast.framework.IDiscoveryManager");
    }

    @Override // com.google.android.gms.cast.framework.zzag
    public final IObjectWrapper zze() throws RemoteException {
        Parcel r3 = zzb(5, zza());
        IObjectWrapper r4 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        r3.recycle();
        return r4;
    }
}
