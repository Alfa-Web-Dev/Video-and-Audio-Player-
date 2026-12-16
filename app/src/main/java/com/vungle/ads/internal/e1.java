package com.vungle.ads.internal;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Sdk.SDKMetric.SDKMetricType f80468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f80469b;

    public e1(Sdk.SDKMetric.SDKMetricType r3) {
        Intrinsics.h(r3, "metricType");
        this.f80468a = r3;
    }

    public final void a(Sdk.SDKMetric.SDKMetricType r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f80468a = r3;
    }

    public final Sdk.SDKMetric.SDKMetricType b() {
        return this.f80468a;
    }

    public final String a() {
        return this.f80469b;
    }

    public final void a(String r3) {
        this.f80469b = r3;
    }
}
