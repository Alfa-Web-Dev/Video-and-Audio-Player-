package com.android.billingclient.api;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class QueryPurchasesParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f23650b;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f23651a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f23652b;

        /* synthetic */ Builder(zzen r3) {
            this.f23652b = false;
        }

        static /* bridge */ /* synthetic */ String a(Builder r3) {
            return r3.f23651a;
        }

        static /* bridge */ /* synthetic */ boolean b(Builder r3) {
            return r3.f23652b;
        }

        @NonNull
        public QueryPurchasesParams build() {
            String r3 = this.f23651a;
            if (r3 == null) goto L14;
            if (this.f23652b == false) goto L12;
            if (r3.equals(BillingClient.ProductType.SUBS) == true) goto L12;
            throw new IllegalArgumentException("includeSuspendedSubscriptions is only supported for subscription purchases");
        L12:
            return new QueryPurchasesParams(this, null);
        L14:
            throw new IllegalArgumentException("Product type must be set");
        }

        @NonNull
        public Builder includeSuspendedSubscriptions(boolean r3) {
            this.f23652b = r3;
            return this;
        }

        @NonNull
        public Builder setProductType(@NonNull String r3) {
            this.f23651a = r3;
            return this;
        }
    }

    /* synthetic */ QueryPurchasesParams(Builder r3, zzen r4) {
        this.f23649a = Builder.a(r3);
        this.f23650b = Builder.b(r3);
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder(null);
    }

    public boolean getIncludeSuspendedSubscriptions() {
        return this.f23650b;
    }

    @NonNull
    public final String zza() {
        return this.f23649a;
    }
}
