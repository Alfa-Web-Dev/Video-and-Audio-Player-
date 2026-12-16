package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzn extends zzb implements zzo {
    public zzn() {
        super("com.google.android.gms.location.internal.IBooleanStatusCallback");
    }

    @Override // com.google.android.gms.internal.location.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        boolean r7 = false;
        if (r3 != 1) goto L9;
        Status r8 = (Status) zzc.zza(r4, Status.CREATOR);
        if (r4.readInt() == 0) goto L7;
        r7 = true;
    L7:
        zzc.zzd(r4);
        zzb(r8, r7);
        return true;
    L9:
        return false;
    }
}
