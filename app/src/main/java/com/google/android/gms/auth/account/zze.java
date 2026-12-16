package com.google.android.gms.auth.account;

import android.accounts.Account;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public interface zze extends IInterface {
    void zzd(zzb r3, String r4) throws RemoteException;

    void zze(zzb r3, Account r4) throws RemoteException;

    void zzf(boolean r3) throws RemoteException;
}
