package com.google.android.datatransport.cct.internal;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class LogEvent {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        public abstract LogEvent a();

        public abstract Builder b(ComplianceData r3);

        public abstract Builder c(Integer r3);

        public abstract Builder d(long r3);

        public abstract Builder e(long r3);

        public abstract Builder f(ExperimentIds r3);

        public abstract Builder g(NetworkConnectionInfo r3);

        abstract Builder h(byte[] r3);

        abstract Builder i(String r3);

        public abstract Builder j(long r3);
    }

    public LogEvent() {
    }

    private static Builder a() {
        return new AutoValue_LogEvent.Builder();
    }

    public static Builder k(String r3) {
        return a().i(r3);
    }

    public static Builder l(byte[] r3) {
        return a().h(r3);
    }

    public abstract ComplianceData b();

    public abstract Integer c();

    public abstract long d();

    public abstract long e();

    public abstract ExperimentIds f();

    public abstract NetworkConnectionInfo g();

    public abstract byte[] h();

    public abstract String i();

    public abstract long j();
}
