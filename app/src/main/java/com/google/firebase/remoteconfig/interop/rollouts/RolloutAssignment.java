package com.google.firebase.remoteconfig.interop.rollouts;

import com.google.auto.value.AutoValue;
import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.encoders.json.JsonDataEncoderBuilder;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
@Encodable
public abstract class RolloutAssignment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DataEncoder f44684a = null;

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        public abstract RolloutAssignment a();

        public abstract Builder b(String r3);

        public abstract Builder c(String r3);

        public abstract Builder d(String r3);

        public abstract Builder e(long r3);

        public abstract Builder f(String r3);
    }

    static {
        f44684a = new JsonDataEncoderBuilder().i(AutoRolloutAssignmentEncoder.f44665a).h();
    }

    public RolloutAssignment() {
    }

    public static Builder a() {
        return new AutoValue_RolloutAssignment.Builder();
    }

    public abstract String b();

    public abstract String c();

    public abstract String d();

    public abstract long e();

    public abstract String f();
}
