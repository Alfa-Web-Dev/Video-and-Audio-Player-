package com.google.android.gms.location;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzy extends com.google.android.gms.internal.location.zzb implements zzz {
    public zzy() {
        super("com.google.android.gms.location.ILocationListener");
    }

    public static zzz zzb(IBinder r3) {
        IInterface r4 = r3.queryLocalInterface("com.google.android.gms.location.ILocationListener");
        if ((r4 instanceof zzz) == false) goto L7;
        return (zzz) r4;
    L7:
        return new zzx(r3);
    }

    @Override // com.google.android.gms.internal.location.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L5;
        Location r7 = (Location) com.google.android.gms.internal.location.zzc.zza(r4, Location.CREATOR);
        com.google.android.gms.internal.location.zzc.zzd(r4);
        zzd(r7);
    L10:
        return true;
    L5:
        if (r3 == 2) goto L8;
        return false;
    L8:
        zze();
        goto L10
    }
}
