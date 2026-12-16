package com.google.firebase.crashlytics;

import android.os.Bundle;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.analytics.BlockingAnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.analytics.BreadcrumbAnalyticsEventReceiver;
import com.google.firebase.crashlytics.internal.analytics.CrashlyticsOriginAnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.analytics.UnavailableAnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbHandler;
import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource;
import com.google.firebase.crashlytics.internal.breadcrumbs.DisabledBreadcrumbSource;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class AnalyticsDeferredProxy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Deferred f41968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile AnalyticsEventLogger f41969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile BreadcrumbSource f41970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f41971d;

    public AnalyticsDeferredProxy(Deferred r3) {
        this(r3, new DisabledBreadcrumbSource(), new UnavailableAnalyticsEventLogger());
    }

    public static /* synthetic */ void a(AnalyticsDeferredProxy r5, Provider r6) {
        r5.getClass();
        Logger.f().b("AnalyticsConnector now available.");
        AnalyticsConnector r7 = (AnalyticsConnector) r6.get();
        CrashlyticsOriginAnalyticsEventLogger r3 = new CrashlyticsOriginAnalyticsEventLogger(r7);
        CrashlyticsAnalyticsListener r4 = new CrashlyticsAnalyticsListener();
        if (g(r7, r4) == null) goto L17;
        Logger.f().b("Registered Firebase Analytics listener.");
        BreadcrumbAnalyticsEventReceiver r8 = new BreadcrumbAnalyticsEventReceiver();
        BlockingAnalyticsEventLogger r9 = new BlockingAnalyticsEventLogger(r3, 500, TimeUnit.MILLISECONDS);
        monitor-enter(r5);
        Iterator r10 = r5.f41971d.iterator();     // Catch: Throwable -> L10
    L8:
        if (r10.hasNext() == false) goto L12;
        r8.a((BreadcrumbHandler) r10.next());     // Catch: Throwable -> L10
        goto L8
    L12:
        r4.d(r8);     // Catch: Throwable -> L10
        r4.e(r9);     // Catch: Throwable -> L10
        r5.f41970c = r8;     // Catch: Throwable -> L10
        r5.f41969b = r9;     // Catch: Throwable -> L10
        monitor-exit(r5);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    L17:
        Logger.f().k("Could not register Firebase Analytics listener; a listener is already registered.");
    }

    public static /* synthetic */ void b(AnalyticsDeferredProxy r3, String r4, Bundle r5) {
        r3.f41969b.a(r4, r5);
    }

    public static /* synthetic */ void c(AnalyticsDeferredProxy r3, BreadcrumbHandler r4) {
        monitor-enter(r3);
    L6:
        th = move-exception;
        throw th;
    L4:
        if ((r3.f41970c instanceof DisabledBreadcrumbSource) == false) goto L8;
        r3.f41971d.add(r4);     // Catch: Throwable -> L6
    L8:
        r3.f41970c.a(r4);     // Catch: Throwable -> L6
        monitor-exit(r3);     // Catch: Throwable -> L6
    }

    private void f() {
        this.f41968a.a(new c(this));
    }

    private static AnalyticsConnector.AnalyticsConnectorHandle g(AnalyticsConnector r3, CrashlyticsAnalyticsListener r4) {
        AnalyticsConnector.AnalyticsConnectorHandle r5 = r3.e("clx", r4);
        if (r5 != null) goto L8;
        Logger.f().b("Could not register AnalyticsConnectorListener with Crashlytics origin.");
        AnalyticsConnector.AnalyticsConnectorHandle r6 = r3.e(AppMeasurement.CRASH_ORIGIN, r4);
        if (r6 == null) goto L7;
        Logger.f().k("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.");
    L7:
        return r6;
    L8:
        return r5;
    }

    public AnalyticsEventLogger d() {
        return new b(this);
    }

    public BreadcrumbSource e() {
        return new a(this);
    }

    public AnalyticsDeferredProxy(Deferred r3, BreadcrumbSource r4, AnalyticsEventLogger r5) {
        this.f41968a = r3;
        this.f41970c = r4;
        this.f41971d = new ArrayList();
        this.f41969b = r5;
        f();
    }
}
