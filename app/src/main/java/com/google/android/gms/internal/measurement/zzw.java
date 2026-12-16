package com.google.android.gms.internal.measurement;

import com.google.common.annotations.VisibleForTesting;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzw extends zzai {

    @VisibleForTesting
    final Map zza;
    private final zzj zzb;

    public zzw(zzj r3) {
        super("require");
        this.zza = new HashMap();
        this.zzb = r3;
    }

    @Override // com.google.android.gms.internal.measurement.zzai
    public final zzao zza(zzg r3, List r4) {
        zzh.zza("require", 1, r4);
        String r5 = r3.zza((zzao) r4.get(0)).zzc();
        Map r6 = this.zza;
        if (r6.containsKey(r5) == true) goto L5;
        Map r7 = this.zzb.zza;
        if (r7.containsKey(r5) == true) goto L18;
        zzao r8 = zzao.zzf;
    L15:
        if ((r8 instanceof zzai) == false) goto L17;
        this.zza.put(r5, (zzai) r8);
    L17:
        return r8;
    L18:
        r8 = (zzao) ((Callable) r7.get(r5)).call();     // Catch: Exception -> L11
    L12:
        throw new IllegalStateException("Failed to create API implementation: ".concat(String.valueOf(r5)));
    L5:
        return (zzao) r6.get(r5);
    }
}
