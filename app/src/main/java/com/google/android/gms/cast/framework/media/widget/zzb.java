package com.google.android.gms.cast.framework.media.widget;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzb {
    public final int zza;
    public final int zzb;
    public final boolean zzc;

    public zzb(int r3, int r4, boolean r5) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
    }

    public final boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof zzb) == true) goto L9;
        return false;
    L9:
        if (this.zza != ((zzb) r4).zza) goto L11;
        return true;
    L11:
        return false;
    }

    public final int hashCode() {
        return Integer.valueOf(this.zza).hashCode();
    }
}
