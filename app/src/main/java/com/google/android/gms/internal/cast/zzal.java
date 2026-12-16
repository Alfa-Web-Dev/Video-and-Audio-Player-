package com.google.android.gms.internal.cast;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface zzal extends IInterface {
    @Nullable
    Bundle zzb(String r3) throws RemoteException;

    String zzc() throws RemoteException;

    void zzd(Bundle r3, int r4) throws RemoteException;

    void zze(Bundle r3, zzan r4) throws RemoteException;

    void zzf() throws RemoteException;

    void zzg(Bundle r3) throws RemoteException;

    void zzh() throws RemoteException;

    void zzi(String r3) throws RemoteException;

    void zzj(int r3) throws RemoteException;

    boolean zzk() throws RemoteException;

    boolean zzl() throws RemoteException;

    boolean zzm(Bundle r3, int r4) throws RemoteException;
}
