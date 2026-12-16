package com.google.android.gms.internal.consent_sdk;

import androidx.annotation.AnyThread;
import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zze {
    private final Executor zza;

    zze(Executor r3) {
        this.zza = r3;
    }

    @AnyThread
    public final Executor zza() {
        return this.zza;
    }

    @AnyThread
    public final void zzb(@Nullable final String r3, @Nullable final String r4, final zzd... r5) {
        Runnable r6 = new zzc(r3, r4, r5);
        this.zza.execute(r6);
    }
}
