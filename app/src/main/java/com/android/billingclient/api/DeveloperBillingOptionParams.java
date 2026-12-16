package com.android.billingclient.api;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public final class DeveloperBillingOptionParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f23507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f23509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f23510d;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Uri f23511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f23512b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f23513c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f23514d;

        /* synthetic */ Builder(zzdn r3) {
            this.f23512b = 0;
            this.f23513c = 0;
        }

        static /* bridge */ /* synthetic */ int a(Builder r3) {
            return r3.f23513c;
        }

        static /* bridge */ /* synthetic */ int b(Builder r3) {
            return r3.f23512b;
        }

        static /* bridge */ /* synthetic */ Uri c(Builder r3) {
            return r3.f23511a;
        }

        static /* bridge */ /* synthetic */ String d(Builder r3) {
            return r3.f23514d;
        }

        @NonNull
        public DeveloperBillingOptionParams build() {
            int r3 = this.f23513c;
            if (r3 == 0) goto L23;
            if (r3 == 5) goto L7;
        L13:
            Uri r4 = this.f23511a;
            if (r4 == null) goto L21;
            if (r4.getScheme() != null) goto L21;
            throw new IllegalArgumentException("URI must have a scheme.");
        L21:
            return new DeveloperBillingOptionParams(this, null);
        L7:
            if (this.f23511a == null) goto L13;
            if (TextUtils.isEmpty(this.f23514d) == false) goto L13;
            throw new IllegalArgumentException("External transaction token is required for billing choice with an external link.");
        L23:
            throw new IllegalArgumentException("Billing program is required.");
        }

        @NonNull
        public Builder setBillingProgram(int r3) {
            this.f23513c = r3;
            return this;
        }

        @NonNull
        @zze
        public Builder setExternalTransactionToken(@Nullable String r3) {
            this.f23514d = r3;
            return this;
        }

        @NonNull
        public Builder setLaunchMode(int r3) {
            this.f23512b = r3;
            return this;
        }

        @NonNull
        public Builder setLinkUri(@NonNull Uri r3) {
            this.f23511a = r3;
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface LaunchMode {
        public static final int CALLER_WILL_LAUNCH_LINK = 2;
        public static final int LAUNCH_IN_EXTERNAL_BROWSER_OR_APP = 1;
        public static final int LAUNCH_MODE_UNSPECIFIED = 0;
    }

    /* synthetic */ DeveloperBillingOptionParams(Builder r3, zzdn r4) {
        this.f23507a = Builder.c(r3);
        this.f23508b = Builder.b(r3);
        this.f23509c = Builder.a(r3);
        this.f23510d = Builder.d(r3);
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder(null);
    }

    public int getBillingProgram() {
        return this.f23509c;
    }

    @Nullable
    @zze
    public String getExternalTransactionToken() {
        return this.f23510d;
    }

    public int getLaunchMode() {
        return this.f23508b;
    }

    @Nullable
    public Uri getLinkUri() {
        return this.f23507a;
    }
}
