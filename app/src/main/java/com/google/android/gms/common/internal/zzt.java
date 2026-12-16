package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzt extends com.google.android.gms.internal.common.zza implements IAccountAccessor {
    zzt(IBinder r3) {
        super(r3, "com.google.android.gms.common.internal.IAccountAccessor");
    }

    @Override // com.google.android.gms.common.internal.IAccountAccessor
    public final Account zzb() throws RemoteException {
        Parcel r3 = zzB(2, zza());
        Account r4 = (Account) com.google.android.gms.internal.common.zzc.zzb(r3, Account.CREATOR);
        r3.recycle();
        return r4;
    }
}
