package com.google.android.libraries.ads.mobile.sdk.internal.common;

import ads_mobile_sdk.bc;
import ads_mobile_sdk.c2;
import ads_mobile_sdk.ke3;
import android.os.Bundle;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\bR\u0014\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u001e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\bR\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/internal/common/ParentAdConfig;", "", "", "innerAdUnitId", "Ljava/lang/String;", "adSourceName", "", "clickUrls", "Ljava/util/List;", "impressionUrls", "manualTrackingUrls", "fillUrls", "videoStartUrls", "videoRewardsUrls", "videoCompleteUrls", "", "isClosableAreaDisabled", "Z", "Lcom/google/gson/JsonObject;", "recursiveRequestParameters", "Lcom/google/gson/JsonObject;", "isAnalyticsLoggingEnabled", "Landroid/os/Bundle;", "rewardsBundles", "Lcom/google/gson/JsonArray;", "recursiveSignalCollectionConfig", "Lcom/google/gson/JsonArray;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class ParentAdConfig {

    @SerializedName("ad_source_name")
    @JvmField
    @NotNull
    public final String adSourceName;

    @SerializedName("click_urls")
    @JvmField
    @NotNull
    public final List<String> clickUrls;

    @SerializedName("fill_urls")
    @JvmField
    @NotNull
    public final List<String> fillUrls;

    @SerializedName("imp_urls")
    @JvmField
    @NotNull
    public final List<String> impressionUrls;

    @SerializedName("initial_ad_unit_id")
    @JvmField
    @NotNull
    public final String innerAdUnitId;

    @SerializedName("is_analytics_logging_enabled")
    @JvmField
    public final boolean isAnalyticsLoggingEnabled;

    @SerializedName("is_closable_area_disabled")
    @JvmField
    public final boolean isClosableAreaDisabled;

    @SerializedName("manual_tracking_urls")
    @JvmField
    @NotNull
    public final List<String> manualTrackingUrls;

    @SerializedName("recursive_request_parameters")
    @JvmField
    @NotNull
    public final JsonObject recursiveRequestParameters;

    @SerializedName("recursive_signal_collection")
    @JvmField
    @Nullable
    public final JsonArray recursiveSignalCollectionConfig;

    @SerializedName("rewards")
    @JvmField
    @Nullable
    public List<Bundle> rewardsBundles;

    @SerializedName("video_complete_urls")
    @JvmField
    @NotNull
    public final List<String> videoCompleteUrls;

    @SerializedName("video_reward_urls")
    @JvmField
    @NotNull
    public final List<String> videoRewardsUrls;

    @SerializedName("video_start_urls")
    @JvmField
    @NotNull
    public final List<String> videoStartUrls;

    public ParentAdConfig(String r3, String r4, ArrayList r5, ArrayList r6, ArrayList r7, ArrayList r8, ArrayList r9, ArrayList r10, ArrayList r11, boolean r12, JsonObject r13, boolean r14, List r15, JsonArray r16) {
        Intrinsics.h(r3, "innerAdUnitId");
        Intrinsics.h(r4, "adSourceName");
        Intrinsics.h(r5, "clickUrls");
        Intrinsics.h(r6, "impressionUrls");
        Intrinsics.h(r7, "manualTrackingUrls");
        Intrinsics.h(r8, "fillUrls");
        Intrinsics.h(r9, "videoStartUrls");
        Intrinsics.h(r10, "videoRewardsUrls");
        Intrinsics.h(r11, "videoCompleteUrls");
        Intrinsics.h(r13, "recursiveRequestParameters");
        this.innerAdUnitId = r3;
        this.adSourceName = r4;
        this.clickUrls = r5;
        this.impressionUrls = r6;
        this.manualTrackingUrls = r7;
        this.fillUrls = r8;
        this.videoStartUrls = r9;
        this.videoRewardsUrls = r10;
        this.videoCompleteUrls = r11;
        this.isClosableAreaDisabled = r12;
        this.recursiveRequestParameters = r13;
        this.isAnalyticsLoggingEnabled = r14;
        this.rewardsBundles = r15;
        this.recursiveSignalCollectionConfig = r16;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ParentAdConfig) == true) goto L8;
        return false;
    L8:
        ParentAdConfig r6 = (ParentAdConfig) r5;
        if (Intrinsics.c(this.innerAdUnitId, r6.innerAdUnitId) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.adSourceName, r6.adSourceName) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.clickUrls, r6.clickUrls) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.impressionUrls, r6.impressionUrls) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.manualTrackingUrls, r6.manualTrackingUrls) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.fillUrls, r6.fillUrls) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.videoStartUrls, r6.videoStartUrls) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.videoRewardsUrls, r6.videoRewardsUrls) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.videoCompleteUrls, r6.videoCompleteUrls) == true) goto L36;
        return false;
    L36:
        if (this.isClosableAreaDisabled == r6.isClosableAreaDisabled) goto L39;
        return false;
    L39:
        if (Intrinsics.c(this.recursiveRequestParameters, r6.recursiveRequestParameters) == true) goto L42;
        return false;
    L42:
        if (this.isAnalyticsLoggingEnabled == r6.isAnalyticsLoggingEnabled) goto L45;
        return false;
    L45:
        if (Intrinsics.c(this.rewardsBundles, r6.rewardsBundles) == true) goto L48;
        return false;
    L48:
        if (Intrinsics.c(this.recursiveSignalCollectionConfig, r6.recursiveSignalCollectionConfig) == true) goto L50;
        return false;
    L50:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14, types: [int] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v9, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v5 */
    public final int hashCode() {
        int r3 = ke3.a(this.videoCompleteUrls, ke3.a(this.videoRewardsUrls, ke3.a(this.videoStartUrls, ke3.a(this.fillUrls, ke3.a(this.manualTrackingUrls, ke3.a(this.impressionUrls, ke3.a(this.clickUrls, bc.a(this.adSourceName, this.innerAdUnitId.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31);
        boolean r4 = this.isClosableAreaDisabled;
        ?? r5 = 1;
        ?? r6 = r4;
        if (r4 == false) goto L5;
        r6 = 1;
    L5:
        int r7 = c2.a(this.recursiveRequestParameters, (r3 + r6) * 31, 31);
        boolean r8 = this.isAnalyticsLoggingEnabled;
        if (r8 == true) goto L9;
        r5 = r8;
    L9:
        int r9 = (r7 + r5) * 31;
        List<Bundle> r10 = this.rewardsBundles;
        int r11 = 0;
        if (r10 != null) goto L12;
        int r12 = 0;
    L13:
        int r13 = (r9 + r12) * 31;
        JsonArray r14 = this.recursiveSignalCollectionConfig;
        if (r14 == null) goto L18;
        r11 = r14.hashCode();
    L18:
        return r13 + r11;
    L12:
        r12 = r10.hashCode();
        goto L13
    }

    public final String toString() {
        return "ParentAdConfig(innerAdUnitId=" + this.innerAdUnitId + ", adSourceName=" + this.adSourceName + ", clickUrls=" + this.clickUrls + ", impressionUrls=" + this.impressionUrls + ", manualTrackingUrls=" + this.manualTrackingUrls + ", fillUrls=" + this.fillUrls + ", videoStartUrls=" + this.videoStartUrls + ", videoRewardsUrls=" + this.videoRewardsUrls + ", videoCompleteUrls=" + this.videoCompleteUrls + ", isClosableAreaDisabled=" + this.isClosableAreaDisabled + ", recursiveRequestParameters=" + this.recursiveRequestParameters + ", isAnalyticsLoggingEnabled=" + this.isAnalyticsLoggingEnabled + ", rewardsBundles=" + this.rewardsBundles + ", recursiveSignalCollectionConfig=" + this.recursiveSignalCollectionConfig + ")";
    }
}
