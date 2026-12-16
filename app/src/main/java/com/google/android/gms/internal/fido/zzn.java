package com.google.android.gms.internal.fido;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.fido.fido2.api.common.BrowserPublicKeyCredentialCreationOptions;
import com.google.android.gms.fido.fido2.api.common.BrowserPublicKeyCredentialRequestOptions;

/* JADX INFO: loaded from: classes3.dex */
public final class zzn extends zza implements IInterface {
    zzn(IBinder r3) {
        super(r3, "com.google.android.gms.fido.fido2.internal.privileged.IFido2PrivilegedService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzc(zzg r3, String r4) throws RemoteException {
        Parcel r5 = zza();
        int r6 = zzc.zza;
        r5.writeStrongBinder(r3);
        r5.writeString(r4);
        zzb(4, r5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzd(zzm r3, BrowserPublicKeyCredentialCreationOptions r4) throws RemoteException {
        Parcel r5 = zza();
        int r6 = zzc.zza;
        r5.writeStrongBinder(r3);
        zzc.zzd(r5, r4);
        zzb(1, r5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zze(zzm r3, BrowserPublicKeyCredentialRequestOptions r4) throws RemoteException {
        Parcel r5 = zza();
        int r6 = zzc.zza;
        r5.writeStrongBinder(r3);
        zzc.zzd(r5, r4);
        zzb(2, r5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzf(zze r3) throws RemoteException {
        Parcel r4 = zza();
        int r5 = zzc.zza;
        r4.writeStrongBinder(r3);
        zzb(3, r4);
    }
}
