package com.bumptech.glide.load.engine.bitmap_recycle;

import android.util.Log;
import com.bumptech.glide.util.Preconditions;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public final class LruArrayPool implements ArrayPool {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final GroupedLinkedMap f24857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KeyPool f24858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f24859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f24860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f24861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f24862f;

    private static final class Key implements Poolable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final KeyPool f24863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f24864b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Class f24865c;

        Key(KeyPool r3) {
            this.f24863a = r3;
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.Poolable
        public void a() {
            this.f24863a.c(this);
        }

        void b(int r3, Class r4) {
            this.f24864b = r3;
            this.f24865c = r4;
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof Key) == false) goto L10;
            Key r5 = (Key) r4;
            if (this.f24864b != r5.f24864b) goto L10;
            if (this.f24865c != r5.f24865c) goto L10;
            return true;
        L10:
            return false;
        }

        public int hashCode() {
            int r3 = this.f24864b * 31;
            Class r4 = this.f24865c;
            if (r4 == null) goto L5;
            int r5 = r4.hashCode();
        L7:
            return r3 + r5;
        L5:
            r5 = 0;
            goto L7
        }

        public String toString() {
            return "Key{size=" + this.f24864b + "array=" + this.f24865c + '}';
        }
    }

    private static final class KeyPool extends BaseKeyPool<Key> {
        KeyPool() {
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.BaseKeyPool
        protected /* bridge */ /* synthetic */ Poolable a() {
            return d();
        }

        protected Key d() {
            return new Key(this);
        }

        Key e(int r3, Class r4) {
            Key r5 = (Key) b();
            r5.b(r3, r4);
            return r5;
        }
    }

    public LruArrayPool(int r3) {
        this.f24857a = new GroupedLinkedMap();
        this.f24858b = new KeyPool();
        this.f24859c = new HashMap();
        this.f24860d = new HashMap();
        this.f24861e = r3;
    }

    private void e(int r4, Class r5) {
        NavigableMap r6 = l(r5);
        Integer r3 = (Integer) r6.get(Integer.valueOf(r4));
        if (r3 == null) goto L11;
        if (r3.intValue() != 1) goto L8;
        r6.remove(Integer.valueOf(r4));
        return;
    L8:
        r6.put(Integer.valueOf(r4), Integer.valueOf(r3.intValue() - 1));
        return;
    L11:
        throw new NullPointerException("Tried to decrement empty size, size: " + r4 + ", this: " + this);
    }

    private void f() {
        g(this.f24861e);
    }

    private void g(int r6) {
    L3:
        if (this.f24862f <= r6) goto L7;
        Object r3 = this.f24857a.f();
        Preconditions.d(r3);
        ArrayAdapterInterface r4 = h(r3);
        this.f24862f -= r4.a(r3) * r4.b();
        e(r4.a(r3), r3.getClass());
        if (Log.isLoggable(r4.getTag(), 2) == false) goto L3;
        Log.v(r4.getTag(), "evicted: " + r4.a(r3));
        goto L3
    }

    private ArrayAdapterInterface h(Object r3) {
        return i(r3.getClass());
    }

    private ArrayAdapterInterface i(Class r4) {
        ArrayAdapterInterface r3 = (ArrayAdapterInterface) this.f24860d.get(r4);
        if (r3 == null) goto L5;
        return r3;
    L5:
        if (r4.equals(int[].class) == false) goto L8;
        ArrayAdapterInterface r5 = new IntegerArrayAdapter();
    L10:
        this.f24860d.put(r4, r5);
        return r5;
    L8:
        if (r4.equals(byte[].class) == false) goto L13;
        r5 = new ByteArrayAdapter();
        goto L10
    L13:
        throw new IllegalArgumentException("No array pool found for: " + r4.getSimpleName());
    }

    private Object j(Key r3) {
        return this.f24857a.a(r3);
    }

    private Object k(Key r6, Class r7) {
        ArrayAdapterInterface r3 = i(r7);
        Object r4 = j(r6);
        if (r4 == null) goto L5;
        this.f24862f -= r3.a(r4) * r3.b();
        e(r3.a(r4), r7);
    L5:
        if (r4 == null) goto L7;
        return r4;
    L7:
        if (Log.isLoggable(r3.getTag(), 2) == false) goto L10;
        Log.v(r3.getTag(), "Allocated " + r6.f24864b + " bytes");
    L10:
        return r3.newArray(r6.f24864b);
    }

    private NavigableMap l(Class r3) {
        NavigableMap r4 = (NavigableMap) this.f24859c.get(r3);
        if (r4 != null) goto L6;
        TreeMap r5 = new TreeMap();
        this.f24859c.put(r3, r5);
        return r5;
    L6:
        return r4;
    }

    private boolean m() {
        int r3 = this.f24862f;
        if (r3 != 0) goto L5;
        return true;
    L5:
        if ((this.f24861e / r3) >= 2) goto L11;
        return false;
    L11:
        return true;
    }

    private boolean n(int r3) {
        if (r3 > (this.f24861e / 2)) goto L6;
        return true;
    L6:
        return false;
    }

    private boolean o(int r3, Integer r4) {
        if (r4 != null) goto L4;
        return false;
    L4:
        if (m() == false) goto L6;
        return true;
    L6:
        if (r4.intValue() > (r3 * 8)) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    public synchronized void a(int r3) {
        monitor-enter(this);
        if (r3 < 40) goto L9;
        b();     // Catch: Throwable -> L6
    L17:
    L13:
        monitor-exit(this);
        return;
    L9:
        if (r3 < 20) goto L11;
    L12:
        g(this.f24861e / 2);     // Catch: Throwable -> L6
        goto L17
    L11:
        if (r3 != 15) goto L13;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    public synchronized void b() {
        monitor-enter(this);
        g(0);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    public synchronized Object c(int r3, Class r4) {
        monitor-enter(this);
        Integer r5 = (Integer) l(r4).ceilingKey(Integer.valueOf(r3));     // Catch: Throwable -> L6
        if (o(r3, r5) == false) goto L8;
        Key r6 = this.f24858b.e(r5.intValue(), r4);     // Catch: Throwable -> L6
    L9:
        Object r7 = k(r6, r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r7;
    L8:
        r6 = this.f24858b.e(r3, r4);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    public synchronized Object d(int r3, Class r4) {
        monitor-enter(this);
        Object r5 = k(this.f24858b.e(r3, r4), r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r5;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    public synchronized void put(Object r5) {
        monitor-enter(this);
        Class<?> r3 = r5.getClass();     // Catch: Throwable -> L14
        ArrayAdapterInterface r4 = i(r3);     // Catch: Throwable -> L14
        int r6 = r4.a(r5);     // Catch: Throwable -> L14
        int r7 = r4.b() * r6;     // Catch: Throwable -> L14
        if (n(r7) == true) goto L7;
        monitor-exit(this);
        return;
    L7:
        Key r8 = this.f24858b.e(r6, r3);     // Catch: Throwable -> L14
        this.f24857a.d(r8, r5);     // Catch: Throwable -> L14
        NavigableMap r9 = l(r3);     // Catch: Throwable -> L14
        Integer r10 = (Integer) r9.get(Integer.valueOf(r8.f24864b));     // Catch: Throwable -> L14
        Integer r11 = Integer.valueOf(r8.f24864b);     // Catch: Throwable -> L14
        int r12 = 1;
        if (r10 == null) goto L11;
        r12 = 1 + r10.intValue();     // Catch: Throwable -> L14
    L11:
        r9.put(r11, Integer.valueOf(r12));     // Catch: Throwable -> L14
        this.f24862f += r7;     // Catch: Throwable -> L14
        f();     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L14:
        th = move-exception;
        throw th;
    }
}
