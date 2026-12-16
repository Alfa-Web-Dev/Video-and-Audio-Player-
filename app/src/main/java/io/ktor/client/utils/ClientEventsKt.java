package io.ktor.client.utils;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.events.EventDefinition;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0002\u0010\u0004\"\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0006\u0010\u0004\"\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00008\u0006¢\u0006\f\n\u0004\b\t\u0010\u0003\u001a\u0004\b\n\u0010\u0004\"\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u00008\u0006¢\u0006\f\n\u0004\b\r\u0010\u0003\u001a\u0004\b\r\u0010\u0004\"\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u00008\u0006¢\u0006\f\n\u0004\b\n\u0010\u0003\u001a\u0004\b\t\u0010\u0004¨\u0006\u0010"}, d2 = {"Lio/ktor/events/EventDefinition;", "Lio/ktor/client/request/HttpRequestBuilder;", "a", "Lio/ktor/events/EventDefinition;", "()Lio/ktor/events/EventDefinition;", "HttpRequestCreated", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "HttpRequestIsReadyForSending", "Lio/ktor/client/statement/HttpResponse;", "c", "e", "HttpResponseReceived", "Lio/ktor/client/utils/HttpResponseReceiveFail;", "d", "HttpResponseReceiveFailed", "HttpResponseCancelled", "ktor-client-core"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class ClientEventsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final EventDefinition f83320a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final EventDefinition f83321b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final EventDefinition f83322c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final EventDefinition f83323d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final EventDefinition f83324e = null;

    static {
        f83320a = new EventDefinition();
        f83321b = new EventDefinition();
        f83322c = new EventDefinition();
        f83323d = new EventDefinition();
        f83324e = new EventDefinition();
    }

    public static final EventDefinition a() {
        return f83320a;
    }

    public static final EventDefinition b() {
        return f83321b;
    }

    public static final EventDefinition c() {
        return f83324e;
    }

    public static final EventDefinition d() {
        return f83323d;
    }

    public static final EventDefinition e() {
        return f83322c;
    }
}
