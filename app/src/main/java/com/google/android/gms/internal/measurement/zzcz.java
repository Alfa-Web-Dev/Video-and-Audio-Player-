package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzcz extends zzbm implements zzda {
    public zzcz() {
        super("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.zzbm
    protected final boolean zza(int r7, Parcel r8, Parcel r9, int r10) throws RemoteException {
        if (r7 != 1) goto L5;
        String r3 = r8.readString();
        String r4 = r8.readString();
        Bundle r5 = (Bundle) zzbn.zzb(r8, Bundle.CREATOR);
        long r6 = r8.readLong();
        zzbn.zzf(r8);
        zze(r3, r4, r5, r6);
        r9.writeNoException();
    L10:
        return true;
    L5:
        if (r7 == 2) goto L8;
        return false;
    L8:
        int r11 = zzf();
        r9.writeNoException();
        r9.writeInt(r11);
        goto L10
    }
}
