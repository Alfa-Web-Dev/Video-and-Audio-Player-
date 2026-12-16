package com.bumptech.glide.load.engine.cache;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class ExternalCacheDiskCacheFactory extends DiskLruCacheFactory {

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.cache.ExternalCacheDiskCacheFactory$1, reason: invalid class name */
    class AnonymousClass1 implements DiskLruCacheFactory.CacheDirectoryGetter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f24910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f24911b;

        @Override // com.bumptech.glide.load.engine.cache.DiskLruCacheFactory.CacheDirectoryGetter
        public File a() {
            File r3 = this.f24910a.getExternalCacheDir();
            if (r3 != null) goto L7;
            return null;
        L7:
            if (this.f24911b != null) goto L9;
            return r3;
        L9:
            return new File(r3, this.f24911b);
        }
    }
}
