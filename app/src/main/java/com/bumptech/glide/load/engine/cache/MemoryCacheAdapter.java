package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.Resource;

/* JADX INFO: loaded from: classes2.dex */
public class MemoryCacheAdapter implements MemoryCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MemoryCache.ResourceRemovedListener f24917a;

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    public void a(int r3) {
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    public void b() {
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    public Resource c(Key r3, Resource r4) {
        if (r4 == null) goto L6;
        this.f24917a.d(r4);
        return null;
    L6:
        return null;
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    public long d() {
        return 0;
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    public Resource e(Key r3) {
        return null;
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    public void f(MemoryCache.ResourceRemovedListener r3) {
        this.f24917a = r3;
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    public long getCurrentSize() {
        return 0;
    }
}
