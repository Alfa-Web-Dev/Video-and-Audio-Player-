package com.android.billingclient.api;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class AcknowledgePurchaseParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f23404a;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f23405a;

        /* synthetic */ Builder(zza r3) {
        }

        @NonNull
        public AcknowledgePurchaseParams build() {
            String r3 = this.f23405a;
            if (r3 == null) goto L7;
            AcknowledgePurchaseParams r4 = new AcknowledgePurchaseParams(null);
            AcknowledgePurchaseParams.a(r4, r3);
            return r4;
        L7:
            throw new IllegalArgumentException("Purchase token must be set");
        }

        @NonNull
        public Builder setPurchaseToken(@NonNull String r3) {
            this.f23405a = r3;
            return this;
        }
    }

    /* synthetic */ AcknowledgePurchaseParams(zza r3) {
    }

    static /* bridge */ /* synthetic */ void a(AcknowledgePurchaseParams r3, String r4) {
        r3.f23404a = r4;
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder(null);
    }

    @NonNull
    public String getPurchaseToken() {
        return this.f23404a;
    }
}
