package io.ktor.http;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003¨\u0006\u0005"}, d2 = {"Lio/ktor/http/URLProtocol;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/http/URLProtocol;)Z", "a", "ktor-http"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class URLProtocolKt {
    public static final boolean a(URLProtocol r3) {
        Intrinsics.h(r3, "<this>");
        if (Intrinsics.c(r3.f(), "https") == false) goto L5;
        return true;
    L5:
        if (Intrinsics.c(r3.f(), "wss") == true) goto L11;
        return false;
    L11:
        return true;
    }

    public static final boolean b(URLProtocol r3) {
        Intrinsics.h(r3, "<this>");
        if (Intrinsics.c(r3.f(), "ws") == false) goto L5;
        return true;
    L5:
        if (Intrinsics.c(r3.f(), "wss") == true) goto L11;
        return false;
    L11:
        return true;
    }
}
