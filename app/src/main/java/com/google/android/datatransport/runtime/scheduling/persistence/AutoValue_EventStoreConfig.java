package com.google.android.datatransport.runtime.scheduling.persistence;

/* JADX INFO: loaded from: classes3.dex */
final class AutoValue_EventStoreConfig extends EventStoreConfig {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f33295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f33296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f33297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f33298e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f33299f;

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.scheduling.persistence.AutoValue_EventStoreConfig$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends EventStoreConfig.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f33300a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f33301b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f33302c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f33303d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f33304e;

        Builder() {
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder
        EventStoreConfig a() {
            String r3 = "";
            if (this.f33300a != null) goto L6;
            r3 = " maxStorageSizeInBytes";
        L6:
            if (this.f33301b != null) goto L9;
            r3 = r3 + " loadBatchSize";
        L9:
            if (this.f33302c != null) goto L12;
            r3 = r3 + " criticalSectionEnterTimeoutMs";
        L12:
            if (this.f33303d != null) goto L15;
            r3 = r3 + " eventCleanUpAge";
        L15:
            if (this.f33304e != null) goto L18;
            r3 = r3 + " maxBlobByteSizePerRow";
        L18:
            if (r3.isEmpty() == false) goto L22;
            return new AutoValue_EventStoreConfig(this.f33300a.longValue(), this.f33301b.intValue(), this.f33302c.intValue(), this.f33303d.longValue(), this.f33304e.intValue(), null);
        L22:
            throw new IllegalStateException("Missing required properties:" + r3);
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder
        EventStoreConfig.Builder b(int r3) {
            this.f33302c = Integer.valueOf(r3);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder
        EventStoreConfig.Builder c(long r3) {
            this.f33303d = Long.valueOf(r3);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder
        EventStoreConfig.Builder d(int r3) {
            this.f33301b = Integer.valueOf(r3);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder
        EventStoreConfig.Builder e(int r3) {
            this.f33304e = Integer.valueOf(r3);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder
        EventStoreConfig.Builder f(long r3) {
            this.f33300a = Long.valueOf(r3);
            return this;
        }
    }

    /* synthetic */ AutoValue_EventStoreConfig(long r3, int r4, int r5, long r6, int r7, AnonymousClass1 r8) {
        this(r3, r4, r5, r6, r7);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig
    int b() {
        return this.f33297d;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig
    long c() {
        return this.f33298e;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig
    int d() {
        return this.f33296c;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig
    int e() {
        return this.f33299f;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof EventStoreConfig) == false) goto L18;
        EventStoreConfig r9 = (EventStoreConfig) r8;
        if (this.f33295b != r9.f()) goto L18;
        if (this.f33296c != r9.d()) goto L18;
        if (this.f33297d != r9.b()) goto L18;
        if (this.f33298e != r9.c()) goto L18;
        if (this.f33299f != r9.e()) goto L18;
        return true;
    L18:
        return false;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig
    long f() {
        return this.f33295b;
    }

    public int hashCode() {
        long r3 = this.f33295b;
        int r4 = (((((((int) (r3 ^ (r3 >>> 32))) ^ 1000003) * 1000003) ^ this.f33296c) * 1000003) ^ this.f33297d) * 1000003;
        long r5 = this.f33298e;
        return ((r4 ^ ((int) ((r5 >>> 32) ^ r5))) * 1000003) ^ this.f33299f;
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f33295b + ", loadBatchSize=" + this.f33296c + ", criticalSectionEnterTimeoutMs=" + this.f33297d + ", eventCleanUpAge=" + this.f33298e + ", maxBlobByteSizePerRow=" + this.f33299f + "}";
    }

    private AutoValue_EventStoreConfig(long r3, int r4, int r5, long r6, int r7) {
        this.f33295b = r3;
        this.f33296c = r4;
        this.f33297d = r5;
        this.f33298e = r6;
        this.f33299f = r7;
    }
}
