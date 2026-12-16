package com.google.android.gms.common.moduleinstall.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.IStatusCallback;

/* JADX INFO: loaded from: classes3.dex */
public final class zaf extends com.google.android.gms.internal.base.zaa implements IInterface {
    zaf(IBinder r3) {
        super(r3, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
    }

    public final void zae(zae r3, ApiFeatureRequest r4) throws RemoteException {
        Parcel r5 = zaa();
        com.google.android.gms.internal.base.zac.zac(r5, r3);
        com.google.android.gms.internal.base.zac.zab(r5, r4);
        zac(1, r5);
    }

    public final void zaf(zae r3, ApiFeatureRequest r4, zah r5) throws RemoteException {
        Parcel r6 = zaa();
        com.google.android.gms.internal.base.zac.zac(r6, r3);
        com.google.android.gms.internal.base.zac.zab(r6, r4);
        com.google.android.gms.internal.base.zac.zac(r6, r5);
        zac(2, r6);
    }

    public final void zag(zae r3, ApiFeatureRequest r4) throws RemoteException {
        Parcel r5 = zaa();
        com.google.android.gms.internal.base.zac.zac(r5, r3);
        com.google.android.gms.internal.base.zac.zab(r5, r4);
        zac(3, r5);
    }

    public final void zah(IStatusCallback r3, ApiFeatureRequest r4) throws RemoteException {
        Parcel r5 = zaa();
        com.google.android.gms.internal.base.zac.zac(r5, r3);
        com.google.android.gms.internal.base.zac.zab(r5, r4);
        zac(4, r5);
    }

    public final void zai(IStatusCallback r3, zah r4) throws RemoteException {
        Parcel r5 = zaa();
        com.google.android.gms.internal.base.zac.zac(r5, r3);
        com.google.android.gms.internal.base.zac.zac(r5, r4);
        zac(6, r5);
    }
}
