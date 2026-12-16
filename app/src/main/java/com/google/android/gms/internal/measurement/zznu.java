package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes3.dex */
final class zznu {
    public static final /* synthetic */ int zza = 0;
    private static final zznu zzb = null;
    private final zzny zzc;
    private final ConcurrentMap zzd;

    static {
        zzb = new zznu();
    }

    private zznu() {
        this.zzd = new ConcurrentHashMap();
        this.zzc = new zznd();
    }

    public static zznu zza() {
        return zzb;
    }

    public final zznx zzb(Class r4) {
        zzmp.zza(r4, "messageType");
        ConcurrentMap r3 = this.zzd;
        zznx r5 = (zznx) r3.get(r4);
        if (r5 != null) goto L7;
        r5 = this.zzc.zza(r4);
        zzmp.zza(r4, "messageType");
        zznx r6 = (zznx) r3.putIfAbsent(r4, r5);
        if (r6 == null) goto L7;
        return r6;
    L7:
        return r5;
    }
}
