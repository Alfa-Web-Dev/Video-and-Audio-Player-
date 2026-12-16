package com.google.android.gms.internal.consent_sdk;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbr implements zzth {
    private final zztk zza;

    private zzbr(zztk r3, zztk r4) {
        this.zza = r3;
    }

    public static zzbr zza(zztk r3, zztk r4) {
        return new zzbr(r3, r4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztm, com.google.android.gms.internal.consent_sdk.zztl
    public final /* bridge */ /* synthetic */ Object zzb() {
        Executor r3 = zzax.zza();
        return new zzbq(this.zza, r3);
    }
}
