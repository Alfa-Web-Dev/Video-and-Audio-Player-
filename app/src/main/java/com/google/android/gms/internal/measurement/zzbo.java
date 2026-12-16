package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbo extends zzbl implements zzbq {
    zzbo(IBinder r3) {
        super(r3, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // com.google.android.gms.internal.measurement.zzbq
    public final Bundle zze(Bundle r3) throws RemoteException {
        Parcel r4 = zza();
        zzbn.zzc(r4, r3);
        Parcel r5 = zzP(1, r4);
        Bundle r6 = (Bundle) zzbn.zzb(r5, Bundle.CREATOR);
        r5.recycle();
        return r6;
    }
}
