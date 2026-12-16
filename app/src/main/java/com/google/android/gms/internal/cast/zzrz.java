package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: classes3.dex */
final class zzrz {
    private static final zzrx zza = null;
    private static final zzrx zzb = null;

    static {
        zza = new zzry();
        zzrx r3 = null;
        r3 = (zzrx) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);     // Catch: Exception -> L7
    L5:
        zzb = r3;
    }

    static zzrx zza() {
        zzrx r3 = zzb;
        if (r3 == null) goto L6;
        return r3;
    L6:
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static zzrx zzb() {
        return zza;
    }
}
