package query;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.rareprob.adsengine.ListAdTypeShortCode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTXXX;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0018\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lquery/QueryType;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "e", "f", "g", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", CampaignEx.JSON_KEY_AD_K, CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "n", "o", "p", CampaignEx.JSON_KEY_AD_Q, "r", CmcdData.STREAMING_FORMAT_SS, "t", "u", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum QueryType extends Enum<QueryType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final QueryType f99861a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final QueryType f99862b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final QueryType f99863c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final QueryType f99864d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final QueryType f99865e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final QueryType f99866f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final QueryType f99867g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final QueryType f99868h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final QueryType f99869i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final QueryType f99870j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final QueryType f99871k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final QueryType f99872l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final QueryType f99873m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final QueryType f99874n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final QueryType f99875o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final QueryType f99876p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final QueryType f99877q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final QueryType f99878r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final QueryType f99879s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final QueryType f99880t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final QueryType f99881u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ QueryType[] f99882v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f99883w = null;

    static {
        f99861a = new QueryType("ALl_TRACK", 0);
        f99862b = new QueryType("PLAYLIST", 1);
        f99863c = new QueryType("PLAYLIST_DATA", 2);
        f99864d = new QueryType("ALBUMS", 3);
        f99865e = new QueryType("ALBUMS_DATA", 4);
        f99866f = new QueryType(FrameBodyTXXX.ARTISTS, 5);
        f99867g = new QueryType("ARTISTS_DATA", 6);
        f99868h = new QueryType("RECENTLY_PLATED", 7);
        f99869i = new QueryType("GENERE", 8);
        f99870j = new QueryType("GENERE_DATA", 9);
        f99871k = new QueryType("FOLDERS", 10);
        f99872l = new QueryType("VIDEO_FOLDERS", 11);
        f99873m = new QueryType("IMAGE", 12);
        f99874n = new QueryType("IMAGE_ALBUMS", 13);
        f99875o = new QueryType("PODCASTS", 14);
        f99876p = new QueryType("MP3CONVERTER", 15);
        f99877q = new QueryType(ListAdTypeShortCode.NONE, 16);
        f99878r = new QueryType("COMMON_ARTISTS_DATA", 17);
        f99879s = new QueryType("TOP_TRACK", 18);
        f99880t = new QueryType("RECENT_ADD", 19);
        f99881u = new QueryType("LAST_ADDED", 20);
        QueryType[] r3 = d();
        f99882v = r3;
        f99883w = EnumEntriesKt.a(r3);
    }

    private QueryType(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ QueryType[] d() {
        return new QueryType[]{f99861a, f99862b, f99863c, f99864d, f99865e, f99866f, f99867g, f99868h, f99869i, f99870j, f99871k, f99872l, f99873m, f99874n, f99875o, f99876p, f99877q, f99878r, f99879s, f99880t, f99881u};
    }

    public static QueryType valueOf(String r3) {
        return (QueryType) Enum.valueOf(QueryType.class, r3);
    }

    public static QueryType[] values() {
        return (QueryType[]) f99882v.clone();
    }
}
