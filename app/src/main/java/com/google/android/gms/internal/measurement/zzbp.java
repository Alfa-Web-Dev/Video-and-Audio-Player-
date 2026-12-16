package com.google.android.gms.internal.measurement;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbp extends zzbm implements zzbq {
    public static zzbq zzb(IBinder r3) {
        IInterface r4 = r3.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
        if ((r4 instanceof zzbq) == false) goto L7;
        return (zzbq) r4;
    L7:
        return new zzbo(r3);
    }
}
