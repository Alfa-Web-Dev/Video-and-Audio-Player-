package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public interface IGmsCallbacks extends IInterface {
    void onPostInitComplete(int r3, @NonNull IBinder r4, @NonNull Bundle r5) throws RemoteException;

    void zzb(int r3, @NonNull Bundle r4) throws RemoteException;

    void zzc(int r3, IBinder r4, zzj r5) throws RemoteException;
}
