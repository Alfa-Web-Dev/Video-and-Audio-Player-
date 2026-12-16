package com.google.android.gms.cast.framework;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzal extends com.google.android.gms.internal.cast.zzb implements zzam {
    public static zzam zzb(IBinder r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        IInterface r4 = r3.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
        if ((r4 instanceof zzam) == false) goto L10;
        return (zzam) r4;
    L10:
        return new zzak(r3);
    }
}
