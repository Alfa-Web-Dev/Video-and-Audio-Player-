package com.google.android.gms.internal.p000authapi;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public class zba implements IInterface {
    private final IBinder zba;
    private final String zbb;

    protected zba(IBinder r3, String r4) {
        this.zba = r3;
        this.zbb = r4;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.zba;
    }

    protected final Parcel zba() {
        Parcel r3 = Parcel.obtain();
        r3.writeInterfaceToken(this.zbb);
        return r3;
    }

    protected final void zbb(int r4, Parcel r5) throws RemoteException {
        Parcel r3 = Parcel.obtain();
        this.zba.transact(r4, r5, r3, 0);     // Catch: Throwable -> L6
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
}
