package com.android.billingclient.api;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
@zzl
public final class GetBillingConfigParams {

    @zzl
    public static final class Builder {
        private Builder() {
        }

        @NonNull
        public GetBillingConfigParams build() {
            return new GetBillingConfigParams(null);
        }

        /* synthetic */ Builder(zzdy r3) {
            this();
        }
    }

    private GetBillingConfigParams() {
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder(null);
    }

    /* synthetic */ GetBillingConfigParams(zzdy r3) {
        this();
    }
}
