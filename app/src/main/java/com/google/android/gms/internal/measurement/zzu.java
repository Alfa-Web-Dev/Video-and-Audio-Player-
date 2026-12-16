package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzu extends zzai {
    private final Callable zza;

    public zzu(String r3, Callable r4) {
        super("internal.appMetadata");
        this.zza = r4;
    }

    @Override // com.google.android.gms.internal.measurement.zzai
    public final zzao zza(zzg r3, List r4) {
        return zzi.zza(this.zza.call());
    L5:
        return zzao.zzf;
    }
}
