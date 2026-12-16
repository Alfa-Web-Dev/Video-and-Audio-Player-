package com.google.android.gms.internal.playcore_hsdp;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzj {
    public static zzg zza(zzg r3) {
        if ((r3 instanceof zzi) == false) goto L5;
        return r3;
    L5:
        if ((r3 instanceof zzh) == false) goto L8;
        return r3;
    L8:
        if ((r3 instanceof Serializable) == false) goto L12;
        return new zzh(r3);
    L12:
        return new zzi(r3);
    }
}
