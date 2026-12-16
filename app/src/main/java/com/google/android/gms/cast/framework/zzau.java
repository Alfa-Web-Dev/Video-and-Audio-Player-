package com.google.android.gms.cast.framework;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public interface zzau extends IInterface {
    long zzb() throws RemoteException;

    IObjectWrapper zzc() throws RemoteException;

    void zzd(boolean r3) throws RemoteException;

    void zze(@Nullable Bundle r3) throws RemoteException;

    void zzf(@Nullable Bundle r3) throws RemoteException;

    void zzg(@Nullable Bundle r3) throws RemoteException;

    void zzh(@Nullable Bundle r3) throws RemoteException;

    void zzi(@Nullable Bundle r3) throws RemoteException;
}
