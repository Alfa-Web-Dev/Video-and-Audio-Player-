package com.google.android.gms.flags;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes3.dex */
public class FlagRegistry {
    private final Collection<Flag> zza;
    private final Collection<Flag.StringFlag> zzb;
    private final Collection<Flag.StringFlag> zzc;

    public FlagRegistry() {
        this.zza = new ArrayList();
        this.zzb = new ArrayList();
        this.zzc = new ArrayList();
    }

    @KeepForSdk
    public static void initialize(@NonNull Context r3) {
        Singletons.zza().zzb(r3);
    }

    public final void zza(@NonNull Flag r3) {
        this.zza.add(r3);
    }
}
