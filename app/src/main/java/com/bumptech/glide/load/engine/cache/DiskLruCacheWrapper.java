package com.bumptech.glide.load.engine.cache;

import android.util.Log;
import com.bumptech.glide.disklrucache.DiskLruCache;
import com.bumptech.glide.load.Key;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class DiskLruCacheWrapper implements DiskCache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SafeKeyGenerator f24905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f24906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f24907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final DiskCacheWriteLocker f24908d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DiskLruCache f24909e;

    protected DiskLruCacheWrapper(File r3, long r4) {
        this.f24908d = new DiskCacheWriteLocker();
        this.f24906b = r3;
        this.f24907c = r4;
        this.f24905a = new SafeKeyGenerator();
    }

    public static DiskCache c(File r3, long r4) {
        return new DiskLruCacheWrapper(r3, r4);
    }

    private synchronized DiskLruCache d() {
        monitor-enter(this);
    L6:
        th = move-exception;
        throw th;
    L4:
        if (this.f24909e != null) goto L8;
        this.f24909e = DiskLruCache.D(this.f24906b, 1, 1, this.f24907c);     // Catch: Throwable -> L6
    L8:
        DiskLruCache r3 = this.f24909e;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    }

    @Override // com.bumptech.glide.load.engine.cache.DiskCache
    public void a(Key r5, DiskCache.Writer r6) {
        String r3 = this.f24905a.b(r5);
        this.f24908d.a(r3);
    L7:
        th = move-exception;
        this.f24908d.b(r3);
        throw th;
    L4:
        if (Log.isLoggable("DiskLruCacheWrapper", 2) == false) goto L39;
        Log.v("DiskLruCacheWrapper", "Put: Obtained: " + r3 + " for for Key: " + r5);     // Catch: Throwable -> L7
    L39:
        DiskLruCache r7 = d();     // Catch: Throwable -> L7 IOException -> L23
        if (r7.y(r3) == null) goto L13;
    L11:
        this.f24908d.b(r3);
        return;
    L13:
        DiskLruCache.Editor r8 = r7.q(r3);     // Catch: Throwable -> L7 IOException -> L23
        if (r8 == null) goto L28;
    L20:
        th = move-exception;
        r8.b();     // Catch: Throwable -> L7 IOException -> L23
        throw th;     // Catch: Throwable -> L7 IOException -> L23
    L17:
        if (r6.a(r8.f(0)) == false) goto L22;
        r8.e();     // Catch: Throwable -> L20
    L22:
        r8.b();     // Catch: Throwable -> L7 IOException -> L23
        goto L11
    L28:
        throw new IllegalStateException("Had two simultaneous puts for: " + r3);     // Catch: Throwable -> L7 IOException -> L23
    L23:
        e = move-exception;
        if (Log.isLoggable("DiskLruCacheWrapper", 5) == false) goto L11;
        Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e);     // Catch: Throwable -> L7
        goto L11
    }

    @Override // com.bumptech.glide.load.engine.cache.DiskCache
    public File b(Key r5) {
        String r3 = this.f24905a.b(r5);
        if (Log.isLoggable("DiskLruCacheWrapper", 2) == false) goto L15;
        Log.v("DiskLruCacheWrapper", "Get: Obtained: " + r3 + " for for Key: " + r5);
    L15:
        DiskLruCache.Value r6 = d().y(r3);     // Catch: IOException -> L9
        if (r6 == null) goto L17;
        return r6.a(0);
    L17:
        return null;
    L9:
        e = move-exception;
        if (Log.isLoggable("DiskLruCacheWrapper", 5) == false) goto L18;
        Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e);
        return null;
    L18:
        return null;
    }
}
