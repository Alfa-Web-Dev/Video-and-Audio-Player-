package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public abstract class AbstractCache<K, V> implements Cache<K, V> {

    public static final class SimpleStatsCounter implements StatsCounter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final LongAddable f35847a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final LongAddable f35848b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final LongAddable f35849c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final LongAddable f35850d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final LongAddable f35851e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final LongAddable f35852f;

        public SimpleStatsCounter() {
            this.f35847a = LongAddables.a();
            this.f35848b = LongAddables.a();
            this.f35849c = LongAddables.a();
            this.f35850d = LongAddables.a();
            this.f35851e = LongAddables.a();
            this.f35852f = LongAddables.a();
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        public void a(int r4) {
            this.f35847a.add(r4);
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        public void b() {
            this.f35852f.d();
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        public void c(long r3) {
            this.f35849c.d();
            this.f35851e.add(r3);
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        public void d(int r4) {
            this.f35848b.add(r4);
        }

        @Override // com.google.common.cache.AbstractCache.StatsCounter
        public void e(long r3) {
            this.f35850d.d();
            this.f35851e.add(r3);
        }
    }

    public interface StatsCounter {
        void a(int r3);

        void b();

        void c(long r3);

        void d(int r3);

        void e(long r3);
    }
}
