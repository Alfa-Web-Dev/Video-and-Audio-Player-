package io.ktor.client.engine;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.util.KtorDsl;
import java.net.Proxy;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@KtorDsl
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR*\u0010\u0012\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u0005\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lio/ktor/client/engine/HttpClientEngineConfig;", "", "<init>", "()V", "", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()I", "setThreadsCount", "(I)V", "threadsCount", "Ljava/net/Proxy;", "Lio/ktor/client/engine/ProxyConfig;", "Ljava/net/Proxy;", "()Ljava/net/Proxy;", "setProxy", "(Ljava/net/Proxy;)V", "proxy", "ktor-client-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class HttpClientEngineConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f82510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Proxy f82511b;

    public HttpClientEngineConfig() {
        this.f82510a = 4;
    }

    public final Proxy a() {
        return this.f82511b;
    }

    public final int b() {
        return this.f82510a;
    }
}
