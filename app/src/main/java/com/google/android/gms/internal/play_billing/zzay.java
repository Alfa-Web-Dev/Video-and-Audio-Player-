package com.google.android.gms.internal.play_billing;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzay extends zzau implements zzba {
    zzay(IBinder r3) {
        super(r3, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
    }

    @Override // com.google.android.gms.internal.play_billing.zzba
    public final void zza(String r3, String r4, zzbc r5) throws RemoteException {
        Parcel r6 = zzu();
        r6.writeString(r3);
        r6.writeString(r4);
        zzaw.zzc(r6, r5);
        zzx(1, r6);
    }
}
