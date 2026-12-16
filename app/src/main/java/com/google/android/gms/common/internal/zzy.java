package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzy extends com.google.android.gms.internal.common.zza implements IGmsCallbacks {
    zzy(IBinder r3) {
        super(r3, "com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void onPostInitComplete(int r3, IBinder r4, Bundle r5) throws RemoteException {
        Parcel r6 = zza();
        r6.writeInt(r3);
        r6.writeStrongBinder(r4);
        com.google.android.gms.internal.common.zzc.zzc(r6, r5);
        zzD(1, r6);
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void zzb(int r3, Bundle r4) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void zzc(int r3, IBinder r4, zzj r5) throws RemoteException {
        throw null;
    }
}
