package com.unity3d.services.core.request;

import com.tiktok.util.UrlConst;
import com.unity3d.services.core.log.DeviceLog;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes6.dex */
public class WebRequest {
    private ByteArrayOutputStream _baos;
    private byte[] _body;
    private boolean _canceled;
    private int _connectTimeout;
    private long _contentLength;
    private Map<String, List<String>> _headers;
    private IWebRequestProgressListener _progressListener;
    private int _readTimeout;
    private String _requestType;
    private int _responseCode;
    private Map<String, List<String>> _responseHeaders;
    private URL _url;

    public static final enum RequestType extends Enum<RequestType> {
        private static final /* synthetic */ RequestType[] $VALUES = null;
        public static final RequestType GET = null;
        public static final RequestType HEAD = null;
        public static final RequestType POST = null;

        private static /* synthetic */ RequestType[] $values() {
            return new RequestType[]{POST, GET, HEAD};
        }

        static {
            POST = new RequestType("POST", 0);
            GET = new RequestType("GET", 1);
            HEAD = new RequestType("HEAD", 2);
            $VALUES = $values();
        }

        private RequestType(String r3, int r4) {
            super(r3, r4);
        }

        public static RequestType valueOf(String r3) {
            return (RequestType) Enum.valueOf(RequestType.class, r3);
        }

        public static RequestType[] values() {
            return (RequestType[]) $VALUES.clone();
        }
    }

    public WebRequest(String r3, String r4) throws MalformedURLException {
        this(r3, r4, null);
    }

    private HttpURLConnection getHttpUrlConnectionWithHeaders() throws NetworkIOException, IllegalArgumentException {
        if (getUrl().toString().startsWith(UrlConst.HTTPS) == false) goto L10;
        HttpURLConnection r3 = (HttpsURLConnection) getUrl().openConnection();     // Catch: IOException -> L6
    L12:
        r3.setInstanceFollowRedirects(false);
        r3.setConnectTimeout(getConnectTimeout());
        r3.setReadTimeout(getReadTimeout());
        r3.setRequestMethod(getRequestType());     // Catch: ProtocolException -> L26
        if (getHeaders() != null) goto L17;
    L25:
        return r3;
    L17:
        if (getHeaders().size() <= 0) goto L25;
        Iterator<String> r4 = getHeaders().keySet().iterator();
    L20:
        if (r4.hasNext() == false) goto L25;
        String r5 = r4.next();
        Iterator<String> r6 = getHeaders().get(r5).iterator();
    L23:
        if (r6.hasNext() == false) goto L20;
        String r7 = r6.next();
        DeviceLog.debug("Setting header: " + r5 + "=" + r7);
        r3.setRequestProperty(r5, r7);
    L26:
        e = move-exception;
        throw new NetworkIOException("Set Request Method: " + getRequestType() + ", " + e.getMessage());
    L6:
        e = move-exception;
        throw new NetworkIOException("Open HTTPS connection: " + e.getMessage());
    L10:
        if (getUrl().toString().startsWith("http://") == false) goto L33;
        r3 = (HttpURLConnection) getUrl().openConnection();     // Catch: IOException -> L29
    L29:
        e = move-exception;
        throw new NetworkIOException("Open HTTP connection: " + e.getMessage());
    L33:
        throw new IllegalArgumentException("Invalid url-protocol in url: " + getUrl().toString());
    }

    public void cancel() {
        this._canceled = true;
    }

    public byte[] getBody() {
        return this._body;
    }

    public int getConnectTimeout() {
        return this._connectTimeout;
    }

    public long getContentLength() {
        return this._contentLength;
    }

    public Map<String, List<String>> getHeaders() {
        return this._headers;
    }

    public String getQuery() {
        URL r3 = this._url;
        if (r3 != null) goto L5;
        return null;
    L5:
        return r3.getQuery();
    }

    public int getReadTimeout() {
        return this._readTimeout;
    }

    public String getRequestType() {
        return this._requestType;
    }

    public int getResponseCode() {
        return this._responseCode;
    }

    public Map<String, List<String>> getResponseHeaders() {
        return this._responseHeaders;
    }

    public URL getUrl() {
        return this._url;
    }

    public boolean isCanceled() {
        return this._canceled;
    }

    public String makeRequest() throws Exception {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        this._baos = r3;
        makeStreamRequest(r3);
        return this._baos.toString("UTF-8");
    }

