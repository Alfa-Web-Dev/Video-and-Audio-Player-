package com.bumptech.glide.load.engine.cache;

import androidx.core.util.Pools;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.LruCache;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.StateVerifier;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public class SafeKeyGenerator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LruCache f24932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Pools.Pool f24933b;

    private static final class PoolableDigestContainer implements FactoryPools.Poolable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final MessageDigest f24935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final StateVerifier f24936b;

        PoolableDigestContainer(MessageDigest r3) {
            this.f24936b = StateVerifier.a();
            this.f24935a = r3;
        }

        @Override // com.bumptech.glide.util.pool.FactoryPools.Poolable
        public StateVerifier e() {
            return this.f24936b;
        }
    }

    public SafeKeyGenerator() {
        this.f24932a = new LruCache(1000);
        this.f24933b = FactoryPools.d(10, new AnonymousClass1(this));
    }

    private String a(Key r3) {
        PoolableDigestContainer r4 = (PoolableDigestContainer) Preconditions.d(this.f24933b.acquire());
        r3.b(r4.f24935a);     // Catch: Throwable -> L6
        String r5 = Util.y(r4.f24935a.digest());     // Catch: Throwable -> L6
        this.f24933b.release(r4);
        return r5;
    L6:
        th = move-exception;
        this.f24933b.release(r4);
        throw th;
    }

    public String b(Key r4) {
        LruCache r3 = this.f24932a;
        monitor-enter(r3);
        String r5 = (String) this.f24932a.h(r4);     // Catch: Throwable -> L16
        monitor-exit(r3);     // Catch: Throwable -> L16
        if (r5 != null) goto L8;
        r5 = a(r4);
    L8:
        LruCache r6 = this.f24932a;
        monitor-enter(r6);
        this.f24932a.k(r4, r5);     // Catch: Throwable -> L13
        monitor-exit(r6);     // Catch: Throwable -> L13
        return r5;
    L13:
        th = move-exception;
        throw th;
    L16:
        th = move-exception;
        throw th;
    }
}
