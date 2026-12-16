package com.vungle.ads.internal;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class z extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Sdk.SDKMetric.SDKMetricType f81510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f81511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.vungle.ads.internal.util.t f81512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Sdk.SDKMetric.Builder f81513d;

    public z(Sdk.SDKMetric.SDKMetricType r3, long r4, com.vungle.ads.internal.util.t r5, Sdk.SDKMetric.Builder r6) {
        this.f81510a = r3;
        this.f81511b = r4;
        this.f81512c = r5;
        this.f81513d = r6;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("Logging Metric ");
        r3.append(this.f81510a);
        r3.append(" with value ");
        r3.append(this.f81511b);
        r3.append(" for placement ");
        com.vungle.ads.internal.util.t r4 = this.f81512c;
        if (r4 == null) goto L5;
        String r5 = r4.l();
    L6:
        r3.append(r5);
        r3.append(" mediation:");
        r3.append(this.f81513d.getMediationName());
        String r6 = this.f81513d.getMeta();
        Intrinsics.g(r6, "metric.meta");
        if (r6.length() <= 0) goto L9;
        StringBuilder r7 = com.iab.omid.library.vungle.internal.l.a(" meta:");
        r7.append(this.f81513d.getMeta());
        String r8 = r7.toString();
    L10:
        r3.append(r8);
        return r3.toString();
    L9:
        r8 = "";
        goto L10
    L5:
        r5 = null;
        goto L6
    }
}
