package com.unity3d.ads;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\u0018\u00002\u00020\u0001:\u0001#B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bBa\b\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0007\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\t\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\f\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b!\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\"¨\u0006$"}, d2 = {"Lcom/unity3d/ads/TokenConfiguration;", "", "adFormat", "Lcom/unity3d/ads/AdFormat;", "extras", "", "", "<init>", "(Lcom/unity3d/ads/AdFormat;Ljava/util/Map;)V", "mediationInfo", "Lcom/unity3d/ads/MediationInfo;", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "bannerSize", "Lcom/unity3d/ads/BannerSize;", "mediationAdUnitId", "isNewApi", "", "(Lcom/unity3d/ads/AdFormat;Lcom/unity3d/ads/MediationInfo;Ljava/lang/String;Lcom/unity3d/ads/BannerSize;Ljava/lang/String;Ljava/util/Map;Z)V", "getAdFormat", "()Lcom/unity3d/ads/AdFormat;", "getExtras", "()Ljava/util/Map;", "_mediationInfo", "_placementId", "_bannerSize", "_mediationAdUnitId", "_isNewApi", "getMediationInfo", "()Lcom/unity3d/ads/MediationInfo;", "getPlacementId", "()Ljava/lang/String;", "getBannerSize", "()Lcom/unity3d/ads/BannerSize;", "getMediationAdUnitId", "()Z", "Builder", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TokenConfiguration {

    @Nullable
    private BannerSize _bannerSize;
    private boolean _isNewApi;

    @Nullable
    private String _mediationAdUnitId;

    @Nullable
    private MediationInfo _mediationInfo;

    @Nullable
    private String _placementId;

    @NotNull
    private final AdFormat adFormat;

    @NotNull
    private final Map<String, String> extras;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000f\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u0012\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\tJ\u001a\u0010\u0013\u001a\u00020\u00002\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000eJ\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/unity3d/ads/TokenConfiguration$Builder;", "", "adFormat", "Lcom/unity3d/ads/AdFormat;", "<init>", "(Lcom/unity3d/ads/AdFormat;)V", "mediationInfo", "Lcom/unity3d/ads/MediationInfo;", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "", "bannerSize", "Lcom/unity3d/ads/BannerSize;", "mediationAdUnitId", "extras", "", "withMediationInfo", "withPlacementId", "withBannerSize", "withMediationAdUnitId", "withExtras", InAppPurchaseConstants.METHOD_BUILD, "Lcom/unity3d/ads/TokenConfiguration;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {

        @NotNull
        private final AdFormat adFormat;

        @Nullable
        private BannerSize bannerSize;

        @NotNull
        private Map<String, String> extras;

        @Nullable
        private String mediationAdUnitId;

        @Nullable
        private MediationInfo mediationInfo;

        @Nullable
        private String placementId;

        public Builder(@NotNull AdFormat r3) {
            Intrinsics.h(r3, "adFormat");
            this.adFormat = r3;
            this.extras = MapsKt.j();
        }

        @NotNull
        public final TokenConfiguration build() {
            return new TokenConfiguration(this.adFormat, this.mediationInfo, this.placementId, this.bannerSize, this.mediationAdUnitId, this.extras, true, null);
        }

        @NotNull
        public final Builder withBannerSize(@Nullable BannerSize r3) {
            this.bannerSize = r3;
            return this;
        }

        @NotNull
        public final Builder withExtras(@NotNull Map<String, String> r3) {
            Intrinsics.h(r3, "extras");
            this.extras = r3;
            return this;
        }

        @NotNull
        public final Builder withMediationAdUnitId(@Nullable String r3) {
            this.mediationAdUnitId = r3;
            return this;
        }

        @NotNull
        public final Builder withMediationInfo(@Nullable MediationInfo r3) {
            this.mediationInfo = r3;
            return this;
        }

        @NotNull
        public final Builder withPlacementId(@Nullable String r3) {
            this.placementId = r3;
            return this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public TokenConfiguration(@NotNull AdFormat r3) {
        Intrinsics.h(r3, "adFormat");
        this(r3, null, 2, 0 == true ? 1 : 0);
    }

    @NotNull
    public final AdFormat getAdFormat() {
        return this.adFormat;
    }

    @Nullable
    public final BannerSize getBannerSize() {
        return this._bannerSize;
    }

    @NotNull
    public final Map<String, String> getExtras() {
        return this.extras;
    }

    @Nullable
    public final String getMediationAdUnitId() {
        return this._mediationAdUnitId;
    }

    @Nullable
    public final MediationInfo getMediationInfo() {
        return this._mediationInfo;
    }

    @Nullable
    public final String getPlacementId() {
        return this._placementId;
    }

    public final boolean isNewApi() {
        return this._isNewApi;
    }

    public /* synthetic */ TokenConfiguration(AdFormat r3, MediationInfo r4, String r5, BannerSize r6, String r7, Map r8, boolean r9, DefaultConstructorMarker r10) {
        this(r3, r4, r5, r6, r7, r8, r9);
    }

    @JvmOverloads
    public TokenConfiguration(@NotNull AdFormat r3, @NotNull Map<String, String> r4) {
        Intrinsics.h(r3, "adFormat");
        Intrinsics.h(r4, "extras");
        this.adFormat = r3;
        this.extras = r4;
    }

    public /* synthetic */ TokenConfiguration(AdFormat r3, Map r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L5;
        r4 = MapsKt.j();
    L5:
        this(r3, r4);
    }

    /* synthetic */ TokenConfiguration(AdFormat r3, MediationInfo r4, String r5, BannerSize r6, String r7, Map r8, boolean r9, int r10, DefaultConstructorMarker r11) {
        if ((r10 & 2) == 0) goto L6;
        r4 = null;
    L6:
        if ((r10 & 4) == 0) goto L9;
        r5 = null;
    L9:
        if ((r10 & 8) == 0) goto L12;
        r6 = null;
    L12:
        if ((r10 & 16) == 0) goto L15;
        r7 = null;
    L15:
        if ((r10 & 32) == 0) goto L18;
        r8 = MapsKt.j();
    L18:
        if ((r10 & 64) == 0) goto L20;
        r9 = false;
    L20:
        boolean r12 = r9;
        Map r13 = r8;
        String r14 = r7;
        BannerSize r15 = r6;
        this(r3, r4, r5, r15, r14, r13, r12);
    }

    private TokenConfiguration(AdFormat r3, MediationInfo r4, String r5, BannerSize r6, String r7, Map<String, String> r8, boolean r9) {
        this(r3, r8);
        this._mediationInfo = r4;
        this._placementId = r5;
        this._bannerSize = r6;
        this._mediationAdUnitId = r7;
        this._isNewApi = r9;
    }
}
