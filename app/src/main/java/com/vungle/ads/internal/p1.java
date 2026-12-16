package com.vungle.ads.internal;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class p1 extends k2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f81092e;

    public p1(Sdk.SDKMetric.SDKMetricType r3) {
        Intrinsics.h(r3, "metricType");
        super(r3);
    }

    @Override // com.vungle.ads.internal.k2
    public final void d() {
        if (this.f80609d != null) goto L6;
        super.d();
        return;
    }

    @Override // com.vungle.ads.internal.k2
    public final void e() {
        if (this.f80608c != null) goto L6;
        super.e();
        return;
    }

    public final boolean f() {
        return this.f81092e;
    }

    public final void g() {
        this.f81092e = true;
    }
}
