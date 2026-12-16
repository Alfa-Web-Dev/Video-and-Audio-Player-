package com.vungle.ads.internal.network;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends ProxySelector {
    public v() {
    }

    @Override // java.net.ProxySelector
    public final void connectFailed(URI r3, SocketAddress r4, IOException r5) {
        ProxySelector.getDefault().connectFailed(r3, r4, r5);     // Catch: Exception -> L4
        return;
    }

    @Override // java.net.ProxySelector
    public final List select(URI r3) {
        List<Proxy> r4 = ProxySelector.getDefault().select(r3);     // Catch: Exception -> L4
        Intrinsics.g(r4, "{\n                      …ri)\n                    }");     // Catch: Exception -> L4
        return r4;
    L5:
        return CollectionsKt.e(Proxy.NO_PROXY);
    }
}
