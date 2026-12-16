package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.Resource;

/* JADX INFO: loaded from: classes2.dex */
public interface MemoryCache {

    public interface ResourceRemovedListener {
        void d(Resource r3);
    }

    void a(int r3);

    void b();

    Resource c(Key r3, Resource r4);

    long d();

    Resource e(Key r3);

    void f(ResourceRemovedListener r3);

    long getCurrentSize();
}
