package com.google.android.gms.common.moduleinstall.internal;

import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallIntentResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;

/* JADX INFO: loaded from: classes3.dex */
public interface zae extends IInterface {
    void zab(Status r3, @Nullable ModuleAvailabilityResponse r4) throws RemoteException;

    void zac(Status r3, @Nullable ModuleInstallResponse r4) throws RemoteException;

    void zad(Status r3, @Nullable ModuleInstallIntentResponse r4) throws RemoteException;

    void zae(Status r3) throws RemoteException;
}
