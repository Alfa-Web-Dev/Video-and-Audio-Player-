package com.google.common.cache;

import com.google.common.annotations.GwtIncompatible;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public abstract class ForwardingLoadingCache<K, V> extends ForwardingCache<K, V> implements LoadingCache<K, V> {

    public static abstract class SimpleForwardingLoadingCache<K, V> extends ForwardingLoadingCache<K, V> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final LoadingCache f35909c;

        @Override // com.google.common.cache.ForwardingLoadingCache, com.google.common.cache.ForwardingCache
        protected /* bridge */ /* synthetic */ Cache Y0() {
            return Z0();
        }

        @Override // com.google.common.cache.ForwardingLoadingCache
        protected final LoadingCache Z0() {
            return this.f35909c;
        }

        @Override // com.google.common.cache.ForwardingLoadingCache, com.google.common.cache.ForwardingCache, com.google.common.collect.ForwardingObject
        protected /* bridge */ /* synthetic */ Object delegate() {
            return Z0();
        }
    }

    @Override // com.google.common.cache.ForwardingCache
    protected /* bridge */ /* synthetic */ Cache Y0() {
        return Z0();
    }

    protected abstract LoadingCache Z0();

    @Override // com.google.common.cache.LoadingCache, com.google.common.base.Function
    public Object apply(Object r3) {
        return Z0().apply(r3);
    }

    @Override // com.google.common.cache.ForwardingCache, com.google.common.collect.ForwardingObject
    protected /* bridge */ /* synthetic */ Object delegate() {
        return Z0();
    }
}
