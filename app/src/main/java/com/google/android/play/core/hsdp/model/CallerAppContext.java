package com.google.android.play.core.hsdp.model;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public abstract class CallerAppContext {

    @Keep
    public static abstract class Builder {
        public Builder() {
        }

        @NonNull
        public abstract CallerAppContext build();
    }

    public CallerAppContext() {
    }

    @NonNull
    public static Builder builder() {
        return new zzd();
    }

    @NonNull
    public Map<String, String> toQueryParams() {
        return Collections.EMPTY_MAP;
    }
}
