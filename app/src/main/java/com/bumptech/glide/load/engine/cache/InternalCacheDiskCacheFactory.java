package com.bumptech.glide.load.engine.cache;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class InternalCacheDiskCacheFactory extends DiskLruCacheFactory {
    public InternalCacheDiskCacheFactory(Context r4) {
        this(r4, "image_manager_disk_cache", 262144000);
    }

    public InternalCacheDiskCacheFactory(final Context r3, final String r4, long r5) {
        super(new AnonymousClass1(r3, r4), r5);
    }
}
