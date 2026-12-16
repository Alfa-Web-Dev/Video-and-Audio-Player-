package com.google.android.gms.internal.auth;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzn extends zzb implements zzo {
    public zzn() {
        super("com.google.android.gms.auth.account.data.IGetTokenWithDetailsCallback");
    }

    @Override // com.google.android.gms.internal.auth.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 2) goto L6;
        Status r7 = (Status) zzc.zza(r4, Status.CREATOR);
        Bundle r8 = (Bundle) zzc.zza(r4, Bundle.CREATOR);
        zzc.zzb(r4);
        zzb(r7, r8);
        return true;
    L6:
        return false;
    }
}
