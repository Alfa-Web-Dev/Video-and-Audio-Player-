package io.ktor.client.plugins.cache;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import cz.msebera.android.httpclient.client.cache.HeaderConstants;
import io.ktor.http.HeaderValue;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001a\u0010\u000b\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\u0007R\u001a\u0010\r\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\t\u0010\u0007R\u001a\u0010\u0010\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, d2 = {"Lio/ktor/client/plugins/cache/CacheControl;", "", "<init>", "()V", "Lio/ktor/http/HeaderValue;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/http/HeaderValue;", "()Lio/ktor/http/HeaderValue;", "NO_STORE", "c", "a", "NO_CACHE", "d", "PRIVATE", "e", "getMUST_REVALIDATE$ktor_client_core", "MUST_REVALIDATE", "ktor-client-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CacheControl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CacheControl f82827a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HeaderValue f82828b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final HeaderValue f82829c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final HeaderValue f82830d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final HeaderValue f82831e = null;

    static {
        f82827a = new CacheControl();
        f82828b = new HeaderValue(HeaderConstants.CACHE_CONTROL_NO_STORE, null, 2, null);
        f82829c = new HeaderValue(HeaderConstants.CACHE_CONTROL_NO_CACHE, null, 2, null);
        f82830d = new HeaderValue(HeaderConstants.PRIVATE, null, 2, null);
        f82831e = new HeaderValue(HeaderConstants.CACHE_CONTROL_MUST_REVALIDATE, null, 2, null);
    }

    private CacheControl() {
    }

    public final HeaderValue a() {
        return f82829c;
    }

    public final HeaderValue b() {
        return f82828b;
    }

    public final HeaderValue c() {
        return f82830d;
    }
}
