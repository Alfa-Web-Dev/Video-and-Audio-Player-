package com.google.android.gms.internal.play_billing;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzu {
    @NonNull
    public static zzdk zza(@NonNull zzr r3) {
        zzp r4 = new zzp();
        zzt r5 = new zzt(r4);
        r4.zzb = r5;
        r4.zza = r3.getClass();
        r4.zza = r3.zza(r4);     // Catch: Exception -> L5
        return r5;
    L5:
        e = move-exception;
        r5.zzc(e);
        return r5;
    }
}
