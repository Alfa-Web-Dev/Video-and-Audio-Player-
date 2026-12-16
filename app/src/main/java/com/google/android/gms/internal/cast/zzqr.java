package com.google.android.gms.internal.cast;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
final class zzqr extends zzqh implements ScheduledFuture, ListenableFuture {
    private final ScheduledFuture zza;

    public zzqr(ListenableFuture r3, ScheduledFuture r4) {
        super(r3);
        this.zza = r4;
    }

    @Override // com.google.android.gms.internal.cast.zzqg, java.util.concurrent.Future
    public final boolean cancel(boolean r3) {
        boolean r4 = zzb().cancel(r3);
        if (r4 == false) goto L5;
        this.zza.cancel(r3);
    L5:
        return r4;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Delayed r3) {
        ScheduledFuture r4 = this.zza;
        return r4.compareTo(r3);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit r3) {
        return this.zza.getDelay(r3);
    }
}
