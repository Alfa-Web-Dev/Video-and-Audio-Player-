package com.google.android.gms.common.api.internal;

import android.app.Activity;
import androidx.annotation.MainThread;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting(otherwise = 2)
final class zaa extends LifecycleCallback {
    private List zaa;

    private zaa(LifecycleFragment r3) {
        super(r3);
        this.zaa = new ArrayList();
        this.mLifecycleFragment.addCallback("LifecycleObserverOnStop", this);
    }

    static /* synthetic */ zaa zaa(Activity r3) {
        monitor-enter(r3);
        LifecycleFragment r4 = LifecycleCallback.getFragment(r3);     // Catch: Throwable -> L6
        zaa r5 = (zaa) r4.getCallbackOrNull("LifecycleObserverOnStop", zaa.class);     // Catch: Throwable -> L6
        if (r5 != null) goto L8;
        r5 = new zaa(r4);     // Catch: Throwable -> L6
    L8:
        monitor-exit(r3);     // Catch: Throwable -> L6
        return r5;
    L6:
        th = move-exception;
        throw th;
    }

    private final synchronized void zac(Runnable r3) {
        monitor-enter(this);
        this.zaa.add(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    @MainThread
    public final void onStop() {
        monitor-enter(this);
        List r3 = this.zaa;     // Catch: Throwable -> L10
        this.zaa = new ArrayList();     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
        Iterator r4 = r3.iterator();
    L7:
        if (r4.hasNext() == false) goto L9;
        ((Runnable) r4.next()).run();
        goto L7
    L9:
        return;
    L10:
        th = move-exception;
        throw th;
    }

    final /* synthetic */ void zab(Runnable r3) {
        zac(r3);
    }
}
