package com.google.android.gms.cast;

import androidx.annotation.Nullable;
import java.util.Collection;

/* JADX INFO: loaded from: classes3.dex */
final class zzu {
    private String zza;

    @Nullable
    private String zzb;

    @Nullable
    private Collection zzc;

    /* synthetic */ zzu(zzt r3) {
        this.zza = "com.google.android.gms.cast.CATEGORY_CAST";
    }

    static /* synthetic */ zzu zza(zzu r3, String r4) {
        r3.zzb = r4;
        return r3;
    }

    static /* synthetic */ zzu zzb(zzu r3, String r4) {
        r3.zza = "com.google.android.gms.cast.CATEGORY_CAST_REMOTE_PLAYBACK";
        return r3;
    }

    static /* synthetic */ zzu zzc(zzu r3, Collection r4) {
        r3.zzc = r4;
        return r3;
    }

    static /* bridge */ /* synthetic */ zzw zzd(zzu r7) {
        return new zzw(r7.zza, r7.zzb, r7.zzc, false, true, null);
    }

    private zzu() {
        this.zza = "com.google.android.gms.cast.CATEGORY_CAST";
    }
}
