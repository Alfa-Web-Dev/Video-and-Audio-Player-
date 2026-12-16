package com.google.android.gms.common.internal;

import android.content.ComponentName;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzn {

    @Nullable
    private final String zza;

    @Nullable
    private final String zzb;

    @Nullable
    private final ComponentName zzc;
    private final int zzd;
    private final boolean zze;

    public zzn(ComponentName r3, int r4) {
        this.zza = null;
        this.zzb = null;
        Preconditions.checkNotNull(r3);
        this.zzc = r3;
        this.zzd = 4225;
        this.zze = false;
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzn) == true) goto L8;
        return false;
    L8:
        zzn r6 = (zzn) r5;
        if (Objects.equal(this.zza, r6.zza) == true) goto L11;
    L17:
        return false;
    L11:
        if (Objects.equal(this.zzb, r6.zzb) == false) goto L17;
        if (Objects.equal(this.zzc, r6.zzc) == false) goto L17;
        if (this.zze != r6.zze) goto L17;
        return true;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{this.zza, this.zzb, this.zzc, 4225, Boolean.valueOf(this.zze)});
    }

    public final String toString() {
        String r3 = this.zza;
        if (r3 != null) goto L6;
        ComponentName r4 = this.zzc;
        Preconditions.checkNotNull(r4);
        return r4.flattenToString();
    L6:
        return r3;
    }

    @Nullable
    public final String zza() {
        return this.zza;
    }

    @Nullable
    public final String zzb() {
        return this.zzb;
    }

    @Nullable
    public final ComponentName zzc() {
        return this.zzc;
    }

    public final boolean zzd() {
        return this.zze;
    }

    public zzn(String r3, int r4, boolean r5) {
        this(r3, "com.google.android.gms", 4225, false);
    }

    public zzn(String r3, String r4, int r5, boolean r6) {
        Preconditions.checkNotEmpty(r3);
        this.zza = r3;
        Preconditions.checkNotEmpty(r4);
        this.zzb = r4;
        this.zzc = null;
        this.zzd = 4225;
        this.zze = r6;
    }
}
