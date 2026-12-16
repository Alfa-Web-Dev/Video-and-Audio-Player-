package cz.msebera.android.httpclient.conn;

import cz.msebera.android.httpclient.HttpHost;
import java.io.IOException;
import java.net.ConnectException;
import java.net.InetAddress;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class HttpHostConnectException extends ConnectException {
    private static final long serialVersionUID = -3194482710275220224L;
    private final HttpHost host;

    @Deprecated
    public HttpHostConnectException(HttpHost r3, ConnectException r4) {
        this(r4, r3, null);
    }

    public HttpHost getHost() {
        return this.host;
    }

    public HttpHostConnectException(IOException r4, HttpHost r5, InetAddress... r6) {
        StringBuilder r3 = new StringBuilder();
        r3.append("Connect to ");
        if (r5 == null) goto L5;
        String r7 = r5.toHostString();
    L6:
        r3.append(r7);
        if (r6 != null) goto L9;
    L11:
        String r8 = "";
    L12:
        r3.append(r8);
        if (r4 != null) goto L15;
    L17:
        String r9 = " refused";
    L18:
        r3.append(r9);
        super(r3.toString());
        this.host = r5;
        initCause(r4);
        return;
    L15:
        if (r4.getMessage() == null) goto L17;
        r9 = " failed: " + r4.getMessage();
        goto L18
    L9:
        if (r6.length <= 0) goto L11;
        r8 = " " + Arrays.asList(r6);
        goto L12
    L5:
        r7 = "remote host";
        goto L6
    }
}
