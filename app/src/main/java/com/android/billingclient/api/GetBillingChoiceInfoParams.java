package com.android.billingclient.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
@zze
public final class GetBillingChoiceInfoParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Locale f23528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f23530c;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Locale f23531a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f23532b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f23533c;

        /* synthetic */ Builder(zzdw r3) {
            this.f23532b = 0;
        }

        static /* bridge */ /* synthetic */ int a(Builder r3) {
            return r3.f23532b;
        }

        static /* bridge */ /* synthetic */ String b(Builder r3) {
            return r3.f23533c;
        }

        static /* bridge */ /* synthetic */ Locale c(Builder r3) {
            return r3.f23531a;
        }

        @NonNull
        public GetBillingChoiceInfoParams build() {
            if (this.f23532b != 5) goto L11;
            if (this.f23533c == null) goto L9;
            return new GetBillingChoiceInfoParams(this, null);
        L9:
            throw new IllegalArgumentException("Play Billing choice image layout is required.");
        L11:
            throw new IllegalArgumentException("Only billing choice is allowed for this API.");
        }

        @NonNull
        public Builder setBillingProgram(int r3) {
            this.f23532b = r3;
            return this;
        }

        @NonNull
        public Builder setPlayBillingChoiceImageLayout(@NonNull String r3) {
            this.f23533c = r3;
            return this;
        }

        @NonNull
        public Builder setUserLocale(@Nullable Locale r3) {
            this.f23531a = r3;
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ImageLayout {

        @NonNull
        public static final String RECTANGULAR_FOUR_BY_ONE = "RECTANGULAR_FOUR_BY_ONE";

        @NonNull
        public static final String RECTANGULAR_THREE_BY_ONE = "RECTANGULAR_THREE_BY_ONE";

        @NonNull
        public static final String RECTANGULAR_TWO_BY_TWO = "RECTANGULAR_TWO_BY_TWO";
    }

    /* synthetic */ GetBillingChoiceInfoParams(Builder r3, zzdw r4) {
        this(r3);
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder(null);
    }

    public int getBillingProgram() {
        return this.f23529b;
    }

    @NonNull
    public String getPlayBillingChoiceImageLayout() {
        return this.f23530c;
    }

    @Nullable
    public Locale getUserLocale() {
        return this.f23528a;
    }

    private GetBillingChoiceInfoParams(Builder r3) {
        this.f23528a = Builder.c(r3);
        this.f23529b = Builder.a(r3);
        this.f23530c = Builder.b(r3);
    }
}
