package com.inmobi.media;

import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public final class B5 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H5 f46314a;

    public B5(H5 r3) {
        this.f46314a = r3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        H5 r3 = this.f46314a;
        monitor-enter(r3);
        H5 r4 = this.f46314a;     // Catch: Throwable -> L8
        if (r4.f46692l != null) goto L11;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return null;
    L11:
        if (r4.f46691k <= r4.f46690j) goto L13;
        r4.d((String) ((Map.Entry) r4.f46689i.entrySet().iterator().next()).getKey());     // Catch: Throwable -> L8
        goto L11
    L13:
        H5 r5 = this.f46314a;     // Catch: Throwable -> L8
        int r6 = r5.f46693m;     // Catch: Throwable -> L8
        if (r6 >= 2000) goto L16;
    L18:
        monitor-exit(r3);     // Catch: Throwable -> L8
        return null;
    L16:
        if (r6 < r5.f46689i.size()) goto L18;
        this.f46314a.c();     // Catch: Throwable -> L8
        this.f46314a.f46693m = 0;     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }
}
