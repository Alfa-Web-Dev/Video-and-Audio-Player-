package com.google.android.gms.cast.framework.media.internal;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzj extends com.google.android.gms.internal.cast.zzb implements zzk {
    public zzj() {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher");
    }

    @Override // com.google.android.gms.internal.cast.zzb
    protected final boolean zza(int r5, Parcel r6, Parcel r7, int r8) throws RemoteException {
        if (r5 != 1) goto L5;
        long r3 = r6.readLong();
        long r4 = r6.readLong();
        com.google.android.gms.internal.cast.zzc.zzb(r6);
        zzb(r3, r4);
        r7.writeNoException();
    L10:
        return true;
    L5:
        if (r5 == 2) goto L8;
        return false;
    L8:
        r7.writeNoException();
        r7.writeInt(12451000);
        goto L10
    }
}
