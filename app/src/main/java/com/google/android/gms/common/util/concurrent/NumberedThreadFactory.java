package com.google.android.gms.common.util.concurrent;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class NumberedThreadFactory implements ThreadFactory {
    private final String zza;
    private final AtomicInteger zzb;
    private final ThreadFactory zzc;

    @KeepForSdk
    public NumberedThreadFactory(@NonNull String r3) {
        this.zzb = new AtomicInteger();
        this.zzc = Executors.defaultThreadFactory();
        Preconditions.checkNotNull(r3, "Name must not be null");
        this.zza = r3;
    }

    @Override // java.util.concurrent.ThreadFactory
    @NonNull
    public final Thread newThread(@NonNull Runnable r6) {
        zza r3 = new zza(r6, 0);
        Thread r7 = this.zzc.newThread(r3);
        int r4 = this.zzb.getAndIncrement();
        int r5 = String.valueOf(r4).length();
        String r8 = this.zza;
        StringBuilder r9 = new StringBuilder(((r8.length() + 1) + r5) + 1);
        r9.append(r8);
        r9.append("[");
        r9.append(r4);
        r9.append("]");
        r7.setName(r9.toString());
        return r7;
    }
}
