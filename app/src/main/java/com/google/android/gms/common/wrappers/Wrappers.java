package com.google.android.gms.common.wrappers;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class Wrappers {
    private static final Wrappers zzb = null;

    @Nullable
    private PackageManagerWrapper zza;

    static {
        zzb = new Wrappers();
    }

    public Wrappers() {
        this.zza = null;
    }

    @NonNull
    @KeepForSdk
    public static PackageManagerWrapper packageManager(@NonNull Context r3) {
        return zzb.zza(r3);
    }

    @NonNull
    @VisibleForTesting
    public final synchronized PackageManagerWrapper zza(@NonNull Context r3) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.zza == null) goto L6;
    L11:
        PackageManagerWrapper r4 = this.zza;     // Catch: Throwable -> L8
        monitor-exit(this);
        return r4;
    L6:
        if (r3.getApplicationContext() == null) goto L10;
        r3 = r3.getApplicationContext();     // Catch: Throwable -> L8
    L10:
        this.zza = new PackageManagerWrapper(r3);     // Catch: Throwable -> L8
        goto L11
    }
}
