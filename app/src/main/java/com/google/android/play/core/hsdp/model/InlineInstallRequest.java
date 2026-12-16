package com.google.android.play.core.hsdp.model;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public abstract class InlineInstallRequest {

    @Keep
    public static abstract class Builder {
        public Builder() {
        }

        @NonNull
        public abstract InlineInstallRequest build();

        @NonNull
        public abstract Builder setAutoTrigger(boolean r3);

        @NonNull
        public abstract Builder setDeepLinkContext(@Nullable DeepLinkContext r3);

        @NonNull
        public abstract Builder setDisplayConfig(@Nullable InlineInstallsDisplayConfig r3);

        @NonNull
        public abstract Builder setReferrer(@Nullable String r3);

        @NonNull
        public abstract Builder setTargetPackage(@NonNull String r3);
    }

    public InlineInstallRequest() {
    }

    @NonNull
    public static Builder builder() {
        zzm r3 = new zzm();
        r3.setAutoTrigger(false);
        return r3;
    }

    public abstract boolean autoTrigger();

    @Nullable
    public abstract DeepLinkContext deepLinkContext();

    @Nullable
    public abstract InlineInstallsDisplayConfig displayConfig();

    @Nullable
    public abstract String referrer();

    @NonNull
    public abstract String targetPackage();

    @NonNull
    public abstract Builder toBuilder();
}
