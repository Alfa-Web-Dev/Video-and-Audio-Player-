package com.google.android.gms.common.api.internal;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
public final class zabt extends com.google.android.gms.internal.base.zaa implements IStatusCallback {
    zabt(IBinder r3) {
        super(r3, "com.google.android.gms.common.api.internal.IStatusCallback");
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public final void onResult(Status r3) throws RemoteException {
        throw null;
    }
}
