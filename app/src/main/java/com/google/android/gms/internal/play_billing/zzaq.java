package com.google.android.gms.internal.play_billing;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzaq extends zzav implements zzar {
    public static zzar zzu(IBinder r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        IInterface r4 = r3.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
        if ((r4 instanceof zzar) == false) goto L10;
        return (zzar) r4;
    L10:
        return new zzap(r3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzav
    protected final boolean dispatchTransaction(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        throw null;
    }
}
