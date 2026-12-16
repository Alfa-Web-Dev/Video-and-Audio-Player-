package com.android.billingclient.api;

import androidx.annotation.NonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public final class BillingProgramReportingDetailsParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23490b;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f23491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f23492b;

        /* synthetic */ Builder(zzdf r3) {
            this.f23491a = 0;
            this.f23492b = 0;
        }

        static /* bridge */ /* synthetic */ int a(Builder r3) {
            return r3.f23491a;
        }

        static /* bridge */ /* synthetic */ int b(Builder r3) {
            return r3.f23492b;
        }

        @NonNull
        public BillingProgramReportingDetailsParams build() {
            int r3 = this.f23491a;
            if (r3 == 0) goto L14;
            if (r3 != 5) goto L12;
            if (this.f23492b != 0) goto L12;
            throw new IllegalArgumentException("Developer billing type must be specified for billing choice.");
        L12:
            return new BillingProgramReportingDetailsParams(this, null);
        L14:
            throw new IllegalArgumentException("Billing program is not specified.");
        }

        @NonNull
        public Builder setBillingProgram(int r3) {
            this.f23491a = r3;
            return this;
        }

        @NonNull
        @zze
        public Builder setDeveloperBillingType(int r3) {
            this.f23492b = r3;
            return this;
        }
    }

    @zze
    @Retention(RetentionPolicy.SOURCE)
    public @interface DeveloperBillingType {
        public static final int DEVELOPER_BILLING_TYPE_UNSPECIFIED = 0;
        public static final int EXTERNAL_LINK = 2;
        public static final int IN_APP = 1;
    }

    /* synthetic */ BillingProgramReportingDetailsParams(Builder r3, zzdf r4) {
        this.f23489a = Builder.a(r3);
        this.f23490b = Builder.b(r3);
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder(null);
    }

    public int getBillingProgram() {
        return this.f23489a;
    }

    @zze
    public int getDeveloperBillingType() {
        return this.f23490b;
    }
}
