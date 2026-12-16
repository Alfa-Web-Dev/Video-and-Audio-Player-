package com.google.android.gms.cast.framework;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public interface zzao extends IInterface {
    int zze() throws RemoteException;

    IObjectWrapper zzf() throws RemoteException;

    IObjectWrapper zzg() throws RemoteException;

    void zzh(zzae r3) throws RemoteException;

    void zzi(@Nullable zzaq r3) throws RemoteException;

    void zzj(boolean r3, boolean r4) throws RemoteException;

    void zzk(zzae r3) throws RemoteException;

    void zzl(zzaq r3) throws RemoteException;

    void zzm(Bundle r3) throws RemoteException;
}
