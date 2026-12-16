package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzm extends zzai {
    final /* synthetic */ zzo zza;

    zzm(zzn r3, String r4, zzo r5) {
        this.zza = r5;
        Objects.requireNonNull(r3);
        super("getValue");
    }

    @Override // com.google.android.gms.internal.measurement.zzai
    public final zzao zza(zzg r3, List r4) {
        zzh.zza("getValue", 2, r4);
        zzao r5 = r3.zza((zzao) r4.get(0));
        zzao r6 = r3.zza((zzao) r4.get(1));
        String r7 = r5.zzc();
        String r8 = this.zza.zza(r7);
        if (r8 != null) goto L5;
        return r6;
    L5:
        return new zzas(r8);
    }
}
