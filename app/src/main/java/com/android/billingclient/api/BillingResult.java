package com.android.billingclient.api;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class BillingResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f23493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f23494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f23495c;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f23496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f23497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f23498c;

        /* synthetic */ Builder(zzdg r3) {
            this.f23497b = 0;
            this.f23498c = "";
        }

        @NonNull
        public BillingResult build() {
            BillingResult r3 = new BillingResult();
            BillingResult.c(r3, this.f23496a);
            BillingResult.b(r3, this.f23497b);
            BillingResult.a(r3, this.f23498c);
            return r3;
        }

        @NonNull
        public Builder setDebugMessage(@NonNull String r3) {
            this.f23498c = r3;
            return this;
        }

        @NonNull
        @zzp
        public Builder setOnPurchasesUpdatedSubResponseCode(int r3) {
            this.f23497b = r3;
            return this;
        }

        @NonNull
        public Builder setResponseCode(int r3) {
            this.f23496a = r3;
            return this;
        }
    }

    public BillingResult() {
    }

    static /* bridge */ /* synthetic */ void a(BillingResult r3, String r4) {
        r3.f23495c = r4;
    }

    static /* bridge */ /* synthetic */ void b(BillingResult r3, int r4) {
        r3.f23494b = r4;
    }

    static /* bridge */ /* synthetic */ void c(BillingResult r3, int r4) {
        r3.f23493a = r4;
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder(null);
    }

    @NonNull
    public String getDebugMessage() {
        return this.f23495c;
    }

    @zzp
    public int getOnPurchasesUpdatedSubResponseCode() {
        return this.f23494b;
    }

    public int getResponseCode() {
        return this.f23493a;
    }

    @NonNull
    public String toString() {
        return "Response Code: " + com.google.android.gms.internal.play_billing.zzc.zzk(this.f23493a) + ", Debug Message: " + this.f23495c;
    }
}
