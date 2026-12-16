package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzab extends zzav implements zzac {
    private static final String DESCRIPTOR = "com.android.vending.billing.IInAppBillingDelegateToBackendCallback";
    static final int TRANSACTION_onDelegateToBackendResponse = 1;

    public zzab() {
        super(DESCRIPTOR);
    }

    public static zzac asInterface(IBinder r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        IInterface r4 = r3.queryLocalInterface(DESCRIPTOR);
        if ((r4 instanceof zzac) == false) goto L10;
        return (zzac) r4;
    L10:
        return new zzaa(r3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzav
    protected boolean dispatchTransaction(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L6;
        Bundle r7 = (Bundle) zzaw.zza(r4, Bundle.CREATOR);
        enforceNoDataAvail(r4);
        onDelegateToBackendResponse(r7);
        return true;
    L6:
        return false;
    }
}
