package com.google.android.gms.internal.auth;

import android.net.Uri;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcz {
    final Uri zza;
    final String zzb;
    final String zzc;
    final boolean zzd;
    final boolean zze;

    private zzcz(String r3, Uri r4, String r5, String r6, boolean r7, boolean r8, boolean r9, boolean r10, @Nullable zzdg r11) {
        this.zza = r4;
        this.zzb = "";
        this.zzc = "";
        this.zzd = r7;
        this.zze = r9;
    }

    public final zzcz zza() {
        return new zzcz(null, this.zza, this.zzb, this.zzc, this.zzd, false, true, false, null);
    }

    public final zzcz zzb() {
        if (this.zzb.isEmpty() == false) goto L7;
        return new zzcz(null, this.zza, this.zzb, this.zzc, true, false, this.zze, false, null);
    L7:
        throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
    }

    public final zzdc zzc(String r3, double r4) {
        return new zzcx(this, r3, Double.valueOf(0.0d), true);
    }

    public final zzdc zzd(String r3, long r4) {
        return new zzcv(this, r3, Long.valueOf(r4), true);
    }

    public final zzdc zze(String r3, boolean r4) {
        return new zzcw(this, r3, Boolean.valueOf(r4), true);
    }

    public final zzdc zzf(String r7, Object r8, zzhy r9) {
        return new zzcy(this, "getTokenRefactor__blocked_packages", r8, true, r9);
    }

    public zzcz(Uri r11) {
        this(null, r11, "", "", false, false, false, false, null);
    }
}
