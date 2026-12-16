package com.android.billingclient.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@zzk
public final class EnableBillingProgramParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DeveloperProvidedBillingListener f23524b;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f23525a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private DeveloperProvidedBillingListener f23526b;

        public Builder() {
        }

        static /* bridge */ /* synthetic */ int a(Builder r3) {
            return r3.f23525a;
        }

        static /* bridge */ /* synthetic */ DeveloperProvidedBillingListener b(Builder r3) {
            return r3.f23526b;
        }

        @NonNull
        public EnableBillingProgramParams build() {
            return new EnableBillingProgramParams(this, null);
        }

        @NonNull
        public Builder setBillingProgram(int r3) {
            this.f23525a = r3;
            return this;
        }

        @NonNull
        public Builder setDeveloperProvidedBillingListener(@Nullable DeveloperProvidedBillingListener r3) {
            this.f23526b = r3;
            return this;
        }
    }

    /* synthetic */ EnableBillingProgramParams(Builder r3, zzdp r4) {
        this.f23523a = Builder.a(r3);
        this.f23524b = Builder.b(r3);
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder();
    }

    public int getBillingProgram() {
        return this.f23523a;
    }

    @Nullable
    public DeveloperProvidedBillingListener getDeveloperProvidedBillingListener() {
        return this.f23524b;
    }
}
