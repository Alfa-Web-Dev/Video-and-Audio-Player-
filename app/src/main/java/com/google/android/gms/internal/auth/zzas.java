package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.accounttransfer.DeviceMetaData;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzas extends zzb implements zzat {
    public zzas() {
        super("com.google.android.gms.auth.api.accounttransfer.internal.IAccountTransferCallbacks");
    }

    @Override // com.google.android.gms.internal.auth.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        switch(r3) {
            case 1: goto L11;
            case 2: goto L10;
            case 3: goto L9;
            case 4: goto L8;
            case 5: goto L7;
            case 6: goto L6;
            case 7: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        DeviceMetaData r7 = (DeviceMetaData) zzc.zza(r4, DeviceMetaData.CREATOR);
        zzc.zzb(r4);
        zzc(r7);
        return true;
    L6:
        byte[] r8 = r4.createByteArray();
        zzc.zzb(r4);
        zzb(r8);
        return true;
    L7:
        Status r9 = (Status) zzc.zza(r4, Status.CREATOR);
        zzc.zzb(r4);
        zzd(r9);
        return true;
    L8:
        zze();
        return true;
    L9:
        Status r10 = (Status) zzc.zza(r4, Status.CREATOR);
        com.google.android.gms.auth.api.accounttransfer.zzo r11 = (com.google.android.gms.auth.api.accounttransfer.zzo) zzc.zza(r4, com.google.android.gms.auth.api.accounttransfer.zzo.CREATOR);
        zzc.zzb(r4);
        zzg(r10, r11);
        return true;
    L10:
        Status r12 = (Status) zzc.zza(r4, Status.CREATOR);
        com.google.android.gms.auth.api.accounttransfer.zzw r13 = (com.google.android.gms.auth.api.accounttransfer.zzw) zzc.zza(r4, com.google.android.gms.auth.api.accounttransfer.zzw.CREATOR);
        zzc.zzb(r4);
        zzf(r12, r13);
        return true;
    L11:
        Status r14 = (Status) zzc.zza(r4, Status.CREATOR);
        zzc.zzb(r4);
        zzh(r14);
        return true;
    }
}
