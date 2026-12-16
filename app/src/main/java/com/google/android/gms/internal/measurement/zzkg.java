package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.google.common.base.Function;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzkg {

    @Nullable
    final Uri zza;
    final String zzb;
    final String zzc;
    final boolean zzd;
    final boolean zze;

    private zzkg(@Nullable String r3, @Nullable Uri r4, String r5, String r6, boolean r7, boolean r8, boolean r9, boolean r10, @Nullable Function r11) {
        this.zza = r4;
        this.zzb = "";
        this.zzc = "";
        this.zzd = r7;
        this.zze = r9;
    }

    public final zzkg zza() {
        String r3 = this.zzb;
        if (r3.isEmpty() == false) goto L7;
        return new zzkg(null, this.zza, r3, this.zzc, true, false, this.zze, false, null);
    L7:
        throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
    }

    public final zzkg zzb() {
        return new zzkg(null, this.zza, this.zzb, this.zzc, this.zzd, false, true, false, null);
    }

    public final zzkm zzc(String r3, long r4) {
        Long r5 = Long.valueOf(r4);
        int r6 = zzkm.zzc;
        return new zzkc(this, r3, r5, true);
    }

    public final zzkm zzd(String r3, boolean r4) {
        Boolean r5 = Boolean.valueOf(r4);
        int r6 = zzkm.zzc;
        return new zzkd(this, r3, r5, true);
    }

    public final zzkm zze(String r3, double r4) {
        Double r5 = Double.valueOf(-3.0d);
        int r6 = zzkm.zzc;
        return new zzke(this, "measurement.test.double_flag", r5, true);
    }

    public final zzkm zzf(String r3, String r4) {
        int r5 = zzkm.zzc;
        return new zzkf(this, r3, r4, true);
    }

    public zzkg(Uri r11) {
        this(null, r11, "", "", false, false, false, false, null);
    }
}
