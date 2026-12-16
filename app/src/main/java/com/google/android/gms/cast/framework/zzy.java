package com.google.android.gms.cast.framework;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzy extends com.google.android.gms.internal.cast.zzb implements zzz {
    public static zzz zzb(IBinder r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        IInterface r4 = r3.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
        if ((r4 instanceof zzz) == false) goto L10;
        return (zzz) r4;
    L10:
        return new zzx(r3);
    }
}
