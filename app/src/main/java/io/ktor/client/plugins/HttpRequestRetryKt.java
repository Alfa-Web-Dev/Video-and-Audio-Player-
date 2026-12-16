package io.ktor.client.plugins;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.util.AttributeKey;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\"\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003\"7\u0010\f\u001a%\u0012!\u0012\u001f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0002\b\n0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0003\"7\u0010\u0010\u001a%\u0012!\u0012\u001f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0002\b\n0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0003\"1\u0010\u0015\u001a\u001f\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00130\u0011¢\u0006\u0002\b\n0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0003\"1\u0010\u0019\u001a\u001f\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00170\u0011¢\u0006\u0002\b\n0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0003¨\u0006\u001a"}, d2 = {"Lio/ktor/util/AttributeKey;", "", "a", "Lio/ktor/util/AttributeKey;", "MaxRetriesPerRequestAttributeKey", "Lkotlin/Function3;", "Lio/ktor/client/plugins/HttpRequestRetry$ShouldRetryContext;", "Lio/ktor/client/request/HttpRequest;", "Lio/ktor/client/statement/HttpResponse;", "", "Lkotlin/ExtensionFunctionType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "ShouldRetryPerRequestAttributeKey", "Lio/ktor/client/request/HttpRequestBuilder;", "", "c", "ShouldRetryOnExceptionPerRequestAttributeKey", "Lkotlin/Function2;", "Lio/ktor/client/plugins/HttpRequestRetry$ModifyRequestContext;", "", "d", "ModifyRequestPerRequestAttributeKey", "Lio/ktor/client/plugins/HttpRequestRetry$DelayContext;", "", "e", "RetryDelayPerRequestAttributeKey", "ktor-client-core"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class HttpRequestRetryKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AttributeKey f82770a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AttributeKey f82771b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AttributeKey f82772c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AttributeKey f82773d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AttributeKey f82774e = null;

    static {
        f82770a = new AttributeKey("MaxRetriesPerRequestAttributeKey");
        f82771b = new AttributeKey("ShouldRetryPerRequestAttributeKey");
        f82772c = new AttributeKey("ShouldRetryOnExceptionPerRequestAttributeKey");
        f82773d = new AttributeKey("ModifyRequestPerRequestAttributeKey");
        f82774e = new AttributeKey("RetryDelayPerRequestAttributeKey");
    }

    public static final /* synthetic */ AttributeKey a() {
        return f82770a;
    }

    public static final /* synthetic */ AttributeKey b() {
        return f82773d;
    }

    public static final /* synthetic */ AttributeKey c() {
        return f82774e;
    }

    public static final /* synthetic */ AttributeKey d() {
        return f82772c;
    }

    public static final /* synthetic */ AttributeKey e() {
        return f82771b;
    }
}
