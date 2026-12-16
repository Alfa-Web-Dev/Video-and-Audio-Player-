package com.bumptech.glide.load.engine.cache;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public final class ExternalPreferredCacheDiskCacheFactory extends DiskLruCacheFactory {

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.cache.ExternalPreferredCacheDiskCacheFactory$1, reason: invalid class name */
    class AnonymousClass1 implements DiskLruCacheFactory.CacheDirectoryGetter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f24912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f24913b;

        private File b() {
            File r3 = this.f24912a.getCacheDir();
            if (r3 != null) goto L7;
            return null;
        L7:
            if (this.f24913b != null) goto L9;
            return r3;
        L9:
            return new File(r3, this.f24913b);
        }

        @Override // com.bumptech.glide.load.engine.cache.DiskLruCacheFactory.CacheDirectoryGetter
        public File a() {
            File r3 = b();
            if (r3 != null) goto L5;
        L7:
            File r4 = this.f24912a.getExternalCacheDir();
            if (r4 != null) goto L10;
        L17:
            return r3;
        L10:
            if (r4.canWrite() == false) goto L17;
            if (this.f24913b != null) goto L15;
            return r4;
        L15:
            return new File(r4, this.f24913b);
        L5:
            if (r3.exists() == false) goto L7;
            return r3;
        }
    }
}
