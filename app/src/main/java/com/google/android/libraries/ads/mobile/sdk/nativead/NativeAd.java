package com.google.android.libraries.ads.mobile.sdk.nativead;

import com.google.android.libraries.ads.mobile.sdk.common.Ad;
import com.google.android.libraries.ads.mobile.sdk.common.AdChoicesInfo;
import com.google.android.libraries.ads.mobile.sdk.common.Image;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rocks.smartplaylist.data.SmartPlaylistEntity;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0003&'(R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0016\u0010\r\u001a\u0004\u0018\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\nR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\nR\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\nR\u0016\u0010\u0019\u001a\u0004\u0018\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\nR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u0004\u0018\u00010\u001e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006)À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/nativead/NativeAd;", "Lcom/google/android/libraries/ads/mobile/sdk/common/Ad;", "Lcom/google/android/libraries/ads/mobile/sdk/nativead/NativeAdEventCallback;", "getAdEventCallback", "()Lcom/google/android/libraries/ads/mobile/sdk/nativead/NativeAdEventCallback;", "setAdEventCallback", "(Lcom/google/android/libraries/ads/mobile/sdk/nativead/NativeAdEventCallback;)V", "adEventCallback", "", "getHeadline", "()Ljava/lang/String;", "headline", "getBody", "body", "getCallToAction", "callToAction", "getAdvertiser", "advertiser", "", "getStarRating", "()Ljava/lang/Double;", "starRating", "getStore", "store", "getPrice", "price", "Lcom/google/android/libraries/ads/mobile/sdk/common/Image;", "getIcon", "()Lcom/google/android/libraries/ads/mobile/sdk/common/Image;", "icon", "Lcom/google/android/libraries/ads/mobile/sdk/common/AdChoicesInfo;", "getAdChoicesInfo", "()Lcom/google/android/libraries/ads/mobile/sdk/common/AdChoicesInfo;", "adChoicesInfo", "Lcom/google/android/libraries/ads/mobile/sdk/nativead/MediaContent;", "getMediaContent", "()Lcom/google/android/libraries/ads/mobile/sdk/nativead/MediaContent;", "mediaContent", "NativeAdType", "NativeMediaAspectRatio", "SwipeGestureDirection", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public interface NativeAd extends Ad {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/nativead/NativeAd$NativeAdType;", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    public static final enum NativeAdType extends Enum<NativeAdType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final NativeAdType f33886a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final NativeAdType f33887b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final NativeAdType f33888c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ NativeAdType[] f33889d = null;

        static {
            NativeAdType r3 = new NativeAdType(SmartPlaylistEntity.ORIGIN_NATIVE, 0);
            f33886a = r3;
            NativeAdType r4 = new NativeAdType("CUSTOM_NATIVE", 1);
            f33887b = r4;
            NativeAdType r5 = new NativeAdType("BANNER", 2);
            f33888c = r5;
            NativeAdType[] r6 = {r3, r4, r5};
            f33889d = r6;
            EnumEntriesKt.a(r6);
        }

        private NativeAdType(String r3, int r4) {
            super(r3, r4);
        }

        public static NativeAdType[] values() {
            return (NativeAdType[]) f33889d.clone();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/nativead/NativeAd$NativeMediaAspectRatio;", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "e", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    public static final enum NativeMediaAspectRatio extends Enum<NativeMediaAspectRatio> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final NativeMediaAspectRatio f33890a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final NativeMediaAspectRatio f33891b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final NativeMediaAspectRatio f33892c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final NativeMediaAspectRatio f33893d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final NativeMediaAspectRatio f33894e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ NativeMediaAspectRatio[] f33895f = null;

        static {
            NativeMediaAspectRatio r3 = new NativeMediaAspectRatio("UNKNOWN", 0);
            f33890a = r3;
            NativeMediaAspectRatio r4 = new NativeMediaAspectRatio("ANY", 1);
            f33891b = r4;
            NativeMediaAspectRatio r5 = new NativeMediaAspectRatio("LANDSCAPE", 2);
            f33892c = r5;
            NativeMediaAspectRatio r6 = new NativeMediaAspectRatio("PORTRAIT", 3);
            f33893d = r6;
            NativeMediaAspectRatio r7 = new NativeMediaAspectRatio("SQUARE", 4);
            f33894e = r7;
            NativeMediaAspectRatio[] r8 = {r3, r4, r5, r6, r7};
            f33895f = r8;
            EnumEntriesKt.a(r8);
        }

        private NativeMediaAspectRatio(String r3, int r4) {
            super(r3, r4);
        }

        public static NativeMediaAspectRatio[] values() {
            return (NativeMediaAspectRatio[]) f33895f.clone();
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\u0005j\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/nativead/NativeAd$SwipeGestureDirection;", "", "", "a", "I", "d", "()I", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "e", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    public static final enum SwipeGestureDirection extends Enum<SwipeGestureDirection> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final SwipeGestureDirection f33896b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final SwipeGestureDirection f33897c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final SwipeGestureDirection f33898d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final SwipeGestureDirection f33899e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ SwipeGestureDirection[] f33900f = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f33901a;

        static {
            SwipeGestureDirection r3 = new SwipeGestureDirection("RIGHT", 0, 1);
            f33896b = r3;
            SwipeGestureDirection r4 = new SwipeGestureDirection("LEFT", 1, 2);
            f33897c = r4;
            SwipeGestureDirection r5 = new SwipeGestureDirection("UP", 2, 4);
            f33898d = r5;
            SwipeGestureDirection r6 = new SwipeGestureDirection("DOWN", 3, 8);
            f33899e = r6;
            SwipeGestureDirection[] r7 = {r3, r4, r5, r6};
            f33900f = r7;
            EnumEntriesKt.a(r7);
        }

        private SwipeGestureDirection(String r3, int r4, int r5) {
            super(r3, r4);
            this.f33901a = r5;
        }

        public static SwipeGestureDirection[] values() {
            return (SwipeGestureDirection[]) f33900f.clone();
        }

        public final int d() {
            return this.f33901a;
        }
    }

    AdChoicesInfo getAdChoicesInfo();

    String getAdvertiser();

    String getBody();

    String getCallToAction();

    String getHeadline();

    Image getIcon();

    MediaContent getMediaContent();

    String getPrice();

    Double getStarRating();

    String getStore();

    void setAdEventCallback(NativeAdEventCallback r3);
}
