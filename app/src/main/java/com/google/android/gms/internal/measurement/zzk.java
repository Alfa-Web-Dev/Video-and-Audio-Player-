package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzk extends zzai {
    private final zzab zza;

    public zzk(zzab r3) {
        super("internal.eventLogger");
        this.zza = r3;
    }

    @Override // com.google.android.gms.internal.measurement.zzai
    public final zzao zza(zzg r5, List r6) {
        zzh.zza(this.zzd, 3, r6);
        String r3 = r5.zza((zzao) r6.get(0)).zzc();
        long r4 = (long) zzh.zzi(r5.zza((zzao) r6.get(1)).zzd().doubleValue());
        zzao r7 = r5.zza((zzao) r6.get(2));
        if ((r7 instanceof zzal) == false) goto L5;
        Map r8 = zzh.zzk((zzal) r7);
    L6:
        this.zza.zze(r3, r4, r8);
        return zzao.zzf;
    L5:
        r8 = new HashMap();
        goto L6
    }
}
