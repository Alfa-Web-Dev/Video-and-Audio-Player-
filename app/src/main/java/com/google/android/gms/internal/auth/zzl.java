package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.AccountChangeEventsResponse;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzl extends zzb implements zzm {
    public zzl() {
        super("com.google.android.gms.auth.account.data.IGetAccountChangeEventsCallback");
    }

    @Override // com.google.android.gms.internal.auth.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 2) goto L6;
        Status r7 = (Status) zzc.zza(r4, Status.CREATOR);
        AccountChangeEventsResponse r8 = (AccountChangeEventsResponse) zzc.zza(r4, AccountChangeEventsResponse.CREATOR);
        zzc.zzb(r4);
        zzb(r7, r8);
        return true;
    L6:
        return false;
    }
}
