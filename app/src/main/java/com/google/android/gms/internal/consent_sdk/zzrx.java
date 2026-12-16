package com.google.android.gms.internal.consent_sdk;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes3.dex */
final class zzrx {
    private static final zzrx zza = null;
    private final zzsb zzb;
    private final ConcurrentMap zzc;

    static {
        zza = new zzrx();
    }

    private zzrx() {
        this.zzc = new ConcurrentHashMap();
        this.zzb = new zzrh();
    }

    static zzrx zza() {
        return zza;
    }

    final zzsa zzb(Class r3) {
        byte[] r4 = zzqs.zzb;
        if (r3 == null) goto L11;
        ConcurrentMap r5 = this.zzc;
        zzsa r6 = (zzsa) r5.get(r3);
        if (r6 != null) goto L9;
        r6 = this.zzb.zza(r3);
        zzsa r7 = (zzsa) r5.putIfAbsent(r3, r6);
        if (r7 == null) goto L9;
        return r7;
    L9:
        return r6;
    L11:
        throw new NullPointerException("messageType");
    }
}
