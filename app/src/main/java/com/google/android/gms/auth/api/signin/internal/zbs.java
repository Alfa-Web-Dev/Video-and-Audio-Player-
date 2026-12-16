package com.google.android.gms.auth.api.signin.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* JADX INFO: loaded from: classes3.dex */
public final class zbs extends com.google.android.gms.internal.p000authapi.zba implements IInterface {
    zbs(IBinder r3) {
        super(r3, "com.google.android.gms.auth.api.signin.internal.ISignInService");
    }

    public final void zbc(zbr r3, GoogleSignInOptions r4) throws RemoteException {
        Parcel r5 = zba();
        com.google.android.gms.internal.p000authapi.zbc.zbd(r5, r3);
        com.google.android.gms.internal.p000authapi.zbc.zbc(r5, r4);
        zbb(103, r5);
    }

    public final void zbd(zbr r3, GoogleSignInOptions r4) throws RemoteException {
        Parcel r5 = zba();
        com.google.android.gms.internal.p000authapi.zbc.zbd(r5, r3);
        com.google.android.gms.internal.p000authapi.zbc.zbc(r5, r4);
        zbb(102, r5);
    }

    public final void zbe(zbr r3, GoogleSignInOptions r4) throws RemoteException {
        Parcel r5 = zba();
        com.google.android.gms.internal.p000authapi.zbc.zbd(r5, r3);
        com.google.android.gms.internal.p000authapi.zbc.zbc(r5, r4);
        zbb(101, r5);
    }
}
