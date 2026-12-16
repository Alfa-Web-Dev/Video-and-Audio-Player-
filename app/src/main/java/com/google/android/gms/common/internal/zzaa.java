package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzaa implements IGmsServiceBroker {
    private final IBinder zza;

    zzaa(IBinder r3) {
        this.zza = r3;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.zza;
    }

    @Override // com.google.android.gms.common.internal.IGmsServiceBroker
    public final void getService(IGmsCallbacks r4, @Nullable GetServiceRequest r5) throws RemoteException {
        Parcel r3 = Parcel.obtain();
        Parcel r6 = Parcel.obtain();
        r3.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");     // Catch: Throwable -> L6
        if (r4 == null) goto L8;
        IBinder r7 = r4.asBinder();     // Catch: Throwable -> L6
    L9:
        r3.writeStrongBinder(r7);     // Catch: Throwable -> L6
        if (r5 == null) goto L12;
        r3.writeInt(1);     // Catch: Throwable -> L6
        zzm.zza(r5, r3, 0);     // Catch: Throwable -> L6
    L13:
        this.zza.transact(46, r3, r6, 0);     // Catch: Throwable -> L6
        r6.readException();     // Catch: Throwable -> L6
        r6.recycle();
        r3.recycle();
        return;
    L12:
        r3.writeInt(0);     // Catch: Throwable -> L6
        goto L13
    L8:
        r7 = null;
    L6:
        th = move-exception;
        r6.recycle();
        r3.recycle();
        throw th;
    }
}
