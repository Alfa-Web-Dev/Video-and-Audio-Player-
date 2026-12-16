package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
final class zzqi implements zzro {
    private static final zzqi zza = null;

    static {
        zza = new zzqi();
    }

    private zzqi() {
    }

    public static zzqi zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzro
    public final zzrn zzb(Class r4) {
        if (zzqm.class.isAssignableFrom(r4) == false) goto L10;
        return (zzrn) zzqm.zzq(r4.asSubclass(zzqm.class)).zzb(3, null, null);
    L6:
        e = move-exception;
        throw new RuntimeException("Unable to get message info for ".concat(r4.getName()), e);
    L10:
        throw new IllegalArgumentException("Unsupported message type: ".concat(r4.getName()));
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzro
    public final boolean zzc(Class r3) {
        return zzqm.class.isAssignableFrom(r3);
    }
}
