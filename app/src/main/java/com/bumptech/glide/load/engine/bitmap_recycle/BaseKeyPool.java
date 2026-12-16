package com.bumptech.glide.load.engine.bitmap_recycle;

import com.bumptech.glide.load.engine.bitmap_recycle.Poolable;
import com.bumptech.glide.util.Util;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
abstract class BaseKeyPool<T extends Poolable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue f24850a;

    BaseKeyPool() {
        this.f24850a = Util.g(20);
    }

    abstract Poolable a();

    Poolable b() {
        Poolable r3 = (Poolable) this.f24850a.poll();
        if (r3 == null) goto L5;
        return r3;
    L5:
        return a();
    }

    public void c(Poolable r3) {
        if (this.f24850a.size() >= 20) goto L6;
        this.f24850a.offer(r3);
        return;
    }
}
