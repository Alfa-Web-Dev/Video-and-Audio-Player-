package com.google.android.gms.common.internal.service;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;

/* JADX INFO: loaded from: classes3.dex */
final class zae extends zaa {
    private final BaseImplementation.ResultHolder zaa;

    public zae(BaseImplementation.ResultHolder r3) {
        this.zaa = r3;
    }

    @Override // com.google.android.gms.common.internal.service.zaa, com.google.android.gms.common.internal.service.zam
    public final void zab(int r3) throws RemoteException {
        Status r4 = new Status(r3);
        this.zaa.setResult(r4);
    }
}
