package io.ktor.http.auth;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lio/ktor/http/auth/HeaderValueEncoding;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final enum HeaderValueEncoding extends Enum<HeaderValueEncoding> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HeaderValueEncoding f83698a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HeaderValueEncoding f83699b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HeaderValueEncoding f83700c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ HeaderValueEncoding[] f83701d = null;

    static {
        f83698a = new HeaderValueEncoding("QUOTED_WHEN_REQUIRED", 0);
        f83699b = new HeaderValueEncoding("QUOTED_ALWAYS", 1);
        f83700c = new HeaderValueEncoding("URI_ENCODE", 2);
        f83701d = d();
    }

    private HeaderValueEncoding(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ HeaderValueEncoding[] d() {
        return new HeaderValueEncoding[]{f83698a, f83699b, f83700c};
    }

    public static HeaderValueEncoding valueOf(String r3) {
        return (HeaderValueEncoding) Enum.valueOf(HeaderValueEncoding.class, r3);
    }

    public static HeaderValueEncoding[] values() {
        return (HeaderValueEncoding[]) f83701d.clone();
    }
}
