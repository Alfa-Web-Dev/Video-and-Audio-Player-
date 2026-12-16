package com.rocks.themelibrary;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/rocks/themelibrary/NativeAdType;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "e", "f", "g", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", CampaignEx.JSON_KEY_AD_K, CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "n", "o", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum NativeAdType extends Enum<NativeAdType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final NativeAdType f74779a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final NativeAdType f74780b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final NativeAdType f74781c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final NativeAdType f74782d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final NativeAdType f74783e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final NativeAdType f74784f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final NativeAdType f74785g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final NativeAdType f74786h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final NativeAdType f74787i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final NativeAdType f74788j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final NativeAdType f74789k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final NativeAdType f74790l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final NativeAdType f74791m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final NativeAdType f74792n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final NativeAdType f74793o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ NativeAdType[] f74794p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f74795q = null;

    static {
        f74779a = new NativeAdType("NATIVE_AD_BIG", 0);
        f74780b = new NativeAdType("NATIVE_AD_MEDIUM", 1);
        f74781c = new NativeAdType("NATIVE_AD_SMALL", 2);
        f74782d = new NativeAdType("WA_CLEANER_NATIVE_AD", 3);
        f74783e = new NativeAdType("NATIVE_AD_MEDIA_VIEW_BOTTOM", 4);
        f74784f = new NativeAdType("NATIVE_AD_BUTTON_FULL_WIDTH", 5);
        f74785g = new NativeAdType("NATIVE_AD_ICON_ONLY", 6);
        f74786h = new NativeAdType("NATIVE_AD_GRID", 7);
        f74787i = new NativeAdType("DYNAMIC_BIG_NATIVE_AD_FULL", 8);
        f74788j = new NativeAdType("DYNAMIC_MEDIUM_NATIVE_AD_FULL", 9);
        f74789k = new NativeAdType("DYNAMIC_SMALL_NATIVE_AD", 10);
        f74790l = new NativeAdType("DYNAMIC_SMALL_MEDIUM_NATIVE_AD", 11);
        f74791m = new NativeAdType("DYNAMIC_LIST_FULL_NATIVE_AD", 12);
        f74792n = new NativeAdType("DYNAMIC_LITTLE_NATIVE_AD", 13);
        f74793o = new NativeAdType("DYNAMIC_GRID_NATIVE_AD", 14);
        NativeAdType[] r3 = d();
        f74794p = r3;
        f74795q = EnumEntriesKt.a(r3);
    }

    private NativeAdType(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ NativeAdType[] d() {
        return new NativeAdType[]{f74779a, f74780b, f74781c, f74782d, f74783e, f74784f, f74785g, f74786h, f74787i, f74788j, f74789k, f74790l, f74791m, f74792n, f74793o};
    }

    public static NativeAdType valueOf(String r3) {
        return (NativeAdType) Enum.valueOf(NativeAdType.class, r3);
    }

    public static NativeAdType[] values() {
        return (NativeAdType[]) f74794p.clone();
    }
}
