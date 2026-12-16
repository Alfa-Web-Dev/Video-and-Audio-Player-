package com.google.android.gms.common.api.internal;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zau implements Runnable {
    final /* synthetic */ zax zaa;

    zau(zax r3) {
        Objects.requireNonNull(r3);
        this.zaa = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zax r3 = this.zaa;
        r3.zay().lock();
        r3.zao();     // Catch: Throwable -> L6
        this.zaa.zay().unlock();
        return;
    L6:
        th = move-exception;
        this.zaa.zay().unlock();
        throw th;
    }
}
