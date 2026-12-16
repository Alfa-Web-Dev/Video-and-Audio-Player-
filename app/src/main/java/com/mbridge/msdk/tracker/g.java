package com.mbridge.msdk.tracker;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
class g implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f56970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s f56971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicLong f56972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long[] f56973d;

    public g(c r3, s r4) {
        this.f56970a = r3;
        this.f56971b = r4;
        this.f56972c = new AtomicLong(0);
        this.f56973d = new long[2];
    }

    @Override // com.mbridge.msdk.tracker.l
    public void a(e r6) {
        long r3 = this.f56972c.incrementAndGet();     // Catch: Exception -> L4
        this.f56973d[0] = System.currentTimeMillis();     // Catch: Exception -> L4
        this.f56973d[1] = r3;     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L11;
        q0.b("TrackManager", "notice error", e);
        return;
    }

    @Override // com.mbridge.msdk.tracker.l
    public void b(e r6) {
        i r3 = new i(r6);     // Catch: Exception -> L4
        r3.a(1);     // Catch: Exception -> L4
        r3.b(0);     // Catch: Exception -> L4
        r3.a(System.currentTimeMillis() + r6.k());     // Catch: Exception -> L4
        this.f56970a.a(r3);     // Catch: Exception -> L4
        this.f56971b.k();     // Catch: Exception -> L4
        this.f56971b.e();     // Catch: Exception -> L4
        this.f56971b.a(r6);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L11;
        q0.b("TrackManager", "process error", e);
        return;
    }

    @Override // com.mbridge.msdk.tracker.l
    public long[] a() {
        long[] r3 = this.f56973d;
        if (r3.length == 0) goto L5;
        return r3;
    L5:
        return new long[]{0, 0};
    }
}
