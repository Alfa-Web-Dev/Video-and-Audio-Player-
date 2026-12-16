package com.google.android.gms.internal.play_billing;

import android.os.BadParcelableException;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public class zzav extends Binder implements IInterface {
    private static zzax globalInterceptor;

    static {
    }

    protected zzav(String r3) {
        attachInterface(this, r3);
    }

    static synchronized void installTransactionInterceptorPackagePrivate(zzax r3) {
        monitor-enter(zzav.class);
        if (r3 == null) goto L15;
        if (globalInterceptor != null) goto L13;
        globalInterceptor = r3;     // Catch: Throwable -> L10
        monitor-exit(zzav.class);
        return;
    L13:
        throw new IllegalStateException("Duplicate TransactionInterceptor installation.");     // Catch: Throwable -> L10
    L15:
        throw new IllegalArgumentException("null interceptor");     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    private boolean routeToSuperOrEnforceInterface(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 > 16777215) goto L5;
        r4.enforceInterface(getInterfaceDescriptor());
        return false;
    L5:
        return super.onTransact(r3, r4, r5, r6);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    protected boolean dispatchTransaction(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        return false;
    }

    protected void enforceNoDataAvail(Parcel r4) {
        zzax r3 = globalInterceptor;
        if (r3 == null) goto L6;
        r3.zza();
        return;
    L6:
        int r5 = zzaw.zza;
        int r6 = r4.dataAvail();
        if (r6 > 0) goto L10;
        return;
    L10:
        throw new BadParcelableException("Parcel data not fully consumed, unread size: " + r6);
    }

    @Override // android.os.Binder
    public boolean onTransact(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (routeToSuperOrEnforceInterface(r3, r4, r5, r6) == false) goto L6;
        return true;
    L6:
        zzax r7 = globalInterceptor;
        if (r7 != null) goto L11;
        return dispatchTransaction(r3, r4, r5, r6);
    L11:
        return r7.zzb();
    }
}
