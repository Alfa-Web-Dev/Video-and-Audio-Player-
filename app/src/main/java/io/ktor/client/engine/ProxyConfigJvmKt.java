package io.ktor.client.engine;

import java.net.Proxy;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002*\n\u0010\u0001\"\u00020\u00002\u00020\u0000¨\u0006\u0002"}, d2 = {"Ljava/net/Proxy;", "ProxyConfig", "ktor-client-core"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class ProxyConfigJvmKt {

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f82530a = null;

        static {
            int[] r3 = new int[Proxy.Type.values().length];
            r3[Proxy.Type.SOCKS.ordinal()] = 1;
            r3[Proxy.Type.HTTP.ordinal()] = 2;
            f82530a = r3;
        }
    }
}
