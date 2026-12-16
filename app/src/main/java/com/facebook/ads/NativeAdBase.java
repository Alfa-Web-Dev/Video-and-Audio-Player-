package com.facebook.ads;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.api.NativeAdBaseApi;
import com.facebook.ads.internal.api.NativeAdImageApi;
import com.facebook.ads.internal.api.NativeAdRatingApi;
import com.facebook.ads.internal.bench.Benchmark;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.infer.annotation.Nullsafe;
import com.rareprob.adsengine.ListAdTypeShortCode;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public abstract class NativeAdBase implements Ad {
    final NativeAdBaseApi mNativeAdBaseApi;

    @Keep
    public static class Image {
        private final NativeAdImageApi mNativeAdImageApi;

        @Benchmark
        Image(NativeAdImageApi r3) {
            this.mNativeAdImageApi = r3;
        }

        @Nullable
        @Benchmark
        public static Image fromJSONObject(JSONObject r3) {
            NativeAdImageApi r4 = DynamicLoaderFactory.makeLoaderUnsafe().createNativeAdImageApi(r3);
            if (r4 != null) goto L7;
            return null;
        L7:
            return new Image(r4);
        }

        @Benchmark(failAtMillis = 5, warnAtMillis = 1)
        public int getHeight() {
            return this.mNativeAdImageApi.getHeight();
        }

        @Benchmark(failAtMillis = 5, warnAtMillis = 1)
        public String getUrl() {
            return this.mNativeAdImageApi.getUrl();
        }

        @Benchmark(failAtMillis = 5, warnAtMillis = 1)
        public int getWidth() {
            return this.mNativeAdImageApi.getWidth();
        }
    }

    @Keep
    public static final enum MediaCacheFlag extends Enum<MediaCacheFlag> {
        private static final /* synthetic */ MediaCacheFlag[] $VALUES = null;
        public static final MediaCacheFlag ALL = null;
        public static final MediaCacheFlag NONE = null;

        private static /* synthetic */ MediaCacheFlag[] $values() {
            return new MediaCacheFlag[]{NONE, ALL};
        }

        static {
            NONE = new MediaCacheFlag(ListAdTypeShortCode.NONE, 0);
            ALL = new MediaCacheFlag("ALL", 1);
            $VALUES = $values();
        }

        private MediaCacheFlag(String r3, int r4) {
            super(r3, r4);
        }

        public static MediaCacheFlag valueOf(String r3) {
            return (MediaCacheFlag) Enum.valueOf(MediaCacheFlag.class, r3);
        }

        public static MediaCacheFlag[] values() {
            return (MediaCacheFlag[]) $VALUES.clone();
        }
    }

    @Keep
    public interface NativeAdLoadConfigBuilder extends Ad.LoadConfigBuilder {
        public static final int UNKNOWN_IMAGE_SIZE = -1;

        @Override // com.facebook.ads.Ad.LoadConfigBuilder
        @Benchmark(failAtMillis = 5, warnAtMillis = 1)
        /* bridge */ /* synthetic */ default Ad.LoadAdConfig build() {
            return build();
        }

        @Override // com.facebook.ads.Ad.LoadConfigBuilder
        @Benchmark(failAtMillis = 5, warnAtMillis = 1)
        NativeLoadAdConfig build();

        NativeAdLoadConfigBuilder withAdListener(NativeAdListener r3);

        @Override // com.facebook.ads.Ad.LoadConfigBuilder
        /* bridge */ /* synthetic */ default Ad.LoadConfigBuilder withBid(String r3) {
            return withBid(r3);
        }

        @Override // com.facebook.ads.Ad.LoadConfigBuilder
        NativeAdLoadConfigBuilder withBid(String r3);

        @Benchmark(failAtMillis = 5, warnAtMillis = 1)
        NativeAdLoadConfigBuilder withMediaCacheFlag(MediaCacheFlag r3);

        @Benchmark(failAtMillis = 5, warnAtMillis = 1)
        NativeAdLoadConfigBuilder withPreloadedIconView(int r3, int r4);
    }

    @Keep
    public static final enum NativeComponentTag extends Enum<NativeComponentTag> {
        private static final /* synthetic */ NativeComponentTag[] $VALUES = null;
        public static final NativeComponentTag AD_BODY = null;
        public static final NativeComponentTag AD_CALL_TO_ACTION = null;
        public static final NativeComponentTag AD_CHOICES_ICON = null;
        public static final NativeComponentTag AD_COVER_IMAGE = null;
        public static final NativeComponentTag AD_ICON = null;
        public static final NativeComponentTag AD_MEDIA = null;
        public static final NativeComponentTag AD_OPTIONS_VIEW = null;
        public static final NativeComponentTag AD_SOCIAL_CONTEXT = null;
        public static final NativeComponentTag AD_SUBTITLE = null;
        public static final NativeComponentTag AD_TITLE = null;

        private static /* synthetic */ NativeComponentTag[] $values() {
            return new NativeComponentTag[]{AD_ICON, AD_TITLE, AD_COVER_IMAGE, AD_SUBTITLE, AD_BODY, AD_CALL_TO_ACTION, AD_SOCIAL_CONTEXT, AD_CHOICES_ICON, AD_OPTIONS_VIEW, AD_MEDIA};
        }

        static {
            AD_ICON = new NativeComponentTag("AD_ICON", 0);
            AD_TITLE = new NativeComponentTag("AD_TITLE", 1);
            AD_COVER_IMAGE = new NativeComponentTag("AD_COVER_IMAGE", 2);
            AD_SUBTITLE = new NativeComponentTag("AD_SUBTITLE", 3);
            AD_BODY = new NativeComponentTag("AD_BODY", 4);
            AD_CALL_TO_ACTION = new NativeComponentTag("AD_CALL_TO_ACTION", 5);
            AD_SOCIAL_CONTEXT = new NativeComponentTag("AD_SOCIAL_CONTEXT", 6);
            AD_CHOICES_ICON = new NativeComponentTag("AD_CHOICES_ICON", 7);
            AD_OPTIONS_VIEW = new NativeComponentTag("AD_OPTIONS_VIEW", 8);
            AD_MEDIA = new NativeComponentTag("AD_MEDIA", 9);
            $VALUES = $values();
        }

        private NativeComponentTag(String r3, int r4) {
            super(r3, r4);
        }

        public static void tagView(View r3, NativeComponentTag r4) {
            DynamicLoaderFactory.makeLoader(r3.getContext()).createNativeComponentTagApi().tagView(r3, r4);
        }

        public static NativeComponentTag valueOf(String r3) {
            return (NativeComponentTag) Enum.valueOf(NativeComponentTag.class, r3);
        }

        public static NativeComponentTag[] values() {
            return (NativeComponentTag[]) $VALUES.clone();
        }
    }

    @Keep
    public interface NativeLoadAdConfig extends Ad.LoadAdConfig {
    }

    @Keep
    public static class Rating {
        private final NativeAdRatingApi mNativeAdRatingApi;

        @Benchmark
        Rating(NativeAdRatingApi r3) {
            this.mNativeAdRatingApi = r3;
        }

        @Nullable
        @Benchmark
        public static Rating fromJSONObject(JSONObject r3) {
            NativeAdRatingApi r4 = DynamicLoaderFactory.makeLoaderUnsafe().createNativeAdRatingApi(r3);
            if (r4 != null) goto L7;
            return null;
        L7:
            return new Rating(r4);
        }

        @Benchmark(failAtMillis = 5, warnAtMillis = 1)
        public double getScale() {
            return this.mNativeAdRatingApi.getScale();
        }

        @Benchmark(failAtMillis = 5, warnAtMillis = 1)
        public double getValue() {
            return this.mNativeAdRatingApi.getValue();
        }
    }

    @Benchmark
    public NativeAdBase(Context r3, String r4) {
        this.mNativeAdBaseApi = DynamicLoaderFactory.makeLoader(r3).createNativeAdBaseApi(r3, r4);
    }

    @Benchmark
    public static NativeAdBase fromBidPayload(Context r3, String r4, String r5) throws Exception {
        return DynamicLoaderFactory.makeLoader(r3).createNativeAdBaseFromBidPayload(r3, r4, r5);
    }

    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public NativeAdLoadConfigBuilder buildLoadAdConfig() {
        return this.mNativeAdBaseApi.buildLoadAdConfig(this);
    }

    @Override // com.facebook.ads.Ad
    public void destroy() {
        this.mNativeAdBaseApi.destroy();
    }

    @Benchmark
    public void downloadMedia() {
        this.mNativeAdBaseApi.downloadMedia();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public String getAdBodyText() {
        return this.mNativeAdBaseApi.getAdBodyText();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public String getAdCallToAction() {
        return this.mNativeAdBaseApi.getAdCallToAction();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public Image getAdChoicesIcon() {
        if (this.mNativeAdBaseApi.getAdChoicesIcon() != null) goto L7;
        return null;
    L7:
        return new Image(this.mNativeAdBaseApi.getAdChoicesIcon());
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public String getAdChoicesImageUrl() {
        return this.mNativeAdBaseApi.getAdChoicesImageUrl();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public String getAdChoicesLinkUrl() {
        return this.mNativeAdBaseApi.getAdChoicesLinkUrl();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public String getAdChoicesText() {
        return this.mNativeAdBaseApi.getAdChoicesText();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public Image getAdCoverImage() {
        if (this.mNativeAdBaseApi.getAdCoverImage() != null) goto L7;
        return null;
    L7:
        return new Image(this.mNativeAdBaseApi.getAdCoverImage());
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public String getAdHeadline() {
        return this.mNativeAdBaseApi.getAdHeadline();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public Image getAdIcon() {
        if (this.mNativeAdBaseApi.getAdIcon() != null) goto L7;
        return null;
    L7:
        return new Image(this.mNativeAdBaseApi.getAdIcon());
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public String getAdLinkDescription() {
        return this.mNativeAdBaseApi.getAdLinkDescription();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public String getAdSocialContext() {
        return this.mNativeAdBaseApi.getAdSocialContext();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    @Deprecated
    public Rating getAdStarRating() {
        if (this.mNativeAdBaseApi.getAdStarRating() != null) goto L7;
        return null;
    L7:
        return new Rating(this.mNativeAdBaseApi.getAdStarRating());
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public String getAdTranslation() {
        return this.mNativeAdBaseApi.getAdTranslation();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public String getAdUntrimmedBodyText() {
        return this.mNativeAdBaseApi.getAdUntrimmedBodyText();
    }

    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    @Deprecated
    public NativeAdViewAttributes getAdViewAttributes() {
        return new NativeAdViewAttributes();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public String getAdvertiserName() {
        return this.mNativeAdBaseApi.getAdvertiserName();
    }

    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public float getAspectRatio() {
        return this.mNativeAdBaseApi.getAspectRatio();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public String getId() {
        return this.mNativeAdBaseApi.getId();
    }

    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public NativeAdBaseApi getInternalNativeAd() {
        return this.mNativeAdBaseApi;
    }

    @Override // com.facebook.ads.Ad
    public String getPlacementId() {
        return this.mNativeAdBaseApi.getPlacementId();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public Drawable getPreloadedIconViewDrawable() {
        return this.mNativeAdBaseApi.getPreloadedIconViewDrawable();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public String getPromotedTranslation() {
        return this.mNativeAdBaseApi.getPromotedTranslation();
    }

    @Nullable
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public String getSponsoredTranslation() {
        return this.mNativeAdBaseApi.getSponsoredTranslation();
    }

    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public boolean hasCallToAction() {
        return this.mNativeAdBaseApi.hasCallToAction();
    }

    @Override // com.facebook.ads.Ad
    public boolean isAdInvalidated() {
        return this.mNativeAdBaseApi.isAdInvalidated();
    }

    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public boolean isAdLoaded() {
        return this.mNativeAdBaseApi.isAdLoaded();
    }

    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    @Deprecated
    public boolean isNativeConfigEnabled() {
        return false;
    }

    @Override // com.facebook.ads.Ad
    public void loadAd() {
        this.mNativeAdBaseApi.loadAd();
    }

    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public void onCtaBroadcast() {
        this.mNativeAdBaseApi.onCtaBroadcast();
    }

    @Override // com.facebook.ads.Ad
    @Deprecated
    public void setExtraHints(ExtraHints r3) {
        this.mNativeAdBaseApi.setExtraHints(r3);
    }

    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public void setOnTouchListener(View.OnTouchListener r3) {
        this.mNativeAdBaseApi.setOnTouchListener(r3);
    }

    @Benchmark
    public void unregisterView() {
        this.mNativeAdBaseApi.unregisterView();
    }

    @Benchmark
    public void loadAd(NativeLoadAdConfig r3) {
        this.mNativeAdBaseApi.loadAd(r3);
    }

    @Benchmark
    public NativeAdBase(NativeAdBaseApi r3) {
        this.mNativeAdBaseApi = r3;
    }

    @Benchmark
    NativeAdBase(Context r3, NativeAdBase r4) {
        this.mNativeAdBaseApi = DynamicLoaderFactory.makeLoader(r3).createNativeAdBaseApi(r4.mNativeAdBaseApi);
    }
}
