package com.inmobi.media.ads.nativeAd;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001&R\u001a\u0010\u0007\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\n\u001a\u0004\b\u0018\u0010\fR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\n\u001a\u0004\b\u001b\u0010\fR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\n\u001a\u0004\b\u001e\u0010\fR \u0010%\u001a\b\u0012\u0004\u0012\u00020\b0 8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/inmobi/media/ads/nativeAd/InMobiNativeViewData;", "", "Landroid/view/ViewGroup;", "a", "Landroid/view/ViewGroup;", "getParentView$media_release", "()Landroid/view/ViewGroup;", "parentView", "Landroid/view/View;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/view/View;", "getTitleView$media_release", "()Landroid/view/View;", "titleView", "c", "getDescriptionView$media_release", "descriptionView", "Landroid/widget/ImageView;", "d", "Landroid/widget/ImageView;", "getIconView$media_release", "()Landroid/widget/ImageView;", "iconView", "e", "getCtaView$media_release", "ctaView", "f", "getRatingView$media_release", "ratingView", "g", "getAdvertiserView$media_release", "advertiserView", "", CmcdData.STREAMING_FORMAT_HLS, "Ljava/util/List;", "getExtraViews$media_release", "()Ljava/util/List;", "extraViews", "Builder", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InMobiNativeViewData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f47884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f47885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f47886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f47887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f47888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f47889f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f47890g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f47891h;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\u000e\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0011\u0010\tJ\u0017\u0010\u0013\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0013\u0010\tJ\u0017\u0010\u0015\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0015\u0010\tJ\u001b\u0010\u0018\u001a\u00020\u00002\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/inmobi/media/ads/nativeAd/InMobiNativeViewData$Builder;", "", "Landroid/view/ViewGroup;", "parentView", "<init>", "(Landroid/view/ViewGroup;)V", "Landroid/view/View;", "titleView", "setTitleView", "(Landroid/view/View;)Lcom/inmobi/media/ads/nativeAd/InMobiNativeViewData$Builder;", "descriptionView", "setDescriptionView", "Landroid/widget/ImageView;", "iconView", "setIconView", "(Landroid/widget/ImageView;)Lcom/inmobi/media/ads/nativeAd/InMobiNativeViewData$Builder;", "ctaView", "setCTAView", "ratingView", "setRatingView", "advertiserView", "setAdvertiserView", "", "extraViews", "setExtraViews", "(Ljava/util/List;)Lcom/inmobi/media/ads/nativeAd/InMobiNativeViewData$Builder;", "Lcom/inmobi/media/ads/nativeAd/InMobiNativeViewData;", InAppPurchaseConstants.METHOD_BUILD, "()Lcom/inmobi/media/ads/nativeAd/InMobiNativeViewData;", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ViewGroup f47892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public View f47893b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public View f47894c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ImageView f47895d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public View f47896e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public View f47897f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public View f47898g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final ArrayList f47899h;

        public Builder(@NotNull ViewGroup r3) {
            Intrinsics.h(r3, "parentView");
            this.f47892a = r3;
            this.f47899h = new ArrayList();
        }

        @NotNull
        public final InMobiNativeViewData build() {
            return new InMobiNativeViewData(this.f47892a, this.f47893b, this.f47894c, this.f47895d, this.f47896e, this.f47897f, this.f47898g, this.f47899h, null);
        }

        @NotNull
        public final Builder setAdvertiserView(@Nullable View r3) {
            this.f47898g = r3;
            return this;
        }

        @NotNull
        public final Builder setCTAView(@Nullable View r3) {
            this.f47896e = r3;
            return this;
        }

        @NotNull
        public final Builder setDescriptionView(@Nullable View r3) {
            this.f47894c = r3;
            return this;
        }

        @NotNull
        public final Builder setExtraViews(@NotNull List<? extends View> r3) {
            Intrinsics.h(r3, "extraViews");
            this.f47899h.addAll(r3);
            return this;
        }

        @NotNull
        public final Builder setIconView(@Nullable ImageView r3) {
            this.f47895d = r3;
            return this;
        }

        @NotNull
        public final Builder setRatingView(@Nullable View r3) {
            this.f47897f = r3;
            return this;
        }

        @NotNull
        public final Builder setTitleView(@Nullable View r3) {
            this.f47893b = r3;
            return this;
        }
    }

    public InMobiNativeViewData(ViewGroup r3, View r4, View r5, ImageView r6, View r7, View r8, View r9, List r10, DefaultConstructorMarker r11) {
        this.f47884a = r3;
        this.f47885b = r4;
        this.f47886c = r5;
        this.f47887d = r6;
        this.f47888e = r7;
        this.f47889f = r8;
        this.f47890g = r9;
        this.f47891h = r10;
    }

    @Nullable
    public final View getAdvertiserView$media_release() {
        return this.f47890g;
    }

    @Nullable
    public final View getCtaView$media_release() {
        return this.f47888e;
    }

    @Nullable
    public final View getDescriptionView$media_release() {
        return this.f47886c;
    }

    @NotNull
    public final List<View> getExtraViews$media_release() {
        return this.f47891h;
    }

    @Nullable
    public final ImageView getIconView$media_release() {
        return this.f47887d;
    }

    @NotNull
    public final ViewGroup getParentView$media_release() {
        return this.f47884a;
    }

    @Nullable
    public final View getRatingView$media_release() {
        return this.f47889f;
    }

    @Nullable
    public final View getTitleView$media_release() {
        return this.f47885b;
    }
}
