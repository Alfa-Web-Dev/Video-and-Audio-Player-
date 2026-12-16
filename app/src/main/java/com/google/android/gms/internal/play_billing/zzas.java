package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzas extends zzav implements zzat {
    public zzas() {
        super("com.android.vending.billing.IInAppBillingServiceCallback");
    }

    @Override // com.google.android.gms.internal.play_billing.zzav
    protected final boolean dispatchTransaction(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L6;
        Bundle r7 = (Bundle) zzaw.zza(r4, Bundle.CREATOR);
        enforceNoDataAvail(r4);
        zza(r7);
        r5.writeNoException();
        return true;
    L6:
        return false;
    }
}
