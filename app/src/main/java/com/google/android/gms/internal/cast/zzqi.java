package com.google.android.gms.internal.cast;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzqi extends zzqg implements ListenableFuture {
    protected zzqi() {
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable r3, Executor r4) {
        zzc().addListener(r3, r4);
    }

    @Override // com.google.android.gms.internal.cast.zzqg
    protected /* bridge */ /* synthetic */ Future zzb() {
        throw null;
    }

    protected abstract ListenableFuture zzc();
}
