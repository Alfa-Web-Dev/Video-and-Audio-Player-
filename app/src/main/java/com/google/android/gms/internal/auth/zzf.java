package com.google.android.gms.internal.auth;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.auth.AccountChangeEventsRequest;
import com.google.android.gms.auth.AccountChangeEventsResponse;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface zzf extends IInterface {
    Bundle zzd(String r3, Bundle r4) throws RemoteException;

    @Nullable
    Bundle zze(Account r3, String r4, Bundle r5) throws RemoteException;

    @Nullable
    Bundle zzf(Account r3) throws RemoteException;

    Bundle zzg(String r3) throws RemoteException;

    AccountChangeEventsResponse zzh(AccountChangeEventsRequest r3) throws RemoteException;
}
