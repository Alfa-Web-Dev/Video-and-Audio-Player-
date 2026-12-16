package com.google.android.gms.internal.stats;

import androidx.annotation.Nullable;
import java.io.Closeable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzb implements Closeable {
    private static final zzb zza = null;

    static {
        zza = new zzb(false, null);
    }

    private zzb(boolean r3, @Nullable zzd r4) {
    }

    public static zzb zza(boolean r3, @Nullable zzc r4) {
        return zza;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
