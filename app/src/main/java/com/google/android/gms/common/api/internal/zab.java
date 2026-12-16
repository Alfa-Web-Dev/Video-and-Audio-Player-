package com.google.android.gms.common.api.internal;

import androidx.annotation.VisibleForTesting;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zab extends ActivityLifecycleObserver {
    private final WeakReference zaa;

    @VisibleForTesting(otherwise = 2)
    zab(zaa r3) {
        this.zaa = new WeakReference(r3);
    }

    @Override // com.google.android.gms.common.api.internal.ActivityLifecycleObserver
    public final ActivityLifecycleObserver onStopCallOnce(Runnable r3) {
        zaa r4 = (zaa) this.zaa.get();
        if (r4 == null) goto L7;
        r4.zab(r3);
        return this;
    L7:
        throw new IllegalStateException("The target activity has already been GC'd");
    }
}
