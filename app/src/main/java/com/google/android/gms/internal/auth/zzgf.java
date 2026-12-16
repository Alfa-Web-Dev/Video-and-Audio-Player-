package com.google.android.gms.internal.auth;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes3.dex */
final class zzgf {
    private static final zzgf zza = null;
    private final zzgj zzb;
    private final ConcurrentMap zzc;

    static {
        zza = new zzgf();
    }

    private zzgf() {
        this.zzc = new ConcurrentHashMap();
        this.zzb = new zzfp();
    }

    public static zzgf zza() {
        return zza;
    }

    public final zzgi zzb(Class r3) {
        zzfa.zzc(r3, "messageType");
        zzgi r4 = (zzgi) this.zzc.get(r3);
        if (r4 != null) goto L8;
        zzgi r5 = this.zzb.zza(r3);
        zzfa.zzc(r3, "messageType");
        zzgi r6 = (zzgi) this.zzc.putIfAbsent(r3, r5);
        if (r6 != null) goto L7;
        return r5;
    L7:
        return r6;
    L8:
        return r4;
    }
}
