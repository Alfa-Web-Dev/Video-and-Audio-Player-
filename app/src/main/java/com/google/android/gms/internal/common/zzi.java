package com.google.android.gms.internal.common;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class zzi {
    private final Class zza;

    @Nullable
    private final Object zzb;

    private zzi(Class r3, @Nullable Object r4) {
        this.zza = r3;
        this.zzb = r4;
    }

    public static zzi zzb(Class r3, @Nullable Object r4) {
        return new zzi(r3, r4);
    }

    public final Class zzc() {
        return this.zza;
    }

    @Nullable
    public final Object zzd() {
        return this.zzb;
    }

    /* synthetic */ zzi(Class r3, Object r4, byte[] r5) {
        this(r3, r4);
    }
}
