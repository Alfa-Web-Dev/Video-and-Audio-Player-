package com.bumptech.glide.provider;

import androidx.collection.ArrayMap;
import com.bumptech.glide.util.MultiClassKey;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public class ModelToResourceClassCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f25386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayMap f25387b;

    public ModelToResourceClassCache() {
        this.f25386a = new AtomicReference();
        this.f25387b = new ArrayMap();
    }

    public List a(Class r3, Class r4, Class r5) {
        MultiClassKey r6 = (MultiClassKey) this.f25386a.getAndSet(null);
        if (r6 != null) goto L5;
        r6 = new MultiClassKey(r3, r4, r5);
    L6:
        ArrayMap r7 = this.f25387b;
        monitor-enter(r7);
        List r8 = (List) this.f25387b.get(r6);     // Catch: Throwable -> L12
        monitor-exit(r7);     // Catch: Throwable -> L12
        this.f25386a.set(r6);
        return r8;
    L12:
        th = move-exception;
        throw th;
    L5:
        r6.a(r3, r4, r5);
        goto L6
    }

    public void b(Class r4, Class r5, Class r6, List r7) {
        ArrayMap r3 = this.f25387b;
        monitor-enter(r3);
        this.f25387b.put(new MultiClassKey(r4, r5, r6), r7);     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
