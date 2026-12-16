package com.android.billingclient.api;

import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class BillingProgramAvailabilityDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BillingChoiceAvailabilityDetails f23480b;

    @zze
    public static final class BillingChoiceAvailabilityDetails {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f23481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f23482b;

        @zze
        @Retention(RetentionPolicy.SOURCE)
        public @interface ChoiceScreenType {
            public static final int DEVELOPER_RENDERED = 1;
            public static final int GOOGLE_RENDERED = 2;
            public static final int UNSPECIFIED = 0;
        }

        BillingChoiceAvailabilityDetails(int r3, boolean r4) {
            this.f23481a = r3;
            this.f23482b = r4;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof BillingChoiceAvailabilityDetails) == true) goto L8;
            return false;
        L8:
            BillingChoiceAvailabilityDetails r6 = (BillingChoiceAvailabilityDetails) r5;
            if (this.f23481a == r6.f23481a) goto L11;
        L13:
            return false;
        L11:
            if (this.f23482b != r6.f23482b) goto L13;
            return true;
        }

        public int getChoiceScreenType() {
            return this.f23481a;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{Integer.valueOf(this.f23481a), Boolean.valueOf(this.f23482b)});
        }

        public boolean isExternalLinkAvailable() {
            return this.f23482b;
        }
    }

    BillingProgramAvailabilityDetails(int r3) {
        this.f23479a = r3;
        this.f23480b = null;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof BillingProgramAvailabilityDetails) == true) goto L8;
        return false;
    L8:
        BillingProgramAvailabilityDetails r6 = (BillingProgramAvailabilityDetails) r5;
        if (this.f23479a == r6.f23479a) goto L11;
    L13:
        return false;
    L11:
        if (Objects.equals(this.f23480b, r6.f23480b) == false) goto L13;
        return true;
    }

    @Nullable
    @zze
    public BillingChoiceAvailabilityDetails getBillingChoiceAvailabilityDetails() {
        return this.f23480b;
    }

    public int getBillingProgram() {
        return this.f23479a;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Integer.valueOf(this.f23479a), this.f23480b});
    }

    BillingProgramAvailabilityDetails(int r3, BillingChoiceAvailabilityDetails r4) {
        this.f23479a = 5;
        this.f23480b = r4;
    }
}
