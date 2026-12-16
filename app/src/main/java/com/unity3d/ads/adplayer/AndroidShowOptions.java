package com.unity3d.ads.adplayer;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003JE\u0010\u0016\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0004HÖ\u0001R!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/unity3d/ads/adplayer/AndroidShowOptions;", "Lcom/unity3d/ads/adplayer/ShowOptions;", "unityAdsShowOptions", "", "", "", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "isOfferwallAd", "", "offerwallPlacementName", "<init>", "(Ljava/util/Map;Ljava/lang/String;ZLjava/lang/String;)V", "getUnityAdsShowOptions", "()Ljava/util/Map;", "getPlacementId", "()Ljava/lang/String;", "()Z", "getOfferwallPlacementName", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidShowOptions implements ShowOptions {
    private final boolean isOfferwallAd;

    @Nullable
    private final String offerwallPlacementName;

    @Nullable
    private final String placementId;

    @Nullable
    private final Map<String, Object> unityAdsShowOptions;

    public AndroidShowOptions(@Nullable Map<String, ? extends Object> r3, @Nullable String r4, boolean r5, @Nullable String r6) {
        this.unityAdsShowOptions = r3;
        this.placementId = r4;
        this.isOfferwallAd = r5;
        this.offerwallPlacementName = r6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AndroidShowOptions copy$default(AndroidShowOptions r3, Map r4, String r5, boolean r6, String r7, int r8, Object r9) {
        if ((r8 & 1) == 0) goto L6;
        r4 = r3.unityAdsShowOptions;
    L6:
        if ((r8 & 2) == 0) goto L9;
        r5 = r3.placementId;
    L9:
        if ((r8 & 4) == 0) goto L12;
        r6 = r3.isOfferwallAd;
    L12:
        if ((r8 & 8) == 0) goto L15;
        r7 = r3.offerwallPlacementName;
    L15:
        return r3.copy(r4, r5, r6, r7);
    }

    @Nullable
    public final Map<String, Object> component1() {
        return this.unityAdsShowOptions;
    }

    @Nullable
    public final String component2() {
        return this.placementId;
    }

    public final boolean component3() {
        return this.isOfferwallAd;
    }

    @Nullable
    public final String component4() {
        return this.offerwallPlacementName;
    }

    @NotNull
    public final AndroidShowOptions copy(@Nullable Map<String, ? extends Object> r3, @Nullable String r4, boolean r5, @Nullable String r6) {
        return new AndroidShowOptions(r3, r4, r5, r6);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof AndroidShowOptions) == true) goto L8;
        return false;
    L8:
        AndroidShowOptions r6 = (AndroidShowOptions) r5;
        if (Intrinsics.c(this.unityAdsShowOptions, r6.unityAdsShowOptions) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.placementId, r6.placementId) == true) goto L15;
        return false;
    L15:
        if (this.isOfferwallAd == r6.isOfferwallAd) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.offerwallPlacementName, r6.offerwallPlacementName) == true) goto L20;
        return false;
    L20:
        return true;
    }

    @Nullable
    public final String getOfferwallPlacementName() {
        return this.offerwallPlacementName;
    }

    @Nullable
    public final String getPlacementId() {
        return this.placementId;
    }

    @Nullable
    public final Map<String, Object> getUnityAdsShowOptions() {
        return this.unityAdsShowOptions;
    }

    public int hashCode() {
        Map<String, Object> r3 = this.unityAdsShowOptions;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.placementId;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (((r6 + r8) * 31) + Boolean.hashCode(this.isOfferwallAd)) * 31;
        String r10 = this.offerwallPlacementName;
        if (r10 == null) goto L15;
        r4 = r10.hashCode();
    L15:
        return r9 + r4;
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final boolean isOfferwallAd() {
        return this.isOfferwallAd;
    }

    @NotNull
    public String toString() {
        return "AndroidShowOptions(unityAdsShowOptions=" + this.unityAdsShowOptions + ", placementId=" + this.placementId + ", isOfferwallAd=" + this.isOfferwallAd + ", offerwallPlacementName=" + this.offerwallPlacementName + ')';
    }

    public /* synthetic */ AndroidShowOptions(Map r3, String r4, boolean r5, String r6, int r7, DefaultConstructorMarker r8) {
        if ((r7 & 2) == 0) goto L6;
        r4 = null;
    L6:
        if ((r7 & 4) == 0) goto L9;
        r5 = false;
    L9:
        if ((r7 & 8) == 0) goto L11;
        r6 = null;
    L11:
        this(r3, r4, r5, r6);
    }
}
