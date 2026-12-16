package com.malmstein.fenster;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.rareprob.adsengine.ListAdTypeShortCode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0018\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lcom/malmstein/fenster/VideoFilter;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "e", "f", "g", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", CampaignEx.JSON_KEY_AD_K, CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "n", "o", "p", CampaignEx.JSON_KEY_AD_Q, "r", CmcdData.STREAMING_FORMAT_SS, "t", "u", "texture_library_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum VideoFilter extends Enum<VideoFilter> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final VideoFilter f50323a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final VideoFilter f50324b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final VideoFilter f50325c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final VideoFilter f50326d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final VideoFilter f50327e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final VideoFilter f50328f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final VideoFilter f50329g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final VideoFilter f50330h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final VideoFilter f50331i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final VideoFilter f50332j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final VideoFilter f50333k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final VideoFilter f50334l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final VideoFilter f50335m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final VideoFilter f50336n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final VideoFilter f50337o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final VideoFilter f50338p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final VideoFilter f50339q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final VideoFilter f50340r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final VideoFilter f50341s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final VideoFilter f50342t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final VideoFilter f50343u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ VideoFilter[] f50344v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f50345w = null;

    static {
        f50323a = new VideoFilter(ListAdTypeShortCode.NONE, 0);
        f50324b = new VideoFilter("AI_ENHANCER", 1);
        f50325c = new VideoFilter("HDR", 2);
        f50326d = new VideoFilter("CLEAR", 3);
        f50327e = new VideoFilter("ULTRA_CLEAR", 4);
        f50328f = new VideoFilter("WARM_GLOW", 5);
        f50329g = new VideoFilter("ARCTIC_BLUE", 6);
        f50330h = new VideoFilter("CINEMATIC", 7);
        f50331i = new VideoFilter("BATTERY_SAVER", 8);
        f50332j = new VideoFilter("VIVID", 9);
        f50333k = new VideoFilter("NOIR", 10);
        f50334l = new VideoFilter("SEPIA", 11);
        f50335m = new VideoFilter("NIGHT_MODE", 12);
        f50336n = new VideoFilter("DREAMY", 13);
        f50337o = new VideoFilter("RETRO_VHS", 14);
        f50338p = new VideoFilter("GOLDEN_HOUR", 15);
        f50339q = new VideoFilter("NEON_NIGHTS", 16);
        f50340r = new VideoFilter("DUOTONE", 17);
        f50341s = new VideoFilter("FILM_GRAIN", 18);
        f50342t = new VideoFilter("SKIN_GLOW", 19);
        f50343u = new VideoFilter("INFRARED", 20);
        VideoFilter[] r3 = d();
        f50344v = r3;
        f50345w = EnumEntriesKt.a(r3);
    }

    private VideoFilter(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ VideoFilter[] d() {
        return new VideoFilter[]{f50323a, f50324b, f50325c, f50326d, f50327e, f50328f, f50329g, f50330h, f50331i, f50332j, f50333k, f50334l, f50335m, f50336n, f50337o, f50338p, f50339q, f50340r, f50341s, f50342t, f50343u};
    }

    public static VideoFilter valueOf(String r3) {
        return (VideoFilter) Enum.valueOf(VideoFilter.class, r3);
    }

    public static VideoFilter[] values() {
        return (VideoFilter[]) f50344v.clone();
    }
}
