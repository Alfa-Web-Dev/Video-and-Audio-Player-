package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzac extends com.google.android.gms.internal.common.zzb implements zzad {
    public static zzad zzb(IBinder r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        IInterface r4 = r3.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
        if ((r4 instanceof zzad) == false) goto L10;
        return (zzad) r4;
    L10:
        return new zzab(r3);
    }
}
