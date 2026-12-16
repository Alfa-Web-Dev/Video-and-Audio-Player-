package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzgg extends com.google.android.gms.internal.measurement.zzbm implements zzgh {
    public zzgg() {
        super("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
    }

    @Override // com.google.android.gms.internal.measurement.zzbm
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 2) goto L6;
        zzoq r7 = (zzoq) com.google.android.gms.internal.measurement.zzbn.zzb(r4, zzoq.CREATOR);
        com.google.android.gms.internal.measurement.zzbn.zzf(r4);
        zze(r7);
        return true;
    L6:
        return false;
    }
}
