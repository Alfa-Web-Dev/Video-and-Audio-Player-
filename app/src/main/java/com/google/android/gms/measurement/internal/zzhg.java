package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class zzhg {
    final /* synthetic */ zzhh zza;
    private final String zzb;
    private boolean zzc;
    private String zzd;

    public zzhg(zzhh r3, String r4, String r5) {
        Objects.requireNonNull(r3);
        this.zza = r3;
        Preconditions.checkNotEmpty(r4);
        this.zzb = r4;
    }

    @WorkerThread
    public final String zza() {
        if (this.zzc == true) goto L6;
        this.zzc = true;
        zzhh r3 = this.zza;
        String r4 = this.zzb;
        this.zzd = r3.zzd().getString(r4, null);
    L6:
        return this.zzd;
    }

    @WorkerThread
    public final void zzb(String r3) {
        SharedPreferences.Editor r4 = this.zza.zzd().edit();
        r4.putString(this.zzb, r3);
        r4.apply();
        this.zzd = r3;
    }
}
