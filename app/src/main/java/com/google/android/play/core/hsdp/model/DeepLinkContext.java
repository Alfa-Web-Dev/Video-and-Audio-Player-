package com.google.android.play.core.hsdp.model;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public abstract class DeepLinkContext {

    @Keep
    public static abstract class Builder {
        public Builder() {
        }

        @NonNull
        public abstract DeepLinkContext build();

        @NonNull
        public abstract Builder setCallerAppContext(@Nullable CallerAppContext r3);

        @NonNull
        public abstract Builder setTargetAppContext(@Nullable TargetAppContext r3);
    }

    public DeepLinkContext() {
    }

    @NonNull
    public static Builder builder() {
        return new zzg();
    }

    @Nullable
    public abstract CallerAppContext callerAppContext();

    @Nullable
    public abstract TargetAppContext targetAppContext();
}
