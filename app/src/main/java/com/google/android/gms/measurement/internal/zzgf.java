package com.google.android.gms.measurement.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzgf extends com.google.android.gms.internal.measurement.zzbl implements zzgh {
    zzgf(IBinder r3) {
        super(r3, "com.google.android.gms.measurement.internal.IUploadBatchesCallback");
    }

    @Override // com.google.android.gms.measurement.internal.zzgh
    public final void zze(zzoq r3) throws RemoteException {
        Parcel r4 = zza();
        com.google.android.gms.internal.measurement.zzbn.zzc(r4, r3);
        zzd(2, r4);
    }
}
