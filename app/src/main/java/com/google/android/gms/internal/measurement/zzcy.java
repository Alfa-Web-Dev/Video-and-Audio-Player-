package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcy extends zzbl implements zzda {
    zzcy(IBinder r3) {
        super(r3, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.zzda
    public final void zze(String r3, String r4, Bundle r5, long r6) throws RemoteException {
        Parcel r7 = zza();
        r7.writeString(r3);
        r7.writeString(r4);
        zzbn.zzc(r7, r5);
        r7.writeLong(r6);
        zzc(1, r7);
    }

    @Override // com.google.android.gms.internal.measurement.zzda
    public final int zzf() throws RemoteException {
        Parcel r3 = zzP(2, zza());
        int r4 = r3.readInt();
        r3.recycle();
        return r4;
    }
}
