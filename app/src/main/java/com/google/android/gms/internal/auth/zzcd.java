package com.google.android.gms.internal.auth;

import android.content.Context;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzcd extends zzda {
    private final Context zza;
    private final zzdj zzb;

    zzcd(Context r3, @Nullable zzdj r4) {
        this.zza = r3;
        this.zzb = r4;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzda) == false) goto L12;
        zzda r6 = (zzda) r5;
        if (this.zza.equals(r6.zza()) == false) goto L12;
        if (this.zzb.equals(r6.zzb()) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public final int hashCode() {
        int r3 = this.zza.hashCode() ^ 1000003;
        int r4 = r3 * 1000003;
        return r4 ^ this.zzb.hashCode();
    }

    public final String toString() {
        return "FlagsContext{context=" + this.zza.toString() + ", hermeticFileOverrides=" + this.zzb.toString() + "}";
    }

    @Override // com.google.android.gms.internal.auth.zzda
    final Context zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.auth.zzda
    @Nullable
    final zzdj zzb() {
        return this.zzb;
    }
}
