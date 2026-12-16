package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public final class zzjs {
    final Context zza;

    @Nullable
    Boolean zzb;
    long zzc;

    @Nullable
    com.google.android.gms.internal.measurement.zzdd zzd;
    boolean zze;

    @Nullable
    final Long zzf;

    @Nullable
    String zzg;

    public zzjs(Context r4, @Nullable com.google.android.gms.internal.measurement.zzdd r5, @Nullable Long r6) {
        this.zze = true;
        Preconditions.checkNotNull(r4);
        Context r7 = r4.getApplicationContext();
        Preconditions.checkNotNull(r7);
        this.zza = r7;
        this.zzf = r6;
        if (r5 == null) goto L8;
        this.zzd = r5;
        this.zze = r5.zzc;
        this.zzc = r5.zzb;
        this.zzg = r5.zze;
        Bundle r8 = r5.zzd;
        if (r8 == null) goto L9;
        this.zzb = Boolean.valueOf(r8.getBoolean("dataCollectionDefaultEnabled", true));
        return;
    L9:
        return;
    }
}
