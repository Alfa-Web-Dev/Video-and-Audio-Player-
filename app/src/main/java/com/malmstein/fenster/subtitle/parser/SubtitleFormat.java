package com.malmstein.fenster.subtitle.parser;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/malmstein/fenster/subtitle/parser/SubtitleFormat;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "e", "f", "g", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", CampaignEx.JSON_KEY_AD_K, "texture_library_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum SubtitleFormat extends Enum<SubtitleFormat> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SubtitleFormat f51169a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final SubtitleFormat f51170b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final SubtitleFormat f51171c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final SubtitleFormat f51172d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SubtitleFormat f51173e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final SubtitleFormat f51174f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final SubtitleFormat f51175g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final SubtitleFormat f51176h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final SubtitleFormat f51177i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final SubtitleFormat f51178j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final SubtitleFormat f51179k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ SubtitleFormat[] f51180l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f51181m = null;

    static {
        f51169a = new SubtitleFormat("SRT_VTT", 0);
        f51170b = new SubtitleFormat("ASS", 1);
        f51171c = new SubtitleFormat("TTML", 2);
        f51172d = new SubtitleFormat("SAMI", 3);
        f51173e = new SubtitleFormat("MICRO_DVD", 4);
        f51174f = new SubtitleFormat("MPL2", 5);
        f51175g = new SubtitleFormat("SUB_VIEWER_SBV", 6);
        f51176h = new SubtitleFormat("SPRUCE_STL", 7);
        f51177i = new SubtitleFormat("LRC", 8);
        f51178j = new SubtitleFormat("VOBSUB", 9);
        f51179k = new SubtitleFormat("UNKNOWN", 10);
        SubtitleFormat[] r3 = d();
        f51180l = r3;
        f51181m = EnumEntriesKt.a(r3);
    }

    private SubtitleFormat(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ SubtitleFormat[] d() {
        return new SubtitleFormat[]{f51169a, f51170b, f51171c, f51172d, f51173e, f51174f, f51175g, f51176h, f51177i, f51178j, f51179k};
    }

    public static SubtitleFormat valueOf(String r3) {
        return (SubtitleFormat) Enum.valueOf(SubtitleFormat.class, r3);
    }

    public static SubtitleFormat[] values() {
        return (SubtitleFormat[]) f51180l.clone();
    }
}
