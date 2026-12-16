package com.google.android.gms.internal.fido;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.fido.u2f.api.common.RegisterRequestParams;
import com.google.android.gms.fido.u2f.api.common.SignRequestParams;

/* JADX INFO: loaded from: classes3.dex */
public final class zzw extends zza implements IInterface {
    zzw(IBinder r3) {
        super(r3, "com.google.android.gms.fido.u2f.internal.regular.IU2fAppService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzc(zzv r3, RegisterRequestParams r4) throws RemoteException {
        Parcel r5 = zza();
        int r6 = zzc.zza;
        r5.writeStrongBinder(r3);
        zzc.zzd(r5, r4);
        zzb(1, r5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzd(zzv r3, SignRequestParams r4) throws RemoteException {
        Parcel r5 = zza();
        int r6 = zzc.zza;
        r5.writeStrongBinder(r3);
        zzc.zzd(r5, r4);
        zzb(2, r5);
    }
}
