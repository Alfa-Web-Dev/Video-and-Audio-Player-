package com.bumptech.glide.load.engine.cache;

import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class DiskLruCacheFactory implements DiskCache.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f24900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CacheDirectoryGetter f24901b;

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.cache.DiskLruCacheFactory$1, reason: invalid class name */
    class AnonymousClass1 implements CacheDirectoryGetter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24902a;

        @Override // com.bumptech.glide.load.engine.cache.DiskLruCacheFactory.CacheDirectoryGetter
        public File a() {
            return new File(this.f24902a);
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.cache.DiskLruCacheFactory$2, reason: invalid class name */
    class AnonymousClass2 implements CacheDirectoryGetter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24903a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f24904b;

        @Override // com.bumptech.glide.load.engine.cache.DiskLruCacheFactory.CacheDirectoryGetter
        public File a() {
            return new File(this.f24903a, this.f24904b);
        }
    }

    public interface CacheDirectoryGetter {
        File a();
    }

    public DiskLruCacheFactory(CacheDirectoryGetter r3, long r4) {
        this.f24900a = r4;
        this.f24901b = r3;
    }

    @Override // com.bumptech.glide.load.engine.cache.DiskCache.Factory
    public DiskCache build() {
        File r3 = this.f24901b.a();
        if (r3 != null) goto L6;
        return null;
    L6:
        if (r3.isDirectory() == true) goto L12;
        if (r3.mkdirs() == true) goto L12;
        return null;
    L12:
        return DiskLruCacheWrapper.c(r3, this.f24900a);
    }
}
