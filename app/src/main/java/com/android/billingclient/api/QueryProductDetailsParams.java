package com.android.billingclient.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class QueryProductDetailsParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.internal.play_billing.zzca f23639a;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.google.android.gms.internal.play_billing.zzca f23640a;

        /* synthetic */ Builder(zzem r3) {
        }

        static /* bridge */ /* synthetic */ com.google.android.gms.internal.play_billing.zzca a(Builder r3) {
            return r3.f23640a;
        }

        @NonNull
        public QueryProductDetailsParams build() {
            if (this.f23640a == null) goto L7;
            return new QueryProductDetailsParams(this, null);
        L7:
            throw new IllegalArgumentException("Product list must be set to a non empty list.");
        }

        @NonNull
        public Builder setProductList(@NonNull List<Product> r6) {
            if (r6 == null) goto L18;
            if (r6.isEmpty() == true) goto L18;
            HashSet r3 = new HashSet();
            Iterator<Product> r4 = r6.iterator();
        L7:
            if (r4.hasNext() == false) goto L12;
            Product r5 = r4.next();
            if ("play_pass_subs".equals(r5.zzb()) == true) goto L7;
            r3.add(r5.zzb());
            goto L7
        L12:
            if (r3.size() > 1) goto L16;
            this.f23640a = com.google.android.gms.internal.play_billing.zzca.zzj(r6);
            return this;
        L16:
            throw new IllegalArgumentException("All products should be of the same product type.");
        L18:
            throw new IllegalArgumentException("Product list cannot be empty.");
        }
    }

    public static class Product {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f23641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f23642b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f23643c;

        public static class Builder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f23644a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f23645b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private String f23646c;

            /* synthetic */ Builder(zzem r3) {
            }

            static /* bridge */ /* synthetic */ String a(Builder r3) {
                return r3.f23644a;
            }

            static /* bridge */ /* synthetic */ String b(Builder r3) {
                return r3.f23645b;
            }

            static /* bridge */ /* synthetic */ String c(Builder r3) {
                return r3.f23646c;
            }

            @NonNull
            public Product build() {
                String r3 = this.f23646c;
                if ("first_party".equals(r3) == true) goto L14;
                if (this.f23645b == null) goto L12;
                if (r3 == null) goto L10;
                return new Product(this, null);
            L10:
                throw new IllegalArgumentException("Product type must be provided.");
            L12:
                throw new IllegalArgumentException("Product id must be provided.");
            L14:
                throw new IllegalArgumentException("Serialized doc id must be provided for first party products.");
            }

            @NonNull
            @zzg
            public Builder setDynamicProductToken(@NonNull String r3) {
                this.f23644a = r3;
                return this;
            }

            @NonNull
            public Builder setProductId(@NonNull String r3) {
                this.f23645b = r3;
                return this;
            }

            @NonNull
            public Builder setProductType(@NonNull String r3) {
                this.f23646c = r3;
                return this;
            }
        }

        /* synthetic */ Product(Builder r3, zzem r4) {
            this.f23642b = Builder.b(r3);
            this.f23643c = Builder.c(r3);
            this.f23641a = Builder.a(r3);
        }

        @NonNull
        public static Builder newBuilder() {
            return new Builder(null);
        }

        @Nullable
        @zzg
        public String getDynamicProductToken() {
            return this.f23641a;
        }

        @NonNull
        public final String zza() {
            return this.f23642b;
        }

        @NonNull
        public final String zzb() {
            return this.f23643c;
        }
    }

    /* synthetic */ QueryProductDetailsParams(Builder r3, zzem r4) {
        this.f23639a = Builder.a(r3);
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder(null);
    }

    public final com.google.android.gms.internal.play_billing.zzca zza() {
        return this.f23639a;
    }

    @NonNull
    public final String zzb() {
        return ((Product) this.f23639a.get(0)).zzb();
    }
}
