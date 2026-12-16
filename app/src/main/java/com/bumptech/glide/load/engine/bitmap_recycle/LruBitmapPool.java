package com.bumptech.glide.load.engine.bitmap_recycle;

import ads_mobile_sdk.rh4;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class LruBitmapPool implements BitmapPool {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Bitmap.Config f24866k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LruPoolStrategy f24867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f24868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f24869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final BitmapTracker f24870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f24871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f24872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f24873g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f24874h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f24875i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f24876j;

    private interface BitmapTracker {
        void a(Bitmap r3);

        void b(Bitmap r3);
    }

    private static final class NullBitmapTracker implements BitmapTracker {
        NullBitmapTracker() {
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool.BitmapTracker
        public void a(Bitmap r3) {
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool.BitmapTracker
        public void b(Bitmap r3) {
        }
    }

    private static class ThrowingBitmapTracker implements BitmapTracker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set f24877a;

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool.BitmapTracker
        public void a(Bitmap r4) {
            if (this.f24877a.contains(r4) == true) goto L7;
            this.f24877a.add(r4);
            return;
        L7:
            throw new IllegalStateException("Can't add already added bitmap: " + r4 + " [" + r4.getWidth() + "x" + r4.getHeight() + "]");
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool.BitmapTracker
        public void b(Bitmap r3) {
            if (this.f24877a.contains(r3) == false) goto L7;
            this.f24877a.remove(r3);
            return;
        L7:
            throw new IllegalStateException("Cannot remove bitmap not in tracker");
        }
    }

    static {
        f24866k = Bitmap.Config.ARGB_8888;
    }

    LruBitmapPool(long r3, LruPoolStrategy r4, Set r5) {
        this.f24869c = r3;
        this.f24871e = r3;
        this.f24867a = r4;
        this.f24868b = r5;
        this.f24870d = new NullBitmapTracker();
    }

    private static void f(Bitmap.Config r3) {
        if (Build.VERSION.SDK_INT >= 26) goto L6;
        return;
    L6:
        if (r3 == rh4.a()) goto L9;
        return;
    L9:
        throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + r3 + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
    }

    private static Bitmap g(int r3, int r4, Bitmap.Config r5) {
        if (r5 != null) goto L6;
        r5 = f24866k;
    L6:
        return Bitmap.createBitmap(r3, r4, r5);
    }

    private void h() {
        if (Log.isLoggable("LruBitmapPool", 2) == false) goto L6;
        i();
        return;
    }

    private void i() {
        Log.v("LruBitmapPool", "Hits=" + this.f24873g + ", misses=" + this.f24874h + ", puts=" + this.f24875i + ", evictions=" + this.f24876j + ", currentSize=" + this.f24872f + ", maxSize=" + this.f24871e + "\nStrategy=" + this.f24867a);
    }

    private void j() {
        q(this.f24871e);
    }

    private static Set k() {
        HashSet r3 = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int r4 = Build.VERSION.SDK_INT;
        r3.add(null);
        if (r4 < 26) goto L6;
        r3.remove(rh4.a());
    L6:
        return Collections.unmodifiableSet(r3);
    }

    private static LruPoolStrategy l() {
        return new SizeConfigStrategy();
    }

    private synchronized Bitmap m(int r6, int r7, Bitmap.Config r8) {
        monitor-enter(this);
        f(r8);     // Catch: Throwable -> L12
        LruPoolStrategy r3 = this.f24867a;     // Catch: Throwable -> L12
        if (r8 == null) goto L6;
        Bitmap.Config r4 = r8;
    L7:
        Bitmap r5 = r3.d(r6, r7, r4);     // Catch: Throwable -> L12
        if (r5 == null) goto L10;
        this.f24873g++;     // Catch: Throwable -> L12
        this.f24872f -= (long) this.f24867a.b(r5);     // Catch: Throwable -> L12
        this.f24870d.b(r5);     // Catch: Throwable -> L12
        p(r5);     // Catch: Throwable -> L12
    L17:
        if (Log.isLoggable("LruBitmapPool", 2) == false) goto L19;
        Log.v("LruBitmapPool", "Get bitmap=" + this.f24867a.a(r6, r7, r8));     // Catch: Throwable -> L12
    L19:
        h();     // Catch: Throwable -> L12
        monitor-exit(this);
        return r5;
    L10:
        if (Log.isLoggable("LruBitmapPool", 3) == false) goto L14;
        Log.d("LruBitmapPool", "Missing bitmap=" + this.f24867a.a(r6, r7, r8));     // Catch: Throwable -> L12
    L14:
        this.f24874h++;     // Catch: Throwable -> L12
        goto L17
    L6:
        r4 = f24866k;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    private static void o(Bitmap r3) {
        r3.setPremultiplied(true);
    }

    private static void p(Bitmap r3) {
        r3.setHasAlpha(true);
        o(r3);
    }

    private synchronized void q(long r6) {
        monitor-enter(this);
    L24:
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.f24872f <= r6) goto L20;
        Bitmap r3 = this.f24867a.removeLast();     // Catch: Throwable -> L10
        if (r3 == null) goto L8;
        this.f24870d.b(r3);     // Catch: Throwable -> L10
        this.f24872f -= (long) this.f24867a.b(r3);     // Catch: Throwable -> L10
        this.f24876j++;     // Catch: Throwable -> L10
        if (Log.isLoggable("LruBitmapPool", 3) == false) goto L18;
        Log.d("LruBitmapPool", "Evicting bitmap=" + this.f24867a.e(r3));     // Catch: Throwable -> L10
    L18:
        h();     // Catch: Throwable -> L10
        r3.recycle();     // Catch: Throwable -> L10
        goto L24
    L8:
        if (Log.isLoggable("LruBitmapPool", 5) == false) goto L12;
        Log.w("LruBitmapPool", "Size mismatch, resetting");     // Catch: Throwable -> L10
        i();     // Catch: Throwable -> L10
    L12:
        this.f24872f = 0;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L20:
        monitor-exit(this);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public void a(int r5) {
        if (Log.isLoggable("LruBitmapPool", 3) == false) goto L6;
        Log.d("LruBitmapPool", "trimMemory, level=" + r5);
    L6:
        if (r5 < 40) goto L8;
    L17:
        b();
        return;
    L8:
        if (r5 >= 20) goto L17;
        if (r5 < 20) goto L12;
    L15:
        q(n() / 2);
        return;
    L12:
        if (r5 == 15) goto L15;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public void b() {
        if (Log.isLoggable("LruBitmapPool", 3) == false) goto L5;
        Log.d("LruBitmapPool", "clearMemory");
    L5:
        q(0);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public synchronized void c(Bitmap r7) {
        monitor-enter(this);
        if (r7 == null) goto L30;
        if (r7.isRecycled() == true) goto L28;
        if (r7.isMutable() == false) goto L22;
        if (this.f24867a.b(r7) > this.f24871e) goto L22;
        if (this.f24868b.contains(r7.getConfig()) == false) goto L22;
        int r3 = this.f24867a.b(r7);     // Catch: Throwable -> L16
        this.f24867a.c(r7);     // Catch: Throwable -> L16
        this.f24870d.a(r7);     // Catch: Throwable -> L16
        this.f24875i++;     // Catch: Throwable -> L16
        this.f24872f += (long) r3;     // Catch: Throwable -> L16
        if (Log.isLoggable("LruBitmapPool", 2) == false) goto L18;
        Log.v("LruBitmapPool", "Put bitmap in pool=" + this.f24867a.e(r7));     // Catch: Throwable -> L16
    L18:
        h();     // Catch: Throwable -> L16
        j();     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L22:
        if (Log.isLoggable("LruBitmapPool", 2) == false) goto L24;
        Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + this.f24867a.e(r7) + ", is mutable: " + r7.isMutable() + ", is allowed config: " + this.f24868b.contains(r7.getConfig()));     // Catch: Throwable -> L16
    L24:
        r7.recycle();     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L28:
        throw new IllegalStateException("Cannot pool recycled bitmap");     // Catch: Throwable -> L16
    L30:
        throw new NullPointerException("Bitmap must not be null");     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public Bitmap d(int r3, int r4, Bitmap.Config r5) {
        Bitmap r6 = m(r3, r4, r5);
        if (r6 == null) goto L7;
        r6.eraseColor(0);
        return r6;
    L7:
        return g(r3, r4, r5);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool
    public Bitmap e(int r3, int r4, Bitmap.Config r5) {
        Bitmap r6 = m(r3, r4, r5);
        if (r6 == null) goto L5;
        return r6;
    L5:
        return g(r3, r4, r5);
    }

    public long n() {
        return this.f24871e;
    }

    public LruBitmapPool(long r3) {
        this(r3, l(), k());
    }
}
