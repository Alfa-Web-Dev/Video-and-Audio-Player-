package org.apache.http.params;

import org.apache.http.HttpVersion;
import org.apache.http.ProtocolVersion;

/* JADX INFO: loaded from: classes7.dex */
public final class HttpProtocolParams implements CoreProtocolPNames {
    private HttpProtocolParams() {
    }

    public static String getContentCharset(HttpParams r3) {
        if (r3 == null) goto L8;
        String r4 = (String) r3.getParameter("http.protocol.content-charset");
        if (r4 != null) goto L9;
        return "ISO-8859-1";
    L9:
        return r4;
    L8:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    public static String getHttpElementCharset(HttpParams r3) {
        if (r3 == null) goto L8;
        String r4 = (String) r3.getParameter("http.protocol.element-charset");
        if (r4 != null) goto L9;
        return "US-ASCII";
    L9:
        return r4;
    L8:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    public static String getUserAgent(HttpParams r3) {
        if (r3 == null) goto L6;
        return (String) r3.getParameter("http.useragent");
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    public static ProtocolVersion getVersion(HttpParams r3) {
        if (r3 == null) goto L10;
        Object r4 = r3.getParameter("http.protocol.version");
        if (r4 != null) goto L8;
        return HttpVersion.HTTP_1_1;
    L8:
        return (ProtocolVersion) r4;
    L10:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    public static void setContentCharset(HttpParams r3, String r4) {
        if (r3 == null) goto L6;
        r3.setParameter("http.protocol.content-charset", r4);
        return;
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    public static void setHttpElementCharset(HttpParams r3, String r4) {
        if (r3 == null) goto L6;
        r3.setParameter("http.protocol.element-charset", r4);
        return;
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    public static void setUseExpectContinue(HttpParams r3, boolean r4) {
        if (r3 == null) goto L6;
        r3.setBooleanParameter("http.protocol.expect-continue", r4);
        return;
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    public static void setUserAgent(HttpParams r3, String r4) {
        if (r3 == null) goto L6;
        r3.setParameter("http.useragent", r4);
        return;
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    public static void setVersion(HttpParams r3, ProtocolVersion r4) {
        if (r3 == null) goto L6;
        r3.setParameter("http.protocol.version", r4);
        return;
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    public static boolean useExpectContinue(HttpParams r3) {
        if (r3 == null) goto L6;
        return r3.getBooleanParameter("http.protocol.expect-continue", false);
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }
}
