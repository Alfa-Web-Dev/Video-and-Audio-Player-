package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.LruCache;

/* JADX INFO: loaded from: classes2.dex */
public class LruResourceCache extends LruCache<Key, Resource<?>> implements MemoryCache {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MemoryCache.ResourceRemovedListener f24916e;

    public LruResourceCache(long r3) {
        super(r3);
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    public void a(int r5) {
        if (r5 < 40) goto L7;
        b();
        return;
    L7:
        if (r5 < 20) goto L9;
    L12:
        m(d() / 2);
        return;
    L9:
        if (r5 == 15) goto L12;
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    public /* bridge */ /* synthetic */ Resource c(Key r3, Resource r4) {
        return (Resource) super.k(r3, r4);
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    public /* bridge */ /* synthetic */ Resource e(Key r3) {
        return (Resource) super.l(r3);
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    public void f(MemoryCache.ResourceRemovedListener r3) {
        this.f24916e = r3;
    }

    @Override // com.bumptech.glide.util.LruCache
    protected /* bridge */ /* synthetic */ int i(Object r3) {
        return n((Resource) r3);
    }

    @Override // com.bumptech.glide.util.LruCache
    protected /* bridge */ /* synthetic */ void j(Object r3, Object r4) {
        o((Key) r3, (Resource) r4);
    }

    protected int n(Resource r3) {
        if (r3 != null) goto L6;
        return super.i(null);
    L6:
        return r3.getSize();
    }

    protected void o(Key r3, Resource r4) {
        MemoryCache.ResourceRemovedListener r5 = this.f24916e;
        if (r5 == null) goto L7;
        if (r4 == null) goto L8;
        r5.d(r4);
        return;
    L8:
        return;
    }
}
