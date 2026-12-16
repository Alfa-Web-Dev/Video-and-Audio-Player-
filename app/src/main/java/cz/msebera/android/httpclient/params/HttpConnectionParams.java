package cz.msebera.android.httpclient.params;

import cz.msebera.android.httpclient.util.Args;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class HttpConnectionParams implements CoreConnectionPNames {
    private HttpConnectionParams() {
    }

    public static int getConnectionTimeout(HttpParams r3) {
        Args.notNull(r3, "HTTP parameters");
        return r3.getIntParameter("http.connection.timeout", 0);
    }

    public static int getLinger(HttpParams r3) {
        Args.notNull(r3, "HTTP parameters");
        return r3.getIntParameter("http.socket.linger", -1);
    }

    public static boolean getSoKeepalive(HttpParams r3) {
        Args.notNull(r3, "HTTP parameters");
        return r3.getBooleanParameter(CoreConnectionPNames.SO_KEEPALIVE, false);
    }

    public static boolean getSoReuseaddr(HttpParams r3) {
        Args.notNull(r3, "HTTP parameters");
        return r3.getBooleanParameter("http.socket.reuseaddr", false);
    }

    public static int getSoTimeout(HttpParams r3) {
        Args.notNull(r3, "HTTP parameters");
        return r3.getIntParameter("http.socket.timeout", 0);
    }

    public static int getSocketBufferSize(HttpParams r3) {
        Args.notNull(r3, "HTTP parameters");
        return r3.getIntParameter("http.socket.buffer-size", -1);
    }

    public static boolean getTcpNoDelay(HttpParams r3) {
        Args.notNull(r3, "HTTP parameters");
        return r3.getBooleanParameter("http.tcp.nodelay", true);
    }

    public static boolean isStaleCheckingEnabled(HttpParams r3) {
        Args.notNull(r3, "HTTP parameters");
        return r3.getBooleanParameter("http.connection.stalecheck", true);
    }

    public static void setConnectionTimeout(HttpParams r3, int r4) {
        Args.notNull(r3, "HTTP parameters");
        r3.setIntParameter("http.connection.timeout", r4);
    }

    public static void setLinger(HttpParams r3, int r4) {
        Args.notNull(r3, "HTTP parameters");
        r3.setIntParameter("http.socket.linger", r4);
    }

    public static void setSoKeepalive(HttpParams r3, boolean r4) {
        Args.notNull(r3, "HTTP parameters");
        r3.setBooleanParameter(CoreConnectionPNames.SO_KEEPALIVE, r4);
    }

    public static void setSoReuseaddr(HttpParams r3, boolean r4) {
        Args.notNull(r3, "HTTP parameters");
        r3.setBooleanParameter("http.socket.reuseaddr", r4);
    }

    public static void setSoTimeout(HttpParams r3, int r4) {
        Args.notNull(r3, "HTTP parameters");
        r3.setIntParameter("http.socket.timeout", r4);
    }

    public static void setSocketBufferSize(HttpParams r3, int r4) {
        Args.notNull(r3, "HTTP parameters");
        r3.setIntParameter("http.socket.buffer-size", r4);
    }

    public static void setStaleCheckingEnabled(HttpParams r3, boolean r4) {
        Args.notNull(r3, "HTTP parameters");
        r3.setBooleanParameter("http.connection.stalecheck", r4);
    }

    public static void setTcpNoDelay(HttpParams r3, boolean r4) {
        Args.notNull(r3, "HTTP parameters");
        r3.setBooleanParameter("http.tcp.nodelay", r4);
    }
}
