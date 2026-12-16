package com.google.android.gms.common.util.concurrent;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class NamedThreadFactory implements ThreadFactory {
    private final String zza;
    private final ThreadFactory zzb;

    @KeepForSdk
    public NamedThreadFactory(@NonNull String r3) {
        this.zzb = Executors.defaultThreadFactory();
        Preconditions.checkNotNull(r3, "Name must not be null");
        this.zza = r3;
    }

    @Override // java.util.concurrent.ThreadFactory
    @NonNull
    public final Thread newThread(@NonNull Runnable r3) {
        zza r4 = new zza(r3, 0);
        Thread r5 = this.zzb.newThread(r4);
        r5.setName(this.zza);
        return r5;
    }
}
