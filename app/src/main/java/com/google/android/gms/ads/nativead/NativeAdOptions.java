package com.google.android.gms.ads.nativead;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.ads.mediation.inmobi.InMobiNetworkValues;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 $2\u00020\u0001:\u0005%&$'(J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0004R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\u0004R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u0011\u0010\u0004R\u0017\u0010\u0014\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\u000eR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0007\u001a\u0004\b\u001c\u0010\u0004R\u0017\u0010 \u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0007\u001a\u0004\b\u001f\u0010\u0004R\u0017\u0010#\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b!\u0010\f\u001a\u0004\b\"\u0010\u000e¨\u0006)"}, d2 = {"Lcom/google/android/gms/ads/nativead/NativeAdOptions;", "", "", "shouldReturnUrlsForImageAssets", "()Z", "shouldRequestMultipleImages", "a", "Z", "getShouldReturnUrls", "shouldReturnUrls", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getMediaAspectRatio", "()I", "mediaAspectRatio", "c", "getShouldRequestMultipleImages", "d", "getAdChoicesPlacement", "adChoicesPlacement", "Lcom/google/android/gms/ads/VideoOptions;", "e", "Lcom/google/android/gms/ads/VideoOptions;", "getVideoOptions", "()Lcom/google/android/gms/ads/VideoOptions;", "videoOptions", "f", "getUseCustomMuteThisAd", "useCustomMuteThisAd", "g", "getCustomClickGestureAllowTaps", "customClickGestureAllowTaps", CmcdData.STREAMING_FORMAT_HLS, "getCustomClickGestureDirection", "customClickGestureDirection", "Companion", "AdChoicesPlacement", "Builder", "NativeMediaAspectRatio", "SwipeGestureDirection", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class NativeAdOptions {
    public static final int ADCHOICES_BOTTOM_LEFT = 3;
    public static final int ADCHOICES_BOTTOM_RIGHT = 2;
    public static final int ADCHOICES_TOP_LEFT = 0;
    public static final int ADCHOICES_TOP_RIGHT = 1;

    @NotNull
    public static final Companion Companion = null;
    public static final int NATIVE_MEDIA_ASPECT_RATIO_ANY = 1;
    public static final int NATIVE_MEDIA_ASPECT_RATIO_LANDSCAPE = 2;
    public static final int NATIVE_MEDIA_ASPECT_RATIO_PORTRAIT = 3;
    public static final int NATIVE_MEDIA_ASPECT_RATIO_SQUARE = 4;
    public static final int NATIVE_MEDIA_ASPECT_RATIO_UNKNOWN = 0;
    public static final int ORIENTATION_ANY = 0;
    public static final int ORIENTATION_LANDSCAPE = 2;

    @KeepForSdk
    public static final int ORIENTATION_NOT_SET = -1;
    public static final int ORIENTATION_PORTRAIT = 1;
    public static final int SWIPE_GESTURE_DIRECTION_DOWN = 8;
    public static final int SWIPE_GESTURE_DIRECTION_LEFT = 2;
    public static final int SWIPE_GESTURE_DIRECTION_RIGHT = 1;
    public static final int SWIPE_GESTURE_DIRECTION_UP = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f33547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f33548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f33549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f33550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final VideoOptions f33551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f33552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f33553g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f33554h;

    @Retention(RetentionPolicy.RUNTIME)
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0086\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/google/android/gms/ads/nativead/NativeAdOptions$AdChoicesPlacement;", "", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public @interface AdChoicesPlacement {
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u0017\u0010\r\u001a\u00020\u00002\b\b\u0001\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\tJ\u0017\u0010\u0010\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00002\b\b\u0001\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/google/android/gms/ads/nativead/NativeAdOptions$Builder;", "", "", "shouldReturnUrls", "setReturnUrlsForImageAssets", "(Z)Lcom/google/android/gms/ads/nativead/NativeAdOptions$Builder;", "", InMobiNetworkValues.ASPECT_RATIO, "setMediaAspectRatio", "(I)Lcom/google/android/gms/ads/nativead/NativeAdOptions$Builder;", "shouldRequestMultipleImages", "setRequestMultipleImages", "adChoicesPlacement", "setAdChoicesPlacement", "Lcom/google/android/gms/ads/VideoOptions;", "videoOptions", "setVideoOptions", "(Lcom/google/android/gms/ads/VideoOptions;)Lcom/google/android/gms/ads/nativead/NativeAdOptions$Builder;", "swipeGestureDirection", "tapsAllowed", "enableCustomClickGestureDirection", "(IZ)Lcom/google/android/gms/ads/nativead/NativeAdOptions$Builder;", "requestCustomMuteThisAd", "setRequestCustomMuteThisAd", "Lcom/google/android/gms/ads/nativead/NativeAdOptions;", InAppPurchaseConstants.METHOD_BUILD, "()Lcom/google/android/gms/ads/nativead/NativeAdOptions;", "<init>", "()V", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f33555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f33556b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f33557c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private VideoOptions f33558d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f33559e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f33560f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f33561g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f33562h;

        public Builder() {
            this.f33559e = 1;
        }

        @NotNull
        public final NativeAdOptions build() {
            return new NativeAdOptions(this.f33555a, this.f33556b, this.f33557c, this.f33559e, this.f33558d, this.f33560f, this.f33561g, this.f33562h, 0);
        }

        @NotNull
        public final Builder enableCustomClickGestureDirection(@SwipeGestureDirection int r3, boolean r4) {
            this.f33561g = r4;
            this.f33562h = r3;
            return this;
        }

        @NotNull
        public final Builder setAdChoicesPlacement(@AdChoicesPlacement int r3) {
            this.f33559e = r3;
            return this;
        }

        @NotNull
        public final Builder setMediaAspectRatio(@NativeMediaAspectRatio int r3) {
            this.f33556b = r3;
            return this;
        }

        @NotNull
        public final Builder setRequestCustomMuteThisAd(boolean r3) {
            this.f33560f = r3;
            return this;
        }

        @NotNull
        public final Builder setRequestMultipleImages(boolean r3) {
            this.f33557c = r3;
            return this;
        }

        @NotNull
        public final Builder setReturnUrlsForImageAssets(boolean r3) {
            this.f33555a = r3;
            return this;
        }

        @NotNull
        public final Builder setVideoOptions(@Nullable VideoOptions r3) {
            this.f33558d = r3;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\u00020\u00048\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u000e\u0010\u0002R\u0016\u0010\u000f\u001a\u00020\u00048\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0010\u0010\u0002R\u0016\u0010\u0011\u001a\u00020\u00048\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0012\u0010\u0002R\u0016\u0010\u0013\u001a\u00020\u00048\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0014\u0010\u0002R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/google/android/gms/ads/nativead/NativeAdOptions$Companion;", "", "()V", "ADCHOICES_BOTTOM_LEFT", "", "ADCHOICES_BOTTOM_RIGHT", "ADCHOICES_TOP_LEFT", "ADCHOICES_TOP_RIGHT", "NATIVE_MEDIA_ASPECT_RATIO_ANY", "NATIVE_MEDIA_ASPECT_RATIO_LANDSCAPE", "NATIVE_MEDIA_ASPECT_RATIO_PORTRAIT", "NATIVE_MEDIA_ASPECT_RATIO_SQUARE", "NATIVE_MEDIA_ASPECT_RATIO_UNKNOWN", "ORIENTATION_ANY", "getORIENTATION_ANY$annotations", "ORIENTATION_LANDSCAPE", "getORIENTATION_LANDSCAPE$annotations", "ORIENTATION_NOT_SET", "getORIENTATION_NOT_SET$annotations", "ORIENTATION_PORTRAIT", "getORIENTATION_PORTRAIT$annotations", "SWIPE_GESTURE_DIRECTION_DOWN", "SWIPE_GESTURE_DIRECTION_LEFT", "SWIPE_GESTURE_DIRECTION_RIGHT", "SWIPE_GESTURE_DIRECTION_UP", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int r3) {
            this();
        }

        private Companion() {
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0086\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/google/android/gms/ads/nativead/NativeAdOptions$NativeMediaAspectRatio;", "", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public @interface NativeMediaAspectRatio {
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0086\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/google/android/gms/ads/nativead/NativeAdOptions$SwipeGestureDirection;", "", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public @interface SwipeGestureDirection {
    }

    static {
        Companion = new Companion(0);
    }

    public /* synthetic */ NativeAdOptions(boolean r3, int r4, boolean r5, int r6, VideoOptions r7, boolean r8, boolean r9, int r10, int r11) {
        this(r3, r4, r5, r6, r7, r8, r9, r10);
    }

    public final int getAdChoicesPlacement() {
        return this.f33550d;
    }

    public final boolean getCustomClickGestureAllowTaps() {
        return this.f33553g;
    }

    public final int getCustomClickGestureDirection() {
        return this.f33554h;
    }

    public final int getMediaAspectRatio() {
        return this.f33548b;
    }

    public final boolean getShouldRequestMultipleImages() {
        return this.f33549c;
    }

    public final boolean getShouldReturnUrls() {
        return this.f33547a;
    }

    public final boolean getUseCustomMuteThisAd() {
        return this.f33552f;
    }

    @Nullable
    public final VideoOptions getVideoOptions() {
        return this.f33551e;
    }

    public final boolean shouldRequestMultipleImages() {
        return this.f33549c;
    }

    public final boolean shouldReturnUrlsForImageAssets() {
        return this.f33547a;
    }

    private NativeAdOptions(boolean r3, int r4, boolean r5, int r6, VideoOptions r7, boolean r8, boolean r9, int r10) {
        this.f33547a = r3;
        this.f33548b = r4;
        this.f33549c = r5;
        this.f33550d = r6;
        this.f33551e = r7;
        this.f33552f = r8;
        this.f33553g = r9;
        this.f33554h = r10;
    }
}
