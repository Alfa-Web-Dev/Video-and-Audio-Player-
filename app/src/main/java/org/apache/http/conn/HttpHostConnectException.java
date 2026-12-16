package org.apache.http.conn;

import java.net.ConnectException;
import org.apache.http.HttpHost;
import org.apache.http.annotation.Immutable;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class HttpHostConnectException extends ConnectException {
    private static final long serialVersionUID = -3194482710275220224L;
    private final HttpHost host;

    public HttpHostConnectException(HttpHost r3, ConnectException r4) {
        super("Connection to " + r3 + " refused");
        this.host = r3;
        initCause(r4);
    }

    public HttpHost getHost() {
        return this.host;
    }
}
