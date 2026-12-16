package com.google.android.gms.ads.mediation;

import android.os.Bundle;
import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.nativead.NativeAd;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmSuppressWildcards;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u001a\b&\u0018\u00002\u00020\u0001Bì\u0001\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010G\u001a\u0004\u0018\u00010@\u0012\n\b\u0002\u0010K\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010O\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010W\u001a\u0004\u0018\u00010P\u0012\t\b\u0002\u0010\u0088\u0001\u001a\u00020\u0014\u0012\n\b\u0002\u0010_\u001a\u0004\u0018\u00010X\u0012\n\b\u0002\u0010e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010i\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010p\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010x\u001a\u00020q\u0012\b\b\u0002\u0010}\u001a\u00020\u0014\u0012\t\b\u0002\u0010\u0081\u0001\u001a\u00020\u0014\u0012\t\b\u0002\u0010\u0087\u0001\u001a\u00020\u0019¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001B\n\b\u0016¢\u0006\u0005\b\u0089\u0001\u0010\u0004J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ?\u0010\u000e\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00052\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\nH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\bJ\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u0015\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\bJ\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001bR$\u0010#\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010,\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u00100\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010\u001e\u001a\u0004\b.\u0010 \"\u0004\b/\u0010\"R$\u00107\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u0010;\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010\u001e\u001a\u0004\b9\u0010 \"\u0004\b:\u0010\"R$\u0010?\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010\u001e\u001a\u0004\b=\u0010 \"\u0004\b>\u0010\"R$\u0010G\u001a\u0004\u0018\u00010@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR$\u0010K\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010\u001e\u001a\u0004\bI\u0010 \"\u0004\bJ\u0010\"R$\u0010O\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010\u001e\u001a\u0004\bM\u0010 \"\u0004\bN\u0010\"R$\u0010W\u001a\u0004\u0018\u00010P8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR$\u0010_\u001a\u0004\u0018\u00010X8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R$\u0010e\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010\bR$\u0010i\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bf\u0010a\u001a\u0004\bg\u0010c\"\u0004\bh\u0010\bR$\u0010p\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\"\u0010x\u001a\u00020q8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\"\u0010}\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010\u0016\"\u0004\b|\u0010\u0018R$\u0010\u0081\u0001\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b~\u0010z\u001a\u0004\b\u007f\u0010\u0016\"\u0005\b\u0080\u0001\u0010\u0018R(\u0010\u0087\u0001\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0005\b\u0084\u0001\u0010\u001b\"\u0006\b\u0085\u0001\u0010\u0086\u0001¨\u0006\u008b\u0001"}, d2 = {"Lcom/google/android/gms/ads/mediation/NativeAdMapper;", "", "", "recordImpression", "()V", "Landroid/view/View;", "view", "handleClick", "(Landroid/view/View;)V", "containerView", "", "", "clickableAssetViews", "nonclickableAssetViews", "trackViews", "(Landroid/view/View;Ljava/util/Map;Ljava/util/Map;)V", "untrackView", "destroy", "mediaView", "setMediaView", "", "hasVideoContent", "()Z", "setHasVideoContent", "(Z)V", "", "getDuration", "()F", "getCurrentTime", "a", "Ljava/lang/String;", "getHeadline", "()Ljava/lang/String;", "setHeadline", "(Ljava/lang/String;)V", "headline", "", "Lcom/google/android/gms/ads/nativead/NativeAd$Image;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "getImages", "()Ljava/util/List;", "setImages", "(Ljava/util/List;)V", "images", "c", "getBody", "setBody", "body", "d", "Lcom/google/android/gms/ads/nativead/NativeAd$Image;", "getIcon", "()Lcom/google/android/gms/ads/nativead/NativeAd$Image;", "setIcon", "(Lcom/google/android/gms/ads/nativead/NativeAd$Image;)V", "icon", "e", "getCallToAction", "setCallToAction", "callToAction", "f", "getAdvertiser", "setAdvertiser", "advertiser", "", "g", "Ljava/lang/Double;", "getStarRating", "()Ljava/lang/Double;", "setStarRating", "(Ljava/lang/Double;)V", "starRating", CmcdData.STREAMING_FORMAT_HLS, "getStore", "setStore", "store", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getPrice", "setPrice", "price", "Lcom/google/android/gms/ads/VideoController;", "j", "Lcom/google/android/gms/ads/VideoController;", "getVideoController", "()Lcom/google/android/gms/ads/VideoController;", "setVideoController", "(Lcom/google/android/gms/ads/VideoController;)V", "videoController", "Lcom/google/android/gms/ads/nativead/NativeAd$AdChoicesInfo;", CmcdData.STREAM_TYPE_LIVE, "Lcom/google/android/gms/ads/nativead/NativeAd$AdChoicesInfo;", "getAttributionInfo", "()Lcom/google/android/gms/ads/nativead/NativeAd$AdChoicesInfo;", "setAttributionInfo", "(Lcom/google/android/gms/ads/nativead/NativeAd$AdChoicesInfo;)V", "attributionInfo", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/view/View;", "getAdChoicesContent", "()Landroid/view/View;", "setAdChoicesContent", "adChoicesContent", "n", "getMediatedMediaView", "setMediatedMediaView", "mediatedMediaView", "o", "Ljava/lang/Object;", "getMediatedAd", "()Ljava/lang/Object;", "setMediatedAd", "(Ljava/lang/Object;)V", "mediatedAd", "Landroid/os/Bundle;", "p", "Landroid/os/Bundle;", "getExtras", "()Landroid/os/Bundle;", "setExtras", "(Landroid/os/Bundle;)V", "extras", CampaignEx.JSON_KEY_AD_Q, "Z", "getOverrideImpressionRecording", "setOverrideImpressionRecording", "overrideImpressionRecording", "r", "getOverrideClickHandling", "setOverrideClickHandling", "overrideClickHandling", CmcdData.STREAMING_FORMAT_SS, "F", "getMediaContentAspectRatio", "setMediaContentAspectRatio", "(F)V", "mediaContentAspectRatio", "internalHasVideoContent", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/google/android/gms/ads/nativead/NativeAd$Image;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/gms/ads/VideoController;ZLcom/google/android/gms/ads/nativead/NativeAd$AdChoicesInfo;Landroid/view/View;Landroid/view/View;Ljava/lang/Object;Landroid/os/Bundle;ZZF)V", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public abstract class NativeAdMapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f33505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f33506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f33507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private NativeAd.Image f33508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f33509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f33510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Double f33511g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f33512h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f33513i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private VideoController f33514j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f33515k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private NativeAd.AdChoicesInfo f33516l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f33517m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private View f33518n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Object f33519o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Bundle f33520p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f33521q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f33522r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f33523s;

    public NativeAdMapper(@Nullable String r3, @Nullable List<? extends NativeAd.Image> r4, @Nullable String r5, @Nullable NativeAd.Image r6, @Nullable String r7, @Nullable String r8, @Nullable Double r9, @Nullable String r10, @Nullable String r11, @Nullable VideoController r12, boolean r13, @Nullable NativeAd.AdChoicesInfo r14, @Nullable View r15, @Nullable View r16, @Nullable Object r17, @NotNull Bundle r18, boolean r19, boolean r20, float r21) {
        Intrinsics.h(r18, "extras");
        this.f33505a = r3;
        this.f33506b = r4;
        this.f33507c = r5;
        this.f33508d = r6;
        this.f33509e = r7;
        this.f33510f = r8;
        this.f33511g = r9;
        this.f33512h = r10;
        this.f33513i = r11;
        this.f33514j = r12;
        this.f33515k = r13;
        this.f33516l = r14;
        this.f33517m = r15;
        this.f33518n = r16;
        this.f33519o = r17;
        this.f33520p = r18;
        this.f33521q = r19;
        this.f33522r = r20;
        this.f33523s = r21;
    }

    public void destroy() {
    }

    @Nullable
    public final View getAdChoicesContent() {
        return this.f33517m;
    }

    @Nullable
    public final String getAdvertiser() {
        return this.f33510f;
    }

    @Nullable
    public final NativeAd.AdChoicesInfo getAttributionInfo() {
        return this.f33516l;
    }

    @Nullable
    public final String getBody() {
        return this.f33507c;
    }

    @Nullable
    public final String getCallToAction() {
        return this.f33509e;
    }

    public float getCurrentTime() {
        return 0.0f;
    }

    public float getDuration() {
        return 0.0f;
    }

    @NotNull
    public final Bundle getExtras() {
        return this.f33520p;
    }

    @Nullable
    public final String getHeadline() {
        return this.f33505a;
    }

    @Nullable
    public final NativeAd.Image getIcon() {
        return this.f33508d;
    }

    @Nullable
    public final List<NativeAd.Image> getImages() {
        return this.f33506b;
    }

    public final float getMediaContentAspectRatio() {
        return this.f33523s;
    }

    @Nullable
    public final Object getMediatedAd() {
        return this.f33519o;
    }

    @Nullable
    public final View getMediatedMediaView() {
        return this.f33518n;
    }

    public final boolean getOverrideClickHandling() {
        return this.f33522r;
    }

    public final boolean getOverrideImpressionRecording() {
        return this.f33521q;
    }

    @Nullable
    public final String getPrice() {
        return this.f33513i;
    }

    @Nullable
    public final Double getStarRating() {
        return this.f33511g;
    }

    @Nullable
    public final String getStore() {
        return this.f33512h;
    }

    @Nullable
    public final VideoController getVideoController() {
        return this.f33514j;
    }

    public void handleClick(@NotNull View r3) {
        Intrinsics.h(r3, "view");
    }

    public final boolean hasVideoContent() {
        return this.f33515k;
    }

    public void recordImpression() {
    }

    public final void setAdChoicesContent(@Nullable View r3) {
        this.f33517m = r3;
    }

    public final void setAdvertiser(@Nullable String r3) {
        this.f33510f = r3;
    }

    public final void setAttributionInfo(@Nullable NativeAd.AdChoicesInfo r3) {
        this.f33516l = r3;
    }

    public final void setBody(@Nullable String r3) {
        this.f33507c = r3;
    }

    public final void setCallToAction(@Nullable String r3) {
        this.f33509e = r3;
    }

    public final void setExtras(@NotNull Bundle r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f33520p = r3;
    }

    public final void setHasVideoContent(boolean r3) {
        this.f33515k = r3;
    }

    public final void setHeadline(@Nullable String r3) {
        this.f33505a = r3;
    }

    public final void setIcon(@Nullable NativeAd.Image r3) {
        this.f33508d = r3;
    }

    public final void setImages(@Nullable List<? extends NativeAd.Image> r3) {
        this.f33506b = r3;
    }

    public final void setMediaContentAspectRatio(float r3) {
        this.f33523s = r3;
    }

    public final void setMediaView(@NotNull View r3) {
        Intrinsics.h(r3, "mediaView");
        this.f33518n = r3;
    }

    public final void setMediatedAd(@Nullable Object r3) {
        this.f33519o = r3;
    }

    public final void setMediatedMediaView(@Nullable View r3) {
        this.f33518n = r3;
    }

    public final void setOverrideClickHandling(boolean r3) {
        this.f33522r = r3;
    }

    public final void setOverrideImpressionRecording(boolean r3) {
        this.f33521q = r3;
    }

    public final void setPrice(@Nullable String r3) {
        this.f33513i = r3;
    }

    public final void setStarRating(@Nullable Double r3) {
        this.f33511g = r3;
    }

    public final void setStore(@Nullable String r3) {
        this.f33512h = r3;
    }

    public final void setVideoController(@Nullable VideoController r3) {
        this.f33514j = r3;
    }

    @JvmSuppressWildcards
    public void trackViews(@NotNull View r3, @NotNull Map<String, View> r4, @NotNull Map<String, View> r5) {
        Intrinsics.h(r3, "containerView");
        Intrinsics.h(r4, "clickableAssetViews");
        Intrinsics.h(r5, "nonclickableAssetViews");
    }

    public void untrackView(@NotNull View r3) {
        Intrinsics.h(r3, "view");
    }

    public /* synthetic */ NativeAdMapper(int r21) {
        this(null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, new Bundle(), false, false, 0.0f);
    }

    public NativeAdMapper() {
        this(0);
    }
}
