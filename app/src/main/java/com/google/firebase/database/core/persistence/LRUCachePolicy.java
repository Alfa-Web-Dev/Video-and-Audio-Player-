package com.google.firebase.database.core.persistence;

/* JADX INFO: loaded from: classes4.dex */
public class LRUCachePolicy implements CachePolicy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f43459a;

    public LRUCachePolicy(long r3) {
        this.f43459a = r3;
    }

    @Override // com.google.firebase.database.core.persistence.CachePolicy
    public boolean a(long r3, long r5) {
        if (r3 <= this.f43459a) goto L5;
        return true;
    L5:
        if (r5 > 1000) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // com.google.firebase.database.core.persistence.CachePolicy
    public float b() {
        return 0.2f;
    }

    @Override // com.google.firebase.database.core.persistence.CachePolicy
    public long c() {
        return 1000;
    }

    @Override // com.google.firebase.database.core.persistence.CachePolicy
    public boolean d(long r3) {
        if (r3 <= 1000) goto L6;
        return true;
    L6:
        return false;
    }
}
