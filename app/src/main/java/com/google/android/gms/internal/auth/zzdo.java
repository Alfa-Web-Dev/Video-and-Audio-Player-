package com.google.android.gms.internal.auth;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdo {
    public static zzdj zza(zzdj r3) {
        if ((r3 instanceof zzdm) == false) goto L5;
        return r3;
    L5:
        if ((r3 instanceof zzdk) == false) goto L8;
        return r3;
    L8:
        if ((r3 instanceof Serializable) == false) goto L12;
        return new zzdk(r3);
    L12:
        return new zzdm(r3);
    }

    public static zzdj zzb(Object r3) {
        return new zzdn(r3);
    }
}
