package com.unity3d.ads.core.data.model;

import android.app.Activity;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.protobuf.ByteString;
import com.unity3d.ads.LoadConfiguration;
import com.unity3d.ads.ShowConfiguration;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import gatewayprotocol.v1.AdResponseOuterClass;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bD\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001hBÅ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\n\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0015\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!¢\u0006\u0004\b\"\u0010#J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0005HÆ\u0003J\t\u0010S\u001a\u00020\u0007HÆ\u0003J\t\u0010T\u001a\u00020\u0005HÆ\u0003J\t\u0010U\u001a\u00020\nHÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010Y\u001a\u00020\u0010HÆ\u0003J\t\u0010Z\u001a\u00020\nHÆ\u0003J\t\u0010[\u001a\u00020\u0013HÆ\u0003J\u0011\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015HÆ\u0003J\u000f\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00180\u0015HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u001cHÆ\u0003J\u0011\u0010`\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eHÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010!HÆ\u0003JÕ\u0001\u0010b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00152\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00152\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!HÆ\u0001J\u0013\u0010c\u001a\u00020\n2\b\u0010d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010e\u001a\u00020fHÖ\u0001J\t\u0010g\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010'\"\u0004\b+\u0010,R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010-\"\u0004\b.\u0010/R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010)\"\u0004\b1\u00102R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010)\"\u0004\b6\u00102R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0011\u0010\u0011\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010-R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\"\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010<\"\u0004\b@\u0010>R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010N\"\u0004\bO\u0010P¨\u0006i"}, d2 = {"Lcom/unity3d/ads/core/data/model/AdObject;", "", "adScope", "Lkotlinx/coroutines/CoroutineScope;", "opportunityId", "Lcom/google/protobuf/ByteString;", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "", HandleInvocationsFromAdViewer.KEY_TRACKING_TOKEN, "isOfferwallAd", "", "offerwallPlacementName", "adPlayer", "Lcom/unity3d/ads/adplayer/AdPlayer;", "playerServerId", HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, "Lcom/unity3d/ads/UnityAdsLoadOptions;", HandleInvocationsFromAdViewer.KEY_IS_HEADER_BIDDING, "adType", "Lgatewayprotocol/v1/DiagnosticEventRequestOuterClass$DiagnosticAdType;", "ttl", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlin/time/Duration;", "state", "Lcom/unity3d/ads/core/data/model/AdObjectState;", "loadConfiguration", "Lcom/unity3d/ads/LoadConfiguration;", "showConfiguration", "Lcom/unity3d/ads/ShowConfiguration;", "activity", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "webViewLessLoadingRequiredData", "Lcom/unity3d/ads/core/data/model/AdObject$WebViewLessLoadingRequiredData;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/google/protobuf/ByteString;Ljava/lang/String;Lcom/google/protobuf/ByteString;ZLjava/lang/String;Lcom/unity3d/ads/adplayer/AdPlayer;Ljava/lang/String;Lcom/unity3d/ads/UnityAdsLoadOptions;ZLgatewayprotocol/v1/DiagnosticEventRequestOuterClass$DiagnosticAdType;Lkotlinx/coroutines/flow/MutableStateFlow;Lkotlinx/coroutines/flow/MutableStateFlow;Lcom/unity3d/ads/LoadConfiguration;Lcom/unity3d/ads/ShowConfiguration;Ljava/lang/ref/WeakReference;Lcom/unity3d/ads/core/data/model/AdObject$WebViewLessLoadingRequiredData;)V", "getAdScope", "()Lkotlinx/coroutines/CoroutineScope;", "getOpportunityId", "()Lcom/google/protobuf/ByteString;", "getPlacementId", "()Ljava/lang/String;", "getTrackingToken", "setTrackingToken", "(Lcom/google/protobuf/ByteString;)V", "()Z", "setOfferwallAd", "(Z)V", "getOfferwallPlacementName", "setOfferwallPlacementName", "(Ljava/lang/String;)V", "getAdPlayer", "()Lcom/unity3d/ads/adplayer/AdPlayer;", "getPlayerServerId", "setPlayerServerId", "getLoadOptions", "()Lcom/unity3d/ads/UnityAdsLoadOptions;", "getAdType", "()Lgatewayprotocol/v1/DiagnosticEventRequestOuterClass$DiagnosticAdType;", "getTtl", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "setTtl", "(Lkotlinx/coroutines/flow/MutableStateFlow;)V", "getState", "setState", "getLoadConfiguration", "()Lcom/unity3d/ads/LoadConfiguration;", "setLoadConfiguration", "(Lcom/unity3d/ads/LoadConfiguration;)V", "getShowConfiguration", "()Lcom/unity3d/ads/ShowConfiguration;", "setShowConfiguration", "(Lcom/unity3d/ads/ShowConfiguration;)V", "getActivity", "()Ljava/lang/ref/WeakReference;", "setActivity", "(Ljava/lang/ref/WeakReference;)V", "getWebViewLessLoadingRequiredData", "()Lcom/unity3d/ads/core/data/model/AdObject$WebViewLessLoadingRequiredData;", "setWebViewLessLoadingRequiredData", "(Lcom/unity3d/ads/core/data/model/AdObject$WebViewLessLoadingRequiredData;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "WebViewLessLoadingRequiredData", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdObject {

    @Nullable
    private WeakReference<Activity> activity;

    @Nullable
    private final AdPlayer adPlayer;

    @NotNull
    private final CoroutineScope adScope;

    @NotNull
    private final DiagnosticEventRequestOuterClass.DiagnosticAdType adType;
    private final boolean isHeaderBidding;
    private boolean isOfferwallAd;

    @Nullable
    private LoadConfiguration loadConfiguration;

    @NotNull
    private final UnityAdsLoadOptions loadOptions;

    @Nullable
    private String offerwallPlacementName;

    @NotNull
    private final ByteString opportunityId;

    @NotNull
    private final String placementId;

    @Nullable
    private String playerServerId;

    @Nullable
    private ShowConfiguration showConfiguration;

    @NotNull
    private MutableStateFlow<AdObjectState> state;

    @NotNull
    private ByteString trackingToken;

    @NotNull
    private MutableStateFlow<Duration> ttl;

    @Nullable
    private WebViewLessLoadingRequiredData webViewLessLoadingRequiredData;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/unity3d/ads/core/data/model/AdObject$WebViewLessLoadingRequiredData;", "", "webviewUrl", "", "adResponse", "Lgatewayprotocol/v1/AdResponseOuterClass$AdResponse;", "adRefreshState", "Lcom/unity3d/ads/core/data/model/AdRefreshState;", "<init>", "(Ljava/lang/String;Lgatewayprotocol/v1/AdResponseOuterClass$AdResponse;Lcom/unity3d/ads/core/data/model/AdRefreshState;)V", "getWebviewUrl", "()Ljava/lang/String;", "getAdResponse", "()Lgatewayprotocol/v1/AdResponseOuterClass$AdResponse;", "setAdResponse", "(Lgatewayprotocol/v1/AdResponseOuterClass$AdResponse;)V", "getAdRefreshState", "()Lcom/unity3d/ads/core/data/model/AdRefreshState;", "setAdRefreshState", "(Lcom/unity3d/ads/core/data/model/AdRefreshState;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class WebViewLessLoadingRequiredData {

        @Nullable
        private AdRefreshState adRefreshState;

        @NotNull
        private AdResponseOuterClass.AdResponse adResponse;

        @NotNull
        private final String webviewUrl;

        public WebViewLessLoadingRequiredData(@NotNull String r3, @NotNull AdResponseOuterClass.AdResponse r4, @Nullable AdRefreshState r5) {
            Intrinsics.h(r3, "webviewUrl");
            Intrinsics.h(r4, "adResponse");
            this.webviewUrl = r3;
            this.adResponse = r4;
            this.adRefreshState = r5;
        }

        public static /* synthetic */ WebViewLessLoadingRequiredData copy$default(WebViewLessLoadingRequiredData r3, String r4, AdResponseOuterClass.AdResponse r5, AdRefreshState r6, int r7, Object r8) {
            if ((r7 & 1) == 0) goto L6;
            r4 = r3.webviewUrl;
        L6:
            if ((r7 & 2) == 0) goto L9;
            r5 = r3.adResponse;
        L9:
            if ((r7 & 4) == 0) goto L12;
            r6 = r3.adRefreshState;
        L12:
            return r3.copy(r4, r5, r6);
        }

        @NotNull
        public final String component1() {
            return this.webviewUrl;
        }

        @NotNull
        public final AdResponseOuterClass.AdResponse component2() {
            return this.adResponse;
        }

        @Nullable
        public final AdRefreshState component3() {
            return this.adRefreshState;
        }

        @NotNull
        public final WebViewLessLoadingRequiredData copy(@NotNull String r3, @NotNull AdResponseOuterClass.AdResponse r4, @Nullable AdRefreshState r5) {
            Intrinsics.h(r3, "webviewUrl");
            Intrinsics.h(r4, "adResponse");
            return new WebViewLessLoadingRequiredData(r3, r4, r5);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof WebViewLessLoadingRequiredData) == true) goto L8;
            return false;
        L8:
            WebViewLessLoadingRequiredData r6 = (WebViewLessLoadingRequiredData) r5;
            if (Intrinsics.c(this.webviewUrl, r6.webviewUrl) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.adResponse, r6.adResponse) == true) goto L15;
            return false;
        L15:
            if (this.adRefreshState == r6.adRefreshState) goto L17;
            return false;
        L17:
            return true;
        }

        @Nullable
        public final AdRefreshState getAdRefreshState() {
            return this.adRefreshState;
        }

        @NotNull
        public final AdResponseOuterClass.AdResponse getAdResponse() {
            return this.adResponse;
        }

        @NotNull
        public final String getWebviewUrl() {
            return this.webviewUrl;
        }

        public int hashCode() {
            int r3 = ((this.webviewUrl.hashCode() * 31) + this.adResponse.hashCode()) * 31;
            AdRefreshState r4 = this.adRefreshState;
            if (r4 != null) goto L5;
            int r5 = 0;
        L7:
            return r3 + r5;
        L5:
            r5 = r4.hashCode();
            goto L7
        }

        public final void setAdRefreshState(@Nullable AdRefreshState r3) {
            this.adRefreshState = r3;
        }

        public final void setAdResponse(@NotNull AdResponseOuterClass.AdResponse r3) {
            Intrinsics.h(r3, "<set-?>");
            this.adResponse = r3;
        }

        @NotNull
        public String toString() {
            return "WebViewLessLoadingRequiredData(webviewUrl=" + this.webviewUrl + ", adResponse=" + this.adResponse + ", adRefreshState=" + this.adRefreshState + ')';
        }

        public /* synthetic */ WebViewLessLoadingRequiredData(String r3, AdResponseOuterClass.AdResponse r4, AdRefreshState r5, int r6, DefaultConstructorMarker r7) {
            if ((r6 & 4) == 0) goto L5;
            r5 = null;
        L5:
            this(r3, r4, r5);
        }
    }

    public AdObject(@NotNull CoroutineScope r4, @NotNull ByteString r5, @NotNull String r6, @NotNull ByteString r7, boolean r8, @Nullable String r9, @Nullable AdPlayer r10, @Nullable String r11, @NotNull UnityAdsLoadOptions r12, boolean r13, @NotNull DiagnosticEventRequestOuterClass.DiagnosticAdType r14, @NotNull MutableStateFlow<Duration> r15, @NotNull MutableStateFlow<AdObjectState> r16, @Nullable LoadConfiguration r17, @Nullable ShowConfiguration r18, @Nullable WeakReference<Activity> r19, @Nullable WebViewLessLoadingRequiredData r20) {
        Intrinsics.h(r4, "adScope");
        Intrinsics.h(r5, "opportunityId");
        Intrinsics.h(r6, HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID);
        Intrinsics.h(r7, HandleInvocationsFromAdViewer.KEY_TRACKING_TOKEN);
        Intrinsics.h(r12, HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS);
        Intrinsics.h(r14, "adType");
        Intrinsics.h(r15, "ttl");
        Intrinsics.h(r16, "state");
        this.adScope = r4;
        this.opportunityId = r5;
        this.placementId = r6;
        this.trackingToken = r7;
        this.isOfferwallAd = r8;
        this.offerwallPlacementName = r9;
        this.adPlayer = r10;
        this.playerServerId = r11;
        this.loadOptions = r12;
        this.isHeaderBidding = r13;
        this.adType = r14;
        this.ttl = r15;
        this.state = r16;
        this.loadConfiguration = r17;
        this.showConfiguration = r18;
        this.activity = r19;
        this.webViewLessLoadingRequiredData = r20;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdObject copy$default(AdObject r17, CoroutineScope r18, ByteString r19, String r20, ByteString r21, boolean r22, String r23, AdPlayer r24, String r25, UnityAdsLoadOptions r26, boolean r27, DiagnosticEventRequestOuterClass.DiagnosticAdType r28, MutableStateFlow r29, MutableStateFlow r30, LoadConfiguration r31, ShowConfiguration r32, WeakReference r33, WebViewLessLoadingRequiredData r34, int r35, Object r36) {
        if ((r35 & 1) == 0) goto L5;
        CoroutineScope r3 = r17.adScope;
    L7:
        if ((r35 & 2) == 0) goto L9;
        ByteString r4 = r17.opportunityId;
    L11:
        if ((r35 & 4) == 0) goto L13;
        String r5 = r17.placementId;
    L15:
        if ((r35 & 8) == 0) goto L17;
        ByteString r6 = r17.trackingToken;
    L19:
        if ((r35 & 16) == 0) goto L21;
        boolean r7 = r17.isOfferwallAd;
    L23:
        if ((r35 & 32) == 0) goto L25;
        String r8 = r17.offerwallPlacementName;
    L27:
        if ((r35 & 64) == 0) goto L29;
        AdPlayer r9 = r17.adPlayer;
    L31:
        if ((r35 & 128) == 0) goto L33;
        String r10 = r17.playerServerId;
    L35:
        if ((r35 & 256) == 0) goto L37;
        UnityAdsLoadOptions r11 = r17.loadOptions;
    L39:
        if ((r35 & 512) == 0) goto L41;
        boolean r12 = r17.isHeaderBidding;
    L43:
        if ((r35 & 1024) == 0) goto L45;
        DiagnosticEventRequestOuterClass.DiagnosticAdType r13 = r17.adType;
    L47:
        if ((r35 & 2048) == 0) goto L49;
        MutableStateFlow r14 = r17.ttl;
    L51:
        if ((r35 & 4096) == 0) goto L53;
        MutableStateFlow r15 = r17.state;
    L55:
        if ((r35 & 8192) == 0) goto L57;
        LoadConfiguration r16 = r17.loadConfiguration;
    L58:
        CoroutineScope r110 = r3;
        if ((r35 & 16384) == 0) goto L61;
        ShowConfiguration r37 = r17.showConfiguration;
    L63:
        if ((r35 & 32768) == 0) goto L65;
        WeakReference r38 = r17.activity;
    L67:
        if ((r35 & 65536) == 0) goto L69;
        WeakReference r111 = r38;
        WeakReference r39 = r111;
        WebViewLessLoadingRequiredData r310 = r17.webViewLessLoadingRequiredData;
    L71:
        return r17.copy(r110, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r37, r39, r310);
    L69:
        r310 = r34;
        r39 = r38;
        goto L71
    L65:
        r38 = r33;
        goto L67
    L61:
        r37 = r32;
        goto L63
    L57:
        r16 = r31;
        goto L58
    L53:
        r15 = r30;
        goto L55
    L49:
        r14 = r29;
        goto L51
    L45:
        r13 = r28;
        goto L47
    L41:
        r12 = r27;
        goto L43
    L37:
        r11 = r26;
        goto L39
    L33:
        r10 = r25;
        goto L35
    L29:
        r9 = r24;
        goto L31
    L25:
        r8 = r23;
        goto L27
    L21:
        r7 = r22;
        goto L23
    L17:
        r6 = r21;
        goto L19
    L13:
        r5 = r20;
        goto L15
    L9:
        r4 = r19;
        goto L11
    L5:
        r3 = r18;
        goto L7
    }

    @NotNull
    public final CoroutineScope component1() {
        return this.adScope;
    }

    public final boolean component10() {
        return this.isHeaderBidding;
    }

    @NotNull
    public final DiagnosticEventRequestOuterClass.DiagnosticAdType component11() {
        return this.adType;
    }

    @NotNull
    public final MutableStateFlow<Duration> component12() {
        return this.ttl;
    }

    @NotNull
    public final MutableStateFlow<AdObjectState> component13() {
        return this.state;
    }

    @Nullable
    public final LoadConfiguration component14() {
        return this.loadConfiguration;
    }

    @Nullable
    public final ShowConfiguration component15() {
        return this.showConfiguration;
    }

    @Nullable
    public final WeakReference<Activity> component16() {
        return this.activity;
    }

    @Nullable
    public final WebViewLessLoadingRequiredData component17() {
        return this.webViewLessLoadingRequiredData;
    }

    @NotNull
    public final ByteString component2() {
        return this.opportunityId;
    }

    @NotNull
    public final String component3() {
        return this.placementId;
    }

    @NotNull
    public final ByteString component4() {
        return this.trackingToken;
    }

    public final boolean component5() {
        return this.isOfferwallAd;
    }

    @Nullable
    public final String component6() {
        return this.offerwallPlacementName;
    }

    @Nullable
    public final AdPlayer component7() {
        return this.adPlayer;
    }

    @Nullable
    public final String component8() {
        return this.playerServerId;
    }

    @NotNull
    public final UnityAdsLoadOptions component9() {
        return this.loadOptions;
    }

    @NotNull
    public final AdObject copy(@NotNull CoroutineScope r20, @NotNull ByteString r21, @NotNull String r22, @NotNull ByteString r23, boolean r24, @Nullable String r25, @Nullable AdPlayer r26, @Nullable String r27, @NotNull UnityAdsLoadOptions r28, boolean r29, @NotNull DiagnosticEventRequestOuterClass.DiagnosticAdType r30, @NotNull MutableStateFlow<Duration> r31, @NotNull MutableStateFlow<AdObjectState> r32, @Nullable LoadConfiguration r33, @Nullable ShowConfiguration r34, @Nullable WeakReference<Activity> r35, @Nullable WebViewLessLoadingRequiredData r36) {
        Intrinsics.h(r20, "adScope");
        Intrinsics.h(r21, "opportunityId");
        Intrinsics.h(r22, HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID);
        Intrinsics.h(r23, HandleInvocationsFromAdViewer.KEY_TRACKING_TOKEN);
        Intrinsics.h(r28, HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS);
        Intrinsics.h(r30, "adType");
        Intrinsics.h(r31, "ttl");
        Intrinsics.h(r32, "state");
        return new AdObject(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof AdObject) == true) goto L8;
        return false;
    L8:
        AdObject r6 = (AdObject) r5;
        if (Intrinsics.c(this.adScope, r6.adScope) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.opportunityId, r6.opportunityId) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.placementId, r6.placementId) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.trackingToken, r6.trackingToken) == true) goto L21;
        return false;
    L21:
        if (this.isOfferwallAd == r6.isOfferwallAd) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.offerwallPlacementName, r6.offerwallPlacementName) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.adPlayer, r6.adPlayer) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.playerServerId, r6.playerServerId) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.loadOptions, r6.loadOptions) == true) goto L36;
        return false;
    L36:
        if (this.isHeaderBidding == r6.isHeaderBidding) goto L39;
        return false;
    L39:
        if (this.adType == r6.adType) goto L42;
        return false;
    L42:
        if (Intrinsics.c(this.ttl, r6.ttl) == true) goto L45;
        return false;
    L45:
        if (Intrinsics.c(this.state, r6.state) == true) goto L48;
        return false;
    L48:
        if (Intrinsics.c(this.loadConfiguration, r6.loadConfiguration) == true) goto L51;
        return false;
    L51:
        if (Intrinsics.c(this.showConfiguration, r6.showConfiguration) == true) goto L54;
        return false;
    L54:
        if (Intrinsics.c(this.activity, r6.activity) == true) goto L57;
        return false;
    L57:
        if (Intrinsics.c(this.webViewLessLoadingRequiredData, r6.webViewLessLoadingRequiredData) == true) goto L59;
        return false;
    L59:
        return true;
    }

    @Nullable
    public final WeakReference<Activity> getActivity() {
        return this.activity;
    }

    @Nullable
    public final AdPlayer getAdPlayer() {
        return this.adPlayer;
    }

    @NotNull
    public final CoroutineScope getAdScope() {
        return this.adScope;
    }

    @NotNull
    public final DiagnosticEventRequestOuterClass.DiagnosticAdType getAdType() {
        return this.adType;
    }

    @Nullable
    public final LoadConfiguration getLoadConfiguration() {
        return this.loadConfiguration;
    }

    @NotNull
    public final UnityAdsLoadOptions getLoadOptions() {
        return this.loadOptions;
    }

    @Nullable
    public final String getOfferwallPlacementName() {
        return this.offerwallPlacementName;
    }

    @NotNull
    public final ByteString getOpportunityId() {
        return this.opportunityId;
    }

    @NotNull
    public final String getPlacementId() {
        return this.placementId;
    }

    @Nullable
    public final String getPlayerServerId() {
        return this.playerServerId;
    }

    @Nullable
    public final ShowConfiguration getShowConfiguration() {
        return this.showConfiguration;
    }

    @NotNull
    public final MutableStateFlow<AdObjectState> getState() {
        return this.state;
    }

    @NotNull
    public final ByteString getTrackingToken() {
        return this.trackingToken;
    }

    @NotNull
    public final MutableStateFlow<Duration> getTtl() {
        return this.ttl;
    }

    @Nullable
    public final WebViewLessLoadingRequiredData getWebViewLessLoadingRequiredData() {
        return this.webViewLessLoadingRequiredData;
    }

    public int hashCode() {
        int r3 = ((((((((this.adScope.hashCode() * 31) + this.opportunityId.hashCode()) * 31) + this.placementId.hashCode()) * 31) + this.trackingToken.hashCode()) * 31) + Boolean.hashCode(this.isOfferwallAd)) * 31;
        String r4 = this.offerwallPlacementName;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        AdPlayer r8 = this.adPlayer;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (r7 + r9) * 31;
        String r11 = this.playerServerId;
        if (r11 != null) goto L13;
        int r12 = 0;
    L14:
        int r13 = (((((((((((r10 + r12) * 31) + this.loadOptions.hashCode()) * 31) + Boolean.hashCode(this.isHeaderBidding)) * 31) + this.adType.hashCode()) * 31) + this.ttl.hashCode()) * 31) + this.state.hashCode()) * 31;
        LoadConfiguration r14 = this.loadConfiguration;
        if (r14 != null) goto L17;
        int r15 = 0;
    L18:
        int r16 = (r13 + r15) * 31;
        ShowConfiguration r17 = this.showConfiguration;
        if (r17 != null) goto L21;
        int r18 = 0;
    L22:
        int r19 = (r16 + r18) * 31;
        WeakReference<Activity> r20 = this.activity;
        if (r20 != null) goto L25;
        int r21 = 0;
    L26:
        int r22 = (r19 + r21) * 31;
        WebViewLessLoadingRequiredData r23 = this.webViewLessLoadingRequiredData;
        if (r23 == null) goto L31;
        r5 = r23.hashCode();
    L31:
        return r22 + r5;
    L25:
        r21 = r20.hashCode();
        goto L26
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

    public final boolean isHeaderBidding() {
        return this.isHeaderBidding;
    }

    public final boolean isOfferwallAd() {
        return this.isOfferwallAd;
    }

    public final void setActivity(@Nullable WeakReference<Activity> r3) {
        this.activity = r3;
    }

    public final void setLoadConfiguration(@Nullable LoadConfiguration r3) {
        this.loadConfiguration = r3;
    }

    public final void setOfferwallAd(boolean r3) {
        this.isOfferwallAd = r3;
    }

    public final void setOfferwallPlacementName(@Nullable String r3) {
        this.offerwallPlacementName = r3;
    }

    public final void setPlayerServerId(@Nullable String r3) {
        this.playerServerId = r3;
    }

    public final void setShowConfiguration(@Nullable ShowConfiguration r3) {
        this.showConfiguration = r3;
    }

    public final void setState(@NotNull MutableStateFlow<AdObjectState> r3) {
        Intrinsics.h(r3, "<set-?>");
        this.state = r3;
    }

    public final void setTrackingToken(@NotNull ByteString r3) {
        Intrinsics.h(r3, "<set-?>");
        this.trackingToken = r3;
    }

    public final void setTtl(@NotNull MutableStateFlow<Duration> r3) {
        Intrinsics.h(r3, "<set-?>");
        this.ttl = r3;
    }

    public final void setWebViewLessLoadingRequiredData(@Nullable WebViewLessLoadingRequiredData r3) {
        this.webViewLessLoadingRequiredData = r3;
    }

    @NotNull
    public String toString() {
        return "AdObject(adScope=" + this.adScope + ", opportunityId=" + this.opportunityId + ", placementId=" + this.placementId + ", trackingToken=" + this.trackingToken + ", isOfferwallAd=" + this.isOfferwallAd + ", offerwallPlacementName=" + this.offerwallPlacementName + ", adPlayer=" + this.adPlayer + ", playerServerId=" + this.playerServerId + ", loadOptions=" + this.loadOptions + ", isHeaderBidding=" + this.isHeaderBidding + ", adType=" + this.adType + ", ttl=" + this.ttl + ", state=" + this.state + ", loadConfiguration=" + this.loadConfiguration + ", showConfiguration=" + this.showConfiguration + ", activity=" + this.activity + ", webViewLessLoadingRequiredData=" + this.webViewLessLoadingRequiredData + ')';
    }

    public /* synthetic */ AdObject(CoroutineScope r21, ByteString r22, String r23, ByteString r24, boolean r25, String r26, AdPlayer r27, String r28, UnityAdsLoadOptions r29, boolean r30, DiagnosticEventRequestOuterClass.DiagnosticAdType r31, MutableStateFlow r32, MutableStateFlow r33, LoadConfiguration r34, ShowConfiguration r35, WeakReference r36, WebViewLessLoadingRequiredData r37, int r38, DefaultConstructorMarker r39) {
        if ((r38 & 16) == 0) goto L5;
        boolean r7 = false;
    L7:
        if ((r38 & 32) == 0) goto L9;
        String r8 = null;
    L11:
        if ((r38 & 64) == 0) goto L13;
        AdPlayer r9 = null;
    L15:
        if ((r38 & 128) == 0) goto L17;
        String r10 = null;
    L19:
        if ((r38 & 2048) == 0) goto L21;
        MutableStateFlow r14 = StateFlowKt.a(null);
    L23:
        if ((r38 & 4096) == 0) goto L25;
        MutableStateFlow r15 = StateFlowKt.a(AdObjectState.INIT);
    L27:
        if ((r38 & 8192) == 0) goto L29;
        LoadConfiguration r16 = null;
    L31:
        if ((r38 & 16384) == 0) goto L33;
        ShowConfiguration r17 = null;
    L35:
        if ((32768 & r38) == 0) goto L37;
        WeakReference r18 = null;
    L39:
        if ((r38 & 65536) == 0) goto L41;
        WebViewLessLoadingRequiredData r19 = null;
    L42:
        this(r21, r22, r23, r24, r7, r8, r9, r10, r29, r30, r31, r14, r15, r16, r17, r18, r19);
        return;
    L41:
        r19 = r37;
        goto L42
    L37:
        r18 = r36;
        goto L39
    L33:
        r17 = r35;
        goto L35
    L29:
        r16 = r34;
        goto L31
    L25:
        r15 = r33;
        goto L27
    L21:
        r14 = r32;
        goto L23
    L17:
        r10 = r28;
        goto L19
    L13:
        r9 = r27;
        goto L15
    L9:
        r8 = r26;
        goto L11
    L5:
        r7 = r25;
        goto L7
    }
}
