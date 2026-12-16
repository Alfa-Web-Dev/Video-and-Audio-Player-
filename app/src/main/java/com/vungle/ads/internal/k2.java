package com.vungle.ads.internal;

import androidx.media3.common.PlaybackException;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public class k2 extends e1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f80608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Long f80609d;

    public k2(Sdk.SDKMetric.SDKMetricType r3) {
        Intrinsics.h(r3, "metricType");
        Intrinsics.h(r3, "metricType");
        super(r3);
    }

    public final long c() {
        long r3 = System.nanoTime();
        Long r4 = this.f80609d;
        if (r4 == null) goto L5;
        long r5 = r4.longValue();
    L6:
        Long r6 = this.f80608c;
        if (r6 == null) goto L10;
        r3 = r6.longValue();
    L10:
        return (r5 - r3) / ((long) PlaybackException.CUSTOM_ERROR_CODE_BASE);
    L5:
        r5 = r3;
        goto L6
    }

    public void d() {
        this.f80609d = Long.valueOf(System.nanoTime());
    }

    public void e() {
        this.f80608c = Long.valueOf(System.nanoTime());
    }
}
