package okhttp3.internal.http;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import cz.msebera.android.httpclient.client.methods.HttpPatch;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Lokhttp3/internal/http/HttpMethod;", "", "<init>", "()V", "", "method", "", "e", "(Ljava/lang/String;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "a", "d", "c", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class HttpMethod {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HttpMethod f96832a = null;

    static {
        f96832a = new HttpMethod();
    }

    private HttpMethod() {
    }

    public static final boolean b(String r3) {
        Intrinsics.h(r3, "method");
        if (Intrinsics.c(r3, "GET") == false) goto L5;
        return false;
    L5:
        if (Intrinsics.c(r3, "HEAD") == true) goto L10;
        return true;
    L10:
        return false;
    }

    public static final boolean e(String r3) {
        Intrinsics.h(r3, "method");
        if (Intrinsics.c(r3, "POST") == false) goto L5;
        return true;
    L5:
        if (Intrinsics.c(r3, "PUT") == false) goto L7;
        return true;
    L7:
        if (Intrinsics.c(r3, HttpPatch.METHOD_NAME) == false) goto L9;
        return true;
    L9:
        if (Intrinsics.c(r3, "PROPPATCH") == false) goto L11;
        return true;
    L11:
        if (Intrinsics.c(r3, "REPORT") == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final boolean a(String r3) {
        Intrinsics.h(r3, "method");
        if (Intrinsics.c(r3, "POST") == false) goto L5;
        return true;
    L5:
        if (Intrinsics.c(r3, HttpPatch.METHOD_NAME) == false) goto L7;
        return true;
    L7:
        if (Intrinsics.c(r3, "PUT") == false) goto L9;
        return true;
    L9:
        if (Intrinsics.c(r3, "DELETE") == false) goto L11;
        return true;
    L11:
        if (Intrinsics.c(r3, "MOVE") == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final boolean c(String r3) {
        Intrinsics.h(r3, "method");
        return !Intrinsics.c(r3, "PROPFIND");
    }

    public final boolean d(String r3) {
        Intrinsics.h(r3, "method");
        return Intrinsics.c(r3, "PROPFIND");
    }
}
