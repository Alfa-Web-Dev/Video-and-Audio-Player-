package com.google.android.gms.measurement.internal;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzot {
    private final String zza;
    private final Map zzb;
    private final zzls zzc;
    private final com.google.android.gms.internal.measurement.zzis zzd;

    zzot(String r3, Map r4, zzls r5, com.google.android.gms.internal.measurement.zzis r6) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
    }

    public final String zza() {
        return this.zza;
    }

    public final Map zzb() {
        Map r3 = this.zzb;
        if (r3 == null) goto L5;
        return r3;
    L5:
        return Collections.EMPTY_MAP;
    }

    public final zzls zzc() {
        return this.zzc;
    }

    public final com.google.android.gms.internal.measurement.zzis zzd() {
        return this.zzd;
    }
}
