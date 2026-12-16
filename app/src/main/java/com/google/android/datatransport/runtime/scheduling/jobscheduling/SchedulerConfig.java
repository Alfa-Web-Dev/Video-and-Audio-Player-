package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobInfo;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.auto.value.AutoValue;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class SchedulerConfig {

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Clock f33234a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map f33235b;

        public Builder() {
            this.f33235b = new HashMap();
        }

        public Builder a(Priority r3, ConfigValue r4) {
            this.f33235b.put(r3, r4);
            return this;
        }

        public SchedulerConfig b() {
            if (this.f33234a == null) goto L11;
            if (this.f33235b.keySet().size() < Priority.values().length) goto L9;
            Map r3 = this.f33235b;
            this.f33235b = new HashMap();
            return SchedulerConfig.d(this.f33234a, r3);
        L9:
            throw new IllegalStateException("Not all priorities have been configured");
        L11:
            throw new NullPointerException("missing required property: clock");
        }

        public Builder c(Clock r3) {
            this.f33234a = r3;
            return this;
        }
    }

    @AutoValue
    public static abstract class ConfigValue {

        @AutoValue.Builder
        public static abstract class Builder {
            public Builder() {
            }

            public abstract ConfigValue a();

            public abstract Builder b(long r3);

            public abstract Builder c(Set r3);

            public abstract Builder d(long r3);
        }

        public ConfigValue() {
        }

        public static Builder a() {
            return new AutoValue_SchedulerConfig_ConfigValue.Builder().c(Collections.EMPTY_SET);
        }

        abstract long b();

        abstract Set c();

        abstract long d();
    }

    public static final enum Flag extends Enum<Flag> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Flag f33236a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Flag f33237b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Flag f33238c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ Flag[] f33239d = null;

        static {
            Flag r3 = new Flag("NETWORK_UNMETERED", 0);
            f33236a = r3;
            Flag r4 = new Flag("DEVICE_IDLE", 1);
            f33237b = r4;
            Flag r5 = new Flag("DEVICE_CHARGING", 2);
            f33238c = r5;
            f33239d = new Flag[]{r3, r4, r5};
        }

        private Flag(String r3, int r4) {
            super(r3, r4);
        }

        public static Flag valueOf(String r3) {
            return (Flag) Enum.valueOf(Flag.class, r3);
        }

        public static Flag[] values() {
            return (Flag[]) f33239d.clone();
        }
    }

    public SchedulerConfig() {
    }

    private long a(int r7, long r8) {
        int r9 = r7 - 1;
        if (r8 <= 1) goto L5;
        long r3 = r8;
    L7:
        return (long) ((Math.pow(3.0d, r9) * r8) * Math.max(1.0d, Math.log(10000.0d) / Math.log(r3 * ((long) r9))));
    L5:
        r3 = 2;
        goto L7
    }

    public static Builder b() {
        return new Builder();
    }

    static SchedulerConfig d(Clock r3, Map r4) {
        return new AutoValue_SchedulerConfig(r3, r4);
    }

    public static SchedulerConfig f(Clock r7) {
        return b().a(Priority.f32813a, ConfigValue.a().b(30000).d(86400000).a()).a(Priority.f32815c, ConfigValue.a().b(1000).d(86400000).a()).a(Priority.f32814b, ConfigValue.a().b(86400000).d(86400000).c(i(new Flag[]{Flag.f33237b})).a()).c(r7).b();
    }

    private static Set i(Object... r3) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(r3)));
    }

    private void j(JobInfo.Builder r3, Set r4) {
        if (r4.contains(Flag.f33236a) == false) goto L5;
        r3.setRequiredNetworkType(2);
    L7:
        if (r4.contains(Flag.f33238c) == false) goto L10;
        r3.setRequiresCharging(true);
    L10:
        if (r4.contains(Flag.f33237b) == false) goto L13;
        r3.setRequiresDeviceIdle(true);
        return;
    L13:
        return;
    L5:
        r3.setRequiredNetworkType(1);
        goto L7
    }

    public JobInfo.Builder c(JobInfo.Builder r3, Priority r4, long r5, int r6) {
        r3.setMinimumLatency(g(r4, r5, r6));
        j(r3, ((ConfigValue) h().get(r4)).c());
        return r3;
    }

    abstract Clock e();

    public long g(Priority r3, long r4, int r6) {
        long r5 = r4 - e().a();
        ConfigValue r7 = (ConfigValue) h().get(r3);
        return Math.min(Math.max(a(r6, r7.b()), r5), r7.d());
    }

    abstract Map h();
}
