package org.apache.http.params;

/* JADX INFO: loaded from: classes7.dex */
public final class HttpConnectionParams implements CoreConnectionPNames {
    private HttpConnectionParams() {
    }

    public static int getConnectionTimeout(HttpParams r3) {
        if (r3 == null) goto L6;
        return r3.getIntParameter("http.connection.timeout", 0);
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    public static int getLinger(HttpParams r3) {
        if (r3 == null) goto L6;
        return r3.getIntParameter("http.socket.linger", -1);
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    public static boolean getSoReuseaddr(HttpParams r3) {
        if (r3 == null) goto L6;
        return r3.getBooleanParameter("http.socket.reuseaddr", false);
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    public static int getSoTimeout(HttpParams r3) {
        if (r3 == null) goto L6;
        return r3.getIntParameter("http.socket.timeout", 0);
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    public static int getSocketBufferSize(HttpParams r3) {
        if (r3 == null) goto L6;
        return r3.getIntParameter("http.socket.buffer-size", -1);
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    public static boolean getTcpNoDelay(HttpParams r3) {
        if (r3 == null) goto L6;
        return r3.getBooleanParameter("http.tcp.nodelay", true);
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    public static boolean isStaleCheckingEnabled(HttpParams r3) {
        if (r3 == null) goto L6;
        return r3.getBooleanParameter("http.connection.stalecheck", true);
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    public static void setConnectionTimeout(HttpParams r3, int r4) {
        if (r3 == null) goto L6;
        r3.setIntParameter("http.connection.timeout", r4);
        return;
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    public static void setLinger(HttpParams r3, int r4) {
        if (r3 == null) goto L6;
        r3.setIntParameter("http.socket.linger", r4);
        return;
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    public static void setSoReuseaddr(HttpParams r3, boolean r4) {
        if (r3 == null) goto L6;
        r3.setBooleanParameter("http.socket.reuseaddr", r4);
        return;
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    public static void setSoTimeout(HttpParams r3, int r4) {
        if (r3 == null) goto L6;
        r3.setIntParameter("http.socket.timeout", r4);
        return;
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    public static void setSocketBufferSize(HttpParams r3, int r4) {
        if (r3 == null) goto L6;
        r3.setIntParameter("http.socket.buffer-size", r4);
        return;
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    public static void setStaleCheckingEnabled(HttpParams r3, boolean r4) {
        if (r3 == null) goto L6;
        r3.setBooleanParameter("http.connection.stalecheck", r4);
        return;
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    public static void setTcpNoDelay(HttpParams r3, boolean r4) {
        if (r3 == null) goto L6;
        r3.setBooleanParameter("http.tcp.nodelay", r4);
        return;
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }
}
