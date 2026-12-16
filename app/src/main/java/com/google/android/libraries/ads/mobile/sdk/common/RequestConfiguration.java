package com.google.android.libraries.ads.mobile.sdk.common;

import ads_mobile_sdk.r41;
import ads_mobile_sdk.t41;
import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 \u001c2\u00020\u0001:\u0006-./012J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010#\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u001c\u0010'\u001a\u0004\u0018\u00010$8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b\u0014\u0010&R\u0017\u0010+\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010(\u001a\u0004\b)\u0010*R\u0011\u0010,\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010&¨\u00063"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration;", "", "Landroid/content/Context;", "context", "", "j", "(Landroid/content/Context;)Z", "Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$TagForChildDirectedTreatment;", "a", "Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$TagForChildDirectedTreatment;", "f", "()Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$TagForChildDirectedTreatment;", "tagForChildDirectedTreatment", "Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$TagForUnderAgeOfConsent;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$TagForUnderAgeOfConsent;", "g", "()Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$TagForUnderAgeOfConsent;", "tagForUnderAgeOfConsent", "Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$MaxAdContentRating;", "c", "Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$MaxAdContentRating;", "d", "()Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$MaxAdContentRating;", "maxAdContentRating", "", "", "Ljava/util/List;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/util/List;", "testDeviceIds", "Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$PublisherPrivacyPersonalizationState;", "e", "Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$PublisherPrivacyPersonalizationState;", "()Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$PublisherPrivacyPersonalizationState;", "publisherPrivacyPersonalizationState", "Lcom/google/android/libraries/ads/mobile/sdk/common/AgeRestrictedTreatment;", "Lcom/google/android/libraries/ads/mobile/sdk/common/AgeRestrictedTreatment;", "()Lcom/google/android/libraries/ads/mobile/sdk/common/AgeRestrictedTreatment;", "ageRestrictedTreatmentInternal", "Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Z", "isCoarseLocationCollectionEnabled", "ageRestrictedTreatment", "Builder", "Companion", "MaxAdContentRating", "PublisherPrivacyPersonalizationState", "TagForChildDirectedTreatment", "TagForUnderAgeOfConsent", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class RequestConfiguration {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Companion f33737h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TagForChildDirectedTreatment f33738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TagForUnderAgeOfConsent f33739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MaxAdContentRating f33740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f33741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final PublisherPrivacyPersonalizationState f33742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AgeRestrictedTreatment f33743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f33744g;

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0016\u001a\u00020\u00002\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u00002\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$Builder;", "", "<init>", "()V", "Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration;", "a", "()Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration;", "Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$TagForChildDirectedTreatment;", "tagForChildDirectedTreatment", "f", "(Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$TagForChildDirectedTreatment;)Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$Builder;", "Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$TagForUnderAgeOfConsent;", "tagForUnderAgeOfConsent", "g", "(Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$TagForUnderAgeOfConsent;)Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$Builder;", "Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$MaxAdContentRating;", "maxAdContentRating", "d", "(Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$MaxAdContentRating;)Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$Builder;", "", "", "testDeviceIds", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;)Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$Builder;", "Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$PublisherPrivacyPersonalizationState;", "publisherPrivacyPersonalizationState", "e", "(Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$PublisherPrivacyPersonalizationState;)Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$Builder;", "Lcom/google/android/libraries/ads/mobile/sdk/common/AgeRestrictedTreatment;", "ageRestrictedTreatment", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/google/android/libraries/ads/mobile/sdk/common/AgeRestrictedTreatment;)Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$Builder;", "", "isCoarseLocationCollectionEnabled", "c", "(Z)Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$Builder;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    @SourceDebugExtension
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TagForChildDirectedTreatment f33745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TagForUnderAgeOfConsent f33746b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private MaxAdContentRating f33747c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ArrayList f33748d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private PublisherPrivacyPersonalizationState f33749e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private AgeRestrictedTreatment f33750f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f33751g;

        public Builder() {
            this.f33745a = TagForChildDirectedTreatment.f33766b;
            this.f33746b = TagForUnderAgeOfConsent.f33771b;
            this.f33747c = MaxAdContentRating.f33752b;
            this.f33748d = CollectionsKt.i(new String[]{"B3EEABB8EE11C2BE770B684D95219ECB"});
            this.f33749e = PublisherPrivacyPersonalizationState.f33760b;
            this.f33751g = true;
        }

        public final RequestConfiguration a() {
            return new RequestConfiguration(this.f33745a, this.f33746b, this.f33747c, this.f33748d, this.f33749e, this.f33750f, this.f33751g, 0);
        }

        public final Builder b(AgeRestrictedTreatment r3) {
            this.f33750f = r3;
            return this;
        }

        public final Builder c(boolean r3) {
            this.f33751g = r3;
            return this;
        }

        public final Builder d(MaxAdContentRating r3) {
            Intrinsics.h(r3, "maxAdContentRating");
            this.f33747c = r3;
            return this;
        }

        public final Builder e(PublisherPrivacyPersonalizationState r3) {
            Intrinsics.h(r3, "publisherPrivacyPersonalizationState");
            this.f33749e = r3;
            return this;
        }

        public final Builder f(TagForChildDirectedTreatment r3) {
            Intrinsics.h(r3, "tagForChildDirectedTreatment");
            this.f33745a = r3;
            return this;
        }

        public final Builder g(TagForUnderAgeOfConsent r3) {
            Intrinsics.h(r3, "tagForUnderAgeOfConsent");
            this.f33746b = r3;
            return this;
        }

        public final Builder h(List r3) {
            Intrinsics.h(r3, "testDeviceIds");
            this.f33748d.clear();
            this.f33748d.addAll(r3);
            this.f33748d.add("B3EEABB8EE11C2BE770B684D95219ECB");
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$Companion;", "", "()V", "MAX_AD_CONTENT_RATING_KEY", "", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int r3) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$MaxAdContentRating;", "", "", "a", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/String;", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "e", "f", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    public static final enum MaxAdContentRating extends Enum<MaxAdContentRating> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final MaxAdContentRating f33752b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final MaxAdContentRating f33753c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final MaxAdContentRating f33754d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final MaxAdContentRating f33755e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final MaxAdContentRating f33756f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ MaxAdContentRating[] f33757g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f33758h = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f33759a;

        static {
            MaxAdContentRating r3 = new MaxAdContentRating(0, "MAX_AD_CONTENT_RATING_UNSPECIFIED", "");
            f33752b = r3;
            MaxAdContentRating r4 = new MaxAdContentRating(1, "MAX_AD_CONTENT_RATING_G", com.google.android.gms.ads.RequestConfiguration.MAX_AD_CONTENT_RATING_G);
            f33753c = r4;
            MaxAdContentRating r5 = new MaxAdContentRating(2, "MAX_AD_CONTENT_RATING_PG", com.google.android.gms.ads.RequestConfiguration.MAX_AD_CONTENT_RATING_PG);
            f33754d = r5;
            MaxAdContentRating r6 = new MaxAdContentRating(3, "MAX_AD_CONTENT_RATING_T", "T");
            f33755e = r6;
            MaxAdContentRating r7 = new MaxAdContentRating(4, "MAX_AD_CONTENT_RATING_MA", com.google.android.gms.ads.RequestConfiguration.MAX_AD_CONTENT_RATING_MA);
            f33756f = r7;
            MaxAdContentRating[] r8 = {r3, r4, r5, r6, r7};
            f33757g = r8;
            f33758h = EnumEntriesKt.a(r8);
        }

        private MaxAdContentRating(int r3, String r4, String r5) {
            super(r4, r3);
            this.f33759a = r5;
        }

        public static EnumEntries d() {
            return f33758h;
        }

        public static MaxAdContentRating[] values() {
            return (MaxAdContentRating[]) f33757g.clone();
        }

        public final String h() {
            return this.f33759a;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$PublisherPrivacyPersonalizationState;", "", "", "a", "I", CmcdData.STREAMING_FORMAT_HLS, "()I", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    public static final enum PublisherPrivacyPersonalizationState extends Enum<PublisherPrivacyPersonalizationState> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final PublisherPrivacyPersonalizationState f33760b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final PublisherPrivacyPersonalizationState f33761c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final PublisherPrivacyPersonalizationState f33762d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ PublisherPrivacyPersonalizationState[] f33763e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f33764f = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f33765a;

        static {
            PublisherPrivacyPersonalizationState r3 = new PublisherPrivacyPersonalizationState("DEFAULT", 0, 0);
            f33760b = r3;
            PublisherPrivacyPersonalizationState r4 = new PublisherPrivacyPersonalizationState("ENABLED", 1, 1);
            f33761c = r4;
            PublisherPrivacyPersonalizationState r5 = new PublisherPrivacyPersonalizationState("DISABLED", 2, 2);
            f33762d = r5;
            PublisherPrivacyPersonalizationState[] r6 = {r3, r4, r5};
            f33763e = r6;
            f33764f = EnumEntriesKt.a(r6);
        }

        private PublisherPrivacyPersonalizationState(String r3, int r4, int r5) {
            super(r3, r4);
            this.f33765a = r5;
        }

        public static EnumEntries d() {
            return f33764f;
        }

        public static PublisherPrivacyPersonalizationState[] values() {
            return (PublisherPrivacyPersonalizationState[]) f33763e.clone();
        }

        public final int h() {
            return this.f33765a;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\u0005¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$TagForChildDirectedTreatment;", "", "", "a", "I", "d", "()I", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    @Deprecated
    public static final enum TagForChildDirectedTreatment extends Enum<TagForChildDirectedTreatment> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final TagForChildDirectedTreatment f33766b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final TagForChildDirectedTreatment f33767c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final TagForChildDirectedTreatment f33768d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ TagForChildDirectedTreatment[] f33769e = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f33770a;

        static {
            TagForChildDirectedTreatment r3 = new TagForChildDirectedTreatment("TAG_FOR_CHILD_DIRECTED_TREATMENT_UNSPECIFIED", 0, -1);
            f33766b = r3;
            TagForChildDirectedTreatment r4 = new TagForChildDirectedTreatment("TAG_FOR_CHILD_DIRECTED_TREATMENT_FALSE", 1, 0);
            f33767c = r4;
            TagForChildDirectedTreatment r5 = new TagForChildDirectedTreatment("TAG_FOR_CHILD_DIRECTED_TREATMENT_TRUE", 2, 1);
            f33768d = r5;
            TagForChildDirectedTreatment[] r6 = {r3, r4, r5};
            f33769e = r6;
            EnumEntriesKt.a(r6);
        }

        private TagForChildDirectedTreatment(String r3, int r4, int r5) {
            super(r3, r4);
            this.f33770a = r5;
        }

        public static TagForChildDirectedTreatment[] values() {
            return (TagForChildDirectedTreatment[]) f33769e.clone();
        }

        public final int d() {
            return this.f33770a;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\u0005¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration$TagForUnderAgeOfConsent;", "", "", "a", "I", "d", "()I", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    @Deprecated
    public static final enum TagForUnderAgeOfConsent extends Enum<TagForUnderAgeOfConsent> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final TagForUnderAgeOfConsent f33771b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final TagForUnderAgeOfConsent f33772c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final TagForUnderAgeOfConsent f33773d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ TagForUnderAgeOfConsent[] f33774e = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f33775a;

        static {
            TagForUnderAgeOfConsent r3 = new TagForUnderAgeOfConsent("TAG_FOR_UNDER_AGE_OF_CONSENT_UNSPECIFIED", 0, -1);
            f33771b = r3;
            TagForUnderAgeOfConsent r4 = new TagForUnderAgeOfConsent("TAG_FOR_UNDER_AGE_OF_CONSENT_FALSE", 1, 0);
            f33772c = r4;
            TagForUnderAgeOfConsent r5 = new TagForUnderAgeOfConsent("TAG_FOR_UNDER_AGE_OF_CONSENT_TRUE", 2, 1);
            f33773d = r5;
            TagForUnderAgeOfConsent[] r6 = {r3, r4, r5};
            f33774e = r6;
            EnumEntriesKt.a(r6);
        }

        private TagForUnderAgeOfConsent(String r3, int r4, int r5) {
            super(r3, r4);
            this.f33775a = r5;
        }

        public static TagForUnderAgeOfConsent[] values() {
            return (TagForUnderAgeOfConsent[]) f33774e.clone();
        }

        public final int d() {
            return this.f33775a;
        }
    }

    static {
        f33737h = new Companion(0);
    }

    public /* synthetic */ RequestConfiguration(TagForChildDirectedTreatment r3, TagForUnderAgeOfConsent r4, MaxAdContentRating r5, ArrayList r6, PublisherPrivacyPersonalizationState r7, AgeRestrictedTreatment r8, boolean r9, int r10) {
        this(r3, r4, r5, r6, r7, r8, r9);
    }

    public final Builder a() {
        return new Builder().f(this.f33738a).g(this.f33739b).d(this.f33740c).e(this.f33742e).h(this.f33741d).b(this.f33743f).c(this.f33744g);
    }

    public final AgeRestrictedTreatment b() {
        AgeRestrictedTreatment r3 = this.f33743f;
        if (r3 == null) goto L5;
        return r3;
    L5:
        return AgeRestrictedTreatment.f33664b;
    }

    public final AgeRestrictedTreatment c() {
        return this.f33743f;
    }

    public final MaxAdContentRating d() {
        return this.f33740c;
    }

    public final PublisherPrivacyPersonalizationState e() {
        return this.f33742e;
    }

    public final TagForChildDirectedTreatment f() {
        return this.f33738a;
    }

    public final TagForUnderAgeOfConsent g() {
        return this.f33739b;
    }

    public final List h() {
        return this.f33741d;
    }

    public final boolean i() {
        return this.f33744g;
    }

    public final boolean j(Context r3) {
        Intrinsics.h(r3, "context");
        List r4 = this.f33741d;
        r41 r5 = t41.f15105f;
        return CollectionsKt.g0(r4, r41.d(r3));
    }

    private RequestConfiguration(TagForChildDirectedTreatment r3, TagForUnderAgeOfConsent r4, MaxAdContentRating r5, ArrayList r6, PublisherPrivacyPersonalizationState r7, AgeRestrictedTreatment r8, boolean r9) {
        this.f33738a = r3;
        this.f33739b = r4;
        this.f33740c = r5;
        this.f33741d = r6;
        this.f33742e = r7;
        this.f33743f = r8;
        this.f33744g = r9;
    }
}
