package com.bumptech.glide.util.pool;

import android.util.Log;
import androidx.core.util.Pools;

/* JADX INFO: loaded from: classes2.dex */
public final class FactoryPools {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Resetter f25607a = null;

    public interface Factory<T> {
        Object create();
    }

    private static final class FactoryPool<T> implements Pools.Pool<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Factory f25608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Resetter f25609b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Pools.Pool f25610c;

        FactoryPool(Pools.Pool r3, Factory r4, Resetter r5) {
            this.f25610c = r3;
            this.f25608a = r4;
            this.f25609b = r5;
        }

        @Override // androidx.core.util.Pools.Pool
        public Object acquire() {
            Object r3 = this.f25610c.acquire();
            if (r3 != null) goto L8;
            r3 = this.f25608a.create();
            if (Log.isLoggable("FactoryPools", 2) == false) goto L8;
            Log.v("FactoryPools", "Created new " + r3.getClass());
        L8:
            if ((r3 instanceof Poolable) == false) goto L10;
            ((Poolable) r3).e().b(false);
        L10:
            return r3;
        }

        @Override // androidx.core.util.Pools.Pool
        public boolean release(Object r3) {
            if ((r3 instanceof Poolable) == false) goto L5;
            ((Poolable) r3).e().b(true);
        L5:
            this.f25609b.a(r3);
            return this.f25610c.release(r3);
        }
    }

    public interface Poolable {
        StateVerifier e();
    }

    public interface Resetter<T> {
        void a(Object r3);
    }

    static {
        f25607a = new AnonymousClass1();
    }

    private static Pools.Pool a(Pools.Pool r3, Factory r4) {
        return b(r3, r4, c());
    }

    private static Pools.Pool b(Pools.Pool r3, Factory r4, Resetter r5) {
        return new FactoryPool(r3, r4, r5);
    }

    private static Resetter c() {
        return f25607a;
    }

    public static Pools.Pool d(int r3, Factory r4) {
        return a(new Pools.SynchronizedPool(r3), r4);
    }

    public static Pools.Pool e() {
        return f(20);
    }

    public static Pools.Pool f(int r3) {
        return b(new Pools.SynchronizedPool(r3), new AnonymousClass2(), new AnonymousClass3());
    }
}
