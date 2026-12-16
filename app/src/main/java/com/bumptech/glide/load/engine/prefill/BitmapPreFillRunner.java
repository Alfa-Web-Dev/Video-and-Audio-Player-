package com.bumptech.glide.load.engine.prefill;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import com.bumptech.glide.util.Util;
import java.security.MessageDigest;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class BitmapPreFillRunner implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Clock f24960i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final long f24961j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BitmapPool f24962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MemoryCache f24963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PreFillQueue f24964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Clock f24965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f24966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Handler f24967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f24968g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f24969h;

    @VisibleForTesting
    static class Clock {
        Clock() {
        }

        long a() {
            return SystemClock.currentThreadTimeMillis();
        }
    }

    private static final class UniqueKey implements Key {
        UniqueKey() {
        }

        @Override // com.bumptech.glide.load.Key
        public void b(MessageDigest r3) {
            throw new UnsupportedOperationException();
        }
    }

    static {
        f24960i = new Clock();
        f24961j = TimeUnit.SECONDS.toMillis(1);
    }

    private long b() {
        return this.f24963b.d() - this.f24963b.getCurrentSize();
    }

    private long c() {
        long r3 = this.f24968g;
        this.f24968g = Math.min(4 * r3, f24961j);
        return r3;
    }

    private boolean d(long r3) {
        if ((this.f24965d.a() - r3) < 32) goto L6;
        return true;
    L6:
        return false;
    }

    boolean a() {
        long r3 = this.f24965d.a();
    L4:
        if (this.f24964c.a() == true) goto L19;
        if (d(r3) == true) goto L19;
        PreFillType r4 = this.f24964c.b();
        if (this.f24966e.contains(r4) == true) goto L10;
        this.f24966e.add(r4);
        Bitmap r5 = this.f24962a.e(r4.c(), r4.b(), r4.a());
    L11:
        int r6 = Util.i(r5);
        if (b() < r6) goto L14;
        this.f24963b.c(new UniqueKey(), BitmapResource.c(r5, this.f24962a));
    L16:
        if (Log.isLoggable("PreFillRunner", 3) == false) goto L4;
        Log.d("PreFillRunner", "allocated [" + r4.c() + "x" + r4.b() + "] " + r4.a() + " size: " + r6);
        goto L4
    L14:
        this.f24962a.c(r5);
        goto L16
    L10:
        r5 = Bitmap.createBitmap(r4.c(), r4.b(), r4.a());
    L19:
        if (this.f24969h == false) goto L21;
        return false;
    L21:
        if (this.f24964c.a() == true) goto L32;
        return true;
    L32:
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (a() == false) goto L6;
        this.f24967f.postDelayed(this, c());
        return;
    }
}
