package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zap extends com.google.android.gms.internal.base.zaa implements IInterface {
    zap(IBinder r3) {
        super(r3, "com.google.android.gms.common.internal.ISignInButtonCreator");
    }

    public final IObjectWrapper zae(IObjectWrapper r3, zaaa r4) throws RemoteException {
        Parcel r5 = zaa();
        com.google.android.gms.internal.base.zac.zac(r5, r3);
        com.google.android.gms.internal.base.zac.zab(r5, r4);
        Parcel r6 = zab(2, r5);
        IObjectWrapper r7 = IObjectWrapper.Stub.asInterface(r6.readStrongBinder());
        r6.recycle();
        return r7;
    }
}
