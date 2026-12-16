package com.google.android.datatransport.runtime;

import com.google.auto.value.AutoValue;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class EventInternal {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        public final Builder a(String r3, int r4) {
            e().put(r3, String.valueOf(r4));
            return this;
        }

        public final Builder b(String r3, long r4) {
            e().put(r3, String.valueOf(r4));
            return this;
        }

        public final Builder c(String r3, String r4) {
            e().put(r3, r4);
            return this;
        }

        public abstract EventInternal d();

        protected abstract Map e();

        protected abstract Builder f(Map r3);

        public abstract Builder g(Integer r3);

        public abstract Builder h(EncodedPayload r3);

        public abstract Builder i(long r3);

        public abstract Builder j(byte[] r3);

        public abstract Builder k(byte[] r3);

        public abstract Builder l(Integer r3);

        public abstract Builder m(String r3);

        public abstract Builder n(String r3);

        public abstract Builder o(long r3);
    }

    public EventInternal() {
    }

    public static Builder a() {
        return new AutoValue_EventInternal.Builder().f(new HashMap());
    }

    public final String b(String r3) {
        String r4 = (String) c().get(r3);
        if (r4 != null) goto L6;
        return "";
    L6:
        return r4;
    }

    protected abstract Map c();

    public abstract Integer d();

    public abstract EncodedPayload e();

    public abstract long f();

    public abstract byte[] g();

    public abstract byte[] h();

    public final int i(String r3) {
        String r4 = (String) c().get(r3);
        if (r4 != null) goto L7;
        return 0;
    L7:
        return Integer.valueOf(r4).intValue();
    }

    public final long j(String r3) {
        String r4 = (String) c().get(r3);
        if (r4 != null) goto L7;
        return 0;
    L7:
        return Long.valueOf(r4).longValue();
    }

    public final Map k() {
        return Collections.unmodifiableMap(c());
    }

    public abstract Integer l();

    public abstract String m();

    public abstract String n();

    public abstract long o();

    public Builder p() {
        return new AutoValue_EventInternal.Builder().n(n()).g(d()).l(l()).m(m()).j(g()).k(h()).h(e()).i(f()).o(o()).f(new HashMap(c()));
    }
}
