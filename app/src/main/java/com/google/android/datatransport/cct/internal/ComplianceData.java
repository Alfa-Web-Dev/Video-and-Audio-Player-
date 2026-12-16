package com.google.android.datatransport.cct.internal;

import android.util.SparseArray;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class ComplianceData {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        public abstract ComplianceData a();

        public abstract Builder b(ExternalPrivacyContext r3);

        public abstract Builder c(ProductIdOrigin r3);
    }

    public static final enum ProductIdOrigin extends Enum<ProductIdOrigin> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final ProductIdOrigin f32971b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final ProductIdOrigin f32972c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final SparseArray f32973d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ ProductIdOrigin[] f32974e = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f32975a;

        static {
            ProductIdOrigin r3 = new ProductIdOrigin("NOT_SET", 0, 0);
            f32971b = r3;
            ProductIdOrigin r4 = new ProductIdOrigin("EVENT_OVERRIDE", 1, 5);
            f32972c = r4;
            f32974e = new ProductIdOrigin[]{r3, r4};
            SparseArray r5 = new SparseArray();
            f32973d = r5;
            r5.put(0, r3);
            r5.put(5, r4);
        }

        private ProductIdOrigin(String r3, int r4, int r5) {
            super(r3, r4);
            this.f32975a = r5;
        }

        public static ProductIdOrigin valueOf(String r3) {
            return (ProductIdOrigin) Enum.valueOf(ProductIdOrigin.class, r3);
        }

        public static ProductIdOrigin[] values() {
            return (ProductIdOrigin[]) f32974e.clone();
        }
    }

    public ComplianceData() {
    }

    public static Builder a() {
        return new AutoValue_ComplianceData.Builder();
    }

    public abstract ExternalPrivacyContext b();

    public abstract ProductIdOrigin c();
}
