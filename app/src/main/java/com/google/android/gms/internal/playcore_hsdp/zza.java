package com.google.android.gms.internal.playcore_hsdp;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public class zza implements IInterface {
    private final IBinder zza;
    private final String zzb;

    protected zza(IBinder r3, String r4) {
        this.zza = r3;
        this.zzb = r4;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.zza;
    }

    protected final Parcel zza() {
        Parcel r3 = Parcel.obtain();
        r3.writeInterfaceToken(this.zzb);
        return r3;
    }

    protected final void zzb(int r4, Parcel r5) throws RemoteException {
        this.zza.transact(r4, r5, null, 1);     // Catch: Throwable -> L5
        r5.recycle();
        return;
    L5:
        th = move-exception;
        r5.recycle();
        throw th;
    }
}
