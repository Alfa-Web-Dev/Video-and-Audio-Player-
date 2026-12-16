package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class zzhe {
    final /* synthetic */ zzhh zza;
    private final String zzb;
    private final long zzc;
    private boolean zzd;
    private long zze;

    public zzhe(zzhh r3, String r4, long r5) {
        Objects.requireNonNull(r3);
        this.zza = r3;
        Preconditions.checkNotEmpty(r4);
        this.zzb = r4;
        this.zzc = r5;
    }

    @WorkerThread
    public final long zza() {
        if (this.zzd == true) goto L6;
        this.zzd = true;
        zzhh r3 = this.zza;
        String r4 = this.zzb;
        long r5 = this.zzc;
        this.zze = r3.zzd().getLong(r4, r5);
    L6:
        return this.zze;
    }

    @WorkerThread
    public final void zzb(long r3) {
        SharedPreferences.Editor r4 = this.zza.zzd().edit();
        r4.putLong(this.zzb, r3);
        r4.apply();
        this.zze = r3;
    }
}
