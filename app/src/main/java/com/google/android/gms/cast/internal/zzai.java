package com.google.android.gms.cast.internal;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.cast.ApplicationMetadata;

/* JADX INFO: loaded from: classes3.dex */
public interface zzai extends IInterface {
    void zzb(ApplicationMetadata r3, String r4, String r5, boolean r6) throws RemoteException;

    void zzc(int r3) throws RemoteException;

    void zzd(int r3) throws RemoteException;

    void zze(int r3) throws RemoteException;

    void zzf(zza r3) throws RemoteException;

    void zzg(int r3) throws RemoteException;

    void zzh(String r3, byte[] r4) throws RemoteException;

    void zzi(int r3) throws RemoteException;

    void zzj(zzab r3) throws RemoteException;

    void zzk(int r3) throws RemoteException;

    void zzl(String r3, long r4) throws RemoteException;

    void zzm(String r3, long r4, int r5) throws RemoteException;

    void zzn(String r3, double r4, boolean r5) throws RemoteException;

    void zzo(int r3) throws RemoteException;

    void zzp(String r3, String r4) throws RemoteException;
}
