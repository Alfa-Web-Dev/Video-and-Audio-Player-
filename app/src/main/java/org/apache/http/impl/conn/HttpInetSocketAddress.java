package org.apache.http.impl.conn;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import org.apache.http.HttpHost;

/* JADX INFO: loaded from: classes7.dex */
class HttpInetSocketAddress extends InetSocketAddress {
    private static final long serialVersionUID = -6650701828361907957L;
    private final HttpHost host;

    public HttpInetSocketAddress(HttpHost r3, InetAddress r4, int r5) {
        super(r4, r5);
        if (r3 == null) goto L7;
        this.host = r3;
        return;
    L7:
        throw new IllegalArgumentException("HTTP host may not be null");
    }

    public HttpHost getHost() {
        return this.host;
    }

    @Override // java.net.InetSocketAddress
    public String toString() {
        return this.host.getHostName() + ":" + getPort();
    }
}