    public long makeStreamRequest(OutputStream r19) throws Exception {
        HttpURLConnection r3 = getHttpUrlConnectionWithHeaders();
        r3.setDoInput(true);
        if (getRequestType().equals(RequestType.POST.name()) == false) goto L83;
        r3.setDoOutput(true);
        OutputStream r4 = null;
        r4 = r3.getOutputStream();     // Catch: Throwable -> L10 IOException -> L12
        if (getBody() != null) goto L14;
        String r5 = getQuery();     // Catch: Throwable -> L10 IOException -> L12
        if (r5 == null) goto L15;
        r4.write(r5.getBytes(StandardCharsets.UTF_8));     // Catch: Throwable -> L10 IOException -> L12
    L15:
        r4.flush();     // Catch: Throwable -> L10 IOException -> L12
        r4.close();     // Catch: IOException -> L18
    L18:
        e = move-exception;
        DeviceLog.exception("Error closing writer", e);
        goto L83
    L14:
        r4.write(getBody());     // Catch: Throwable -> L10 IOException -> L12
    L10:
        th = move-exception;
        if (r4 == null) goto L93;
        r4.close();     // Catch: IOException -> L25
        throw th;
    L25:
        e = move-exception;
        DeviceLog.exception("Error closing writer", e);
        throw th;
    L93:
        throw th;
    L12:
        e = move-exception;
        DeviceLog.exception("Error while writing POST params", e);     // Catch: Throwable -> L10
        throw new NetworkIOException("Error writing POST params: " + e.getMessage());     // Catch: Throwable -> L10
    L83:
        this._responseCode = r3.getResponseCode();     // Catch: Throwable -> L70 IOException -> L72
        long r6 = r3.getContentLength();
        this._contentLength = r6;
        if (r6 != (-1)) goto L32;
        this._contentLength = r3.getHeaderFieldInt("X-OrigLength", -1);
    L32:
        ByteArrayOutputStream r7 = this._baos;
        long r8 = 0;
        OutputStream r9 = r19;
        if (r7 == null) goto L39;
        if (r7 != r9) goto L39;
        if (this._contentLength <= 0) goto L39;
        ByteArrayOutputStream r10 = new ByteArrayOutputStream((int) this._contentLength);
        this._baos = r10;
        r9 = r10;
    L39:
        if (r3.getHeaderFields() == null) goto L77;
        this._responseHeaders = r3.getHeaderFields();
    L77:
        InputStream r11 = r3.getInputStream();     // Catch: IOException -> L43
    L47:
        IWebRequestProgressListener r12 = this._progressListener;
        if (r12 == null) goto L50;
        r12.onRequestStart(getUrl().toString(), this._contentLength, this._responseCode, this._responseHeaders);
    L50:
        BufferedInputStream r13 = new BufferedInputStream(r11);
        byte[] r14 = new byte[4096];
        int r15 = 0;
    L52:
        if (isCanceled() == true) goto L66;
        if (r15 == (-1)) goto L66;
        r15 = r13.read(r14);     // Catch: Exception -> L60 IOException -> L63
        if (r15 <= 0) goto L52;
        r9.write(r14, 0, r15);
        long r16 = r8 + ((long) r15);
        IWebRequestProgressListener r17 = this._progressListener;
        if (r17 == null) goto L59;
        r17.onRequestProgress(getUrl().toString(), r16, this._contentLength);
    L59:
        r8 = r16;
        goto L52
    L63:
        e = move-exception;
        throw new NetworkIOException("Network exception: " + e.getMessage());
    L60:
        e = move-exception;
        throw new Exception("Unknown Exception: " + e.getMessage());
    L66:
        r3.disconnect();
        r9.flush();
        return r8;
    L43:
        e = move-exception;
        InputStream r18 = r3.getErrorStream();
        if (r18 == null) goto L69;
        r11 = r18;
        goto L47
    L69:
        throw new NetworkIOException("Can't open error stream: " + e.getMessage());
    L70:
        e = move-exception;
        throw new NetworkIOException("Response code: " + e.getMessage());
    }

    public void setBody(String r3) {
        this._body = r3.getBytes(StandardCharsets.UTF_8);
    }

    public void setConnectTimeout(int r3) {
        this._connectTimeout = r3;
    }

    public void setProgressListener(IWebRequestProgressListener r3) {
        this._progressListener = r3;
    }

    public void setReadTimeout(int r3) {
        this._readTimeout = r3;
    }

    public WebRequest(String r7, String r8, Map<String, List<String>> r9) throws MalformedURLException {
        this(r7, r8, r9, 30000, 30000);
    }

    public void setBody(byte[] r3) {
        this._body = r3;
    }

    public WebRequest(String r3, String r4, Map<String, List<String>> r5, int r6, int r7) throws MalformedURLException {
        this._responseCode = -1;
        this._contentLength = -1;
        this._canceled = false;
        this._url = new URL(r3);
        this._requestType = r4;
        this._headers = r5;
        this._connectTimeout = r6;
        this._readTimeout = r7;
    }
}
