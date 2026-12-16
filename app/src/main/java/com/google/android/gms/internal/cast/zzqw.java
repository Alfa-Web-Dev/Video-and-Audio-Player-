package com.google.android.gms.internal.cast;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzqw extends zzqe implements RunnableFuture {

    @CheckForNull
    private volatile zzqo zzb;

    zzqw(Callable r3) {
        this.zzb = new zzqv(this, r3);
    }

    static zzqw zzn(Runnable r3, Object r4) {
        return new zzqw(Executors.callable(r3, r4));
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        zzqo r3 = this.zzb;
        if (r3 == null) goto L5;
        r3.run();
    L5:
        this.zzb = null;
    }

    @Override // com.google.android.gms.internal.cast.zzpy
    @CheckForNull
    protected final String zze() {
        zzqo r3 = this.zzb;
        if (r3 == null) goto L7;
        return "task=[" + r3.toString() + "]";
    L7:
        return super.zze();
    }

    @Override // com.google.android.gms.internal.cast.zzpy
    protected final void zzj() {
        if (zzm() == false) goto L7;
        zzqo r3 = this.zzb;
        if (r3 == null) goto L7;
        r3.zze();
    L7:
        this.zzb = null;
    }
}
