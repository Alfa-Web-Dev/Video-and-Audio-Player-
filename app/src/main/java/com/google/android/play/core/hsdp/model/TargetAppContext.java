package com.google.android.play.core.hsdp.model;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public abstract class TargetAppContext {

    @Keep
    public static abstract class Builder {
        public Builder() {
        }

        @NonNull
        public abstract TargetAppContext build();
    }

    public TargetAppContext() {
    }

    @NonNull
    public static Builder builder() {
        return new zzs();
    }

    @NonNull
    public Map<String, String> toQueryParams() {
        return Collections.EMPTY_MAP;
    }
}
