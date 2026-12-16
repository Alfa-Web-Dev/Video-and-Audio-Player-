package com.vungle.ads.internal;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes6.dex */
public final class x implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BlockingQueue f81503a;

    public x(LinkedBlockingQueue r3) {
        this.f81503a = r3;
    }

    @Override // com.vungle.ads.internal.v
    public final void a() {
        boolean r3 = com.vungle.ads.internal.util.v.f81488a;
        StringBuilder r4 = com.iab.omid.library.vungle.internal.l.a("Failed to send ");
        r4.append(this.f81503a.size());
        r4.append(" metrics");
        com.vungle.ads.internal.util.u.a("AnalyticsClient", r4.toString());
        AnalyticsClient.INSTANCE.getClass();
        AnalyticsClient.f80369b.addAll(this.f81503a);
    }

    @Override // com.vungle.ads.internal.v
    public final void onSuccess() {
        boolean r3 = com.vungle.ads.internal.util.v.f81488a;
        StringBuilder r4 = com.iab.omid.library.vungle.internal.l.a("Sent ");
        r4.append(this.f81503a.size());
        r4.append(" metrics");
        com.vungle.ads.internal.util.u.a("AnalyticsClient", r4.toString());
    }
}
