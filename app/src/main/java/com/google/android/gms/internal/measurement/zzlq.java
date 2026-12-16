package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
final class zzlq {
    private final Object zza;
    private final int zzb;

    zzlq(Object r3, int r4) {
        this.zza = r3;
        this.zzb = r4;
    }

    public final boolean equals(Object r4) {
        if ((r4 instanceof zzlq) == true) goto L5;
        return false;
    L5:
        zzlq r5 = (zzlq) r4;
        if (this.zza == r5.zza) goto L8;
    L11:
        return false;
    L8:
        if (this.zzb != r5.zzb) goto L11;
        return true;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.zza) * 65535) + this.zzb;
    }
}
