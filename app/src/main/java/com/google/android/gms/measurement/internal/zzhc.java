package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class zzhc {
    final /* synthetic */ zzhh zza;
    private final String zzb;
    private final boolean zzc;
    private boolean zzd;
    private boolean zze;

    public zzhc(zzhh r3, String r4, boolean r5) {
        Objects.requireNonNull(r3);
        this.zza = r3;
        Preconditions.checkNotEmpty(r4);
        this.zzb = r4;
        this.zzc = r5;
    }

    @WorkerThread
    public final boolean zza() {
        if (this.zzd == true) goto L6;
        this.zzd = true;
        zzhh r3 = this.zza;
        String r4 = this.zzb;
        boolean r5 = this.zzc;
        this.zze = r3.zzd().getBoolean(r4, r5);
    L6:
        return this.zze;
    }

    @WorkerThread
    public final void zzb(boolean r3) {
        SharedPreferences.Editor r4 = this.zza.zzd().edit();
        r4.putBoolean(this.zzb, r3);
        r4.apply();
        this.zze = r3;
    }
}
