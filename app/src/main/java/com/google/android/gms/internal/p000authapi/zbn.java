package com.google.android.gms.internal.p000authapi;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenRequest;
import com.google.android.gms.auth.api.identity.SavePasswordRequest;

/* JADX INFO: loaded from: classes3.dex */
public final class zbn extends zba implements IInterface {
    zbn(IBinder r3) {
        super(r3, "com.google.android.gms.auth.api.identity.internal.ICredentialSavingService");
    }

    public final void zbc(zbt r3, SaveAccountLinkingTokenRequest r4) throws RemoteException {
        Parcel r5 = zba();
        zbc.zbd(r5, r3);
        zbc.zbc(r5, r4);
        zbb(1, r5);
    }

    public final void zbd(zbv r3, SavePasswordRequest r4) throws RemoteException {
        Parcel r5 = zba();
        zbc.zbd(r5, r3);
        zbc.zbc(r5, r4);
        zbb(2, r5);
    }
}
