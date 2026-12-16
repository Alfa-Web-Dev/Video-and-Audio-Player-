package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
final class zzma implements zznk {
    private static final zzma zza = null;

    static {
        zza = new zzma();
    }

    private zzma() {
    }

    public static zzma zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.measurement.zznk
    public final boolean zzb(Class r3) {
        return zzmf.class.isAssignableFrom(r3);
    }

    @Override // com.google.android.gms.internal.measurement.zznk
    public final zznj zzc(Class r4) {
        if (zzmf.class.isAssignableFrom(r4) == false) goto L10;
        return (zznj) zzmf.zzco(r4.asSubclass(zzmf.class)).zzl(3, null, null);
    L6:
        e = move-exception;
        throw new RuntimeException("Unable to get message info for ".concat(r4.getName()), e);
    L10:
        throw new IllegalArgumentException("Unsupported message type: ".concat(r4.getName()));
    }
}
