package com.google.firebase.installations;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class InstallationTokenResult {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        public abstract InstallationTokenResult a();

        public abstract Builder b(String r3);

        public abstract Builder c(long r3);

        public abstract Builder d(long r3);
    }

    public InstallationTokenResult() {
    }

    public static Builder a() {
        return new AutoValue_InstallationTokenResult.Builder();
    }

    public abstract String b();

    public abstract long c();

    public abstract long d();
}
