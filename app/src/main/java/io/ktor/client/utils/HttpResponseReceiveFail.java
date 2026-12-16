package io.ktor.client.utils;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.statement.HttpResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lio/ktor/client/utils/HttpResponseReceiveFail;", "", "Lio/ktor/client/statement/HttpResponse;", "response", "", "cause", "<init>", "(Lio/ktor/client/statement/HttpResponse;Ljava/lang/Throwable;)V", "a", "Lio/ktor/client/statement/HttpResponse;", "getResponse", "()Lio/ktor/client/statement/HttpResponse;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Throwable;", "getCause", "()Ljava/lang/Throwable;", "ktor-client-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HttpResponseReceiveFail {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpResponse f83338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f83339b;

    public HttpResponseReceiveFail(HttpResponse r3, Throwable r4) {
        Intrinsics.h(r3, "response");
        Intrinsics.h(r4, "cause");
        this.f83338a = r3;
        this.f83339b = r4;
    }
}
