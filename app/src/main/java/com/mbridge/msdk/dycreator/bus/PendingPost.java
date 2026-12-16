package com.mbridge.msdk.dycreator.bus;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class PendingPost {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List<PendingPost> f53230d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f53231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Subscription f53232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    PendingPost f53233c;

    static {
        f53230d = new ArrayList();
    }

    private PendingPost(Object r3, Subscription r4) {
        this.f53231a = r3;
        this.f53232b = r4;
    }

    static PendingPost a(Subscription r3, Object r4) {
        List<PendingPost> r5 = f53230d;
        monitor-enter(r5);
        int r6 = r5.size();     // Catch: Throwable -> L9
        if (r6 <= 0) goto L11;
        PendingPost r7 = r5.remove(r6 - 1);     // Catch: Throwable -> L9
        r7.f53231a = r4;     // Catch: Throwable -> L9
        r7.f53232b = r3;     // Catch: Throwable -> L9
        r7.f53233c = null;     // Catch: Throwable -> L9
        monitor-exit(r5);     // Catch: Throwable -> L9
        return r7;
    L11:
        monitor-exit(r5);     // Catch: Throwable -> L9
        return new PendingPost(r4, r3);
    L9:
        th = move-exception;
        throw th;
    }

    static void a(PendingPost r3) {
        r3.f53231a = null;
        r3.f53232b = null;
        r3.f53233c = null;
        List<PendingPost> r4 = f53230d;
        monitor-enter(r4);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (r4.size() >= 10000) goto L9;
        r4.add(r3);     // Catch: Throwable -> L7
    L9:
        monitor-exit(r4);     // Catch: Throwable -> L7
    }
}
