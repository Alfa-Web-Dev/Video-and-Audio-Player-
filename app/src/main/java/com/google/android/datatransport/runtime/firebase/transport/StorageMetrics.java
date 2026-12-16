package com.google.android.datatransport.runtime.firebase.transport;

/* JADX INFO: loaded from: classes3.dex */
public final class StorageMetrics {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final StorageMetrics f33192c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f33193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f33194b;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f33195a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f33196b;

        Builder() {
            this.f33195a = 0;
            this.f33196b = 0;
        }

        public StorageMetrics a() {
            return new StorageMetrics(this.f33195a, this.f33196b);
        }

        public Builder b(long r3) {
            this.f33195a = r3;
            return this;
        }

        public Builder c(long r3) {
            this.f33196b = r3;
            return this;
        }
    }

    static {
        f33192c = new Builder().a();
    }

    StorageMetrics(long r3, long r4) {
        this.f33193a = r3;
        this.f33194b = r4;
    }

    public static Builder c() {
        return new Builder();
    }

    public long a() {
        return this.f33193a;
    }

    public long b() {
        return this.f33194b;
    }
}
