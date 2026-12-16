package io.ktor.http.content;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.http.HttpStatusCode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lio/ktor/http/content/VersionCheckResult;", "", "Lio/ktor/http/HttpStatusCode;", "statusCode", "<init>", "(Ljava/lang/String;ILio/ktor/http/HttpStatusCode;)V", "a", "Lio/ktor/http/HttpStatusCode;", "getStatusCode", "()Lio/ktor/http/HttpStatusCode;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final enum VersionCheckResult extends Enum<VersionCheckResult> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final VersionCheckResult f83771b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final VersionCheckResult f83772c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final VersionCheckResult f83773d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ VersionCheckResult[] f83774e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpStatusCode f83775a;

    static {
        HttpStatusCode.Companion r3 = HttpStatusCode.f83593c;
        f83771b = new VersionCheckResult("OK", 0, r3.B());
        f83772c = new VersionCheckResult("NOT_MODIFIED", 1, r3.A());
        f83773d = new VersionCheckResult("PRECONDITION_FAILED", 2, r3.G());
        f83774e = d();
    }

    private VersionCheckResult(String r3, int r4, HttpStatusCode r5) {
        super(r3, r4);
        this.f83775a = r5;
    }

    private static final /* synthetic */ VersionCheckResult[] d() {
        return new VersionCheckResult[]{f83771b, f83772c, f83773d};
    }

    public static VersionCheckResult valueOf(String r3) {
        return (VersionCheckResult) Enum.valueOf(VersionCheckResult.class, r3);
    }

    public static VersionCheckResult[] values() {
        return (VersionCheckResult[]) f83774e.clone();
    }
}
