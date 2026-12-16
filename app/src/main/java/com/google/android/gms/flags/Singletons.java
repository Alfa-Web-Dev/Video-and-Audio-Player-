package com.google.android.gms.flags;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public final class Singletons {
    private static Singletons zza;
    private final FlagRegistry zzb;
    private final zzb zzc;

    static {
        Singletons r3 = new Singletons();
        monitor-enter(Singletons.class);
        zza = r3;     // Catch: Throwable -> L7
        monitor-exit(Singletons.class);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private Singletons() {
        this.zzb = new FlagRegistry();
        this.zzc = new zzb();
    }

    @NonNull
    @KeepForSdk
    public static FlagRegistry flagRegistry() {
        return zzb().zzb;
    }

    public static zzb zza() {
        return zzb().zzc;
    }

    private static Singletons zzb() {
        monitor-enter(Singletons.class);
        Singletons r3 = zza;     // Catch: Throwable -> L7
        monitor-exit(Singletons.class);     // Catch: Throwable -> L7
        return r3;
    L7:
        th = move-exception;
        throw th;
    }
}
