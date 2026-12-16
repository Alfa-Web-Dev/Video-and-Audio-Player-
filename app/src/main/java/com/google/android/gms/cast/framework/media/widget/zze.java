package com.google.android.gms.cast.framework.media.widget;

import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zze {
    public int zza;
    public int zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public boolean zzf;

    public zze() {
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof zze) == true) goto L8;
        return false;
    L8:
        zze r6 = (zze) r5;
        if (this.zza == r6.zza) goto L11;
    L21:
        return false;
    L11:
        if (this.zzb != r6.zzb) goto L21;
        if (this.zzc != r6.zzc) goto L21;
        if (this.zzd != r6.zzd) goto L21;
        if (this.zze != r6.zze) goto L21;
        if (this.zzf != r6.zzf) goto L21;
        return true;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.zza), Integer.valueOf(this.zzb), Integer.valueOf(this.zzc), Integer.valueOf(this.zzd), Integer.valueOf(this.zze), Boolean.valueOf(this.zzf)});
    }
}
