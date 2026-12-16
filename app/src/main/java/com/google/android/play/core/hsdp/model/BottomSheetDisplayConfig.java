package com.google.android.play.core.hsdp.model;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public abstract class BottomSheetDisplayConfig {

    @Keep
    public static abstract class Builder {
        public Builder() {
        }

        @NonNull
        public abstract BottomSheetDisplayConfig build();
    }

    public BottomSheetDisplayConfig() {
    }

    @NonNull
    public static Builder builder() {
        return new zza();
    }
}
