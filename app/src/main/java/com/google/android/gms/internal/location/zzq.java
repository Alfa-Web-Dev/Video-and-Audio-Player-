package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzq extends zzb implements zzr {
    public zzq() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
    }

    @Override // com.google.android.gms.internal.location.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L5;
        zzl r7 = (zzl) zzc.zza(r4, zzl.CREATOR);
        zzc.zzd(r4);
        zzd(r7);
    L10:
        return true;
    L5:
        if (r3 == 2) goto L8;
        return false;
    L8:
        zze();
        goto L10
    }
}
