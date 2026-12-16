package com.google.android.gms.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzv extends com.google.android.gms.internal.location.zzb implements zzw {
    public zzv() {
        super("com.google.android.gms.location.ILocationCallback");
    }

    public static zzw zzb(IBinder r3) {
        IInterface r4 = r3.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
        if ((r4 instanceof zzw) == false) goto L7;
        return (zzw) r4;
    L7:
        return new zzu(r3);
    }

    @Override // com.google.android.gms.internal.location.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L5;
        LocationResult r7 = (LocationResult) com.google.android.gms.internal.location.zzc.zza(r4, LocationResult.CREATOR);
        com.google.android.gms.internal.location.zzc.zzd(r4);
        zzd(r7);
    L13:
        return true;
    L5:
        if (r3 != 2) goto L7;
        LocationAvailability r8 = (LocationAvailability) com.google.android.gms.internal.location.zzc.zza(r4, LocationAvailability.CREATOR);
        com.google.android.gms.internal.location.zzc.zzd(r4);
        zze(r8);
        goto L13
    L7:
        if (r3 == 3) goto L10;
        return false;
    L10:
        zzf();
        goto L13
    }
}
