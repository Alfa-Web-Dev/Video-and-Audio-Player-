package com.google.android.gms.cast.framework;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.cast.LaunchOptions;

/* JADX INFO: loaded from: classes3.dex */
public interface zzw extends IInterface {
    void zzb(int r3) throws RemoteException;

    void zzc(String r3, String r4) throws RemoteException;

    void zzd(String r3, LaunchOptions r4) throws RemoteException;

    void zze(String r3) throws RemoteException;
}
