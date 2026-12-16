package com.google.android.gms.measurement.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzgc extends com.google.android.gms.internal.measurement.zzbl implements zzge {
    zzgc(IBinder r3) {
        super(r3, "com.google.android.gms.measurement.internal.ITriggerUrisCallback");
    }

    @Override // com.google.android.gms.measurement.internal.zzge
    public final void zze(List r3) throws RemoteException {
        Parcel r4 = zza();
        r4.writeTypedList(r3);
        zzd(2, r4);
    }
}
