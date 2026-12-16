package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class J8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakHashMap f46813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakHashMap f46814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T7 f46815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f46816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f46817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final I8 f46818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f46819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C3131o7 f46820h;

    public J8(AdConfig.ViewabilityConfig r5, T7 r6, C3131o7 r7) {
        Intrinsics.h(r5, "viewabilityConfig");
        Intrinsics.h(r6, "visibilityTracker");
        Intrinsics.h(r7, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        WeakHashMap r3 = new WeakHashMap();
        WeakHashMap r4 = new WeakHashMap();
        Handler r8 = new Handler(Looper.getMainLooper());
        this.f46813a = r3;
        this.f46814b = r4;
        this.f46815c = r6;
        this.f46816d = J8.class.getSimpleName();
        this.f46819g = r5.getImpressionPollIntervalMillis();
        G8 r9 = new G8(this);
        InterfaceC3083m9 r10 = r6.f47444d;
        if (r10 == null) goto L5;
        ((C3108n9) r10).c("VisibilityTracker", "setVisibilityTrackerListener logger");
    L5:
        r6.f47448h = r9;
        this.f46817e = r8;
        this.f46818f = new I8(this);
        this.f46820h = r7;
    }

    public final void a(View r3) {
        Intrinsics.h(r3, "view");
        this.f46813a.remove(r3);
        this.f46814b.remove(r3);
        this.f46815c.a(r3);
    }
}
