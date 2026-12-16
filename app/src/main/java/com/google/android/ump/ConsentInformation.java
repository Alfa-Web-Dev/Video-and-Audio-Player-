package com.google.android.ump;

import android.app.Activity;
import androidx.annotation.RecentlyNonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
public interface ConsentInformation {

    @Retention(RetentionPolicy.SOURCE)
    public @interface ConsentStatus {
    }

    public interface OnConsentInfoUpdateFailureListener {
        void onConsentInfoUpdateFailure(FormError r3);
    }

    public interface OnConsentInfoUpdateSuccessListener {
        void onConsentInfoUpdateSuccess();
    }

    public static final enum PrivacyOptionsRequirementStatus extends Enum<PrivacyOptionsRequirementStatus> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final PrivacyOptionsRequirementStatus f34949a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final PrivacyOptionsRequirementStatus f34950b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final PrivacyOptionsRequirementStatus f34951c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ PrivacyOptionsRequirementStatus[] f34952d = null;

        static {
            PrivacyOptionsRequirementStatus r3 = new PrivacyOptionsRequirementStatus("UNKNOWN", 0);
            f34949a = r3;
            PrivacyOptionsRequirementStatus r4 = new PrivacyOptionsRequirementStatus("NOT_REQUIRED", 1);
            f34950b = r4;
            PrivacyOptionsRequirementStatus r5 = new PrivacyOptionsRequirementStatus("REQUIRED", 2);
            f34951c = r5;
            f34952d = new PrivacyOptionsRequirementStatus[]{r3, r4, r5};
        }

        private PrivacyOptionsRequirementStatus(String r3, int r4) {
            super(r3, r4);
        }

        @RecentlyNonNull
        public static PrivacyOptionsRequirementStatus valueOf(@RecentlyNonNull String r3) {
            return (PrivacyOptionsRequirementStatus) Enum.valueOf(PrivacyOptionsRequirementStatus.class, r3);
        }

        @RecentlyNonNull
        public static PrivacyOptionsRequirementStatus[] values() {
            return (PrivacyOptionsRequirementStatus[]) f34952d.clone();
        }
    }

    boolean canRequestAds();

    void requestConsentInfoUpdate(Activity r3, ConsentRequestParameters r4, OnConsentInfoUpdateSuccessListener r5, OnConsentInfoUpdateFailureListener r6);
}
