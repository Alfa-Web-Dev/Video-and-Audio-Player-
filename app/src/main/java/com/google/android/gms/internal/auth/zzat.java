package com.google.android.gms.internal.auth;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.auth.api.accounttransfer.DeviceMetaData;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
public interface zzat extends IInterface {
    void zzb(byte[] r3) throws RemoteException;

    void zzc(DeviceMetaData r3) throws RemoteException;

    void zzd(Status r3) throws RemoteException;

    void zze() throws RemoteException;

    void zzf(Status r3, com.google.android.gms.auth.api.accounttransfer.zzw r4) throws RemoteException;

    void zzg(Status r3, com.google.android.gms.auth.api.accounttransfer.zzo r4) throws RemoteException;

    void zzh(Status r3) throws RemoteException;
}
