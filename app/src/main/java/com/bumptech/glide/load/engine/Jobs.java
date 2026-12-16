package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class Jobs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f24803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f24804b;

    Jobs() {
        this.f24803a = new HashMap();
        this.f24804b = new HashMap();
    }

    private Map b(boolean r3) {
        if (r3 == false) goto L6;
        return this.f24804b;
    L6:
        return this.f24803a;
    }

    EngineJob a(Key r3, boolean r4) {
        return (EngineJob) b(r4).get(r3);
    }

    void c(Key r3, EngineJob r4) {
        b(r4.p()).put(r3, r4);
    }

    void d(Key r3, EngineJob r4) {
        Map r5 = b(r4.p());
        if (r4.equals(r5.get(r3)) == false) goto L6;
        r5.remove(r3);
        return;
    }
}
