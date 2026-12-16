package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcs implements zzth {
    private final zztk zza;
    private final zztk zzb;
    private final zztk zzc;

    private zzcs(zztk r3, zztk r4, zztk r5, zztk r6, zztk r7) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r6;
    }

    public static zzcs zza(zztk r6, zztk r7, zztk r8, zztk r9, zztk r10) {
        return new zzcs(r6, r7, r8, r9, r10);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztm, com.google.android.gms.internal.consent_sdk.zztl
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzcr((zzad) this.zza.zzb(), (Application) this.zzb.zzb(), zzax.zza(), (zzco) this.zzc.zzb(), Boolean.FALSE.booleanValue());
    }
}
