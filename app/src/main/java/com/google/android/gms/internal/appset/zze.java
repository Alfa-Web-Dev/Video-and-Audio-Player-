package com.google.android.gms.internal.appset;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zze extends zzb implements zzf {
    public zze() {
        super("com.google.android.gms.appset.internal.IAppSetIdCallback");
    }

    @Override // com.google.android.gms.internal.appset.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L6;
        zzb((Status) zzc.zza(r4, Status.CREATOR), (com.google.android.gms.appset.zzc) zzc.zza(r4, com.google.android.gms.appset.zzc.CREATOR));
        return true;
    L6:
        return false;
    }
}
