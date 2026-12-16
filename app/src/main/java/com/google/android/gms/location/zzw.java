package com.google.android.gms.location;

import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public interface zzw extends IInterface {
    void zzd(LocationResult r3) throws RemoteException;

    void zze(LocationAvailability r3) throws RemoteException;

    void zzf() throws RemoteException;
}
