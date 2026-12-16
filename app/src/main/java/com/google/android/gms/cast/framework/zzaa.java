package com.google.android.gms.cast.framework;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.cast.ApplicationMetadata;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaa extends com.google.android.gms.internal.cast.zza implements zzac {
    zzaa(IBinder r3) {
        super(r3, "com.google.android.gms.cast.framework.ICastSession");
    }

    @Override // com.google.android.gms.cast.framework.zzac
    public final void zze(boolean r3, int r4) throws RemoteException {
        Parcel r5 = zza();
        int r6 = com.google.android.gms.internal.cast.zzc.zza;
        r5.writeInt(r3 ? 1 : 0);
        r5.writeInt(0);
        zzc(6, r5);
    }

    @Override // com.google.android.gms.cast.framework.zzac
    public final void zzf(ApplicationMetadata r3, String r4, String r5, boolean r6) throws RemoteException {
        Parcel r7 = zza();
        com.google.android.gms.internal.cast.zzc.zzc(r7, r3);
        r7.writeString(r4);
        r7.writeString(r5);
        r7.writeInt(r6 ? 1 : 0);
        zzc(4, r7);
    }

    @Override // com.google.android.gms.cast.framework.zzac
    public final void zzg(int r3) throws RemoteException {
        Parcel r4 = zza();
        r4.writeInt(r3);
        zzc(5, r4);
    }

    @Override // com.google.android.gms.cast.framework.zzac
    public final void zzh(Bundle r3) throws RemoteException {
        Parcel r4 = zza();
        com.google.android.gms.internal.cast.zzc.zzc(r4, null);
        zzc(1, r4);
    }

    @Override // com.google.android.gms.cast.framework.zzac
    public final void zzi(ConnectionResult r3) throws RemoteException {
        Parcel r4 = zza();
        com.google.android.gms.internal.cast.zzc.zzc(r4, r3);
        zzc(3, r4);
    }

    @Override // com.google.android.gms.cast.framework.zzac
    public final void zzj(int r3) throws RemoteException {
        Parcel r4 = zza();
        r4.writeInt(r3);
        zzc(2, r4);
    }
}
