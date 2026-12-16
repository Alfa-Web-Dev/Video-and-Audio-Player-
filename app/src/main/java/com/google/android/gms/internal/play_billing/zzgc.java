package com.google.android.gms.internal.play_billing;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgc {
    static final zzgc zza = null;
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc = false;
    private static volatile int zze = 1;
    private final Map zzd;

    static {
        zza = new zzgc(true);
    }

    zzgc() {
        this.zzd = new HashMap();
    }

    static boolean zzb() {
        return false;
    }

    public final zzgo zza(zzhr r3, int r4) {
        zzgb r5 = new zzgb(r3, r4);
        return (zzgo) this.zzd.get(r5);
    }

    zzgc(boolean r3) {
        this.zzd = Collections.EMPTY_MAP;
    }
}
