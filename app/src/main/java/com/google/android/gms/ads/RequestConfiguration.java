package com.google.android.gms.ads;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u001f2\u00020\u0001:\u0004\u001f !\"B9\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000b\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0017¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006#"}, d2 = {"Lcom/google/android/gms/ads/RequestConfiguration;", "", "", "a", "I", "getTagForChildDirectedTreatment", "()I", "tagForChildDirectedTreatment", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getTagForUnderAgeOfConsent", "tagForUnderAgeOfConsent", "", "c", "Ljava/lang/String;", "getMaxAdContentRating", "()Ljava/lang/String;", "maxAdContentRating", "", "d", "Ljava/util/List;", "getTestDeviceIds", "()Ljava/util/List;", "testDeviceIds", "Lcom/google/android/gms/ads/AgeRestrictedTreatment;", "e", "Lcom/google/android/gms/ads/AgeRestrictedTreatment;", "getAgeRestrictedTreatment", "()Lcom/google/android/gms/ads/AgeRestrictedTreatment;", "ageRestrictedTreatment", "<init>", "(IILjava/lang/String;Ljava/util/List;Lcom/google/android/gms/ads/AgeRestrictedTreatment;)V", "Companion", "MaxAdContentRating", "TagForChildDirectedTreatment", "TagForUnderAgeOfConsent", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class RequestConfiguration {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    public static final String MAX_AD_CONTENT_RATING_G = "G";

    @NotNull
    public static final String MAX_AD_CONTENT_RATING_MA = "MA";

    @NotNull
    public static final String MAX_AD_CONTENT_RATING_PG = "PG";

    @NotNull
    public static final String MAX_AD_CONTENT_RATING_T = "T";

    @NotNull
    public static final String MAX_AD_CONTENT_RATING_UNSPECIFIED = "";
    public static final int TAG_FOR_CHILD_DIRECTED_TREATMENT_FALSE = 0;
    public static final int TAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE = 1;
    public static final int TAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED = -1;
    public static final int TAG_FOR_UNDER_AGE_OF_CONSENT_FALSE = 0;
    public static final int TAG_FOR_UNDER_AGE_OF_CONSENT_TRUE = 1;
    public static final int TAG_FOR_UNDER_AGE_OF_CONSENT_UNSPECIFIED = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f33396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f33397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f33398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AgeRestrictedTreatment f33399e;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/google/android/gms/ads/RequestConfiguration$Companion;", "", "()V", "MAX_AD_CONTENT_RATING_G", "", "MAX_AD_CONTENT_RATING_MA", "MAX_AD_CONTENT_RATING_PG", "MAX_AD_CONTENT_RATING_T", "MAX_AD_CONTENT_RATING_UNSPECIFIED", "TAG_FOR_CHILD_DIRECTED_TREATMENT_FALSE", "", "TAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE", "TAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED", "TAG_FOR_UNDER_AGE_OF_CONSENT_FALSE", "TAG_FOR_UNDER_AGE_OF_CONSENT_TRUE", "TAG_FOR_UNDER_AGE_OF_CONSENT_UNSPECIFIED", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int r3) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/google/android/gms/ads/RequestConfiguration$MaxAdContentRating;", "", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface MaxAdContentRating {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/google/android/gms/ads/RequestConfiguration$TagForChildDirectedTreatment;", "", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface TagForChildDirectedTreatment {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/google/android/gms/ads/RequestConfiguration$TagForUnderAgeOfConsent;", "", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface TagForUnderAgeOfConsent {
    }

    static {
        Companion = new Companion(0);
    }

    @JvmOverloads
    public RequestConfiguration(int r8, int r9, @NotNull String r10, @NotNull List<String> r11) {
        Intrinsics.h(r10, "maxAdContentRating");
        Intrinsics.h(r11, "testDeviceIds");
        this(r8, r9, r10, r11, 0);
    }

    @NotNull
    public final AgeRestrictedTreatment getAgeRestrictedTreatment() {
        return this.f33399e;
    }

    @NotNull
    public final String getMaxAdContentRating() {
        return this.f33397c;
    }

    public final int getTagForChildDirectedTreatment() {
        return this.f33395a;
    }

    public final int getTagForUnderAgeOfConsent() {
        return this.f33396b;
    }

    @NotNull
    public final List<String> getTestDeviceIds() {
        return this.f33398d;
    }

    @JvmOverloads
    public RequestConfiguration(int r3, int r4, @NotNull String r5, @NotNull List<String> r6, @NotNull AgeRestrictedTreatment r7) {
        Intrinsics.h(r5, "maxAdContentRating");
        Intrinsics.h(r6, "testDeviceIds");
        Intrinsics.h(r7, "ageRestrictedTreatment");
        this.f33395a = r3;
        this.f33396b = r4;
        this.f33397c = r5;
        this.f33398d = r6;
        this.f33399e = r7;
    }

    public /* synthetic */ RequestConfiguration(int r7, int r8, String r9, List r10, int r11) {
        this(r7, r8, r9, r10, AgeRestrictedTreatment.UNSPECIFIED);
    }
}
