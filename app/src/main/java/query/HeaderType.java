package query;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rareprob.adsengine.ListAdTypeShortCode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lquery/HeaderType;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum HeaderType extends Enum<HeaderType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HeaderType f99825a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HeaderType f99826b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HeaderType f99827c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ HeaderType[] f99828d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f99829e = null;

    static {
        f99825a = new HeaderType("SORT_TYPE", 0);
        f99826b = new HeaderType("ALBUM_DETAIL_TYPE", 1);
        f99827c = new HeaderType(ListAdTypeShortCode.NONE, 2);
        HeaderType[] r3 = d();
        f99828d = r3;
        f99829e = EnumEntriesKt.a(r3);
    }

    private HeaderType(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ HeaderType[] d() {
        return new HeaderType[]{f99825a, f99826b, f99827c};
    }

    public static HeaderType valueOf(String r3) {
        return (HeaderType) Enum.valueOf(HeaderType.class, r3);
    }

    public static HeaderType[] values() {
        return (HeaderType[]) f99828d.clone();
    }
}
