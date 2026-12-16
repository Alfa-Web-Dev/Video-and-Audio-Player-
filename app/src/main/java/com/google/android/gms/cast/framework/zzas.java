package com.google.android.gms.cast.framework;

import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public interface zzas extends IInterface {
    @Nullable
    IObjectWrapper zzb(@Nullable String r3) throws RemoteException;

    String zzc() throws RemoteException;

    boolean zzd() throws RemoteException;
}
