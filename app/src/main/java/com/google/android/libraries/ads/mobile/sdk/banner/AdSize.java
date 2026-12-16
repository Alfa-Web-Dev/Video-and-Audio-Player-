package com.google.android.libraries.ads.mobile.sdk.banner;

import ads_mobile_sdk.j21;
import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.common.base.Splitter;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import es.dmoral.toasty.BuildConfig;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0016\u0018\u0000 \t2\u00020\u0001:\u0001&B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u001e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u0017\u0010 \u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001f\u0010\u000eR\u0017\u0010#\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u000eR\u0017\u0010%\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0019\u0010$\u001a\u0004\b\u001a\u0010\u0013¨\u0006'"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/banner/AdSize;", "", "", "width", "height", "<init>", "(II)V", "Landroid/content/Context;", "context", "g", "(Landroid/content/Context;)I", "d", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Z", "hashCode", "()I", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "Z", CmcdData.STREAMING_FORMAT_HLS, "isAnchoredAdaptiveBanner", "j", "isInlineAdaptiveBanner", "e", CampaignEx.JSON_KEY_AD_K, "isLargeAnchoredAdaptiveBanner", "Ljava/lang/String;", "formatString", "Companion", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension
public final class AdSize {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Companion f33582g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AdSize f33583h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AdSize f33584i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AdSize f33585j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AdSize f33586k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AdSize f33587l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final AdSize f33588m = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f33590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f33591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f33592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f33593e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f33594f;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0086\u0003\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\bJ\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\bJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\bJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\bJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b \u0010\u001aR\u0014\u0010!\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001aR\u0014\u0010\"\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u0018R\u0014\u0010#\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u0018R\u0014\u0010$\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u0018R\u0014\u0010%\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010\u0016R\u0014\u0010&\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b&\u0010\u001aR\u0014\u0010'\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010\u0018R\u0014\u0010(\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010\u0018R\u0014\u0010)\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b)\u0010\u001aR\u0014\u0010*\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010\u0018R\u0014\u0010+\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010\u0018R\u0014\u0010,\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010\u0018R\u0014\u0010-\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010\u0018R\u0014\u0010.\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010\u0018R\u0014\u0010/\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b/\u0010\u001aR\u0014\u00100\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b0\u0010\u0018R\u0014\u00101\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b1\u0010\u0018R\u0014\u00102\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b2\u0010\u0018R\u0014\u00103\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b3\u0010\u0018R\u0014\u00104\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b4\u0010\u0018¨\u00065"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/banner/AdSize$Companion;", "", "Landroid/content/Context;", "context", "", "width", "Lcom/google/android/libraries/ads/mobile/sdk/banner/AdSize;", CampaignEx.JSON_KEY_AD_K, "(Landroid/content/Context;I)Lcom/google/android/libraries/ads/mobile/sdk/banner/AdSize;", "j", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.STREAM_TYPE_LIVE, "g", "d", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.STREAMING_FORMAT_HLS, "e", "maxHeight", "f", "(II)Lcom/google/android/libraries/ads/mobile/sdk/banner/AdSize;", "", "ADAPTIVE_MAXIMUM_PERCENT_HEIGHT", "D", "ANCHORED_ADAPTIVE_MAXIMUM_HEIGHT_PIXELS", "I", "BANNER", "Lcom/google/android/libraries/ads/mobile/sdk/banner/AdSize;", "BANNER_HEIGHT", "BANNER_WIDTH", "", "CUSTOM_AD_SIZE_SUFFIX", "Ljava/lang/String;", "FLUID", "FULL_BANNER", "FULL_BANNER_HEIGHT", "FULL_BANNER_WIDTH", "LARGE_ANCHORED_ADAPTIVE_MAXIMUM_HEIGHT_PIXELS", "LARGE_ANCHORED_ADAPTIVE_MAXIMUM_PERCENT_HEIGHT", "LARGE_BANNER", "LARGE_BANNER_HEIGHT", "LARGE_BANNER_WIDTH", "LEADERBOARD", "LEADERBOARD_HEIGHT", "LEADERBOARD_WIDTH", "MATCH_PARENT", "MAXIMALLY_UPSCALED_BANNER_HEIGHT", "MAXIMALLY_UPSCALED_FULL_BANNER_HEIGHT", "MEDIUM_RECTANGLE", "MEDIUM_RECTANGLE_HEIGHT", "MEDIUM_RECTANGLE_WIDTH", "MINIMUM_ADAPTIVE_BANNER_HEIGHT", "MINIMUM_RECOMMENDED_INLINE_HEIGHT", "WRAP_CONTENT", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(int r3) {
            this();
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

