package com.google.android.gms.internal.auth;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzdi extends zzdh {
    private final Object zza;

    zzdi(Object r3) {
        this.zza = r3;
    }

    public final boolean equals(@CheckForNull Object r3) {
        if ((r3 instanceof zzdi) == true) goto L5;
        return false;
    L5:
        return this.zza.equals(((zzdi) r3).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.zza.toString() + ")";
    }

    @Override // com.google.android.gms.internal.auth.zzdh
    public final Object zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.auth.zzdh
    public final boolean zzb() {
        return true;
    }
}
