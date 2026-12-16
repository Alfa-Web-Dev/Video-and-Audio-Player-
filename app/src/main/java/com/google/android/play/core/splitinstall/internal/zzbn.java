package com.google.android.play.core.splitinstall.internal;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbn extends zzl implements zzbo {
    public static zzbo O(IBinder r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        IInterface r4 = r3.queryLocalInterface("com.google.android.play.core.splitinstall.protocol.ISplitInstallService");
        if ((r4 instanceof zzbo) == false) goto L10;
        return (zzbo) r4;
    L10:
        return new zzbm(r3);
    }
}
