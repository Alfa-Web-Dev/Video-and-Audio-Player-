package com.google.android.datatransport.runtime.firebase.transport;

/* JADX INFO: loaded from: classes3.dex */
public final class GlobalMetrics {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final GlobalMetrics f33170b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StorageMetrics f33171a;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private StorageMetrics f33172a;

        Builder() {
            this.f33172a = null;
        }

        public GlobalMetrics a() {
            return new GlobalMetrics(this.f33172a);
        }

        public Builder b(StorageMetrics r3) {
            this.f33172a = r3;
            return this;
        }
    }

    static {
        f33170b = new Builder().a();
    }

    GlobalMetrics(StorageMetrics r3) {
        this.f33171a = r3;
    }

    public static Builder b() {
        return new Builder();
    }

    public StorageMetrics a() {
        return this.f33171a;
    }
}
