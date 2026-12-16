package com.google.android.gms.common.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class TelemetryLoggingOptions implements Api.ApiOptions.Optional {

    @NonNull
    public static final TelemetryLoggingOptions zaa = null;

    @Nullable
    private final String zab;

    @KeepForSdk
    public static class Builder {

        @Nullable
        private String zaa;

        private Builder() {
            throw null;
        }

        @NonNull
        @KeepForSdk
        public TelemetryLoggingOptions build() {
            return new TelemetryLoggingOptions(this.zaa, null);
        }

        @NonNull
        @KeepForSdk
        public Builder setApi(@Nullable String r3) {
            this.zaa = r3;
            return this;
        }

        /* synthetic */ Builder(byte[] r3) {
        }
    }

    static {
        zaa = builder().build();
    }

    /* synthetic */ TelemetryLoggingOptions(String r3, byte[] r4) {
        this.zab = r3;
    }

    @NonNull
    @KeepForSdk
    public static Builder builder() {
        return new Builder(null);
    }

    public final boolean equals(@Nullable Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof TelemetryLoggingOptions) == true) goto L10;
        return false;
    L10:
        return Objects.equal(this.zab, ((TelemetryLoggingOptions) r3).zab);
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{this.zab});
    }

    @NonNull
    public final Bundle zaa() {
        Bundle r3 = new Bundle();
        String r4 = this.zab;
        if (r4 == null) goto L5;
        r3.putString("api", r4);
    L5:
        return r3;
    }
}
