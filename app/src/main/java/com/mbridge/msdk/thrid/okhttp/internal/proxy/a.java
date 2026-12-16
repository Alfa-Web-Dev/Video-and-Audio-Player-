package com.mbridge.msdk.thrid.okhttp.internal.proxy;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a extends ProxySelector {
    public a() {
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI r3, SocketAddress r4, IOException r5) {
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI r3) {
        if (r3 == null) goto L6;
        return Collections.singletonList(Proxy.NO_PROXY);
    L6:
        throw new IllegalArgumentException("uri must not be null");
    }
}
