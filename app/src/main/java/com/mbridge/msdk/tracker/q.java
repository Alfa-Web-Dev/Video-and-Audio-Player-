package com.mbridge.msdk.tracker;

import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
class q implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f57168a;

    public q(g r3) {
        this.f57168a = r3;
    }

    @Override // com.mbridge.msdk.tracker.l
    public void a(e r3) {
        if (y.b(this.f57168a) == false) goto L5;
        return;
    L5:
        this.f57168a.a(r3);
    }

    @Override // com.mbridge.msdk.tracker.l
    public void b(e r3) {
        if (y.b(this.f57168a) == true) goto L19;
        h r4 = r3.j();     // Catch: Exception -> L8
        if (y.a(r4) == false) goto L10;
        r3.a(r4.a(r3));     // Catch: Exception -> L8
    L10:
        this.f57168a.b(r3);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        if (a.f56954a == false) goto L18;
        Log.e("TrackManager", "process event error", e);
        return;
    L18:
        return;
    }

    @Override // com.mbridge.msdk.tracker.l
    public long[] a() {
        if (y.b(this.f57168a) == false) goto L7;
        return new long[]{0, 0};
    L7:
        return this.f57168a.a();
    }
}
