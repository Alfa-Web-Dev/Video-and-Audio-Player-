package com.google.android.gms.internal.auth;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.proxy.ProxyRequest;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbh extends zza implements IInterface {
    zzbh(IBinder r3) {
        super(r3, "com.google.android.gms.auth.api.internal.IAuthService");
    }

    public final void zzd(zzbg r3) throws RemoteException {
        Parcel r4 = zza();
        zzc.zzd(r4, r3);
        zzc(3, r4);
    }

    public final void zze(zzbg r3, ProxyRequest r4) throws RemoteException {
        Parcel r5 = zza();
        zzc.zzd(r5, r3);
        zzc.zzc(r5, r4);
        zzc(1, r5);
    }
}
