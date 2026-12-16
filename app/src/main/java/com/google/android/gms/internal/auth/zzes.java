package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes3.dex */
final class zzes implements zzfv {
    private static final zzes zza = null;

    static {
        zza = new zzes();
    }

    private zzes() {
    }

    public static zzes zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.auth.zzfv
    public final zzfu zzb(Class r4) {
        if (zzev.class.isAssignableFrom(r4) == false) goto L10;
        return (zzfu) zzev.zzb(r4.asSubclass(zzev.class)).zzn(3, null, null);
    L6:
        e = move-exception;
        throw new RuntimeException("Unable to get message info for ".concat(r4.getName()), e);
    L10:
        throw new IllegalArgumentException("Unsupported message type: ".concat(r4.getName()));
    }

    @Override // com.google.android.gms.internal.auth.zzfv
    public final boolean zzc(Class r3) {
        return zzev.class.isAssignableFrom(r3);
    }
}
