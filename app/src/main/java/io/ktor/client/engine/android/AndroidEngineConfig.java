package io.ktor.client.engine.android;

import io.ktor.client.engine.HttpClientEngineConfig;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR.\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R3\u0010\u001b\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\u0002\b\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u000b\u0010\u0014\"\u0004\b\u001a\u0010\u0016¨\u0006\u001c"}, d2 = {"Lio/ktor/client/engine/android/AndroidEngineConfig;", "Lio/ktor/client/engine/HttpClientEngineConfig;", "<init>", "()V", "", "c", "I", "()I", "setConnectTimeout", "(I)V", "connectTimeout", "d", "e", "setSocketTimeout", "socketTimeout", "Lkotlin/Function1;", "Ljavax/net/ssl/HttpsURLConnection;", "", "Lkotlin/jvm/functions/Function1;", "f", "()Lkotlin/jvm/functions/Function1;", "setSslManager", "(Lkotlin/jvm/functions/Function1;)V", "sslManager", "Ljava/net/HttpURLConnection;", "Lkotlin/ExtensionFunctionType;", "setRequestConfig", "requestConfig", "ktor-client-android"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AndroidEngineConfig extends HttpClientEngineConfig {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f82564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f82565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Function1 f82566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Function1 f82567f;

    public AndroidEngineConfig() {
        this.f82564c = 100000;
        this.f82565d = 100000;
        this.f82566e = AndroidEngineConfig$sslManager$1.f82569i;
        this.f82567f = AndroidEngineConfig$requestConfig$1.f82568i;
    }

    public final int c() {
        return this.f82564c;
    }

    public final Function1 d() {
        return this.f82567f;
    }

    public final int e() {
        return this.f82565d;
    }

    public final Function1 f() {
        return this.f82566e;
    }
}
