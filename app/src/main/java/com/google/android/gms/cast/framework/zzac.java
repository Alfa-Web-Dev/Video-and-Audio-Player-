package com.google.android.gms.cast.framework;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.ApplicationMetadata;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes3.dex */
public interface zzac extends IInterface {
    void zze(boolean r3, int r4) throws RemoteException;

    void zzf(ApplicationMetadata r3, @Nullable String r4, String r5, boolean r6) throws RemoteException;

    void zzg(int r3) throws RemoteException;

    void zzh(@Nullable Bundle r3) throws RemoteException;

    void zzi(ConnectionResult r3) throws RemoteException;

    void zzj(int r3) throws RemoteException;
}
