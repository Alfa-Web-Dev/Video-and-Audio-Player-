package com.google.android.gms.internal.ads_identifier;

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
        this.zzb = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService";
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

    protected final Parcel zzb(int r4, Parcel r5) throws RemoteException {
        Parcel r3 = Parcel.obtain();
        this.zza.transact(r4, r5, r3, 0);     // Catch: Throwable -> L6 RuntimeException -> L8
        r3.readException();     // Catch: Throwable -> L6 RuntimeException -> L8
        r5.recycle();
        return r3;
    L6:
        th = move-exception;
        r5.recycle();
        throw th;
    L8:
        e = move-exception;
        r3.recycle();     // Catch: Throwable -> L6
        throw e;     // Catch: Throwable -> L6
    }
}
