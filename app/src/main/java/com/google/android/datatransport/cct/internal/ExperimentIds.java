package com.google.android.datatransport.cct.internal;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class ExperimentIds {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        public abstract ExperimentIds a();

        public abstract Builder b(byte[] r3);

        public abstract Builder c(byte[] r3);
    }

    public ExperimentIds() {
    }

    public static Builder a() {
        return new AutoValue_ExperimentIds.Builder();
    }

    public abstract byte[] b();

    public abstract byte[] c();
}
