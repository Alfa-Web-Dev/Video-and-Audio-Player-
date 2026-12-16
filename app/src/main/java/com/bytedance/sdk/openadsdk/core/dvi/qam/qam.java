package com.bytedance.sdk.openadsdk.core.dvi.qam;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public class qam implements Application.ActivityLifecycleCallbacks {
    private static volatile qam qam;
    private final nf nf;

    static {
    }

    private qam(Application r3) {
        this.nf = nf.qam(r3);
    }

    public static qam qam(Application r3) {
        if (qam != null) goto L16;
        monitor-enter(qam.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (qam != null) goto L11;
        qam = new qam(r3);     // Catch: Throwable -> L9
        r3.registerActivityLifecycleCallbacks(qam);     // Catch: Throwable -> L9
    L11:
        monitor-exit(qam.class);     // Catch: Throwable -> L9
    L16:
        return qam;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity r3, Bundle r4) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity r3) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity r3) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity r3) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity r3) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity r3, Bundle r4) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity r3) {
        nf r4 = this.nf;
        if (r4 == null) goto L6;
        r4.qam(r3);
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity r3) {
        nf r4 = this.nf;
        if (r4 == null) goto L6;
        r4.nf(r3);
        return;
    }

    public String qam(String r3, long r4, int r5) {
        nf r6 = this.nf;
        if (r6 != null) goto L5;
        return "null";
    L5:
        return r6.qam(r3, r4, r5);
    }
}
