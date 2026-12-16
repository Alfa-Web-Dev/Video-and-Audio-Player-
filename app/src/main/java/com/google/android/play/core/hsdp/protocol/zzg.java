package com.google.android.play.core.hsdp.protocol;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzg extends com.google.android.gms.internal.playcore_hsdp.zzb implements zzh {
    public static zzh N(IBinder r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        IInterface r4 = r3.queryLocalInterface("com.google.android.play.core.hsdp.protocol.IHsdpService");
        if ((r4 instanceof zzh) == false) goto L10;
        return (zzh) r4;
    L10:
        return new zzf(r3);
    }
}
