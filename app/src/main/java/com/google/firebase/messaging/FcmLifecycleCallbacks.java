package com.google.firebase.messaging;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
class FcmLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue f44227a;

    FcmLifecycleCallbacks() {
        this.f44227a = new ArrayDeque(10);
    }

    public static /* synthetic */ void a(FcmLifecycleCallbacks r3, Intent r4) {
        r3.b(r4);
    }

    private void b(Intent r4) {
        Bundle r3 = null;
        Bundle r5 = r4.getExtras();     // Catch: RuntimeException -> L11
        if (r5 == null) goto L17;
        String r6 = MessagingAnalytics.h(r5);     // Catch: RuntimeException -> L11
        if (TextUtils.isEmpty(r6) == false) goto L8;
    L13:
        r3 = r5.getBundle("gcm.n.analytics_data");     // Catch: RuntimeException -> L11
        goto L17
    L8:
        if (this.f44227a.contains(r6) == true) goto L22;
        this.f44227a.add(r6);     // Catch: RuntimeException -> L11
        goto L13
    L22:
        return;
    L17:
        if (MessagingAnalytics.E(r3) == false) goto L23;
        MessagingAnalytics.x(r3);
        return;
    L23:
        return;
    L11:
        e = move-exception;
        Log.w("FirebaseMessaging", "Failed trying to get analytics data from Intent extras.", e);
        goto L17
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity r3, Bundle r4) {
        final Intent r5 = r3.getIntent();
        if (r5 != null) goto L6;
        return;
    L6:
        if (Build.VERSION.SDK_INT > 25) goto L9;
        new Handler(Looper.getMainLooper()).post(new h(this, r5));
        return;
    L9:
        b(r5);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity r3) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity r3) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity r3) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity r3, Bundle r4) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity r3) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity r3) {
    }
}
