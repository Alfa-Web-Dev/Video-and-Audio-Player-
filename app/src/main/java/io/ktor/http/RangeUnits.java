package io.ktor.http;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lio/ktor/http/RangeUnits;", "", "", "unitToken", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "a", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final enum RangeUnits extends Enum<RangeUnits> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final RangeUnits f83638b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final RangeUnits f83639c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ RangeUnits[] f83640d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f83641a;

    static {
        f83638b = new RangeUnits("Bytes", 0, "bytes");
        f83639c = new RangeUnits("None", 1, "none");
        f83640d = d();
    }

    private RangeUnits(String r3, int r4, String r5) {
        super(r3, r4);
        this.f83641a = r5;
    }

    private static final /* synthetic */ RangeUnits[] d() {
        return new RangeUnits[]{f83638b, f83639c};
    }

    public static RangeUnits valueOf(String r3) {
        return (RangeUnits) Enum.valueOf(RangeUnits.class, r3);
    }

    public static RangeUnits[] values() {
        return (RangeUnits[]) f83640d.clone();
    }

    public final String h() {
        return this.f83641a;
    }
}
