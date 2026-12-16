package com.android.billingclient.api;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
@zze
public final class BillingProgramInformationDialogParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f23484b;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f23485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f23486b;

        /* synthetic */ Builder(zzde r3) {
        }

        static /* bridge */ /* synthetic */ int a(Builder r3) {
            return r3.f23485a;
        }

        static /* bridge */ /* synthetic */ String b(Builder r3) {
            return r3.f23486b;
        }

        @NonNull
        public BillingProgramInformationDialogParams build() {
            int r3 = this.f23485a;
            if (r3 == 0) goto L15;
            if (r3 != 5) goto L13;
            if (this.f23486b == null) goto L11;
            return new BillingProgramInformationDialogParams(this, null);
        L11:
            throw new IllegalArgumentException("External transaction token must be set.");
        L13:
            throw new IllegalArgumentException("The requested billing program is not supported for the billing program information dialog API.");
        L15:
            throw new IllegalArgumentException("Billing program must be set.");
        }

        @NonNull
        public Builder setBillingProgram(int r3) {
            this.f23485a = r3;
            return this;
        }

        @NonNull
        public Builder setExternalTransactionToken(@NonNull String r3) {
            this.f23486b = r3;
            return this;
        }
    }

    /* synthetic */ BillingProgramInformationDialogParams(Builder r3, zzde r4) {
        this(r3);
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder(null);
    }

    public int getBillingProgram() {
        return this.f23483a;
    }

    @NonNull
    public String getExternalTransactionToken() {
        return this.f23484b;
    }

    private BillingProgramInformationDialogParams(Builder r3) {
        this.f23483a = Builder.a(r3);
        this.f23484b = Builder.b(r3);
    }
}
