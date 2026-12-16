package com.google.android.datatransport.cct.internal;

import com.google.auto.value.AutoValue;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class LogRequest {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        public abstract LogRequest a();

        public abstract Builder b(ClientInfo r3);

        public abstract Builder c(List r3);

        abstract Builder d(Integer r3);

        abstract Builder e(String r3);

        public abstract Builder f(QosTier r3);

        public abstract Builder g(long r3);

        public abstract Builder h(long r3);

        public Builder i(int r3) {
            return d(Integer.valueOf(r3));
        }

        public Builder j(String r3) {
            return e(r3);
        }
    }

    public LogRequest() {
    }

    public static Builder a() {
        return new AutoValue_LogRequest.Builder();
    }

    public abstract ClientInfo b();

    public abstract List c();

    public abstract Integer d();

    public abstract String e();

    public abstract QosTier f();

    public abstract long g();

    public abstract long h();
}
