package com.google.android.gms.flags;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public interface zze extends IInterface {
    boolean getBooleanFlagValue(String r3, boolean r4, int r5) throws RemoteException;

    int getIntFlagValue(String r3, int r4, int r5) throws RemoteException;

    long getLongFlagValue(String r3, long r4, int r5) throws RemoteException;

    String getStringFlagValue(String r3, String r4, int r5) throws RemoteException;

    void init(IObjectWrapper r3) throws RemoteException;
}
