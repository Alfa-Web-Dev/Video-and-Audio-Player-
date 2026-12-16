package com.unity3d.ads.core.data.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\fHÆ\u0003J`\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006*"}, d2 = {"Lcom/unity3d/ads/core/data/model/AdRevenueData;", "", "eventId", "Ljava/util/UUID;", "revenue", "", "countryCode", "", "networkName", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "thirdPartyAdPlacementId", "adFormat", "Lcom/unity3d/ads/core/data/model/AdRevenueAdFormat;", "<init>", "(Ljava/util/UUID;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/unity3d/ads/core/data/model/AdRevenueAdFormat;)V", "getEventId", "()Ljava/util/UUID;", "getRevenue", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getCountryCode", "()Ljava/lang/String;", "getNetworkName", "getAdUnitId", "getThirdPartyAdPlacementId", "getAdFormat", "()Lcom/unity3d/ads/core/data/model/AdRevenueAdFormat;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/util/UUID;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/unity3d/ads/core/data/model/AdRevenueAdFormat;)Lcom/unity3d/ads/core/data/model/AdRevenueData;", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdRevenueData {

    @Nullable
    private final AdRevenueAdFormat adFormat;

    @Nullable
    private final String adUnitId;

    @Nullable
    private final String countryCode;

    @NotNull
    private final UUID eventId;

    @Nullable
    private final String networkName;

    @Nullable
    private final Double revenue;

    @Nullable
    private final String thirdPartyAdPlacementId;

    public AdRevenueData(@NotNull UUID r3, @Nullable Double r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8, @Nullable AdRevenueAdFormat r9) {
        Intrinsics.h(r3, "eventId");
        this.eventId = r3;
        this.revenue = r4;
        this.countryCode = r5;
        this.networkName = r6;
        this.adUnitId = r7;
        this.thirdPartyAdPlacementId = r8;
        this.adFormat = r9;
    }

    public static /* synthetic */ AdRevenueData copy$default(AdRevenueData r3, UUID r4, Double r5, String r6, String r7, String r8, String r9, AdRevenueAdFormat r10, int r11, Object r12) {
        if ((r11 & 1) == 0) goto L6;
        r4 = r3.eventId;
    L6:
        if ((r11 & 2) == 0) goto L9;
        r5 = r3.revenue;
    L9:
        if ((r11 & 4) == 0) goto L12;
        r6 = r3.countryCode;
    L12:
        if ((r11 & 8) == 0) goto L15;
        r7 = r3.networkName;
    L15:
        if ((r11 & 16) == 0) goto L18;
        r8 = r3.adUnitId;
    L18:
        if ((r11 & 32) == 0) goto L21;
        r9 = r3.thirdPartyAdPlacementId;
    L21:
        if ((r11 & 64) == 0) goto L23;
        r10 = r3.adFormat;
    L23:
        String r13 = r9;
        AdRevenueAdFormat r14 = r10;
        String r15 = r7;
        String r16 = r8;
        String r17 = r6;
        UUID r18 = r4;
        return r3.copy(r18, r5, r17, r15, r16, r13, r14);
    }

    @NotNull
    public final UUID component1() {
        return this.eventId;
    }

    @Nullable
    public final Double component2() {
        return this.revenue;
    }

    @Nullable
    public final String component3() {
        return this.countryCode;
    }

    @Nullable
    public final String component4() {
        return this.networkName;
    }

    @Nullable
    public final String component5() {
        return this.adUnitId;
    }

    @Nullable
    public final String component6() {
        return this.thirdPartyAdPlacementId;
    }

    @Nullable
    public final AdRevenueAdFormat component7() {
        return this.adFormat;
    }

    @NotNull
    public final AdRevenueData copy(@NotNull UUID r10, @Nullable Double r11, @Nullable String r12, @Nullable String r13, @Nullable String r14, @Nullable String r15, @Nullable AdRevenueAdFormat r16) {
        Intrinsics.h(r10, "eventId");
        return new AdRevenueData(r10, r11, r12, r13, r14, r15, r16);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof AdRevenueData) == true) goto L8;
        return false;
    L8:
        AdRevenueData r6 = (AdRevenueData) r5;
        if (Intrinsics.c(this.eventId, r6.eventId) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.revenue, r6.revenue) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.countryCode, r6.countryCode) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.networkName, r6.networkName) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.adUnitId, r6.adUnitId) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.thirdPartyAdPlacementId, r6.thirdPartyAdPlacementId) == true) goto L27;
        return false;
    L27:
        if (this.adFormat == r6.adFormat) goto L29;
        return false;
    L29:
        return true;
    }

    @Nullable
    public final AdRevenueAdFormat getAdFormat() {
        return this.adFormat;
    }

    @Nullable
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @Nullable
    public final String getCountryCode() {
        return this.countryCode;
    }

    @NotNull
    public final UUID getEventId() {
        return this.eventId;
    }

    @Nullable
    public final String getNetworkName() {
        return this.networkName;
    }

    @Nullable
    public final Double getRevenue() {
        return this.revenue;
    }

    @Nullable
    public final String getThirdPartyAdPlacementId() {
        return this.thirdPartyAdPlacementId;
    }

    public int hashCode() {
        int r3 = this.eventId.hashCode() * 31;
        Double r4 = this.revenue;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        String r8 = this.countryCode;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (r7 + r9) * 31;
        String r11 = this.networkName;
        if (r11 != null) goto L13;
        int r12 = 0;
    L14:
        int r13 = (r10 + r12) * 31;
        String r14 = this.adUnitId;
        if (r14 != null) goto L17;
        int r15 = 0;
    L18:
        int r16 = (r13 + r15) * 31;
        String r17 = this.thirdPartyAdPlacementId;
        if (r17 != null) goto L21;
        int r18 = 0;
    L22:
        int r19 = (r16 + r18) * 31;
        AdRevenueAdFormat r20 = this.adFormat;
        if (r20 == null) goto L27;
        r5 = r20.hashCode();
    L27:
        return r19 + r5;
    L21:
        r18 = r17.hashCode();
        goto L22
    L17:
        r15 = r14.hashCode();
        goto L18
    L13:
        r12 = r11.hashCode();
        goto L14
    L9:
        r9 = r8.hashCode();
        goto L10
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "AdRevenueData(eventId=" + this.eventId + ", revenue=" + this.revenue + ", countryCode=" + this.countryCode + ", networkName=" + this.networkName + ", adUnitId=" + this.adUnitId + ", thirdPartyAdPlacementId=" + this.thirdPartyAdPlacementId + ", adFormat=" + this.adFormat + ')';
    }

    public /* synthetic */ AdRevenueData(UUID r3, Double r4, String r5, String r6, String r7, String r8, AdRevenueAdFormat r9, int r10, DefaultConstructorMarker r11) {
        if ((r10 & 1) == 0) goto L5;
        r3 = UUID.randomUUID();
    L5:
        this(r3, r4, r5, r6, r7, r8, r9);
    }
}
