package com.google.android.gms.auth.account;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzc extends com.google.android.gms.internal.auth.zza implements zze {
    zzc(IBinder r3) {
        super(r3, "com.google.android.gms.auth.account.IWorkAccountService");
    }

    @Override // com.google.android.gms.auth.account.zze
    public final void zzd(zzb r3, String r4) throws RemoteException {
        Parcel r5 = zza();
        com.google.android.gms.internal.auth.zzc.zzd(r5, r3);
        r5.writeString(r4);
        zzc(2, r5);
    }

    @Override // com.google.android.gms.auth.account.zze
    public final void zze(zzb r3, Account r4) throws RemoteException {
        Parcel r5 = zza();
        com.google.android.gms.internal.auth.zzc.zzd(r5, r3);
        com.google.android.gms.internal.auth.zzc.zzc(r5, r4);
        zzc(3, r5);
    }

    @Override // com.google.android.gms.auth.account.zze
    public final void zzf(boolean r3) throws RemoteException {
        Parcel r4 = zza();
        int r5 = com.google.android.gms.internal.auth.zzc.zza;
        r4.writeInt(r3 ? 1 : 0);
        zzc(1, r4);
    }
}
