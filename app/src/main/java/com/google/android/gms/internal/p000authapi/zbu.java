package com.google.android.gms.internal.p000authapi;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.identity.SavePasswordResult;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zbu extends zbb implements zbv {
    public zbu() {
        super("com.google.android.gms.auth.api.identity.internal.ISavePasswordCallback");
    }

    @Override // com.google.android.gms.internal.p000authapi.zbb
    protected final boolean zba(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L6;
        Status r7 = (Status) zbc.zba(r4, Status.CREATOR);
        SavePasswordResult r8 = (SavePasswordResult) zbc.zba(r4, SavePasswordResult.CREATOR);
        zbc.zbb(r4);
        zbb(r7, r8);
        return true;
    L6:
        return false;
    }
}
