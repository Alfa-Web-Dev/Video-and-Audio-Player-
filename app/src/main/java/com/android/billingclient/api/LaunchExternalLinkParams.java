package com.android.billingclient.api;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
@zzn
public final class LaunchExternalLinkParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f23544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f23546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f23547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f23548e;

    @zzn
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Uri f23549a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f23550b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f23551c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f23552d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f23553e;

        /* synthetic */ Builder(zzea r3) {
            this.f23550b = 0;
            this.f23551c = 0;
            this.f23552d = 0;
        }

        static /* bridge */ /* synthetic */ int a(Builder r3) {
            return r3.f23552d;
        }

        static /* bridge */ /* synthetic */ int b(Builder r3) {
            return r3.f23550b;
        }

        static /* bridge */ /* synthetic */ int c(Builder r3) {
            return r3.f23551c;
        }

        static /* bridge */ /* synthetic */ Uri d(Builder r3) {
            return r3.f23549a;
        }

        static /* bridge */ /* synthetic */ String e(Builder r3) {
            return r3.f23553e;
        }

        @NonNull
        @zzn
        public LaunchExternalLinkParams build() {
            int r3 = this.f23551c;
            if (r3 == 0) goto L41;
            int r4 = this.f23550b;
            if (r4 == 0) goto L39;
            if (r4 != 1) goto L9;
        L13:
            int r5 = this.f23552d;
            if (r5 == 0) goto L37;
            if (r5 == 5) goto L18;
        L26:
            Uri r6 = this.f23549a;
            if (r6 == null) goto L35;
            if (r6.getScheme() == null) goto L33;
            return new LaunchExternalLinkParams(this, null);
        L33:
            throw new IllegalArgumentException("URI must have a scheme.");
        L35:
            throw new IllegalArgumentException("URI must be set.");
        L18:
            if (TextUtils.isEmpty(this.f23553e) == true) goto L25;
            if (this.f23551c == 1) goto L26;
            throw new IllegalArgumentException("Link type must be LINK_TO_DIGITAL_CONTENT_OFFER for billing choice with an external link.");
        L25:
            throw new IllegalArgumentException("External transaction token is required for billing choice with an external link.");
        L37:
            throw new IllegalArgumentException("Billing program is required.");
        L9:
            if (r3 != 2) goto L13;
            throw new IllegalArgumentException("App downloads must launch in an external browser or app.");
        L39:
            throw new IllegalArgumentException("Launch mode is required.");
        L41:
            throw new IllegalArgumentException("Link type is required.");
        }

        @NonNull
        @zzn
        public Builder setBillingProgram(int r3) {
            this.f23552d = r3;
            return this;
        }

        @NonNull
        @zze
        public Builder setExternalTransactionToken(@NonNull String r3) {
            this.f23553e = r3;
            return this;
        }

        @NonNull
        @zzn
        public Builder setLaunchMode(int r3) {
            this.f23550b = r3;
            return this;
        }

        @NonNull
        @zzn
        public Builder setLinkType(int r3) {
            this.f23551c = r3;
            return this;
        }

        @NonNull
        @zzn
        public Builder setLinkUri(@NonNull Uri r3) {
            this.f23549a = r3;
            return this;
        }
    }

    @zzn
    @Retention(RetentionPolicy.SOURCE)
    public @interface LaunchMode {

        @zzn
        public static final int CALLER_WILL_LAUNCH_LINK = 2;

        @zzn
        public static final int LAUNCH_IN_EXTERNAL_BROWSER_OR_APP = 1;

        @zzn
        public static final int LAUNCH_MODE_UNSPECIFIED = 0;
    }

    @zzn
    @Retention(RetentionPolicy.SOURCE)
    public @interface LinkType {

        @zzo
        public static final int LINK_TO_APP_DOWNLOAD = 2;

        @zzn
        public static final int LINK_TO_DIGITAL_CONTENT_OFFER = 1;

        @zzn
        public static final int LINK_TYPE_UNSPECIFIED = 0;
    }

    /* synthetic */ LaunchExternalLinkParams(Builder r3, zzea r4) {
        this.f23544a = Builder.d(r3);
        this.f23545b = Builder.b(r3);
        this.f23546c = Builder.c(r3);
        this.f23547d = Builder.a(r3);
        this.f23548e = Builder.e(r3);
    }

    @NonNull
    @zzn
    public static Builder newBuilder() {
        return new Builder(null);
    }

    @zzn
    public int getBillingProgram() {
        return this.f23547d;
    }

    @Nullable
    @zze
    public String getExternalTransactionToken() {
        return this.f23548e;
    }

    @zzn
    public int getLaunchMode() {
        return this.f23545b;
    }

    @zzn
    public int getLinkType() {
        return this.f23546c;
    }

    @NonNull
    @zzn
    public Uri getLinkUri() {
        return this.f23544a;
    }
}
