package com.google.android.gms.internal.base;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public class zab extends Binder implements IInterface {
    protected zab(String r3) {
        attachInterface(this, r3);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 > 16777215) goto L5;
        r4.enforceInterface(getInterfaceDescriptor());
    L10:
        return zaa(r3, r4, r5, r6);
    L5:
        if (super.onTransact(r3, r4, r5, r6) == false) goto L10;
        return true;
    }

    protected boolean zaa(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        throw null;
    }
}
