package com.bykv.vk.openvk.preload.geckox.statistic;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<Long, a> f25797a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, com.bykv.vk.openvk.preload.geckox.statistic.model.a> f25798b;

    static {
        f25797a = new HashMap();
    }

    a() {
        this.f25798b = new HashMap();
    }

    static a a(long r3) {
        Map<Long, a> r4 = f25797a;
        monitor-enter(r4);
        a r5 = r4.get(Long.valueOf(r3));     // Catch: Throwable -> L7
        if (r5 != null) goto L9;
        r5 = new a();     // Catch: Throwable -> L7
        r4.put(Long.valueOf(r3), r5);     // Catch: Throwable -> L7
    L9:
        monitor-exit(r4);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    final com.bykv.vk.openvk.preload.geckox.statistic.model.a a(String r4) {
        Map<String, com.bykv.vk.openvk.preload.geckox.statistic.model.a> r3 = this.f25798b;
        monitor-enter(r3);
        com.bykv.vk.openvk.preload.geckox.statistic.model.a r5 = this.f25798b.get(r4);     // Catch: Throwable -> L7
        if (r5 != null) goto L9;
        r5 = new com.bykv.vk.openvk.preload.geckox.statistic.model.a();     // Catch: Throwable -> L7
        this.f25798b.put(r4, r5);     // Catch: Throwable -> L7
    L9:
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    final List<com.bykv.vk.openvk.preload.geckox.statistic.model.a> a() {
        Map<String, com.bykv.vk.openvk.preload.geckox.statistic.model.a> r3 = this.f25798b;
        monitor-enter(r3);
        ArrayList r4 = new ArrayList(this.f25798b.values());     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }
}
