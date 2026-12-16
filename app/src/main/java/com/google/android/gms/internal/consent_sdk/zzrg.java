package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
final class zzrg implements zzro {
    private final zzro[] zza;

    zzrg(zzro... r3) {
        this.zza = r3;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzro
    public final zzrn zzb(Class r4) {
        int r3 = 0;
    L4:
        if (r3 >= 2) goto L11;
        zzro r5 = this.zza[r3];
        if (r5.zzc(r4) == true) goto L8;
        r3 = r3 + 1;
        goto L4
    L8:
        return r5.zzb(r4);
    L11:
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(r4.getName()));
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzro
    public final boolean zzc(Class r4) {
        int r3 = 0;
    L4:
        if (r3 >= 2) goto L10;
        if (this.zza[r3].zzc(r4) == true) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }
}
