package com.google.android.gms.auth.account;

import android.accounts.Account;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zza extends com.google.android.gms.internal.auth.zzb implements zzb {
    public zza() {
        super("com.google.android.gms.auth.account.IWorkAccountCallback");
    }

    @Override // com.google.android.gms.internal.auth.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 == 1) goto L11;
        boolean r7 = false;
        if (r3 == 2) goto L7;
        return false;
    L7:
        int r8 = com.google.android.gms.internal.auth.zzc.zza;
        int r9 = r4.readInt();
        com.google.android.gms.internal.auth.zzc.zzb(r4);
        if (r9 == 0) goto L10;
        r7 = true;
    L10:
        zzc(r7);
    L12:
        return true;
    L11:
        Account r10 = (Account) com.google.android.gms.internal.auth.zzc.zza(r4, Account.CREATOR);
        com.google.android.gms.internal.auth.zzc.zzb(r4);
        zzb(r10);
        goto L12
    }
}
