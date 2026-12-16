package com.google.android.gms.internal.p000authapi;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.identity.BeginSignInResult;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zbl extends zbb implements zbm {
    public zbl() {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback");
    }

    @Override // com.google.android.gms.internal.p000authapi.zbb
    protected final boolean zba(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L6;
        Status r7 = (Status) zbc.zba(r4, Status.CREATOR);
        BeginSignInResult r8 = (BeginSignInResult) zbc.zba(r4, BeginSignInResult.CREATOR);
        zbc.zbb(r4);
        zbb(r7, r8);
        return true;
    L6:
        return false;
    }
}
