package kotlin.annotation;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lkotlin/annotation/AnnotationTarget;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "e", "f", "g", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", CampaignEx.JSON_KEY_AD_K, CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "n", "o", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final enum AnnotationTarget extends Enum<AnnotationTarget> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AnnotationTarget f86172a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AnnotationTarget f86173b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AnnotationTarget f86174c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AnnotationTarget f86175d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AnnotationTarget f86176e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AnnotationTarget f86177f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AnnotationTarget f86178g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AnnotationTarget f86179h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AnnotationTarget f86180i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AnnotationTarget f86181j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AnnotationTarget f86182k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AnnotationTarget f86183l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final AnnotationTarget f86184m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final AnnotationTarget f86185n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final AnnotationTarget f86186o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ AnnotationTarget[] f86187p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f86188q = null;

    static {
        f86172a = new AnnotationTarget("CLASS", 0);
        f86173b = new AnnotationTarget("ANNOTATION_CLASS", 1);
        f86174c = new AnnotationTarget("TYPE_PARAMETER", 2);
        f86175d = new AnnotationTarget("PROPERTY", 3);
        f86176e = new AnnotationTarget("FIELD", 4);
        f86177f = new AnnotationTarget("LOCAL_VARIABLE", 5);
        f86178g = new AnnotationTarget("VALUE_PARAMETER", 6);
        f86179h = new AnnotationTarget("CONSTRUCTOR", 7);
        f86180i = new AnnotationTarget("FUNCTION", 8);
        f86181j = new AnnotationTarget("PROPERTY_GETTER", 9);
        f86182k = new AnnotationTarget("PROPERTY_SETTER", 10);
        f86183l = new AnnotationTarget("TYPE", 11);
        f86184m = new AnnotationTarget("EXPRESSION", 12);
        f86185n = new AnnotationTarget("FILE", 13);
        f86186o = new AnnotationTarget("TYPEALIAS", 14);
        AnnotationTarget[] r3 = d();
        f86187p = r3;
        f86188q = EnumEntriesKt.a(r3);
    }

    private AnnotationTarget(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ AnnotationTarget[] d() {
        return new AnnotationTarget[]{f86172a, f86173b, f86174c, f86175d, f86176e, f86177f, f86178g, f86179h, f86180i, f86181j, f86182k, f86183l, f86184m, f86185n, f86186o};
    }

    public static AnnotationTarget valueOf(String r3) {
        return (AnnotationTarget) Enum.valueOf(AnnotationTarget.class, r3);
    }

    public static AnnotationTarget[] values() {
        return (AnnotationTarget[]) f86187p.clone();
    }
}
