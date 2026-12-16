package com.google.android.gms.internal.cast;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzev extends zzeq {
    private final Object zza;

    zzev(Object r3) {
        this.zza = r3;
    }

    public final boolean equals(@CheckForNull Object r3) {
        if ((r3 instanceof zzev) == true) goto L5;
        return false;
    L5:
        return this.zza.equals(((zzev) r3).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.zza.toString() + ")";
    }

    @Override // com.google.android.gms.internal.cast.zzeq
    public final Object zza() {
        return this.zza;
    }
}
