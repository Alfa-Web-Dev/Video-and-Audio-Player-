package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcp implements zzth {
    private final zztk zza;

    private zzcp(zztk r3) {
        this.zza = r3;
    }

    public static zzcp zza(zztk r3) {
        return new zzcp(r3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztm, com.google.android.gms.internal.consent_sdk.zztl
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzco((Application) this.zza.zzb());
    }
}
