package com.google.android.gms.cast.framework;

import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface zzaj extends IInterface {
    int zze(Intent r3, int r4, int r5) throws RemoteException;

    @Nullable
    IBinder zzf(Intent r3) throws RemoteException;

    void zzg() throws RemoteException;

    void zzh() throws RemoteException;
}