        private static AdSize b(Context r10, int r11, int r12) {
            int r13 = Math.min(90, MathKt.c(((double) a(r10, r12)) * 0.15d));
            if (r11 <= 655) goto L6;
            int r14 = MathKt.d((r11 / 728.0f) * 90);
        L16:
            return new AdSize(r11, Math.max(Math.min(r14, r13), 50), null, true, false, false, 52);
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

        private static AdSize c(Context r8, int r9, int r10) {
            return new AdSize(r9, Math.max(Math.min(Math.max(100, MathKt.d((r9 / 320.0f) * 100)), Math.min(BuildConfig.VERSION_CODE, MathKt.c(((double) a(r8, r10)) * 0.2d))), 50), null, false, false, true, 28);
        }

        public final AdSize d(Context r3, int r4) {
            Intrinsics.h(r3, "context");
            return b(r3, r4, 0);
        }

        public final AdSize e(Context r3, int r4) {
            Intrinsics.h(r3, "context");
            return f(r4, a(r3, 0));
        }

        public final AdSize f(int r10, int r11) {
            if (r11 >= 50) goto L6;
            Splitter r3 = j21.f7516a;
            j21.d("The maximum height set for the inline adaptive ad size was " + r11 + " dp, which is below the minimum recommended value of 50 dp.");
        L6:
            if (r11 < 1) goto L10;
            return new AdSize(r10, r11, null, false, true, false, 44);
        L10:
            throw new IllegalArgumentException(("Invalid maxHeight for inline adaptive banner: " + r11).toString());
        }

        public final AdSize g(Context r3, int r4) {
            Intrinsics.h(r3, "context");
            return b(r3, r4, 2);
        }

        public final AdSize h(Context r3, int r4) {
            Intrinsics.h(r3, "context");
            return f(r4, a(r3, 2));
        }

        public final AdSize i(Context r3, int r4) {
            Intrinsics.h(r3, "context");
            return c(r3, r4, 0);
        }

        public final AdSize j(Context r3, int r4) {
            Intrinsics.h(r3, "context");
            return c(r3, r4, 2);
        }

        public final AdSize k(Context r3, int r4) {
            Intrinsics.h(r3, "context");
            return c(r3, r4, 1);
        }

        public final AdSize l(Context r3, int r4) {
            Intrinsics.h(r3, "context");
            return b(r3, r4, 1);
        }

        public final AdSize m(Context r3, int r4) {
            Intrinsics.h(r3, "context");
            return f(r4, a(r3, 1));
        }

        private Companion() {
        }
    }

    static {
        f33582g = new Companion(0);
        boolean r8 = false;
        int r3 = 320;
        int r4 = 50;
        String r5 = "320x50_mb";
        boolean r6 = false;
        boolean r7 = false;
        f33583h = new AdSize(r3, r4, r5, r6, r7, r8, 56);
        f33584i = new AdSize(com.google.android.gms.ads.AdSize.FULL_BANNER_WIDTH, 60);
        f33585j = new AdSize(320, 100);
        f33586k = new AdSize(com.google.android.gms.ads.AdSize.LEADERBOARD_WIDTH, 90);
        f33587l = new AdSize(300, 250);
        int r9 = -3;
        int r10 = -4;
        String r11 = "320x50_mb";
        f33588m = new AdSize(r9, r10, r11, r7, r8, false, 56);
    }

    private AdSize(int r3, int r4, String r5, boolean r6, boolean r7, boolean r8) {
        this.f33589a = r3;
        this.f33590b = r4;
        this.f33591c = r6;
        this.f33592d = r7;
        this.f33593e = r8;
        if (r5 != null) goto L5;
        r5 = r3 + "x" + r4 + "_as";
    L5:
        this.f33594f = r5;
        if (r3 < 0) goto L8;
    L12:
        if (r4 < 0) goto L14;
    L18:
        if (r7 == false) goto L23;
        if (r6 == false) goto L23;
        throw new IllegalArgumentException("AdSize cannot be both inline and anchored adaptive");
    L23:
        if (r7 == false) goto L28;
        if (r8 == false) goto L28;
        throw new IllegalArgumentException("AdSize cannot be both inline and large anchored adaptive");
    L28:
        if (r6 == false) goto L33;
        if (r8 == false) goto L33;
        throw new IllegalArgumentException("AdSize cannot be both anchored and large anchored adaptive");
    L33:
        if (r7 == true) goto L35;
        return;
    L35:
        if (r4 < 1) goto L38;
        return;
    L38:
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

    public static final AdSize e(Context r3, int r4) {
        return f33582g.l(r3, r4);
    }

    public final String b() {
        return this.f33594f;
    }

    public final int c() {
        return this.f33590b;
    }

    public final int d(Context r3) {
        Intrinsics.h(r3, "context");
        return a(r3, this.f33590b);
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof AdSize) == false) goto L12;
        AdSize r4 = (AdSize) r3;
        if (this.f33589a == r4.f33589a) goto L7;
        return false;
    L7:
        if (this.f33590b == r4.f33590b) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f33594f, r4.f33594f) == false) goto L16;
        return true;
    L16:
        return false;
    L12:
        return false;
    }

    public final int f() {
        return this.f33589a;
    }

    public final int g(Context r3) {
        Intrinsics.h(r3, "context");
        return a(r3, this.f33589a);
    }

    public final boolean h() {
        return this.f33591c;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.f33594f, Boolean.valueOf(i())});
    }

    public final boolean i() {
        if (this.f33589a == (-3)) goto L5;
        return false;
    L5:
        if (this.f33590b != (-4)) goto L10;
        return true;
    L10:
        return false;
    }

    public final boolean j() {
        return this.f33592d;
    }

    public final boolean k() {
        return this.f33593e;
    }

    public String toString() {
        String r3 = this.f33594f;
        if (i() == false) goto L5;
        String r4 = "fluid";
    L7:
        return r3 + " " + r4;
    L5:
        r4 = "";
        goto L7
    }

    /* synthetic */ AdSize(int r8, int r9, String r10, boolean r11, boolean r12, boolean r13, int r14) {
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
        boolean r6 = false;
    L17:
        this(r8, r9, r3, r4, r5, r6);
        return;
    L16:
        r6 = r13;
        goto L17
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
        this(r9, r10, r3, r4, r5, false, 56);
    }
}
