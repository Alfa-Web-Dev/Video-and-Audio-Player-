package com.google.android.gms.cast.framework;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzab extends com.google.android.gms.internal.cast.zzb implements zzac {
    public static zzac zzb(IBinder r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        IInterface r4 = r3.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
        if ((r4 instanceof zzac) == false) goto L10;
        return (zzac) r4;
    L10:
        return new zzaa(r3);
    }
}
