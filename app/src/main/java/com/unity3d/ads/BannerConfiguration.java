package com.unity3d.ads;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001:\u0001\u001cB[\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/unity3d/ads/BannerConfiguration;", "", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "", "bannerSize", "Lcom/unity3d/ads/BannerSize;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/unity3d/ads/BannerShowListener;", "extras", "", LegacyLoadUseCase.KEY_AD_MARKUP, "mediationInfo", "Lcom/unity3d/ads/MediationInfo;", "mediationAdUnitId", "<init>", "(Ljava/lang/String;Lcom/unity3d/ads/BannerSize;Lcom/unity3d/ads/BannerShowListener;Ljava/util/Map;Ljava/lang/String;Lcom/unity3d/ads/MediationInfo;Ljava/lang/String;)V", "getPlacementId", "()Ljava/lang/String;", "getBannerSize", "()Lcom/unity3d/ads/BannerSize;", "getListener", "()Lcom/unity3d/ads/BannerShowListener;", "getExtras", "()Ljava/util/Map;", "getAdMarkup", "getMediationInfo", "()Lcom/unity3d/ads/MediationInfo;", "getMediationAdUnitId", "Builder", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BannerConfiguration {

    @Nullable
    private final String adMarkup;

    @NotNull
    private final BannerSize bannerSize;

    @NotNull
    private final Map<String, String> extras;

    @NotNull
    private final BannerShowListener listener;

    @Nullable
    private final String mediationAdUnitId;

    @Nullable
    private final MediationInfo mediationInfo;

    @NotNull
    private final String placementId;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0003J\u001a\u0010\u0011\u001a\u00020\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\fJ\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003J\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/unity3d/ads/BannerConfiguration$Builder;", "", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "", "bannerSize", "Lcom/unity3d/ads/BannerSize;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/unity3d/ads/BannerShowListener;", "<init>", "(Ljava/lang/String;Lcom/unity3d/ads/BannerSize;Lcom/unity3d/ads/BannerShowListener;)V", LegacyLoadUseCase.KEY_AD_MARKUP, "extras", "", "mediationInfo", "Lcom/unity3d/ads/MediationInfo;", "mediationAdUnitId", "withAdMarkup", "withExtras", "withMediationInfo", "withMediationAdUnitId", InAppPurchaseConstants.METHOD_BUILD, "Lcom/unity3d/ads/BannerConfiguration;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {

        @Nullable
        private String adMarkup;

        @NotNull
        private final BannerSize bannerSize;

        @NotNull
        private Map<String, String> extras;

        @NotNull
        private final BannerShowListener listener;

        @Nullable
        private String mediationAdUnitId;

        @Nullable
        private MediationInfo mediationInfo;

        @NotNull
        private final String placementId;

        public Builder(@NotNull String r3, @NotNull BannerSize r4, @NotNull BannerShowListener r5) {
            Intrinsics.h(r3, HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID);
            Intrinsics.h(r4, "bannerSize");
            Intrinsics.h(r5, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            this.placementId = r3;
            this.bannerSize = r4;
            this.listener = r5;
            this.extras = MapsKt.j();
        }

        @NotNull
        public final BannerConfiguration build() {
            return new BannerConfiguration(this.placementId, this.bannerSize, this.listener, this.extras, this.adMarkup, this.mediationInfo, this.mediationAdUnitId, null);
        }

        @NotNull
        public final Builder withAdMarkup(@NotNull String r3) {
            Intrinsics.h(r3, LegacyLoadUseCase.KEY_AD_MARKUP);
            this.adMarkup = r3;
            return this;
        }

        @NotNull
        public final Builder withExtras(@NotNull Map<String, String> r3) {
            Intrinsics.h(r3, "extras");
            this.extras = r3;
            return this;
        }

        @NotNull
        public final Builder withMediationAdUnitId(@NotNull String r3) {
            Intrinsics.h(r3, "mediationAdUnitId");
            this.mediationAdUnitId = r3;
            return this;
        }

        @NotNull
        public final Builder withMediationInfo(@NotNull MediationInfo r3) {
            Intrinsics.h(r3, "mediationInfo");
            this.mediationInfo = r3;
            return this;
        }
    }

    public /* synthetic */ BannerConfiguration(String r3, BannerSize r4, BannerShowListener r5, Map r6, String r7, MediationInfo r8, String r9, DefaultConstructorMarker r10) {
        this(r3, r4, r5, r6, r7, r8, r9);
    }

    @Nullable
    public final String getAdMarkup() {
        return this.adMarkup;
    }

    @NotNull
    public final BannerSize getBannerSize() {
        return this.bannerSize;
    }

    @NotNull
    public final Map<String, String> getExtras() {
        return this.extras;
    }

    @NotNull
    public final BannerShowListener getListener() {
        return this.listener;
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

    private BannerConfiguration(String r3, BannerSize r4, BannerShowListener r5, Map<String, String> r6, String r7, MediationInfo r8, String r9) {
        this.placementId = r3;
        this.bannerSize = r4;
        this.listener = r5;
        this.extras = r6;
        this.adMarkup = r7;
        this.mediationInfo = r8;
        this.mediationAdUnitId = r9;
    }

    /* synthetic */ BannerConfiguration(String r9, BannerSize r10, BannerShowListener r11, Map r12, String r13, MediationInfo r14, String r15, int r16, DefaultConstructorMarker r17) {
        if ((r16 & 8) == 0) goto L5;
        r12 = MapsKt.j();
    L5:
        Map r4 = r12;
        if ((r16 & 16) == 0) goto L8;
        String r5 = null;
    L10:
        if ((r16 & 32) == 0) goto L12;
        MediationInfo r6 = null;
    L14:
        if ((r16 & 64) == 0) goto L16;
        String r7 = null;
    L17:
        this(r9, r10, r11, r4, r5, r6, r7);
        return;
    L16:
        r7 = r15;
        goto L17
    L12:
        r6 = r14;
        goto L14
    L8:
        r5 = r13;
        goto L10
    }
}
