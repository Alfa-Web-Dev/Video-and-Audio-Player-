package com.google.android.gms.cast.framework;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzai extends com.google.android.gms.internal.cast.zzb implements zzaj {
    public static zzaj zzb(IBinder r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        IInterface r4 = r3.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
        if ((r4 instanceof zzaj) == false) goto L10;
        return (zzaj) r4;
    L10:
        return new zzah(r3);
    }
}
