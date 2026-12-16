package com.google.android.gms.ads.formats;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.ads.mediation.inmobi.InMobiNetworkValues;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000  2\u00020\u0001:\u0004!\" #R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u0017\u0010\u0016\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0015\u0010\fR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0004\u001a\u0004\b\u001e\u0010\u0006¨\u0006$"}, d2 = {"Lcom/google/android/gms/ads/formats/NativeAdOptions;", "", "", "a", "Z", "getShouldReturnUrls", "()Z", "shouldReturnUrls", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getImageOrientation", "()I", "imageOrientation", "c", "getMediaAspectRatio", "mediaAspectRatio", "d", "getShouldRequestMultipleImages", "shouldRequestMultipleImages", "e", "getAdChoicesPlacement", "adChoicesPlacement", "Lcom/google/android/gms/ads/VideoOptions;", "f", "Lcom/google/android/gms/ads/VideoOptions;", "getVideoOptions", "()Lcom/google/android/gms/ads/VideoOptions;", "videoOptions", "g", "getUseCustomMuteThisAd", "useCustomMuteThisAd", "Companion", "AdChoicesPlacement", "Builder", "NativeMediaAspectRatio", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f33409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f33410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f33411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f33412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f33413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final VideoOptions f33414f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f33415g;

    @Retention(RetentionPolicy.RUNTIME)
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0086\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/google/android/gms/ads/formats/NativeAdOptions$AdChoicesPlacement;", "", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public @interface AdChoicesPlacement {
    }

    @Deprecated
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\tJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u0005J\u0017\u0010\u000f\u001a\u00020\u00002\b\b\u0001\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\tJ\u0017\u0010\u0012\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/google/android/gms/ads/formats/NativeAdOptions$Builder;", "", "", "shouldReturnUrls", "setReturnUrlsForImageAssets", "(Z)Lcom/google/android/gms/ads/formats/NativeAdOptions$Builder;", "", InMobiNetworkValues.ASPECT_RATIO, "setMediaAspectRatio", "(I)Lcom/google/android/gms/ads/formats/NativeAdOptions$Builder;", "orientation", "setImageOrientation", "shouldRequestMultipleImages", "setRequestMultipleImages", "adChoicesPlacement", "setAdChoicesPlacement", "Lcom/google/android/gms/ads/VideoOptions;", "videoOptions", "setVideoOptions", "(Lcom/google/android/gms/ads/VideoOptions;)Lcom/google/android/gms/ads/formats/NativeAdOptions$Builder;", "requestCustomMuteThisAd", "setRequestCustomMuteThisAd", "Lcom/google/android/gms/ads/formats/NativeAdOptions;", InAppPurchaseConstants.METHOD_BUILD, "()Lcom/google/android/gms/ads/formats/NativeAdOptions;", "<init>", "()V", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f33416a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f33417b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f33418c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f33419d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private VideoOptions f33420e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f33421f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f33422g;

        public Builder() {
            this.f33418c = -1;
            this.f33421f = 1;
        }

        @NotNull
        public final NativeAdOptions build() {
            return new NativeAdOptions(this.f33416a, this.f33417b, this.f33418c, this.f33419d, this.f33421f, this.f33420e, this.f33422g, 0);
        }

        @NotNull
        public final Builder setAdChoicesPlacement(@AdChoicesPlacement int r3) {
            this.f33421f = r3;
            return this;
        }

        @NotNull
        public final Builder setImageOrientation(int r3) {
            this.f33418c = r3;
            return this;
        }

        @NotNull
        public final Builder setMediaAspectRatio(@NativeMediaAspectRatio int r3) {
            this.f33417b = r3;
            return this;
        }

        @NotNull
        public final Builder setRequestCustomMuteThisAd(boolean r3) {
            this.f33422g = r3;
            return this;
        }

        @NotNull
        public final Builder setRequestMultipleImages(boolean r3) {
            this.f33419d = r3;
            return this;
        }

        @NotNull
        public final Builder setReturnUrlsForImageAssets(boolean r3) {
            this.f33416a = r3;
            return this;
        }

        @NotNull
        public final Builder setVideoOptions(@Nullable VideoOptions r3) {
            this.f33420e = r3;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\u00020\u00048\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u000e\u0010\u0002R\u0016\u0010\u000f\u001a\u00020\u00048\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0010\u0010\u0002R\u0016\u0010\u0011\u001a\u00020\u00048\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0012\u0010\u0002R\u0016\u0010\u0013\u001a\u00020\u00048\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0014\u0010\u0002¨\u0006\u0015"}, d2 = {"Lcom/google/android/gms/ads/formats/NativeAdOptions$Companion;", "", "()V", "ADCHOICES_BOTTOM_LEFT", "", "ADCHOICES_BOTTOM_RIGHT", "ADCHOICES_TOP_LEFT", "ADCHOICES_TOP_RIGHT", "NATIVE_MEDIA_ASPECT_RATIO_ANY", "NATIVE_MEDIA_ASPECT_RATIO_LANDSCAPE", "NATIVE_MEDIA_ASPECT_RATIO_PORTRAIT", "NATIVE_MEDIA_ASPECT_RATIO_SQUARE", "NATIVE_MEDIA_ASPECT_RATIO_UNKNOWN", "ORIENTATION_ANY", "getORIENTATION_ANY$annotations", "ORIENTATION_LANDSCAPE", "getORIENTATION_LANDSCAPE$annotations", "ORIENTATION_NOT_SET", "getORIENTATION_NOT_SET$annotations", "ORIENTATION_PORTRAIT", "getORIENTATION_PORTRAIT$annotations", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int r3) {
            this();
        }

        private Companion() {
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0086\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/google/android/gms/ads/formats/NativeAdOptions$NativeMediaAspectRatio;", "", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public @interface NativeMediaAspectRatio {
    }

    static {
        Companion = new Companion(0);
    }

    public /* synthetic */ NativeAdOptions(boolean r3, int r4, int r5, boolean r6, int r7, VideoOptions r8, boolean r9, int r10) {
        this(r3, r4, r5, r6, r7, r8, r9);
    }

    public final int getAdChoicesPlacement() {
        return this.f33413e;
    }

    public final int getImageOrientation() {
        return this.f33410b;
    }

    public final int getMediaAspectRatio() {
        return this.f33411c;
    }

    public final boolean getShouldRequestMultipleImages() {
        return this.f33412d;
    }

    public final boolean getShouldReturnUrls() {
        return this.f33409a;
    }

    public final boolean getUseCustomMuteThisAd() {
        return this.f33415g;
    }

    @Nullable
    public final VideoOptions getVideoOptions() {
        return this.f33414f;
    }

    private NativeAdOptions(boolean r3, int r4, int r5, boolean r6, int r7, VideoOptions r8, boolean r9) {
        this.f33409a = r3;
        this.f33410b = r4;
        this.f33411c = r5;
        this.f33412d = r6;
        this.f33413e = r7;
        this.f33414f = r8;
        this.f33415g = r9;
    }
}
