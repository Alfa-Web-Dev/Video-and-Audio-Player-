package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.load.Key;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class DiskCacheAdapter implements DiskCache {

    public static final class Factory implements DiskCache.Factory {
        @Override // com.bumptech.glide.load.engine.cache.DiskCache.Factory
        public DiskCache build() {
            return new DiskCacheAdapter();
        }
    }

    public DiskCacheAdapter() {
    }

    @Override // com.bumptech.glide.load.engine.cache.DiskCache
    public void a(Key r3, DiskCache.Writer r4) {
    }

    @Override // com.bumptech.glide.load.engine.cache.DiskCache
    public File b(Key r3) {
        return null;
    }
}
