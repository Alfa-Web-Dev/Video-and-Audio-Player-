package com.google.android.gms.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzs extends com.google.android.gms.internal.location.zzb implements zzt {
    public zzs() {
        super("com.google.android.gms.location.IDeviceOrientationListener");
    }

    public static zzt zzb(IBinder r3) {
        IInterface r4 = r3.queryLocalInterface("com.google.android.gms.location.IDeviceOrientationListener");
        if ((r4 instanceof zzt) == false) goto L7;
        return (zzt) r4;
    L7:
        return new zzr(r3);
    }

    @Override // com.google.android.gms.internal.location.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L6;
        DeviceOrientation r7 = (DeviceOrientation) com.google.android.gms.internal.location.zzc.zza(r4, DeviceOrientation.CREATOR);
        com.google.android.gms.internal.location.zzc.zzd(r4);
        zzd(r7);
        return true;
    L6:
        return false;
    }
}
