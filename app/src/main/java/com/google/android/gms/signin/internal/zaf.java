package com.google.android.gms.signin.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.IAccountAccessor;

/* JADX INFO: loaded from: classes4.dex */
public final class zaf extends com.google.android.gms.internal.base.zaa implements IInterface {
    zaf(IBinder r3) {
        super(r3, "com.google.android.gms.signin.internal.ISignInService");
    }

    public final void zae(int r3) throws RemoteException {
        Parcel r4 = zaa();
        r4.writeInt(r3);
        zac(7, r4);
    }

    public final void zaf(IAccountAccessor r3, int r4, boolean r5) throws RemoteException {
        Parcel r6 = zaa();
        com.google.android.gms.internal.base.zac.zac(r6, r3);
        r6.writeInt(r4);
        r6.writeInt(r5 ? 1 : 0);
        zac(9, r6);
    }

    public final void zag(zai r3, zae r4) throws RemoteException {
        Parcel r5 = zaa();
        com.google.android.gms.internal.base.zac.zab(r5, r3);
        com.google.android.gms.internal.base.zac.zac(r5, r4);
        zac(12, r5);
    }
}
