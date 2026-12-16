package io.ktor.util.date;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.metadata.MediationMetaData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lio/ktor/util/date/Month;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "a", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "c", "d", "e", "f", "g", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", CampaignEx.JSON_KEY_AD_K, CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "n", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final enum Month extends Enum<Month> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f84006b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Month f84007c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Month f84008d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Month f84009e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Month f84010f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Month f84011g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Month f84012h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Month f84013i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Month f84014j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Month f84015k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Month f84016l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Month f84017m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Month f84018n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final /* synthetic */ Month[] f84019o = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f84020a;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lio/ktor/util/date/Month$Companion;", "", "<init>", "()V", "", MediationMetaData.KEY_ORDINAL, "Lio/ktor/util/date/Month;", "a", "(I)Lio/ktor/util/date/Month;", "", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Lio/ktor/util/date/Month;", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final Month a(int r3) {
            return Month.values()[r3];
        }

        public final Month b(String r6) {
            Intrinsics.h(r6, "value");
            Month[] r3 = Month.values();
            int r4 = r3.length;
            int r5 = 0;
        L3:
            if (r5 >= r4) goto L8;
            Month r7 = r3[r5];
            if (Intrinsics.c(r7.h(), r6) == true) goto L9;
            r5 = r5 + 1;
        L9:
            if (r7 == null) goto L12;
            return r7;
        L12:
            throw new IllegalStateException(("Invalid month: " + r6).toString());
        L8:
            r7 = null;
            goto L9
        }

        private Companion() {
        }
    }

    static {
        f84007c = new Month("JANUARY", 0, "Jan");
        f84008d = new Month("FEBRUARY", 1, "Feb");
        f84009e = new Month("MARCH", 2, "Mar");
        f84010f = new Month("APRIL", 3, "Apr");
        f84011g = new Month("MAY", 4, "May");
        f84012h = new Month("JUNE", 5, "Jun");
        f84013i = new Month("JULY", 6, "Jul");
        f84014j = new Month("AUGUST", 7, "Aug");
        f84015k = new Month("SEPTEMBER", 8, "Sep");
        f84016l = new Month("OCTOBER", 9, "Oct");
        f84017m = new Month("NOVEMBER", 10, "Nov");
        f84018n = new Month("DECEMBER", 11, "Dec");
        f84019o = d();
        f84006b = new Companion(null);
    }

    private Month(String r3, int r4, String r5) {
        super(r3, r4);
        this.f84020a = r5;
    }

    private static final /* synthetic */ Month[] d() {
        return new Month[]{f84007c, f84008d, f84009e, f84010f, f84011g, f84012h, f84013i, f84014j, f84015k, f84016l, f84017m, f84018n};
    }

    public static Month valueOf(String r3) {
        return (Month) Enum.valueOf(Month.class, r3);
    }

    public static Month[] values() {
        return (Month[]) f84019o.clone();
    }

    public final String h() {
        return this.f84020a;
    }
}
