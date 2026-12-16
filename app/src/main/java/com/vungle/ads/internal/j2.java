package com.vungle.ads.internal;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j2 extends e1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f80603c;

    public j2(Sdk.SDKMetric.SDKMetricType r3) {
        Intrinsics.h(r3, "metricType");
        super(r3);
    }

    public final void a(Long r3) {
        this.f80603c = r3;
    }

    public final long c() {
        Long r3 = this.f80603c;
        if (r3 != null) goto L5;
        return 0;
    L5:
        return r3.longValue();
    }
}
