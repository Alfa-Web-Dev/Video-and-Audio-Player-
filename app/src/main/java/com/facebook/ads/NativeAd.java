package com.facebook.ads;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.facebook.ads.internal.api.NativeAdApi;
import com.facebook.ads.internal.api.NativeAdBaseApi;
import com.facebook.ads.internal.bench.Benchmark;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.util.common.Preconditions;
import com.facebook.infer.annotation.Nullsafe;
import com.rocks.smartplaylist.data.SmartPlaylistEntity;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@UiThread
@Nullsafe(Nullsafe.Mode.LOCAL)
public class NativeAd extends NativeAdBase {
    private NativeAdApi mNativeAdApi;

    @Nullable
    private NativeOptions mNativeOptions;

    @Keep
    public static final enum AdCreativeType extends Enum<AdCreativeType> {
        private static final /* synthetic */ AdCreativeType[] $VALUES = null;
        public static final AdCreativeType CAROUSEL = null;
        public static final AdCreativeType IMAGE = null;
        public static final AdCreativeType UNKNOWN = null;
        public static final AdCreativeType VIDEO = null;

        private static /* synthetic */ AdCreativeType[] $values() {
            return new AdCreativeType[]{IMAGE, VIDEO, CAROUSEL, UNKNOWN};
        }

        static {
            IMAGE = new AdCreativeType("IMAGE", 0);
            VIDEO = new AdCreativeType(SmartPlaylistEntity.FIXED_TYPE_VIDEO, 1);
            CAROUSEL = new AdCreativeType("CAROUSEL", 2);
            UNKNOWN = new AdCreativeType("UNKNOWN", 3);
            $VALUES = $values();
        }

        private AdCreativeType(String r3, int r4) {
            super(r3, r4);
        }

        public static AdCreativeType valueOf(String r3) {
            return (AdCreativeType) Enum.valueOf(AdCreativeType.class, r3);
        }

        public static AdCreativeType[] values() {
            return (AdCreativeType[]) $VALUES.clone();
        }
    }

    @Keep
    public static class NativeOptions {

        @Nullable
        private Boolean mDisableFullScreen;

        @Nullable
        private Boolean mHideMediaControls;

        @Nullable
        private Boolean mUnMuteVolume;

        @Benchmark
        public NativeOptions() {
            this.mDisableFullScreen = null;
            this.mHideMediaControls = null;
            this.mUnMuteVolume = null;
        }

        @Nullable
        public Boolean getDisableFullScreen() {
            return this.mDisableFullScreen;
        }

        @Nullable
        public Boolean getHideMediaControls() {
            return this.mHideMediaControls;
        }

        @Nullable
        public Boolean getUnMuteVolume() {
            return this.mUnMuteVolume;
        }

        public NativeOptions setDisableFullScreen(Boolean r3) {
            this.mDisableFullScreen = r3;
            return this;
        }

        public NativeOptions setHideMediaControls(Boolean r3) {
            this.mHideMediaControls = r3;
            return this;
        }

        public NativeOptions setUnMuteVolume(Boolean r3) {
            this.mUnMuteVolume = r3;
            return this;
        }
    }

    public NativeAd(Context r3, String r4) {
        super(r3, r4);
        this.mNativeAdApi = DynamicLoaderFactory.makeLoader(r3).createNativeAdApi(this, this.mNativeAdBaseApi);
    }

    public AdCreativeType getAdCreativeType() {
        return this.mNativeAdApi.getAdCreativeType();
    }

    public NativeAdApi getNativeAdApi() {
        return this.mNativeAdApi;
    }

    @Nullable
    public NativeOptions getNativeOptions() {
        return this.mNativeOptions;
    }

    public NativeAdOptionsViewPosition getPreferredAdOptionsViewPosition() {
        return this.mNativeAdApi.getPreferredAdOptionsViewPosition();
    }

    @Deprecated
    VideoAutoplayBehavior getVideoAutoplayBehavior() {
        return this.mNativeAdApi.getVideoAutoplayBehavior();
    }

    public void registerViewForInteraction(View r3, MediaView r4) {
        Preconditions.checkIsOnMainThread();
        this.mNativeAdApi.registerViewForInteraction(r3, r4);
    }

    public void setPreferredAdOptionsViewPosition(NativeAdOptionsViewPosition r3) {
        this.mNativeAdApi.setPreferredAdOptionsViewPosition(r3);
    }

    public NativeAd(Context r3, NativeAdBaseApi r4) {
        super(r4);
        this.mNativeAdApi = DynamicLoaderFactory.makeLoader(r3).createNativeAdApi(this, this.mNativeAdBaseApi);
    }

    public void registerViewForInteraction(View r3, MediaView r4, @Nullable MediaView r5) {
        Preconditions.checkIsOnMainThread();
        this.mNativeAdApi.registerViewForInteraction(r3, r4, r5);
    }

    public NativeAd(Context r3, NativeAdBase r4) {
        super(r3, r4);
        this.mNativeAdApi = DynamicLoaderFactory.makeLoader(r3).createNativeAdApi(r4, this, this.mNativeAdBaseApi);
    }

    public void registerViewForInteraction(View r3, MediaView r4, @Nullable List<View> r5) {
        Preconditions.checkIsOnMainThread();
        this.mNativeAdApi.registerViewForInteraction(r3, r4, r5);
    }

    public NativeAd(Context r3, NativeAdBase r4, @Nullable NativeOptions r5) {
        super(r3, r4);
        this.mNativeOptions = r5;
        this.mNativeAdApi = DynamicLoaderFactory.makeLoader(r3).createNativeAdApi(r4, this, this.mNativeAdBaseApi);
    }

    public void registerViewForInteraction(View r3, MediaView r4, @Nullable MediaView r5, @Nullable List<View> r6) {
        Preconditions.checkIsOnMainThread();
        this.mNativeAdApi.registerViewForInteraction(r3, r4, r5, r6);
    }

    public void registerViewForInteraction(View r3, MediaView r4, @Nullable ImageView r5) {
        Preconditions.checkIsOnMainThread();
        this.mNativeAdApi.registerViewForInteraction(r3, r4, r5);
    }

    public NativeAd(Context r3, String r4, @Nullable NativeOptions r5) {
        super(r3, r4);
        this.mNativeOptions = r5;
        this.mNativeAdApi = DynamicLoaderFactory.makeLoader(r3).createNativeAdApi(this, this.mNativeAdBaseApi);
    }

    public void registerViewForInteraction(View r3, MediaView r4, @Nullable ImageView r5, @Nullable List<View> r6) {
        Preconditions.checkIsOnMainThread();
        this.mNativeAdApi.registerViewForInteraction(r3, r4, r5, r6);
    }

    public NativeAd(Context r3, NativeAdBaseApi r4, @Nullable NativeOptions r5) {
        super(r4);
        this.mNativeOptions = r5;
        this.mNativeAdApi = DynamicLoaderFactory.makeLoader(r3).createNativeAdApi(this, this.mNativeAdBaseApi);
    }
}
