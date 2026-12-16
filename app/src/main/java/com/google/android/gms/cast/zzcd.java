package com.google.android.gms.cast;

import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzcd {
    private final Map zza;
    private final Map zzb;
    private final Map zzc;

    public zzcd() {
        this.zza = new HashMap();
        this.zzb = new HashMap();
        this.zzc = new HashMap();
    }

    public final int zza(String r3) {
        Integer r4 = (Integer) this.zzc.get(r3);
        if (r4 != null) goto L5;
        return 0;
    L5:
        return r4.intValue();
    }

    public final zzcd zzb(String r3, String r4, int r5) {
        this.zza.put(r3, r4);
        this.zzb.put(r4, r3);
        this.zzc.put(r3, Integer.valueOf(r5));
        return this;
    }

    @Nullable
    public final String zzc(String r3) {
        return (String) this.zza.get(r3);
    }

    @Nullable
    public final String zzd(String r3) {
        return (String) this.zzb.get(r3);
    }
}
