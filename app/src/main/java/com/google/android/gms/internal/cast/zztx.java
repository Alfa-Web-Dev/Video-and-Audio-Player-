package com.google.android.gms.internal.cast;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes3.dex */
final class zztx {
    private static final zztx zza = null;
    private final zzub zzb;
    private final ConcurrentMap zzc;

    static {
        zza = new zztx();
    }

    private zztx() {
        this.zzc = new ConcurrentHashMap();
        this.zzb = new zzth();
    }

    public static zztx zza() {
        return zza;
    }

    public final zzua zzb(Class r3) {
        zzsq.zzc(r3, "messageType");
        zzua r4 = (zzua) this.zzc.get(r3);
        if (r4 != null) goto L8;
        zzua r5 = this.zzb.zza(r3);
        zzsq.zzc(r3, "messageType");
        zzsq.zzc(r5, "schema");
        zzua r6 = (zzua) this.zzc.putIfAbsent(r3, r5);
        if (r6 != null) goto L7;
        return r5;
    L7:
        return r6;
    L8:
        return r4;
    }
}
