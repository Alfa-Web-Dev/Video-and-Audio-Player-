package com.google.android.gms.tasks;

import android.app.Activity;
import androidx.annotation.MainThread;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.common.api.internal.LifecycleFragment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class zzv extends LifecycleCallback {
    private final List zza;

    private zzv(LifecycleFragment r3) {
        super(r3);
        this.zza = new ArrayList();
        this.mLifecycleFragment.addCallback("TaskOnStopCallback", this);
    }

    public static zzv zza(Activity r3) {
        LifecycleFragment r4 = LifecycleCallback.getFragment(r3);
        monitor-enter(r4);
        zzv r5 = (zzv) r4.getCallbackOrNull("TaskOnStopCallback", zzv.class);     // Catch: Throwable -> L7
        if (r5 != null) goto L9;
        r5 = new zzv(r4);     // Catch: Throwable -> L7
    L9:
        monitor-exit(r4);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    @MainThread
    public final void onStop() {
        List r3 = this.zza;
        monitor-enter(r3);
        Iterator r4 = r3.iterator();     // Catch: Throwable -> L10
    L6:
        if (r4.hasNext() == false) goto L12;
        zzq r5 = (zzq) ((WeakReference) r4.next()).get();     // Catch: Throwable -> L10
        if (r5 == null) goto L6;
        r5.zzb();     // Catch: Throwable -> L10
        goto L6
    L12:
        r3.clear();     // Catch: Throwable -> L10
        monitor-exit(r3);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final void zzb(zzq r3) {
        List r4 = this.zza;
        monitor-enter(r4);
        r4.add(new WeakReference(r3));     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
