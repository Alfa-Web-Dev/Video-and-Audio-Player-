package com.google.firebase.crashlytics.internal.analytics;

import android.os.Bundle;
import com.google.firebase.crashlytics.internal.Logger;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class BlockingAnalyticsEventLogger implements AnalyticsEventReceiver, AnalyticsEventLogger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CrashlyticsOriginAnalyticsEventLogger f42000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f42001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TimeUnit f42002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f42003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CountDownLatch f42004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f42005f;

    public BlockingAnalyticsEventLogger(CrashlyticsOriginAnalyticsEventLogger r3, int r4, TimeUnit r5) {
        this.f42003d = new Object();
        this.f42005f = false;
        this.f42000a = r3;
        this.f42001b = r4;
        this.f42002c = r5;
    }

    @Override // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger
    public void a(String r6, Bundle r7) {
        Object r3 = this.f42003d;
        monitor-enter(r3);
        Logger.f().i("Logging event " + r6 + " to Firebase Analytics with params " + r7);     // Catch: Throwable -> L8
        this.f42004e = new CountDownLatch(1);     // Catch: Throwable -> L8
        this.f42005f = false;     // Catch: Throwable -> L8
        this.f42000a.a(r6, r7);     // Catch: Throwable -> L8
        Logger.f().i("Awaiting app exception callback from Analytics...");     // Catch: Throwable -> L8
    L12:
        Logger.f().d("Interrupted while awaiting app exception callback from Analytics listener.");     // Catch: Throwable -> L8
    L13:
        this.f42004e = null;     // Catch: Throwable -> L8
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L6:
        if (this.f42004e.await(this.f42001b, this.f42002c) == false) goto L10;
        this.f42005f = true;     // Catch: Throwable -> L8 InterruptedException -> L12
        Logger.f().i("App exception callback received from Analytics listener.");     // Catch: Throwable -> L8 InterruptedException -> L12
    L18:
    L10:
        Logger.f().k("Timeout exceeded while awaiting app exception callback from Analytics listener.");     // Catch: Throwable -> L8 InterruptedException -> L12
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventReceiver
    public void onEvent(String r3, Bundle r4) {
        CountDownLatch r5 = this.f42004e;
        if (r5 != null) goto L6;
        return;
    L6:
        if ("_ae".equals(r3) == false) goto L9;
        r5.countDown();
        return;
    }
}
