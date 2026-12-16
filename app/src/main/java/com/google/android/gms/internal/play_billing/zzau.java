package com.google.android.gms.internal.play_billing;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public class zzau implements IInterface {
    private final IBinder zza;
    private final String zzb;

    protected zzau(IBinder r3, String r4) {
        this.zza = r3;
        this.zzb = r4;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.zza;
    }

    protected final Parcel zzu() {
        Parcel r3 = Parcel.obtain();
        r3.writeInterfaceToken(this.zzb);
        return r3;
    }

    protected final Parcel zzv(int r4, Parcel r5) throws RemoteException {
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

    protected final void zzw(int r4, Parcel r5) throws RemoteException {
        Parcel r3 = Parcel.obtain();
        this.zza.transact(r4, r5, r3, 0);     // Catch: Throwable -> L6
        r3.readException();     // Catch: Throwable -> L6
        r5.recycle();
        r3.recycle();
        return;
    L6:
        th = move-exception;
        r5.recycle();
        r3.recycle();
        throw th;
    }

    protected final void zzx(int r4, Parcel r5) throws RemoteException {
        this.zza.transact(r4, r5, null, 1);     // Catch: Throwable -> L5
        r5.recycle();
        return;
    L5:
        th = move-exception;
        r5.recycle();
        throw th;
    }
}
