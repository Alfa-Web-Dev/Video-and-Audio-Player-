package com.android.billingclient.api;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
@zzt
public final class PendingPurchasesParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f23554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f23555b;

    @zzt
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f23556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f23557b;

        private Builder() {
        }

        @NonNull
        public PendingPurchasesParams build() {
            if (this.f23556a == false) goto L7;
            boolean r3 = true;
            return new PendingPurchasesParams(r3, this.f23557b, null);
        L7:
            throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
        }

        @NonNull
        public Builder enableOneTimeProducts() {
            this.f23556a = true;
            return this;
        }

        @NonNull
        public Builder enablePrepaidPlans() {
            this.f23557b = true;
            return this;
        }

        /* synthetic */ Builder(zzeb r3) {
            this();
        }
    }

    private PendingPurchasesParams(boolean r3, boolean r4) {
        this.f23554a = r3;
        this.f23555b = r4;
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder(null);
    }

    boolean a() {
        return this.f23554a;
    }

    boolean b() {
        return this.f23555b;
    }

    /* synthetic */ PendingPurchasesParams(boolean r3, boolean r4, zzeb r5) {
        this(r3, r4);
    }
}
