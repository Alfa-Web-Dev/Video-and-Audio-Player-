package com.google.android.gms.ads;

import ads_mobile_sdk.j21;
import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.common.base.Splitter;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u001c\u0018\u0000 (2\u00020\u0001:\u0001(B\u0019\b\u0016\u0012\u0006\u0010\u0016\u001a\u00020\u0004\u0012\u0006\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b&\u0010'J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0016\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u001c\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\nR\u0017\u0010\u001e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\nR\u0017\u0010!\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0014\u001a\u0004\b \u0010\fR\u0017\u0010%\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u000f¨\u0006)"}, d2 = {"Lcom/google/android/gms/ads/AdSize;", "", "Landroid/content/Context;", "context", "", "getWidthInPixels", "(Landroid/content/Context;)I", "getHeightInPixels", "", "isFluid", "()Z", "hashCode", "()I", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getWidth", "width", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getHeight", "height", "c", "Z", "isAnchoredAdaptiveBanner", "d", "isInlineAdaptiveBanner", "e", "getInlineMaxHeight", "inlineMaxHeight", "f", "Ljava/lang/String;", "getFormatString", "formatString", "<init>", "(II)V", "Companion", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension
public final class AdSize {

    @JvmField
    @NotNull
    public static final AdSize BANNER = null;
    public static final int BANNER_HEIGHT = 50;
    public static final int BANNER_WIDTH = 320;

    @NotNull
    public static final Companion Companion = null;

    @JvmField
    @NotNull
    public static final AdSize FLUID = null;

    @JvmField
    @NotNull
    public static final AdSize FULL_BANNER = null;
    public static final int FULL_BANNER_HEIGHT = 60;
    public static final int FULL_BANNER_WIDTH = 468;

    @JvmField
    @NotNull
    public static final AdSize INVALID = null;

    @JvmField
    @NotNull
    public static final AdSize LARGE_BANNER = null;
    public static final int LARGE_BANNER_HEIGHT = 100;
    public static final int LARGE_BANNER_WIDTH = 320;

    @JvmField
    @NotNull
    public static final AdSize LEADERBOARD = null;
    public static final int LEADERBOARD_HEIGHT = 90;
    public static final int LEADERBOARD_WIDTH = 728;

    @JvmField
    @NotNull
    public static final AdSize MEDIUM_RECTANGLE = null;
    public static final int MEDIUM_RECTANGLE_HEIGHT = 250;
    public static final int MEDIUM_RECTANGLE_WIDTH = 300;

    @JvmField
    @NotNull
    public static final AdSize SEARCH = null;

    @JvmField
    @NotNull
    public static final AdSize WIDE_SKYSCRAPER = null;
    public static final int WIDE_SKYSCRAPER_HEIGHT = 600;
    public static final int WIDE_SKYSCRAPER_WIDTH = 160;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f33387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f33388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f33389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f33390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f33391f;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0086\u0003\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\bJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017R\u0014\u0010\u001e\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017R\u0014\u0010\u001f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0015R\u0014\u0010 \u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u0015R\u0014\u0010!\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0017R\u0014\u0010\"\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0017R\u0014\u0010#\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u0015R\u0014\u0010$\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010\u0015R\u0014\u0010%\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0017R\u0014\u0010&\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010\u0015R\u0014\u0010'\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010\u0015R\u0014\u0010(\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010\u0015R\u0014\u0010)\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010\u0015R\u0014\u0010*\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010\u0015R\u0014\u0010+\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0017R\u0014\u0010,\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010\u0015R\u0014\u0010-\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b-\u0010\u0015R\u0014\u0010.\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010\u0015R\u0014\u0010/\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u0010\u0015R\u0014\u00100\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b0\u0010\u0017R\u0014\u00101\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0017R\u0014\u00102\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b2\u0010\u0015R\u0014\u00103\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b3\u0010\u0015R\u0014\u00104\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b4\u0010\u0015¨\u00065"}, d2 = {"Lcom/google/android/gms/ads/AdSize$Companion;", "", "Landroid/content/Context;", "context", "", "width", "Lcom/google/android/gms/ads/AdSize;", "getPortraitAnchoredAdaptiveBannerAdSize", "(Landroid/content/Context;I)Lcom/google/android/gms/ads/AdSize;", "getLandscapeAnchoredAdaptiveBannerAdSize", "getCurrentOrientationAnchoredAdaptiveBannerAdSize", "getPortraitInlineAdaptiveBannerAdSize", "getLandscapeInlineAdaptiveBannerAdSize", "getCurrentOrientationInlineAdaptiveBannerAdSize", "maxHeight", "getInlineAdaptiveBannerAdSize", "(II)Lcom/google/android/gms/ads/AdSize;", "", "ADAPTIVE_MAXIMUM_PERCENT_HEIGHT", "D", "ANCHORED_ADAPTIVE_MAXIMUM_HEIGHT_PIXELS", "I", "BANNER", "Lcom/google/android/gms/ads/AdSize;", "BANNER_HEIGHT", "BANNER_WIDTH", "", "CUSTOM_AD_SIZE_SUFFIX", "Ljava/lang/String;", "FLUID", "FULL_BANNER", "FULL_BANNER_HEIGHT", "FULL_BANNER_WIDTH", "INVALID", "LARGE_BANNER", "LARGE_BANNER_HEIGHT", "LARGE_BANNER_WIDTH", "LEADERBOARD", "LEADERBOARD_HEIGHT", "LEADERBOARD_WIDTH", "MATCH_PARENT", "MAXIMALLY_UPSCALED_BANNER_HEIGHT", "MAXIMALLY_UPSCALED_FULL_BANNER_HEIGHT", "MEDIUM_RECTANGLE", "MEDIUM_RECTANGLE_HEIGHT", "MEDIUM_RECTANGLE_WIDTH", "MINIMUM_ADAPTIVE_BANNER_HEIGHT", "MINIMUM_RECOMMENDED_INLINE_HEIGHT", ViewHierarchyConstants.SEARCH, "WIDE_SKYSCRAPER", "WIDE_SKYSCRAPER_HEIGHT", "WIDE_SKYSCRAPER_WIDTH", "WRAP_CONTENT", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(int r3) {
            this();
        }

        private static AdSize a(Context r10, int r11, int r12) {
            int r13 = Math.min(90, MathKt.c(((double) a(r10, r12)) * 0.15d));
            if (r11 <= 655) goto L6;
            int r14 = MathKt.d((r11 / 728.0f) * 90);
        L16:
            return new AdSize(r11, Math.max(Math.min(r14, r13), 50), null, true, false, 0, 52);
        L6:
            if (r11 <= 632) goto L9;
            r14 = 81;
            goto L16
        L9:
            if (r11 <= 526) goto L12;
            r14 = MathKt.d((r11 / 468.0f) * 60);
            goto L16
        L12:
            if (r11 <= 432) goto L14;
            r14 = 68;
            goto L16
        L14:
            r14 = MathKt.d((r11 / 320.0f) * 50);
            goto L16
        }

        @JvmStatic
        @NotNull
        public final AdSize getCurrentOrientationAnchoredAdaptiveBannerAdSize(@NotNull Context r3, int r4) {
            Intrinsics.h(r3, "context");
            return a(r3, r4, 0);
        }

        @JvmStatic
        @NotNull
        public final AdSize getCurrentOrientationInlineAdaptiveBannerAdSize(@NotNull Context r3, int r4) {
            Intrinsics.h(r3, "context");
            return getInlineAdaptiveBannerAdSize(r4, a(r3, 0));
        }

        @JvmStatic
        @NotNull
        public final AdSize getInlineAdaptiveBannerAdSize(int r10, int r11) {
            if (r11 >= 50) goto L6;
            Splitter r3 = j21.f7516a;
            j21.d("The maximum height set for the inline adaptive ad size was " + r11 + " dp, which is below the minimum recommended value of 50 dp.");
        L6:
            if (r11 < 1) goto L10;
            return new AdSize(r10, r11, null, false, true, r11, 12);
        L10:
            throw new IllegalArgumentException(("Invalid maxHeight for inline adaptive banner: " + r11).toString());
        }

        @JvmStatic
        @NotNull
        public final AdSize getLandscapeAnchoredAdaptiveBannerAdSize(@NotNull Context r3, int r4) {
            Intrinsics.h(r3, "context");
            return a(r3, r4, 2);
        }

        @JvmStatic
        @NotNull
        public final AdSize getLandscapeInlineAdaptiveBannerAdSize(@NotNull Context r3, int r4) {
            Intrinsics.h(r3, "context");
            return getInlineAdaptiveBannerAdSize(r4, a(r3, 2));
        }

        @JvmStatic
        @NotNull
        public final AdSize getPortraitAnchoredAdaptiveBannerAdSize(@NotNull Context r3, int r4) {
            Intrinsics.h(r3, "context");
            return a(r3, r4, 1);
        }

        @JvmStatic
        @NotNull
        public final AdSize getPortraitInlineAdaptiveBannerAdSize(@NotNull Context r3, int r4) {
            Intrinsics.h(r3, "context");
            return getInlineAdaptiveBannerAdSize(r4, a(r3, 1));
        }

        private Companion() {
        }

        private static int a(Context r3, int r4) {
            Resources r5 = r3.getApplicationContext().getResources();
            DisplayMetrics r6 = r5.getDisplayMetrics();
            if (r4 == r5.getConfiguration().orientation) goto L9;
            if (r4 == 0) goto L9;
            return MathKt.d(r6.widthPixels / r6.density);
        L9:
            return MathKt.d(r6.heightPixels / r6.density);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Companion = new Companion(0);
        int r3 = 320;
        int r4 = 50;
        String r5 = "320x50_mb";
        boolean r6 = false;
        boolean r7 = false;
        BANNER = new AdSize(r3, r4, r5, r6, r7, 0, 56);
        FULL_BANNER = new AdSize(FULL_BANNER_WIDTH, 60);
        LARGE_BANNER = new AdSize(320, 100);
        LEADERBOARD = new AdSize(LEADERBOARD_WIDTH, 90);
        MEDIUM_RECTANGLE = new AdSize(300, 250);
        int r8 = -3;
        int r9 = -4;
        String r10 = "fluid";
        Object[] r11 = 0 == true ? 1 : 0;
        FLUID = new AdSize(r8, r9, r10, r7, r11, 0, 56);
        int r12 = -3;
        int r13 = 0;
        String r14 = "search_v2";
        Object[] r15 = 0 == true ? 1 : 0;
        Object[] r16 = 0 == true ? 1 : 0;
        SEARCH = new AdSize(r12, r13, r14, r15, r16, 0, 56);
        int r17 = 0;
        String r18 = "invalid";
        Object[] r19 = 0 == true ? 1 : 0;
        Object[] r110 = 0 == true ? 1 : 0;
        INVALID = new AdSize(r13, r17, r18, r19, r110, 0, 56);
        int r20 = 160;
        int r21 = 600;
        String r22 = "160x600_as";
        Object[] r111 = 0 == true ? 1 : 0;
        Object[] r112 = 0 == true ? 1 : 0;
        WIDE_SKYSCRAPER = new AdSize(r20, r21, r22, r111, r112, 0, 56);
    }

    public AdSize(int r3, int r4, String r5, boolean r6, boolean r7, int r8) {
        this.f33386a = r3;
        this.f33387b = r4;
        this.f33388c = r6;
        this.f33389d = r7;
        this.f33390e = r8;
        if (r5 != null) goto L5;
        r5 = r3 + "x" + r4 + "_as";
    L5:
        this.f33391f = r5;
        if (r3 < 0) goto L8;
    L12:
        if (r4 < 0) goto L14;
    L18:
        if (r6 == false) goto L23;
        if (r7 == false) goto L23;
        throw new IllegalArgumentException("AdSize cannot be both inline and anchored adaptive");
    L23:
        if (r7 == true) goto L25;
        return;
    L25:
        if (r4 < 1) goto L28;
        return;
    L28:
        throw new IllegalArgumentException("An inline AdSize must have a positive height");
    L14:
        if (r4 == (-4)) goto L18;
        throw new IllegalArgumentException(("Invalid height for AdSize: " + r4).toString());
    L8:
        if (r3 == (-3)) goto L12;
        throw new IllegalArgumentException(("Invalid width for AdSize: " + r3).toString());
    }

    private static int a(Context r3, int r4) {
        if (r4 != (-4)) goto L5;
        return -1;
    L5:
        if (r4 == (-3)) goto L10;
        Intrinsics.h(r3, "<this>");
        Intrinsics.h(r3, "<this>");
        DisplayMetrics r5 = r3.getResources().getDisplayMetrics();
        Intrinsics.g(r5, "getDisplayMetrics(...)");
        return (int) Math.ceil(TypedValue.applyDimension(1, r4, r5));
    L10:
        return -1;
    }

    @JvmStatic
    @NotNull
    public static final AdSize getCurrentOrientationAnchoredAdaptiveBannerAdSize(@NotNull Context r3, int r4) {
        return Companion.getCurrentOrientationAnchoredAdaptiveBannerAdSize(r3, r4);
    }

    @JvmStatic
    @NotNull
    public static final AdSize getCurrentOrientationInlineAdaptiveBannerAdSize(@NotNull Context r3, int r4) {
        return Companion.getCurrentOrientationInlineAdaptiveBannerAdSize(r3, r4);
    }

    @JvmStatic
    @NotNull
    public static final AdSize getInlineAdaptiveBannerAdSize(int r3, int r4) {
        return Companion.getInlineAdaptiveBannerAdSize(r3, r4);
    }

    @JvmStatic
    @NotNull
    public static final AdSize getLandscapeAnchoredAdaptiveBannerAdSize(@NotNull Context r3, int r4) {
        return Companion.getLandscapeAnchoredAdaptiveBannerAdSize(r3, r4);
    }

    @JvmStatic
    @NotNull
    public static final AdSize getLandscapeInlineAdaptiveBannerAdSize(@NotNull Context r3, int r4) {
        return Companion.getLandscapeInlineAdaptiveBannerAdSize(r3, r4);
    }

    @JvmStatic
    @NotNull
    public static final AdSize getPortraitAnchoredAdaptiveBannerAdSize(@NotNull Context r3, int r4) {
        return Companion.getPortraitAnchoredAdaptiveBannerAdSize(r3, r4);
    }

    @JvmStatic
    @NotNull
    public static final AdSize getPortraitInlineAdaptiveBannerAdSize(@NotNull Context r3, int r4) {
        return Companion.getPortraitInlineAdaptiveBannerAdSize(r3, r4);
    }

    public boolean equals(@Nullable Object r3) {
        if ((r3 instanceof AdSize) == false) goto L12;
        AdSize r4 = (AdSize) r3;
        if (this.f33386a == r4.f33386a) goto L7;
        return false;
    L7:
        if (this.f33387b == r4.f33387b) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f33391f, r4.f33391f) == false) goto L16;
        return true;
    L16:
        return false;
    L12:
        return false;
    }

    @NotNull
    public final String getFormatString() {
        return this.f33391f;
    }

    public final int getHeight() {
        return this.f33387b;
    }

    public final int getHeightInPixels(@NotNull Context r3) {
        Intrinsics.h(r3, "context");
        return a(r3, this.f33387b);
    }

    public final int getInlineMaxHeight() {
        return this.f33390e;
    }

    public final int getWidth() {
        return this.f33386a;
    }

    public final int getWidthInPixels(@NotNull Context r3) {
        Intrinsics.h(r3, "context");
        return a(r3, this.f33386a);
    }

    public int hashCode() {
        return this.f33391f.hashCode();
    }

    public final boolean isAnchoredAdaptiveBanner() {
        return this.f33388c;
    }

    public final boolean isFluid() {
        if (this.f33386a == (-3)) goto L5;
        return false;
    L5:
        if (this.f33387b != (-4)) goto L10;
        return true;
    L10:
        return false;
    }

    public final boolean isInlineAdaptiveBanner() {
        return this.f33389d;
    }

    @NotNull
    public String toString() {
        return this.f33391f;
    }

    public /* synthetic */ AdSize(int r8, int r9, String r10, boolean r11, boolean r12, int r13, int r14) {
        if ((r14 & 4) == 0) goto L5;
        r10 = null;
    L5:
        String r3 = r10;
        if ((r14 & 8) == 0) goto L8;
        boolean r4 = false;
    L10:
        if ((r14 & 16) == 0) goto L12;
        boolean r5 = false;
    L14:
        if ((r14 & 32) == 0) goto L16;
        r13 = -1;
    L16:
        this(r8, r9, r3, r4, r5, r13);
        return;
    L12:
        r5 = r12;
        goto L14
    L8:
        r4 = r11;
        goto L10
    }

    public AdSize(int r9, int r10) {
        String r3 = null;
        boolean r4 = false;
        boolean r5 = false;
        this(r9, r10, r3, r4, r5, 0, 56);
    }
}
