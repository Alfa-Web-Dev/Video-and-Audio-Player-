package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.Util;

/* JADX INFO: loaded from: classes2.dex */
class AttributeStrategy implements LruPoolStrategy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KeyPool f24844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final GroupedLinkedMap f24845b;

    @VisibleForTesting
    static class Key implements Poolable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final KeyPool f24846a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f24847b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f24848c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Bitmap.Config f24849d;

        public Key(KeyPool r3) {
            this.f24846a = r3;
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.Poolable
        public void a() {
            this.f24846a.c(this);
        }

        public void b(int r3, int r4, Bitmap.Config r5) {
            this.f24847b = r3;
            this.f24848c = r4;
            this.f24849d = r5;
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof Key) == false) goto L12;
            Key r5 = (Key) r4;
            if (this.f24847b != r5.f24847b) goto L12;
            if (this.f24848c != r5.f24848c) goto L12;
            if (this.f24849d != r5.f24849d) goto L12;
            return true;
        L12:
            return false;
        }

        public int hashCode() {
            int r3 = ((this.f24847b * 31) + this.f24848c) * 31;
            Bitmap.Config r4 = this.f24849d;
            if (r4 == null) goto L5;
            int r5 = r4.hashCode();
        L7:
            return r3 + r5;
        L5:
            r5 = 0;
            goto L7
        }

        public String toString() {
            return AttributeStrategy.f(this.f24847b, this.f24848c, this.f24849d);
        }
    }

    @VisibleForTesting
    static class KeyPool extends BaseKeyPool<Key> {
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.BaseKeyPool
        protected /* bridge */ /* synthetic */ Poolable a() {
            return d();
        }

        protected Key d() {
            return new Key(this);
        }

        Key e(int r3, int r4, Bitmap.Config r5) {
            Key r6 = (Key) b();
            r6.b(r3, r4, r5);
            return r6;
        }
    }

    static String f(int r3, int r4, Bitmap.Config r5) {
        return "[" + r3 + "x" + r4 + "], " + r5;
    }

    private static String g(Bitmap r3) {
        return f(r3.getWidth(), r3.getHeight(), r3.getConfig());
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public String a(int r3, int r4, Bitmap.Config r5) {
        return f(r3, r4, r5);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public int b(Bitmap r3) {
        return Util.i(r3);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public void c(Bitmap r5) {
        Key r3 = this.f24844a.e(r5.getWidth(), r5.getHeight(), r5.getConfig());
        this.f24845b.d(r3, r5);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public Bitmap d(int r3, int r4, Bitmap.Config r5) {
        Key r6 = this.f24844a.e(r3, r4, r5);
        return (Bitmap) this.f24845b.a(r6);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public String e(Bitmap r3) {
        return g(r3);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public Bitmap removeLast() {
        return (Bitmap) this.f24845b.f();
    }

    public String toString() {
        return "AttributeStrategy:\n  " + this.f24845b;
    }
}
