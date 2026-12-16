package okhttp3.internal.http2;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0017\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lokhttp3/internal/http2/ErrorCode;", "", "", "httpCode", "<init>", "(Ljava/lang/String;II)V", "a", "I", CmcdData.STREAMING_FORMAT_HLS, "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "c", "d", "e", "f", "g", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", CampaignEx.JSON_KEY_AD_K, CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "n", "o", "p", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final enum ErrorCode extends Enum<ErrorCode> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f96880b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ErrorCode f96881c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ErrorCode f96882d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ErrorCode f96883e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ErrorCode f96884f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ErrorCode f96885g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ErrorCode f96886h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ErrorCode f96887i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ErrorCode f96888j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ErrorCode f96889k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ErrorCode f96890l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ErrorCode f96891m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final ErrorCode f96892n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final ErrorCode f96893o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final ErrorCode f96894p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ ErrorCode[] f96895q = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f96896a;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lokhttp3/internal/http2/ErrorCode$Companion;", "", "<init>", "()V", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "Lokhttp3/internal/http2/ErrorCode;", "a", "(I)Lokhttp3/internal/http2/ErrorCode;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final ErrorCode a(int r6) {
            ErrorCode[] r3 = ErrorCode.values();
            int r4 = r3.length;
            int r5 = 0;
        L3:
            if (r5 >= r4) goto L8;
            ErrorCode r7 = r3[r5];
            if (r7.h() == r6) goto L6;
            r5 = r5 + 1;
            goto L3
        L6:
            return r7;
        L8:
            return null;
        }

        private Companion() {
        }
    }

    static {
        f96881c = new ErrorCode("NO_ERROR", 0, 0);
        f96882d = new ErrorCode("PROTOCOL_ERROR", 1, 1);
        f96883e = new ErrorCode("INTERNAL_ERROR", 2, 2);
        f96884f = new ErrorCode("FLOW_CONTROL_ERROR", 3, 3);
        f96885g = new ErrorCode("SETTINGS_TIMEOUT", 4, 4);
        f96886h = new ErrorCode("STREAM_CLOSED", 5, 5);
        f96887i = new ErrorCode("FRAME_SIZE_ERROR", 6, 6);
        f96888j = new ErrorCode("REFUSED_STREAM", 7, 7);
        f96889k = new ErrorCode("CANCEL", 8, 8);
        f96890l = new ErrorCode("COMPRESSION_ERROR", 9, 9);
        f96891m = new ErrorCode("CONNECT_ERROR", 10, 10);
        f96892n = new ErrorCode("ENHANCE_YOUR_CALM", 11, 11);
        f96893o = new ErrorCode("INADEQUATE_SECURITY", 12, 12);
        f96894p = new ErrorCode("HTTP_1_1_REQUIRED", 13, 13);
        f96895q = d();
        f96880b = new Companion(null);
    }

    private ErrorCode(String r3, int r4, int r5) {
        super(r3, r4);
        this.f96896a = r5;
    }

    private static final /* synthetic */ ErrorCode[] d() {
        return new ErrorCode[]{f96881c, f96882d, f96883e, f96884f, f96885g, f96886h, f96887i, f96888j, f96889k, f96890l, f96891m, f96892n, f96893o, f96894p};
    }

    public static ErrorCode valueOf(String r3) {
        return (ErrorCode) Enum.valueOf(ErrorCode.class, r3);
    }

    public static ErrorCode[] values() {
        return (ErrorCode[]) f96895q.clone();
    }

    public final int h() {
        return this.f96896a;
    }
}
