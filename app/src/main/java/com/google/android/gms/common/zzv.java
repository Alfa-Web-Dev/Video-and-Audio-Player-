package com.google.android.gms.common;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzv {
    private String zza;

    @Nullable
    private Boolean zzb;

    @Nullable
    private Boolean zzc;

    private zzv() {
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
    }

    final zzv zza(String r3) {
        this.zza = r3;
        return this;
    }

    final zzv zzb(boolean r3) {
        this.zzb = Boolean.valueOf(r3);
        return this;
    }

    final zzv zzc(boolean r3) {
        this.zzc = Boolean.valueOf(r3);
        return this;
    }

    final zzw zzd() {
        Boolean r3 = this.zzb;
        if (r3 == null) goto L11;
        if (this.zzc == null) goto L9;
        return new zzw(this.zza, r3.booleanValue(), false, false, this.zzc.booleanValue(), false, null);
    L9:
        throw new IllegalStateException("isGoogleOrPlatformOnly must be set");
    L11:
        throw new IllegalStateException("allowTestKeys must be set");
    }

    /* synthetic */ zzv(byte[] r3) {
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
    }
}
