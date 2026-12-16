package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zztf implements zzth {
    private zztk zza;

    public zztf() {
    }

    public static void zza(zztk r3, zztk r4) {
        zztf r5 = (zztf) r3;
        if (r5.zza != null) goto L7;
        r5.zza = r4;
        return;
    L7:
        throw new IllegalStateException();
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztm, com.google.android.gms.internal.consent_sdk.zztl
    public final Object zzb() {
        zztk r3 = this.zza;
        if (r3 == null) goto L7;
        return r3.zzb();
    L7:
        throw new IllegalStateException();
    }
}
