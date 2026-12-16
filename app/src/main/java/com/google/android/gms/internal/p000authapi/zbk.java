package com.google.android.gms.internal.p000authapi;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;

/* JADX INFO: loaded from: classes3.dex */
public final class zbk extends zba implements IInterface {
    zbk(IBinder r3) {
        super(r3, "com.google.android.gms.auth.api.identity.internal.IAuthorizationService");
    }

    public final void zbc(zbj r3, AuthorizationRequest r4) throws RemoteException {
        Parcel r5 = zba();
        zbc.zbd(r5, r3);
        zbc.zbc(r5, r4);
        zbb(1, r5);
    }
}
