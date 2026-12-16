package com.google.android.gms.cast.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzae extends com.google.android.gms.internal.cast.zzb implements zzaf {
    public zzae() {
        super("com.google.android.gms.cast.internal.IBundleCallback");
    }

    @Override // com.google.android.gms.internal.cast.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L6;
        Bundle r7 = (Bundle) com.google.android.gms.internal.cast.zzc.zza(r4, Bundle.CREATOR);
        com.google.android.gms.internal.cast.zzc.zzb(r4);
        zzb(r7);
        return true;
    L6:
        return false;
    }
}
