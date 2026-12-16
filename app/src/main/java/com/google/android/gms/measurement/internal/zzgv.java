package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzgv {

    @NonNull
    public final String zza;

    @NonNull
    public final String zzb;
    public final long zzc;

    @NonNull
    public final Bundle zzd;

    public zzgv(@NonNull String r3, @NonNull String r4, @Nullable Bundle r5, long r6) {
        this.zza = r3;
        this.zzb = r4;
        this.zzd = r5;
        this.zzc = r6;
    }

    public static zzgv zza(zzbg r6) {
        return new zzgv(r6.zza, r6.zzc, r6.zzb.zzf(), r6.zzd);
    }

    public final String toString() {
        String r3 = this.zzb;
        String r4 = this.zzd.toString();
        int r5 = String.valueOf(r3).length();
        String r6 = this.zza;
        int r7 = String.valueOf(r6).length();
        int r8 = ((r5 + 13) + r7) + 8;
        StringBuilder r9 = new StringBuilder(r8 + r4.length());
        r9.append("origin=");
        r9.append(r3);
        r9.append(",name=");
        r9.append(r6);
        r9.append(",params=");
        r9.append(r4);
        return r9.toString();
    }

    public final zzbg zzb() {
        zzbe r3 = new zzbe(new Bundle(this.zzd));
        String r4 = this.zzb;
        return new zzbg(this.zza, r3, r4, this.zzc);
    }
}
