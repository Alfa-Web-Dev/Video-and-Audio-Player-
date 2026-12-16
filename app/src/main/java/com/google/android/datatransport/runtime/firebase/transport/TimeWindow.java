package com.google.android.datatransport.runtime.firebase.transport;

/* JADX INFO: loaded from: classes3.dex */
public final class TimeWindow {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final TimeWindow f33197c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f33198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f33199b;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f33200a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f33201b;

        Builder() {
            this.f33200a = 0;
            this.f33201b = 0;
        }

        public TimeWindow a() {
            return new TimeWindow(this.f33200a, this.f33201b);
        }

        public Builder b(long r3) {
            this.f33201b = r3;
            return this;
        }

        public Builder c(long r3) {
            this.f33200a = r3;
            return this;
        }
    }

    static {
        f33197c = new Builder().a();
    }

    TimeWindow(long r3, long r4) {
        this.f33198a = r3;
        this.f33199b = r4;
    }

    public static Builder c() {
        return new Builder();
    }

    public long a() {
        return this.f33199b;
    }

    public long b() {
        return this.f33198a;
    }
}
