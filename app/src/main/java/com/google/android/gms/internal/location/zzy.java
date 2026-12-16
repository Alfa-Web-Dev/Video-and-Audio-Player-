package com.google.android.gms.internal.location;

import android.location.Location;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzy extends zzb implements zzz {
    public zzy() {
        super("com.google.android.gms.location.internal.ILocationStatusCallback");
    }

    @Override // com.google.android.gms.internal.location.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L6;
        Status r7 = (Status) zzc.zza(r4, Status.CREATOR);
        Location r8 = (Location) zzc.zza(r4, Location.CREATOR);
        zzc.zzd(r4);
        zzb(r7, r8);
        return true;
    L6:
        return false;
    }
}
