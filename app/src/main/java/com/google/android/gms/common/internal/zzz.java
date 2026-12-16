package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzz extends com.google.android.gms.internal.common.zzb implements IGmsCallbacks {
    public zzz() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // com.google.android.gms.internal.common.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L5;
        int r7 = r4.readInt();
        IBinder r8 = r4.readStrongBinder();
        Bundle r9 = (Bundle) com.google.android.gms.internal.common.zzc.zzb(r4, Bundle.CREATOR);
        com.google.android.gms.internal.common.zzc.zzf(r4);
        onPostInitComplete(r7, r8, r9);
    L13:
        r5.writeNoException();
        return true;
    L5:
        if (r3 != 2) goto L7;
        int r10 = r4.readInt();
        Bundle r11 = (Bundle) com.google.android.gms.internal.common.zzc.zzb(r4, Bundle.CREATOR);
        com.google.android.gms.internal.common.zzc.zzf(r4);
        zzb(r10, r11);
        goto L13
    L7:
        if (r3 == 3) goto L10;
        return false;
    L10:
        int r12 = r4.readInt();
        IBinder r13 = r4.readStrongBinder();
        zzj r14 = (zzj) com.google.android.gms.internal.common.zzc.zzb(r4, zzj.CREATOR);
        com.google.android.gms.internal.common.zzc.zzf(r4);
        zzc(r12, r13, r14);
        goto L13
    }
}
