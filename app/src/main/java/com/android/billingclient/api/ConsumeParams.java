package com.android.billingclient.api;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class ConsumeParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f23499a;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f23500a;

        /* synthetic */ Builder(zzdi r3) {
        }

        @NonNull
        public ConsumeParams build() {
            String r3 = this.f23500a;
            if (r3 == null) goto L7;
            ConsumeParams r4 = new ConsumeParams(null);
            ConsumeParams.a(r4, r3);
            return r4;
        L7:
            throw new IllegalArgumentException("Purchase token must be set");
        }

        @NonNull
        public Builder setPurchaseToken(@NonNull String r3) {
            this.f23500a = r3;
            return this;
        }
    }

    /* synthetic */ ConsumeParams(zzdi r3) {
    }

    static /* bridge */ /* synthetic */ void a(ConsumeParams r3, String r4) {
        r3.f23499a = r4;
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder(null);
    }

    @NonNull
    public String getPurchaseToken() {
        return this.f23499a;
    }
}
