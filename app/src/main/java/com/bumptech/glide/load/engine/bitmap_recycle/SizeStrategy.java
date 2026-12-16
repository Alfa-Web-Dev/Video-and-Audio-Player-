package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.Util;
import java.util.NavigableMap;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(19)
final class SizeStrategy implements LruPoolStrategy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KeyPool f24890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final GroupedLinkedMap f24891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final NavigableMap f24892c;

    @VisibleForTesting
    static final class Key implements Poolable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final KeyPool f24893a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f24894b;

        Key(KeyPool r3) {
            this.f24893a = r3;
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.Poolable
        public void a() {
            this.f24893a.c(this);
        }

        public void b(int r3) {
            this.f24894b = r3;
        }

        public boolean equals(Object r3) {
            if ((r3 instanceof Key) == true) goto L5;
        L8:
            return false;
        L5:
            if (this.f24894b != ((Key) r3).f24894b) goto L8;
            return true;
        }

        public int hashCode() {
            return this.f24894b;
        }

        public String toString() {
            return SizeStrategy.g(this.f24894b);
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

        public Key e(int r3) {
            Key r4 = (Key) super.b();
            r4.b(r3);
            return r4;
        }
    }

    private void f(Integer r4) {
        Integer r3 = (Integer) this.f24892c.get(r4);
        if (r3.intValue() != 1) goto L6;
        this.f24892c.remove(r4);
        return;
    L6:
        this.f24892c.put(r4, Integer.valueOf(r3.intValue() - 1));
    }

    static String g(int r3) {
        return "[" + r3 + "]";
    }

    private static String h(Bitmap r3) {
        return g(Util.i(r3));
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public String a(int r3, int r4, Bitmap.Config r5) {
        return g(Util.h(r3, r4, r5));
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public int b(Bitmap r3) {
        return Util.i(r3);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public void c(Bitmap r4) {
        int r3 = Util.i(r4);
        Key r5 = this.f24890a.e(r3);
        this.f24891b.d(r5, r4);
        Integer r6 = (Integer) this.f24892c.get(Integer.valueOf(r5.f24894b));
        NavigableMap r7 = this.f24892c;
        Integer r8 = Integer.valueOf(r5.f24894b);
        int r9 = 1;
        if (r6 == null) goto L6;
        r9 = 1 + r6.intValue();
    L6:
        r7.put(r8, Integer.valueOf(r9));
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public Bitmap d(int r5, int r6, Bitmap.Config r7) {
        int r3 = Util.h(r5, r6, r7);
        Key r4 = this.f24890a.e(r3);
        Integer r8 = (Integer) this.f24892c.ceilingKey(Integer.valueOf(r3));
        if (r8 != null) goto L5;
    L9:
        Bitmap r9 = (Bitmap) this.f24891b.a(r4);
        if (r9 == null) goto L12;
        r9.reconfigure(r5, r6, r7);
        f(r8);
    L12:
        return r9;
    L5:
        if (r8.intValue() == r3) goto L9;
        if (r8.intValue() > (r3 * 8)) goto L9;
        this.f24890a.c(r4);
        r4 = this.f24890a.e(r8.intValue());
        goto L9
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public String e(Bitmap r3) {
        return h(r3);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public Bitmap removeLast() {
        Bitmap r3 = (Bitmap) this.f24891b.f();
        if (r3 == null) goto L5;
        f(Integer.valueOf(Util.i(r3)));
    L5:
        return r3;
    }

    public String toString() {
        return "SizeStrategy:\n  " + this.f24891b + "\n  SortedSizes" + this.f24892c;
    }
}
