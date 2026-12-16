package com.malmstein.fenster.nativead;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.rocks.themelibrary.NativeAdType;
import com.rocks.themelibrary.R;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001Bo\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0003\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012Jv\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001c\u001a\u0004\b\u001d\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010$\u001a\u0004\b \u0010%R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010\u0018R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001c\u001a\u0004\b(\u0010\u0018R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b*\u0010\u0016R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b+\u0010\u0018R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001c\u001a\u0004\b&\u0010\u0018¨\u0006/"}, d2 = {"Lcom/malmstein/fenster/nativead/NativeAdListConfig;", "", "", "firstAdOffset", "adFrequency", "Lcom/rocks/themelibrary/NativeAdType;", "adType", "Lcom/malmstein/fenster/nativead/NativeAdColor;", "adColor", "adRowLayout", "adRowHorizontalSpaceDp", "", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "", "showAds", "adRowTopSpaceDp", "adRowBottomSpaceDp", "<init>", "(IILcom/rocks/themelibrary/NativeAdType;Lcom/malmstein/fenster/nativead/NativeAdColor;IILjava/lang/String;ZII)V", "a", "(IILcom/rocks/themelibrary/NativeAdType;Lcom/malmstein/fenster/nativead/NativeAdColor;IILjava/lang/String;ZII)Lcom/malmstein/fenster/nativead/NativeAdListConfig;", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "I", CampaignEx.JSON_KEY_AD_K, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "d", "c", "Lcom/rocks/themelibrary/NativeAdType;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/rocks/themelibrary/NativeAdType;", "Lcom/malmstein/fenster/nativead/NativeAdColor;", "()Lcom/malmstein/fenster/nativead/NativeAdColor;", "e", "g", "f", "Ljava/lang/String;", "j", CmcdData.STREAMING_FORMAT_HLS, "Z", CmcdData.STREAM_TYPE_LIVE, "()Z", "texture_library_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NativeAdListConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f50813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f50814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final NativeAdType f50815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final NativeAdColor f50816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f50817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f50818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f50819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f50820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f50821i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f50822j;

    public NativeAdListConfig(int r15, int r16, NativeAdType r17) {
        Intrinsics.h(r17, "adType");
        NativeAdColor r5 = null;
        int r6 = 0;
        int r7 = 0;
        String r8 = null;
        boolean r9 = false;
        int r10 = 0;
        int r11 = 0;
        this(r15, r16, r17, r5, r6, r7, r8, r9, r10, r11, 1016, null);
    }

    public static /* synthetic */ NativeAdListConfig b(NativeAdListConfig r3, int r4, int r5, NativeAdType r6, NativeAdColor r7, int r8, int r9, String r10, boolean r11, int r12, int r13, int r14, Object r15) {
        if ((r14 & 1) == 0) goto L6;
        r4 = r3.f50813a;
    L6:
        if ((r14 & 2) == 0) goto L9;
        r5 = r3.f50814b;
    L9:
        if ((r14 & 4) == 0) goto L12;
        r6 = r3.f50815c;
    L12:
        if ((r14 & 8) == 0) goto L15;
        r7 = r3.f50816d;
    L15:
        if ((r14 & 16) == 0) goto L18;
        r8 = r3.f50817e;
    L18:
        if ((r14 & 32) == 0) goto L21;
        r9 = r3.f50818f;
    L21:
        if ((r14 & 64) == 0) goto L24;
        r10 = r3.f50819g;
    L24:
        if ((r14 & 128) == 0) goto L27;
        r11 = r3.f50820h;
    L27:
        if ((r14 & 256) == 0) goto L30;
        r12 = r3.f50821i;
    L30:
        if ((r14 & 512) == 0) goto L32;
        r13 = r3.f50822j;
    L32:
        int r16 = r12;
        int r17 = r13;
        String r18 = r10;
        boolean r19 = r11;
        int r20 = r8;
        int r21 = r9;
        NativeAdType r22 = r6;
        NativeAdColor r23 = r7;
        return r3.a(r4, r5, r22, r23, r20, r21, r18, r19, r16, r17);
    }

    public final NativeAdListConfig a(int r13, int r14, NativeAdType r15, NativeAdColor r16, int r17, int r18, String r19, boolean r20, int r21, int r22) {
        Intrinsics.h(r15, "adType");
        Intrinsics.h(r16, "adColor");
        return new NativeAdListConfig(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22);
    }

    public final NativeAdColor c() {
        return this.f50816d;
    }

    public final int d() {
        return this.f50814b;
    }

    public final int e() {
        return this.f50822j;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof NativeAdListConfig) == true) goto L8;
        return false;
    L8:
        NativeAdListConfig r6 = (NativeAdListConfig) r5;
        if (this.f50813a == r6.f50813a) goto L12;
        return false;
    L12:
        if (this.f50814b == r6.f50814b) goto L15;
        return false;
    L15:
        if (this.f50815c == r6.f50815c) goto L18;
        return false;
    L18:
        if (this.f50816d == r6.f50816d) goto L21;
        return false;
    L21:
        if (this.f50817e == r6.f50817e) goto L24;
        return false;
    L24:
        if (this.f50818f == r6.f50818f) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.f50819g, r6.f50819g) == true) goto L30;
        return false;
    L30:
        if (this.f50820h == r6.f50820h) goto L33;
        return false;
    L33:
        if (this.f50821i == r6.f50821i) goto L36;
        return false;
    L36:
        if (this.f50822j == r6.f50822j) goto L38;
        return false;
    L38:
        return true;
    }

    public final int f() {
        return this.f50818f;
    }

    public final int g() {
        return this.f50817e;
    }

    public final int h() {
        return this.f50821i;
    }

    public int hashCode() {
        int r3 = ((((((((((Integer.hashCode(this.f50813a) * 31) + Integer.hashCode(this.f50814b)) * 31) + this.f50815c.hashCode()) * 31) + this.f50816d.hashCode()) * 31) + Integer.hashCode(this.f50817e)) * 31) + Integer.hashCode(this.f50818f)) * 31;
        String r4 = this.f50819g;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return ((((((r3 + r5) * 31) + Boolean.hashCode(this.f50820h)) * 31) + Integer.hashCode(this.f50821i)) * 31) + Integer.hashCode(this.f50822j);
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public final NativeAdType i() {
        return this.f50815c;
    }

    public final String j() {
        return this.f50819g;
    }

    public final int k() {
        return this.f50813a;
    }

    public final boolean l() {
        return this.f50820h;
    }

    public String toString() {
        return "NativeAdListConfig(firstAdOffset=" + this.f50813a + ", adFrequency=" + this.f50814b + ", adType=" + this.f50815c + ", adColor=" + this.f50816d + ", adRowLayout=" + this.f50817e + ", adRowHorizontalSpaceDp=" + this.f50818f + ", adUnitId=" + this.f50819g + ", showAds=" + this.f50820h + ", adRowTopSpaceDp=" + this.f50821i + ", adRowBottomSpaceDp=" + this.f50822j + ")";
    }

    public NativeAdListConfig(int r3, int r4, NativeAdType r5, NativeAdColor r6, int r7, int r8, String r9, boolean r10, int r11, int r12) {
        Intrinsics.h(r5, "adType");
        Intrinsics.h(r6, "adColor");
        this.f50813a = r3;
        this.f50814b = r4;
        this.f50815c = r5;
        this.f50816d = r6;
        this.f50817e = r7;
        this.f50818f = r8;
        this.f50819g = r9;
        this.f50820h = r10;
        this.f50821i = r11;
        this.f50822j = r12;
    }

    public /* synthetic */ NativeAdListConfig(int r3, int r4, NativeAdType r5, NativeAdColor r6, int r7, int r8, String r9, boolean r10, int r11, int r12, int r13, DefaultConstructorMarker r14) {
        if ((r13 & 1) == 0) goto L6;
        r3 = 2;
    L6:
        if ((r13 & 2) == 0) goto L9;
        r4 = 10;
    L9:
        if ((r13 & 4) == 0) goto L12;
        r5 = NativeAdType.f74789k;
    L12:
        if ((r13 & 8) == 0) goto L15;
        r6 = NativeAdColor.f50808e;
    L15:
        if ((r13 & 16) == 0) goto L18;
        r7 = R.layout.native_ad_container_layout;
    L18:
        if ((r13 & 32) == 0) goto L21;
        r8 = 0;
    L21:
        if ((r13 & 64) == 0) goto L24;
        r9 = null;
    L24:
        if ((r13 & 128) == 0) goto L27;
        r10 = true;
    L27:
        if ((r13 & 256) == 0) goto L30;
        r11 = 0;
    L30:
        if ((r13 & 512) == 0) goto L32;
        int r15 = 0;
    L33:
        this(r3, r4, r5, r6, r7, r8, r9, r10, r11, r15);
        return;
    L32:
        r15 = r12;
        goto L33
    }
}
