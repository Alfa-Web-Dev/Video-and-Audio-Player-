package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* JADX INFO: loaded from: classes3.dex */
public final class zzap implements zzth {
    private final zztk zza;
    private final zztk zzb;
    private final zztk zzc;

    private zzap(zztk r3, zztk r4, zztk r5, zztk r6) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
    }

    public static zzap zzc(zztk r3, zztk r4, zztk r5, zztk r6) {
        return new zzap(r3, r4, r5, r6);
    }

    public final zzao zza() {
        return new zzao((Application) this.zza.zzb(), (zzaq) this.zzb.zzb(), (zzl) this.zzc.zzb(), zzax.zza());
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztm, com.google.android.gms.internal.consent_sdk.zztl
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
