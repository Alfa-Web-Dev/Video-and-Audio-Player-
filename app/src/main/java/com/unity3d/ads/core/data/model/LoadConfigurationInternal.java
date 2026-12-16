package com.unity3d.ads.core.data.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.core.domain.LegacyLoadUseCase;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003JM\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;", "", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "", LegacyLoadUseCase.KEY_AD_MARKUP, "mediationAdUnitId", "mediationInfo", "Lcom/unity3d/ads/MediationInfo;", "extras", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/unity3d/ads/MediationInfo;Ljava/util/Map;)V", "getPlacementId", "()Ljava/lang/String;", "getAdMarkup", "getMediationAdUnitId", "getMediationInfo", "()Lcom/unity3d/ads/MediationInfo;", "getExtras", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LoadConfigurationInternal {

    @Nullable
    private final String adMarkup;

    @NotNull
    private final Map<String, String> extras;

    @Nullable
    private final String mediationAdUnitId;

    @Nullable
    private final MediationInfo mediationInfo;

    @NotNull
    private final String placementId;

    public LoadConfigurationInternal(@NotNull String r3, @Nullable String r4, @Nullable String r5, @Nullable MediationInfo r6, @NotNull Map<String, String> r7) {
        Intrinsics.h(r3, HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID);
        Intrinsics.h(r7, "extras");
        this.placementId = r3;
        this.adMarkup = r4;
        this.mediationAdUnitId = r5;
        this.mediationInfo = r6;
        this.extras = r7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LoadConfigurationInternal copy$default(LoadConfigurationInternal r3, String r4, String r5, String r6, MediationInfo r7, Map r8, int r9, Object r10) {
        if ((r9 & 1) == 0) goto L6;
        r4 = r3.placementId;
    L6:
        if ((r9 & 2) == 0) goto L9;
        r5 = r3.adMarkup;
    L9:
        if ((r9 & 4) == 0) goto L12;
        r6 = r3.mediationAdUnitId;
    L12:
        if ((r9 & 8) == 0) goto L15;
        r7 = r3.mediationInfo;
    L15:
        if ((r9 & 16) == 0) goto L17;
        r8 = r3.extras;
    L17:
        MediationInfo r11 = r7;
        Map r12 = r8;
        String r13 = r6;
        String r14 = r4;
        return r3.copy(r14, r5, r13, r11, r12);
    }

    @NotNull
    public final String component1() {
        return this.placementId;
    }

    @Nullable
    public final String component2() {
        return this.adMarkup;
    }

    @Nullable
    public final String component3() {
        return this.mediationAdUnitId;
    }

    @Nullable
    public final MediationInfo component4() {
        return this.mediationInfo;
    }

    @NotNull
    public final Map<String, String> component5() {
        return this.extras;
    }

    @NotNull
    public final LoadConfigurationInternal copy(@NotNull String r8, @Nullable String r9, @Nullable String r10, @Nullable MediationInfo r11, @NotNull Map<String, String> r12) {
        Intrinsics.h(r8, HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID);
        Intrinsics.h(r12, "extras");
        return new LoadConfigurationInternal(r8, r9, r10, r11, r12);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof LoadConfigurationInternal) == true) goto L8;
        return false;
    L8:
        LoadConfigurationInternal r6 = (LoadConfigurationInternal) r5;
        if (Intrinsics.c(this.placementId, r6.placementId) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.adMarkup, r6.adMarkup) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.mediationAdUnitId, r6.mediationAdUnitId) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.mediationInfo, r6.mediationInfo) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.extras, r6.extras) == true) goto L23;
        return false;
    L23:
        return true;
    }

    @Nullable
    public final String getAdMarkup() {
        return this.adMarkup;
    }

    @NotNull
    public final Map<String, String> getExtras() {
        return this.extras;
    }

    @Nullable
    public final String getMediationAdUnitId() {
        return this.mediationAdUnitId;
    }

    @Nullable
    public final MediationInfo getMediationInfo() {
        return this.mediationInfo;
    }

    @NotNull
    public final String getPlacementId() {
        return this.placementId;
    }

    public int hashCode() {
        int r3 = this.placementId.hashCode() * 31;
        String r4 = this.adMarkup;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        String r8 = this.mediationAdUnitId;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (r7 + r9) * 31;
        MediationInfo r11 = this.mediationInfo;
        if (r11 == null) goto L15;
        r5 = r11.hashCode();
    L15:
        return ((r10 + r5) * 31) + this.extras.hashCode();
    L9:
        r9 = r8.hashCode();
        goto L10
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "LoadConfigurationInternal(placementId=" + this.placementId + ", adMarkup=" + this.adMarkup + ", mediationAdUnitId=" + this.mediationAdUnitId + ", mediationInfo=" + this.mediationInfo + ", extras=" + this.extras + ')';
    }

    public /* synthetic */ LoadConfigurationInternal(String r3, String r4, String r5, MediationInfo r6, Map r7, int r8, DefaultConstructorMarker r9) {
        if ((r8 & 4) == 0) goto L6;
        r5 = null;
    L6:
        if ((r8 & 8) == 0) goto L9;
        r6 = null;
    L9:
        if ((r8 & 16) == 0) goto L11;
        r7 = MapsKt.j();
    L11:
        Map r10 = r7;
        this(r3, r4, r5, r6, r10);
    }
}
