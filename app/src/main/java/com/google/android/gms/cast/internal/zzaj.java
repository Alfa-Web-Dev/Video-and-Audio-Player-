package com.google.android.gms.cast.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.IStatusCallback;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaj extends com.google.android.gms.internal.cast.zza implements IInterface {
    zzaj(IBinder r3) {
        super(r3, "com.google.android.gms.cast.internal.ICastService");
    }

    public final void zze(IStatusCallback r3, String[] r4, String r5, List r6) throws RemoteException {
        Parcel r7 = zza();
        com.google.android.gms.internal.cast.zzc.zze(r7, r3);
        r7.writeStringArray(r4);
        r7.writeString(r5);
        r7.writeTypedList(null);
        zzd(2, r7);
    }

    public final void zzf(zzaf r3, String[] r4) throws RemoteException {
        Parcel r5 = zza();
        com.google.android.gms.internal.cast.zzc.zze(r5, r3);
        r5.writeStringArray(r4);
        zzd(5, r5);
    }

    public final void zzg(zzaf r3, String[] r4) throws RemoteException {
        Parcel r5 = zza();
        com.google.android.gms.internal.cast.zzc.zze(r5, r3);
        r5.writeStringArray(r4);
        zzd(7, r5);
    }

    public final void zzh(zzaf r3, String[] r4) throws RemoteException {
        Parcel r5 = zza();
        com.google.android.gms.internal.cast.zzc.zze(r5, r3);
        r5.writeStringArray(r4);
        zzd(6, r5);
    }
}
