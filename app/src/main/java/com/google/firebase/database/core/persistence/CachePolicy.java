package com.google.firebase.database.core.persistence;

/* JADX INFO: loaded from: classes4.dex */
public interface CachePolicy {

    /* JADX INFO: renamed from: com.google.firebase.database.core.persistence.CachePolicy$1, reason: invalid class name */
    class AnonymousClass1 implements CachePolicy {
        @Override // com.google.firebase.database.core.persistence.CachePolicy
        public boolean a(long r3, long r4) {
            return false;
        }

        @Override // com.google.firebase.database.core.persistence.CachePolicy
        public float b() {
            return 0.0f;
        }

        @Override // com.google.firebase.database.core.persistence.CachePolicy
        public long c() {
            return Long.MAX_VALUE;
        }

        @Override // com.google.firebase.database.core.persistence.CachePolicy
        public boolean d(long r3) {
            return false;
        }
    }

    boolean a(long r3, long r4);

    float b();

    long c();

    boolean d(long r3);
}
