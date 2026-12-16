package com.google.android.gms.internal.play_billing;

import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class zzh {
    static final zzh zza = null;
    final Runnable zzb;
    final Executor zzc;

    @Nullable
    zzh zzd;

    static {
        zza = new zzh(null, null);
    }

    zzh(Runnable r3, Executor r4) {
        this.zzb = r3;
        this.zzc = r4;
    }
}
