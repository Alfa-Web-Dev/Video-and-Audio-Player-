package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zzti implements zzth {
    private final Object zza;

    private zzti(Object r3) {
        this.zza = r3;
    }

    public static zzth zza(Object r3) {
        if (r3 == null) goto L7;
        return new zzti(r3);
    L7:
        throw new NullPointerException("instance cannot be null");
    }

    @Override // com.google.android.gms.internal.consent_sdk.zztm, com.google.android.gms.internal.consent_sdk.zztl
    public final Object zzb() {
        return this.zza;
    }
}
