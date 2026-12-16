package cz.msebera.android.httpclient.params;

import cz.msebera.android.httpclient.HttpVersion;
import cz.msebera.android.httpclient.ProtocolVersion;
import cz.msebera.android.httpclient.protocol.HTTP;
import cz.msebera.android.httpclient.util.Args;
import java.nio.charset.CodingErrorAction;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class HttpProtocolParams implements CoreProtocolPNames {
    private HttpProtocolParams() {
    }

    public static String getContentCharset(HttpParams r3) {
        Args.notNull(r3, "HTTP parameters");
        String r4 = (String) r3.getParameter("http.protocol.content-charset");
        if (r4 == null) goto L5;
        return r4;
    L5:
        return HTTP.DEF_CONTENT_CHARSET.name();
    }

    public static String getHttpElementCharset(HttpParams r3) {
        Args.notNull(r3, "HTTP parameters");
        String r4 = (String) r3.getParameter("http.protocol.element-charset");
        if (r4 == null) goto L5;
        return r4;
    L5:
        return HTTP.DEF_PROTOCOL_CHARSET.name();
    }

    public static CodingErrorAction getMalformedInputAction(HttpParams r3) {
        Args.notNull(r3, "HTTP parameters");
        Object r4 = r3.getParameter(CoreProtocolPNames.HTTP_MALFORMED_INPUT_ACTION);
        if (r4 != null) goto L7;
        return CodingErrorAction.REPORT;
    L7:
        return (CodingErrorAction) r4;
    }

    public static CodingErrorAction getUnmappableInputAction(HttpParams r3) {
        Args.notNull(r3, "HTTP parameters");
        Object r4 = r3.getParameter(CoreProtocolPNames.HTTP_UNMAPPABLE_INPUT_ACTION);
        if (r4 != null) goto L7;
        return CodingErrorAction.REPORT;
    L7:
        return (CodingErrorAction) r4;
    }

    public static String getUserAgent(HttpParams r3) {
        Args.notNull(r3, "HTTP parameters");
        return (String) r3.getParameter("http.useragent");
    }

    public static ProtocolVersion getVersion(HttpParams r3) {
        Args.notNull(r3, "HTTP parameters");
        Object r4 = r3.getParameter("http.protocol.version");
        if (r4 != null) goto L7;
        return HttpVersion.HTTP_1_1;
    L7:
        return (ProtocolVersion) r4;
    }

    public static void setContentCharset(HttpParams r3, String r4) {
        Args.notNull(r3, "HTTP parameters");
        r3.setParameter("http.protocol.content-charset", r4);
    }

    public static void setHttpElementCharset(HttpParams r3, String r4) {
        Args.notNull(r3, "HTTP parameters");
        r3.setParameter("http.protocol.element-charset", r4);
    }

    public static void setMalformedInputAction(HttpParams r3, CodingErrorAction r4) {
        Args.notNull(r3, "HTTP parameters");
        r3.setParameter(CoreProtocolPNames.HTTP_MALFORMED_INPUT_ACTION, r4);
    }

    public static void setUnmappableInputAction(HttpParams r3, CodingErrorAction r4) {
        Args.notNull(r3, "HTTP parameters");
        r3.setParameter(CoreProtocolPNames.HTTP_UNMAPPABLE_INPUT_ACTION, r4);
    }

    public static void setUseExpectContinue(HttpParams r3, boolean r4) {
        Args.notNull(r3, "HTTP parameters");
        r3.setBooleanParameter("http.protocol.expect-continue", r4);
    }

    public static void setUserAgent(HttpParams r3, String r4) {
        Args.notNull(r3, "HTTP parameters");
        r3.setParameter("http.useragent", r4);
    }

    public static void setVersion(HttpParams r3, ProtocolVersion r4) {
        Args.notNull(r3, "HTTP parameters");
        r3.setParameter("http.protocol.version", r4);
    }

    public static boolean useExpectContinue(HttpParams r3) {
        Args.notNull(r3, "HTTP parameters");
        return r3.getBooleanParameter("http.protocol.expect-continue", false);
    }
}
