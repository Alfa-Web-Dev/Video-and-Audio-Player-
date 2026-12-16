package com.mbridge.msdk.dycreator.viewobserver;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a extends com.mbridge.msdk.dycreator.observable.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<Object> f53346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ConcurrentHashMap<Integer, Object> f53347b;

    public a() {
        this.f53346a = new ArrayList();
        this.f53347b = new ConcurrentHashMap();
    }

    public synchronized void a(Object r3, int r4) {
        monitor-enter(this);
        if (r3 != null) goto L14;
    L12:
        monitor-exit(this);
        return;
    L14:
        ConcurrentHashMap<Integer, Object> r5 = this.f53347b;     // Catch: Throwable -> L9
        if (r5 == null) goto L12;
        if (r5.containsValue(r3) == true) goto L12;
        this.f53347b.put(Integer.valueOf(r4), r3);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    public synchronized void a() {
        monitor-enter(this);
        this.f53347b.clear();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
