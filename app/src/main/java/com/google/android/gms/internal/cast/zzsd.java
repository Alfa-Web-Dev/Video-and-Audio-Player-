package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: classes3.dex */
final class zzsd implements zztn {
    private static final zzsd zza = null;

    static {
        zza = new zzsd();
    }

    private zzsd() {
    }

    public static zzsd zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.cast.zztn
    public final zztm zzb(Class r4) {
        if (zzsh.class.isAssignableFrom(r4) == false) goto L10;
        return (zztm) zzsh.zzv(r4.asSubclass(zzsh.class)).zzb(3, null, null);
    L6:
        e = move-exception;
        throw new RuntimeException("Unable to get message info for ".concat(r4.getName()), e);
    L10:
        throw new IllegalArgumentException("Unsupported message type: ".concat(r4.getName()));
    }

    @Override // com.google.android.gms.internal.cast.zztn
    public final boolean zzc(Class r3) {
        return zzsh.class.isAssignableFrom(r3);
    }
}
