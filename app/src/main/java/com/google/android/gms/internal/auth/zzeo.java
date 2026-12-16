package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes3.dex */
final class zzeo {
    private static final zzem zza = null;
    private static final zzem zzb = null;

    static {
        zza = new zzen();
        zzem r3 = null;
        r3 = (zzem) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);     // Catch: Exception -> L7
    L5:
        zzb = r3;
    }

    static zzem zza() {
        zzem r3 = zzb;
        if (r3 == null) goto L6;
        return r3;
    L6:
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static zzem zzb() {
        return zza;
    }
}
