package com.google.android.gms.internal.cast;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* JADX INFO: loaded from: classes3.dex */
final class zzql extends AbstractOwnableSynchronizer implements Runnable {
    private final zzqo zza;

    /* synthetic */ zzql(zzqo r3, zzqk r4) {
        this.zza = r3;
    }

    static /* synthetic */ void zza(zzql r3, Thread r4) {
        super.setExclusiveOwnerThread(r4);
    }

    @Override // java.lang.Runnable
    public final void run() {
    }

    public final String toString() {
        return this.zza.toString();
    }
}
