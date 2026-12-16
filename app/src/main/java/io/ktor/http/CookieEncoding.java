package io.ktor.http;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lio/ktor/http/CookieEncoding;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final enum CookieEncoding extends Enum<CookieEncoding> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CookieEncoding f83466a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final CookieEncoding f83467b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CookieEncoding f83468c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final CookieEncoding f83469d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ CookieEncoding[] f83470e = null;

    static {
        f83466a = new CookieEncoding("RAW", 0);
        f83467b = new CookieEncoding("DQUOTES", 1);
        f83468c = new CookieEncoding("URI_ENCODING", 2);
        f83469d = new CookieEncoding("BASE64_ENCODING", 3);
        f83470e = d();
    }

    private CookieEncoding(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ CookieEncoding[] d() {
        return new CookieEncoding[]{f83466a, f83467b, f83468c, f83469d};
    }

    public static CookieEncoding valueOf(String r3) {
        return (CookieEncoding) Enum.valueOf(CookieEncoding.class, r3);
    }

    public static CookieEncoding[] values() {
        return (CookieEncoding[]) f83470e.clone();
    }
}
