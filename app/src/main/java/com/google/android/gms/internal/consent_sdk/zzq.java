package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* JADX INFO: loaded from: classes3.dex */
public final class zzq implements zzth {
    private final zztk zza;
    private final zztk zzb;

    private zzq(zztk r3, zztk r4) {
        this.zza = r3;
        this.zzb = r4;
    }

    public static zzq zzc(zztk r3, zztk r4) {
        return new zzq(r3, r4);
    }

    public final zzn zza() {
        return new zzn((Application) this.zza.zzb(), (zzaq) this.zzb.zzb());
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztm, com.google.android.gms.internal.consent_sdk.zztl
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
