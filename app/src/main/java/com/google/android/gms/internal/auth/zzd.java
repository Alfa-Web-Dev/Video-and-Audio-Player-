package com.google.android.gms.internal.auth;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.AccountChangeEventsRequest;
import com.google.android.gms.auth.AccountChangeEventsResponse;

/* JADX INFO: loaded from: classes3.dex */
public final class zzd extends zza implements zzf {
    zzd(IBinder r3) {
        super(r3, "com.google.android.auth.IAuthManagerService");
    }

    @Override // com.google.android.gms.internal.auth.zzf
    public final Bundle zzd(String r3, Bundle r4) throws RemoteException {
        Parcel r5 = zza();
        r5.writeString(r3);
        zzc.zzc(r5, r4);
        Parcel r6 = zzb(2, r5);
        Bundle r7 = (Bundle) zzc.zza(r6, Bundle.CREATOR);
        r6.recycle();
        return r7;
    }

    @Override // com.google.android.gms.internal.auth.zzf
    public final Bundle zze(Account r3, String r4, Bundle r5) throws RemoteException {
        Parcel r6 = zza();
        zzc.zzc(r6, r3);
        r6.writeString(r4);
        zzc.zzc(r6, r5);
        Parcel r7 = zzb(5, r6);
        Bundle r8 = (Bundle) zzc.zza(r7, Bundle.CREATOR);
        r7.recycle();
        return r8;
    }

    @Override // com.google.android.gms.internal.auth.zzf
    public final Bundle zzf(Account r3) throws RemoteException {
        Parcel r4 = zza();
        zzc.zzc(r4, r3);
        Parcel r5 = zzb(7, r4);
        Bundle r6 = (Bundle) zzc.zza(r5, Bundle.CREATOR);
        r5.recycle();
        return r6;
    }

    @Override // com.google.android.gms.internal.auth.zzf
    public final Bundle zzg(String r3) throws RemoteException {
        Parcel r4 = zza();
        r4.writeString(r3);
        Parcel r5 = zzb(8, r4);
        Bundle r6 = (Bundle) zzc.zza(r5, Bundle.CREATOR);
        r5.recycle();
        return r6;
    }

    @Override // com.google.android.gms.internal.auth.zzf
    public final AccountChangeEventsResponse zzh(AccountChangeEventsRequest r3) throws RemoteException {
        Parcel r4 = zza();
        zzc.zzc(r4, r3);
        Parcel r5 = zzb(3, r4);
        AccountChangeEventsResponse r6 = (AccountChangeEventsResponse) zzc.zza(r5, AccountChangeEventsResponse.CREATOR);
        r5.recycle();
        return r6;
    }
}
