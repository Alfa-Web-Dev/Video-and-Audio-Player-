package com.google.android.gms.cast.framework.media.internal;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzh extends com.google.android.gms.internal.cast.zzb implements zzi {
    public static zzi zzb(IBinder r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        IInterface r4 = r3.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
        if ((r4 instanceof zzi) == false) goto L10;
        return (zzi) r4;
    L10:
        return new zzg(r3);
    }
}
