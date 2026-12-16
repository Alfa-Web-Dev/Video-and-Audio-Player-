package com.google.android.gms.ads.mediation;

import android.os.Bundle;
import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.formats.NativeAd;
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
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\n\b&\u0018\u00002\u00020\u0001Bê\u0001\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u000105\u0012\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010L\u001a\u0004\u0018\u00010E\u0012\b\b\u0002\u0010T\u001a\u00020M\u0012\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010U\u0012\n\b\u0002\u0010b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010m\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010u\u001a\u00020n\u0012\b\b\u0002\u0010y\u001a\u00020M\u0012\b\b\u0002\u0010}\u001a\u00020M\u0012\t\b\u0002\u0010\u0085\u0001\u001a\u00020~¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001B\n\b\u0016¢\u0006\u0005\b\u0086\u0001\u0010\u0004J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ?\u0010\u000e\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00052\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\nH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\bJ\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0004R$\u0010\u0018\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010!\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010%\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0013\u001a\u0004\b#\u0010\u0015\"\u0004\b$\u0010\u0017R$\u0010,\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u00100\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010\u0013\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010\u0017R$\u00104\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010\u0013\u001a\u0004\b2\u0010\u0015\"\u0004\b3\u0010\u0017R$\u0010<\u001a\u0004\u0018\u0001058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R$\u0010@\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010\u0013\u001a\u0004\b>\u0010\u0015\"\u0004\b?\u0010\u0017R$\u0010D\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010\u0013\u001a\u0004\bB\u0010\u0015\"\u0004\bC\u0010\u0017R$\u0010L\u001a\u0004\u0018\u00010E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010T\u001a\u00020M8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR$\u0010\\\u001a\u0004\u0018\u00010U8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R$\u0010b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010\bR$\u0010f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010^\u001a\u0004\bd\u0010`\"\u0004\be\u0010\bR$\u0010m\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\"\u0010u\u001a\u00020n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\"\u0010y\u001a\u00020M8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010O\u001a\u0004\bw\u0010Q\"\u0004\bx\u0010SR\"\u0010}\u001a\u00020M8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bz\u0010O\u001a\u0004\b{\u0010Q\"\u0004\b|\u0010SR(\u0010\u0085\u0001\u001a\u00020~8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001¨\u0006\u0088\u0001"}, d2 = {"Lcom/google/android/gms/ads/mediation/UnifiedNativeAdMapper;", "", "", "recordImpression", "()V", "Landroid/view/View;", "view", "handleClick", "(Landroid/view/View;)V", "containerView", "", "", "clickableAssetViews", "nonclickableAssetViews", "trackViews", "(Landroid/view/View;Ljava/util/Map;Ljava/util/Map;)V", "untrackView", "destroy", "a", "Ljava/lang/String;", "getHeadline", "()Ljava/lang/String;", "setHeadline", "(Ljava/lang/String;)V", "headline", "", "Lcom/google/android/gms/ads/formats/NativeAd$Image;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "getImages", "()Ljava/util/List;", "setImages", "(Ljava/util/List;)V", "images", "c", "getBody", "setBody", "body", "d", "Lcom/google/android/gms/ads/formats/NativeAd$Image;", "getIcon", "()Lcom/google/android/gms/ads/formats/NativeAd$Image;", "setIcon", "(Lcom/google/android/gms/ads/formats/NativeAd$Image;)V", "icon", "e", "getCallToAction", "setCallToAction", "callToAction", "f", "getAdvertiser", "setAdvertiser", "advertiser", "", "g", "Ljava/lang/Double;", "getStarRating", "()Ljava/lang/Double;", "setStarRating", "(Ljava/lang/Double;)V", "starRating", CmcdData.STREAMING_FORMAT_HLS, "getStore", "setStore", "store", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getPrice", "setPrice", "price", "Lcom/google/android/gms/ads/VideoController;", "j", "Lcom/google/android/gms/ads/VideoController;", "getVideoController", "()Lcom/google/android/gms/ads/VideoController;", "setVideoController", "(Lcom/google/android/gms/ads/VideoController;)V", "videoController", "", CampaignEx.JSON_KEY_AD_K, "Z", "getHasVideoContent", "()Z", "setHasVideoContent", "(Z)V", "hasVideoContent", "Lcom/google/android/gms/ads/formats/NativeAd$AdChoicesInfo;", CmcdData.STREAM_TYPE_LIVE, "Lcom/google/android/gms/ads/formats/NativeAd$AdChoicesInfo;", "getAttributionInfo", "()Lcom/google/android/gms/ads/formats/NativeAd$AdChoicesInfo;", "setAttributionInfo", "(Lcom/google/android/gms/ads/formats/NativeAd$AdChoicesInfo;)V", "attributionInfo", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/view/View;", "getAdChoicesContent", "()Landroid/view/View;", "setAdChoicesContent", "adChoicesContent", "n", "getMediaView", "setMediaView", "mediaView", "o", "Ljava/lang/Object;", "getMediatedAd", "()Ljava/lang/Object;", "setMediatedAd", "(Ljava/lang/Object;)V", "mediatedAd", "Landroid/os/Bundle;", "p", "Landroid/os/Bundle;", "getExtras", "()Landroid/os/Bundle;", "setExtras", "(Landroid/os/Bundle;)V", "extras", CampaignEx.JSON_KEY_AD_Q, "getOverrideImpressionRecording", "setOverrideImpressionRecording", "overrideImpressionRecording", "r", "getOverrideClickHandling", "setOverrideClickHandling", "overrideClickHandling", "", CmcdData.STREAMING_FORMAT_SS, "F", "getMediaContentAspectRatio", "()F", "setMediaContentAspectRatio", "(F)V", "mediaContentAspectRatio", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/google/android/gms/ads/formats/NativeAd$Image;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Lcom/google/android/gms/ads/VideoController;ZLcom/google/android/gms/ads/formats/NativeAd$AdChoicesInfo;Landroid/view/View;Landroid/view/View;Ljava/lang/Object;Landroid/os/Bundle;ZZF)V", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public abstract class UnifiedNativeAdMapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f33524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f33525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f33526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private NativeAd.Image f33527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f33528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f33529f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Double f33530g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f33531h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f33532i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private VideoController f33533j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f33534k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private NativeAd.AdChoicesInfo f33535l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f33536m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private View f33537n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Object f33538o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Bundle f33539p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f33540q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f33541r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f33542s;

    public UnifiedNativeAdMapper(@Nullable String r3, @Nullable List<? extends NativeAd.Image> r4, @Nullable String r5, @Nullable NativeAd.Image r6, @Nullable String r7, @Nullable String r8, @Nullable Double r9, @Nullable String r10, @Nullable String r11, @Nullable VideoController r12, boolean r13, @Nullable NativeAd.AdChoicesInfo r14, @Nullable View r15, @Nullable View r16, @Nullable Object r17, @NotNull Bundle r18, boolean r19, boolean r20, float r21) {
        Intrinsics.h(r18, "extras");
        this.f33524a = r3;
        this.f33525b = r4;
        this.f33526c = r5;
        this.f33527d = r6;
        this.f33528e = r7;
        this.f33529f = r8;
        this.f33530g = r9;
        this.f33531h = r10;
        this.f33532i = r11;
        this.f33533j = r12;
        this.f33534k = r13;
        this.f33535l = r14;
        this.f33536m = r15;
        this.f33537n = r16;
        this.f33538o = r17;
        this.f33539p = r18;
        this.f33540q = r19;
        this.f33541r = r20;
        this.f33542s = r21;
    }

    public void destroy() {
    }

    @Nullable
    public final View getAdChoicesContent() {
        return this.f33536m;
    }

    @Nullable
    public final String getAdvertiser() {
        return this.f33529f;
    }

    @Nullable
    public final NativeAd.AdChoicesInfo getAttributionInfo() {
        return this.f33535l;
    }

    @Nullable
    public final String getBody() {
        return this.f33526c;
    }

    @Nullable
    public final String getCallToAction() {
        return this.f33528e;
    }

    @NotNull
    public final Bundle getExtras() {
        return this.f33539p;
    }

    public final boolean getHasVideoContent() {
        return this.f33534k;
    }

    @Nullable
    public final String getHeadline() {
        return this.f33524a;
    }

    @Nullable
    public final NativeAd.Image getIcon() {
        return this.f33527d;
    }

    @Nullable
    public final List<NativeAd.Image> getImages() {
        return this.f33525b;
    }

    public final float getMediaContentAspectRatio() {
        return this.f33542s;
    }

    @Nullable
    public final View getMediaView() {
        return this.f33537n;
    }

    @Nullable
    public final Object getMediatedAd() {
        return this.f33538o;
    }

    public final boolean getOverrideClickHandling() {
        return this.f33541r;
    }

    public final boolean getOverrideImpressionRecording() {
        return this.f33540q;
    }

    @Nullable
    public final String getPrice() {
        return this.f33532i;
    }

    @Nullable
    public final Double getStarRating() {
        return this.f33530g;
    }

    @Nullable
    public final String getStore() {
        return this.f33531h;
    }

    @Nullable
    public final VideoController getVideoController() {
        return this.f33533j;
    }

    public void handleClick(@NotNull View r3) {
        Intrinsics.h(r3, "view");
    }

    public void recordImpression() {
    }

    public final void setAdChoicesContent(@Nullable View r3) {
        this.f33536m = r3;
    }

    public final void setAdvertiser(@Nullable String r3) {
        this.f33529f = r3;
    }

    public final void setAttributionInfo(@Nullable NativeAd.AdChoicesInfo r3) {
        this.f33535l = r3;
    }

    public final void setBody(@Nullable String r3) {
        this.f33526c = r3;
    }

    public final void setCallToAction(@Nullable String r3) {
        this.f33528e = r3;
    }

    public final void setExtras(@NotNull Bundle r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f33539p = r3;
    }

    public final void setHasVideoContent(boolean r3) {
        this.f33534k = r3;
    }

    public final void setHeadline(@Nullable String r3) {
        this.f33524a = r3;
    }

    public final void setIcon(@Nullable NativeAd.Image r3) {
        this.f33527d = r3;
    }

    public final void setImages(@Nullable List<? extends NativeAd.Image> r3) {
        this.f33525b = r3;
    }

    public final void setMediaContentAspectRatio(float r3) {
        this.f33542s = r3;
    }

    public final void setMediaView(@Nullable View r3) {
        this.f33537n = r3;
    }

    public final void setMediatedAd(@Nullable Object r3) {
        this.f33538o = r3;
    }

    public final void setOverrideClickHandling(boolean r3) {
        this.f33541r = r3;
    }

    public final void setOverrideImpressionRecording(boolean r3) {
        this.f33540q = r3;
    }

    public final void setPrice(@Nullable String r3) {
        this.f33532i = r3;
    }

    public final void setStarRating(@Nullable Double r3) {
        this.f33530g = r3;
    }

    public final void setStore(@Nullable String r3) {
        this.f33531h = r3;
    }

    public final void setVideoController(@Nullable VideoController r3) {
        this.f33533j = r3;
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

    public /* synthetic */ UnifiedNativeAdMapper(int r21) {
        this(null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, new Bundle(), false, false, 0.0f);
    }

    public UnifiedNativeAdMapper() {
        this(0);
    }
}
