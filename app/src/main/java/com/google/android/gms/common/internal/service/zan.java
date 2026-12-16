package com.google.android.gms.common.internal.service;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zan extends com.google.android.gms.internal.base.zaa implements IInterface {
    zan(IBinder r3) {
        super(r3, "com.google.android.gms.common.internal.service.ICommonService");
    }

    public final void zae(zam r3) throws RemoteException {
        Parcel r4 = zaa();
        com.google.android.gms.internal.base.zac.zac(r4, r3);
        zad(1, r4);
    }
}
