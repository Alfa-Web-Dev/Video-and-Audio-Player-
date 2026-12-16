package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class AutoValue_SchedulerConfig_ConfigValue extends SchedulerConfig.ConfigValue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f33225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f33226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f33227c;

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.scheduling.jobscheduling.AutoValue_SchedulerConfig_ConfigValue$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends SchedulerConfig.ConfigValue.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f33228a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f33229b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set f33230c;

        Builder() {
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.Builder
        public SchedulerConfig.ConfigValue a() {
            String r3 = "";
            if (this.f33228a != null) goto L6;
            r3 = " delta";
        L6:
            if (this.f33229b != null) goto L9;
            r3 = r3 + " maxAllowedDelay";
        L9:
            if (this.f33230c != null) goto L12;
            r3 = r3 + " flags";
        L12:
            if (r3.isEmpty() == false) goto L16;
            return new AutoValue_SchedulerConfig_ConfigValue(this.f33228a.longValue(), this.f33229b.longValue(), this.f33230c, null);
        L16:
            throw new IllegalStateException("Missing required properties:" + r3);
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.Builder
        public SchedulerConfig.ConfigValue.Builder b(long r3) {
            this.f33228a = Long.valueOf(r3);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.Builder
        public SchedulerConfig.ConfigValue.Builder c(Set r3) {
            if (r3 == null) goto L6;
            this.f33230c = r3;
            return this;
        L6:
            throw new NullPointerException("Null flags");
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.Builder
        public SchedulerConfig.ConfigValue.Builder d(long r3) {
            this.f33229b = Long.valueOf(r3);
            return this;
        }
    }

    /* synthetic */ AutoValue_SchedulerConfig_ConfigValue(long r3, long r4, Set r5, AnonymousClass1 r6) {
        this(r3, r4, r5);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue
    long b() {
        return this.f33225a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue
    Set c() {
        return this.f33227c;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue
    long d() {
        return this.f33226b;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof SchedulerConfig.ConfigValue) == false) goto L14;
        SchedulerConfig.ConfigValue r9 = (SchedulerConfig.ConfigValue) r8;
        if (this.f33225a != r9.b()) goto L14;
        if (this.f33226b != r9.d()) goto L14;
        if (this.f33227c.equals(r9.c()) == false) goto L14;
        return true;
    L14:
        return false;
    }

    public int hashCode() {
        long r3 = this.f33225a;
        int r4 = (((int) (r3 ^ (r3 >>> 32))) ^ 1000003) * 1000003;
        long r5 = this.f33226b;
        return ((r4 ^ ((int) ((r5 >>> 32) ^ r5))) * 1000003) ^ this.f33227c.hashCode();
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f33225a + ", maxAllowedDelay=" + this.f33226b + ", flags=" + this.f33227c + "}";
    }

    private AutoValue_SchedulerConfig_ConfigValue(long r3, long r4, Set r5) {
        this.f33225a = r3;
        this.f33226b = r4;
        this.f33227c = r5;
    }
}
