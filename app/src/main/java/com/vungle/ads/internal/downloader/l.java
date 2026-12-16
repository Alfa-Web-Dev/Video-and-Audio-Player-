package com.vungle.ads.internal.downloader;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.k2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f80444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.vungle.ads.internal.model.b f80445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.vungle.ads.internal.util.t f80446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f80447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f80448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicInteger f80449f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f80450g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k2 f80451h;

    public /* synthetic */ l(k r3, com.vungle.ads.internal.model.b r4) {
        this(r3, r4, null, 3);
    }

    public final com.vungle.ads.internal.model.b a() {
        return this.f80445b;
    }

    public final int b() {
        return this.f80449f.get();
    }

    public final com.vungle.ads.internal.util.t c() {
        return this.f80446c;
    }

    public final List d() {
        List r3 = this.f80450g;
        Intrinsics.g(r3, "retryReasons");
        return CollectionsKt.j1(r3);
    }

    public final boolean e() {
        return this.f80448e.get();
    }

    public final void f() {
        k2 r3 = new k2(Sdk.SDKMetric.SDKMetricType.TEMPLATE_DOWNLOAD_DURATION_MS);
        this.f80451h = r3;
        r3.e();
    }

    public final void g() {
        k2 r3 = this.f80451h;
        if (r3 == null) goto L6;
        r3.d();
        AnalyticsClient.INSTANCE.a(r3, this.f80446c, this.f80445b.f80694b);
        return;
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("DownloadRequest{priority=");
        r3.append(this.f80444a);
        r3.append(", url='");
        r3.append(this.f80445b.f80694b);
        r3.append("', path='");
        r3.append(this.f80445b.f80695c);
        r3.append("', cancelled=");
        r3.append(this.f80448e);
        r3.append(", retryAttempt=");
        r3.append(this.f80449f.get());
        r3.append(", maxRetries=");
        r3.append(this.f80447d);
        r3.append(", logEntry=");
        r3.append(this.f80446c);
        r3.append('}');
        return r3.toString();
    }

    public l(k r3, com.vungle.ads.internal.model.b r4, com.vungle.ads.internal.util.t r5, int r6) {
        Intrinsics.h(r3, HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY);
        Intrinsics.h(r4, "asset");
        this.f80444a = r3;
        this.f80445b = r4;
        this.f80446c = r5;
        this.f80447d = r6;
        this.f80448e = new AtomicBoolean(false);
        this.f80449f = new AtomicInteger(0);
        this.f80450g = Collections.synchronizedList(new ArrayList());
    }

    public final void a(String r3) {
        Intrinsics.h(r3, "reason");
        this.f80450g.add(r3);
    }
}
