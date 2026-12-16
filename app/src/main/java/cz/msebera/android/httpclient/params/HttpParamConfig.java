package cz.msebera.android.httpclient.params;

import cz.msebera.android.httpclient.config.ConnectionConfig;
import cz.msebera.android.httpclient.config.MessageConstraints;
import cz.msebera.android.httpclient.config.SocketConfig;
import java.nio.charset.Charset;
import java.nio.charset.CodingErrorAction;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class HttpParamConfig {
    private HttpParamConfig() {
    }

    public static ConnectionConfig getConnectionConfig(HttpParams r3) {
        MessageConstraints r4 = getMessageConstraints(r3);
        String r5 = (String) r3.getParameter("http.protocol.element-charset");
        ConnectionConfig.Builder r6 = ConnectionConfig.custom();
        if (r5 == null) goto L5;
        Charset r7 = Charset.forName(r5);
    L7:
        return r6.setCharset(r7).setMalformedInputAction((CodingErrorAction) r3.getParameter(CoreProtocolPNames.HTTP_MALFORMED_INPUT_ACTION)).setMalformedInputAction((CodingErrorAction) r3.getParameter(CoreProtocolPNames.HTTP_UNMAPPABLE_INPUT_ACTION)).setMessageConstraints(r4).build();
    L5:
        r7 = null;
        goto L7
    }

    public static MessageConstraints getMessageConstraints(HttpParams r3) {
        return MessageConstraints.custom().setMaxHeaderCount(r3.getIntParameter("http.connection.max-header-count", -1)).setMaxLineLength(r3.getIntParameter("http.connection.max-line-length", -1)).build();
    }

    public static SocketConfig getSocketConfig(HttpParams r3) {
        return SocketConfig.custom().setSoTimeout(r3.getIntParameter("http.socket.timeout", 0)).setSoReuseAddress(r3.getBooleanParameter("http.socket.reuseaddr", false)).setSoKeepAlive(r3.getBooleanParameter(CoreConnectionPNames.SO_KEEPALIVE, false)).setSoLinger(r3.getIntParameter("http.socket.linger", -1)).setTcpNoDelay(r3.getBooleanParameter("http.tcp.nodelay", true)).build();
    }
}
