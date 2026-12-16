package com.google.android.gms.internal.auth;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.AccountChangeEventsRequest;
import com.google.android.gms.common.api.internal.IStatusCallback;

/* JADX INFO: loaded from: classes3.dex */
public final class zzp extends zza implements IInterface {
    zzp(IBinder r3) {
        super(r3, "com.google.android.gms.auth.account.data.IGoogleAuthService");
    }

    public final void zzd(IStatusCallback r3, zzbw r4) throws RemoteException {
        Parcel r5 = zza();
        zzc.zzd(r5, r3);
        zzc.zzc(r5, r4);
        zzc(2, r5);
    }

    public final void zze(zzm r3, AccountChangeEventsRequest r4) throws RemoteException {
        Parcel r5 = zza();
        zzc.zzd(r5, r3);
        zzc.zzc(r5, r4);
        zzc(4, r5);
    }

    public final void zzf(zzo r3, Account r4, String r5, Bundle r6) throws RemoteException {
        Parcel r7 = zza();
        zzc.zzd(r7, r3);
        zzc.zzc(r7, r4);
        r7.writeString(r5);
        zzc.zzc(r7, r6);
        zzc(1, r7);
    }

    public final void zzg(zzk r3, Account r4) throws RemoteException {
        Parcel r5 = zza();
        zzc.zzd(r5, r3);
        zzc.zzc(r5, r4);
        zzc(6, r5);
    }

    public final void zzh(zzk r3, String r4) throws RemoteException {
        Parcel r5 = zza();
        zzc.zzd(r5, r3);
        r5.writeString(r4);
        zzc(3, r5);
    }
}
